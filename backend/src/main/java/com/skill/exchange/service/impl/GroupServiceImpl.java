package com.skill.exchange.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.skill.exchange.dto.GroupDetailDto;
import com.skill.exchange.dto.GroupMemberDto;
import com.skill.exchange.entity.GroupEntity;
import com.skill.exchange.entity.GroupMember;
import com.skill.exchange.mapper.GroupMapper;
import com.skill.exchange.mapper.GroupMemberMapper;
import com.skill.exchange.service.GroupService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GroupServiceImpl implements GroupService {
    private final GroupMapper groupMapper;
    private final GroupMemberMapper groupMemberMapper;
    private final RedisTemplate<String, Object> redisTemplate;

    public GroupServiceImpl(GroupMapper groupMapper, GroupMemberMapper groupMemberMapper, RedisTemplate<String, Object> redisTemplate) {
        this.groupMapper = groupMapper;
        this.groupMemberMapper = groupMemberMapper;
        this.redisTemplate = redisTemplate;
    }

    @Override
    @Transactional
    public void joinGroup(Long userId, Long groupId) {
        GroupMember existing = groupMemberMapper.selectOne(
            new QueryWrapper<GroupMember>().eq("group_id", groupId).eq("user_id", userId)
        );
        if (existing == null) {
            GroupMember member = new GroupMember();
            member.setGroupId(groupId);
            member.setUserId(userId);
            member.setStatus("pending");
            member.setRole("member");
            groupMemberMapper.insert(member);
        }
        redisTemplate.delete("group:waiting:" + groupId);
    }

    @Override
    @Transactional
    public void confirmGroup(Long userId, Long groupId) {
        GroupMember member = groupMemberMapper.selectOne(
            new QueryWrapper<GroupMember>().eq("group_id", groupId).eq("user_id", userId)
        );
        if (member == null) {
            throw new IllegalArgumentException("Not a member");
        }
        member.setStatus("confirmed");
        groupMemberMapper.updateById(member);
        Long confirmed = groupMemberMapper.selectCount(
            new QueryWrapper<GroupMember>().eq("group_id", groupId).eq("status", "confirmed")
        );
        if (confirmed >= 4) {
            GroupEntity group = groupMapper.selectById(groupId);
            if (group != null && !"ACTIVE".equalsIgnoreCase(group.getStatus())) {
                group.setStatus("ACTIVE");
                groupMapper.updateById(group);
            }
        }
        redisTemplate.delete("group:waiting:" + groupId);
    }

    @Override
    public GroupDetailDto getGroupDetail(Long groupId) {
        String key = "group:waiting:" + groupId;
        Object cached = redisTemplate.opsForValue().get(key);
        if (cached instanceof GroupDetailDto) {
            return (GroupDetailDto) cached;
        }
        GroupEntity group = groupMapper.selectById(groupId);
        if (group == null) {
            return null;
        }
        List<GroupMember> members = groupMemberMapper.selectList(new QueryWrapper<GroupMember>().eq("group_id", groupId));
        List<GroupMemberDto> memberDtos = new ArrayList<>();
        for (GroupMember m : members) {
            GroupMemberDto dto = new GroupMemberDto();
            dto.setUserId(m.getUserId());
            dto.setStatus(m.getStatus());
            dto.setRole(m.getRole());
            memberDtos.add(dto);
        }
        GroupDetailDto detail = new GroupDetailDto();
        detail.setId(group.getId());
        detail.setStatus(group.getStatus());
        detail.setMatchScore(group.getMatchScore());
        detail.setMembers(memberDtos);
        redisTemplate.opsForValue().set(key, detail, 10, TimeUnit.MINUTES);
        return detail;
    }
}
