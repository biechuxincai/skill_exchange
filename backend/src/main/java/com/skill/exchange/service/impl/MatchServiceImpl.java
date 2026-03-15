package com.skill.exchange.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.skill.exchange.dto.MatchGroupDto;
import com.skill.exchange.entity.GroupEntity;
import com.skill.exchange.entity.GroupMember;
import com.skill.exchange.entity.User;
import com.skill.exchange.entity.UserSkill;
import com.skill.exchange.mapper.GroupMapper;
import com.skill.exchange.mapper.GroupMemberMapper;
import com.skill.exchange.mapper.UserMapper;
import com.skill.exchange.mapper.UserSkillMapper;
import com.skill.exchange.service.MatchService;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MatchServiceImpl implements MatchService {
    private final UserMapper userMapper;
    private final UserSkillMapper userSkillMapper;
    private final GroupMapper groupMapper;
    private final GroupMemberMapper groupMemberMapper;
    private final RedisTemplate<String, Object> redisTemplate;

    public MatchServiceImpl(UserMapper userMapper, UserSkillMapper userSkillMapper, GroupMapper groupMapper,
                            GroupMemberMapper groupMemberMapper, RedisTemplate<String, Object> redisTemplate) {
        this.userMapper = userMapper;
        this.userSkillMapper = userSkillMapper;
        this.groupMapper = groupMapper;
        this.groupMemberMapper = groupMemberMapper;
        this.redisTemplate = redisTemplate;
    }

    @Override
    public List<MatchGroupDto> getRecommendedGroups(Long userId) {
        String key = "match:candidates:" + userId;
        Object cached = redisTemplate.opsForValue().get(key);
        if (cached instanceof List) {
            return (List<MatchGroupDto>) cached;
        }
        List<GroupMember> members = groupMemberMapper.selectList(new QueryWrapper<GroupMember>().eq("user_id", userId));
        if (members.isEmpty()) {
            Long groupsCount = groupMapper.selectCount(null);
            if (groupsCount == null || groupsCount == 0) {
                generateCandidateGroups();
                members = groupMemberMapper.selectList(new QueryWrapper<GroupMember>().eq("user_id", userId));
            }
        }
        List<MatchGroupDto> result = new ArrayList<>();
        for (GroupMember member : members) {
            GroupEntity group = groupMapper.selectById(member.getGroupId());
            if (group == null) {
                continue;
            }
            MatchGroupDto dto = new MatchGroupDto();
            dto.setId(group.getId());
            dto.setStatus(group.getStatus());
            dto.setMatchScore(group.getMatchScore());
            Long count = groupMemberMapper.selectCount(new QueryWrapper<GroupMember>().eq("group_id", group.getId()));
            dto.setMemberCount(count.intValue());
            result.add(dto);
        }
        redisTemplate.opsForValue().set(key, result, 10, TimeUnit.MINUTES);
        return result;
    }

    @Override
    @Transactional
    public void generateCandidateGroups() {
        List<User> users = userMapper.selectList(null);
        if (users.size() < 4) {
            return;
        }
        List<UserSkill> allSkills = userSkillMapper.selectList(null);
        Map<Long, Set<Long>> teachMap = new HashMap<>();
        Map<Long, Set<Long>> learnMap = new HashMap<>();
        for (UserSkill us : allSkills) {
            if ("teach".equalsIgnoreCase(us.getType())) {
                teachMap.computeIfAbsent(us.getUserId(), k -> new HashSet<>()).add(us.getSkillId());
            } else {
                learnMap.computeIfAbsent(us.getUserId(), k -> new HashSet<>()).add(us.getSkillId());
            }
        }
        Map<Long, Map<Long, Integer>> pairScores = new HashMap<>();
        List<Long> userIds = new ArrayList<>();
        for (User u : users) {
            userIds.add(u.getId());
        }
        for (int i = 0; i < userIds.size(); i++) {
            for (int j = i + 1; j < userIds.size(); j++) {
                Long a = userIds.get(i);
                Long b = userIds.get(j);
                int score = computePairScore(a, b, teachMap, learnMap);
                pairScores.computeIfAbsent(a, k -> new HashMap<>()).put(b, score);
                pairScores.computeIfAbsent(b, k -> new HashMap<>()).put(a, score);
            }
        }

        List<Long> remaining = new ArrayList<>(userIds);
        List<List<Long>> groups = new ArrayList<>();
        while (remaining.size() >= 4) {
            Long seed = remaining.get(0);
            List<Long> candidates = new ArrayList<>(remaining);
            candidates.remove(seed);
            candidates.sort(Comparator.comparingInt((Long id) -> getScore(pairScores, seed, id)).reversed());
            int size;
            if (remaining.size() >= 6) {
                size = 6;
            } else if (remaining.size() == 5) {
                size = 5;
            } else {
                size = 4;
            }
            List<Long> group = new ArrayList<>();
            group.add(seed);
            for (int i = 0; i < candidates.size() && group.size() < size; i++) {
                group.add(candidates.get(i));
            }
            remaining.removeAll(group);
            groups.add(group);
        }

        for (List<Long> groupUsers : groups) {
            double groupScore = computeGroupScore(groupUsers, pairScores);
            GroupEntity group = new GroupEntity();
            group.setStatus("WAITING");
            group.setMatchScore(groupScore);
            group.setCreatedAt(LocalDateTime.now());
            groupMapper.insert(group);
            for (Long userId : groupUsers) {
                GroupMember member = new GroupMember();
                member.setGroupId(group.getId());
                member.setUserId(userId);
                member.setStatus("pending");
                member.setRole("member");
                groupMemberMapper.insert(member);
            }
        }

        for (Long userId : userIds) {
            redisTemplate.delete("match:candidates:" + userId);
        }
    }

    private int computePairScore(Long a, Long b, Map<Long, Set<Long>> teachMap, Map<Long, Set<Long>> learnMap) {
        Set<Long> teachA = teachMap.getOrDefault(a, Collections.emptySet());
        Set<Long> learnA = learnMap.getOrDefault(a, Collections.emptySet());
        Set<Long> teachB = teachMap.getOrDefault(b, Collections.emptySet());
        Set<Long> learnB = learnMap.getOrDefault(b, Collections.emptySet());
        int score = 0;
        for (Long skill : teachA) {
            if (learnB.contains(skill)) {
                score += 10;
            }
        }
        for (Long skill : teachB) {
            if (learnA.contains(skill)) {
                score += 10;
            }
        }
        return score;
    }

    private int getScore(Map<Long, Map<Long, Integer>> scores, Long a, Long b) {
        return scores.getOrDefault(a, Collections.emptyMap()).getOrDefault(b, 0);
    }

    private double computeGroupScore(List<Long> groupUsers, Map<Long, Map<Long, Integer>> scores) {
        if (groupUsers.size() < 2) {
            return 0;
        }
        int total = 0;
        int pairs = 0;
        for (int i = 0; i < groupUsers.size(); i++) {
            for (int j = i + 1; j < groupUsers.size(); j++) {
                total += getScore(scores, groupUsers.get(i), groupUsers.get(j));
                pairs++;
            }
        }
        return pairs == 0 ? 0 : (double) total / pairs;
    }
}