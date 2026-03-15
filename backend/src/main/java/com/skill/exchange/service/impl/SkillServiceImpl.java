package com.skill.exchange.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.skill.exchange.dto.SaveUserSkillsRequest;
import com.skill.exchange.dto.UserSkillItem;
import com.skill.exchange.entity.Skill;
import com.skill.exchange.entity.UserSkill;
import com.skill.exchange.mapper.SkillMapper;
import com.skill.exchange.mapper.UserSkillMapper;
import com.skill.exchange.service.SkillService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SkillServiceImpl implements SkillService {
    private final SkillMapper skillMapper;
    private final UserSkillMapper userSkillMapper;
    private final RedisTemplate<String, Object> redisTemplate;

    public SkillServiceImpl(SkillMapper skillMapper, UserSkillMapper userSkillMapper, RedisTemplate<String, Object> redisTemplate) {
        this.skillMapper = skillMapper;
        this.userSkillMapper = userSkillMapper;
        this.redisTemplate = redisTemplate;
    }

    @Override
    @Transactional
    public void saveUserSkills(Long userId, SaveUserSkillsRequest request) {
        userSkillMapper.delete(new QueryWrapper<UserSkill>().eq("user_id", userId));
        List<UserSkill> toSave = new ArrayList<>();
        for (UserSkillItem item : request.getSkills()) {
            UserSkill us = new UserSkill();
            us.setUserId(userId);
            us.setSkillId(item.getSkillId());
            us.setType(item.getType());
            us.setLevel(item.getLevel());
            toSave.add(us);
        }
        for (UserSkill us : toSave) {
            userSkillMapper.insert(us);
        }
        String key = "user:skills:" + userId;
        redisTemplate.opsForValue().set(key, toSave, 30, TimeUnit.MINUTES);
    }

    @Override
    public List<UserSkill> getUserSkills(Long userId) {
        String key = "user:skills:" + userId;
        Object cached = redisTemplate.opsForValue().get(key);
        if (cached instanceof List) {
            return (List<UserSkill>) cached;
        }
        List<UserSkill> list = userSkillMapper.selectList(new QueryWrapper<UserSkill>().eq("user_id", userId));
        redisTemplate.opsForValue().set(key, list, 30, TimeUnit.MINUTES);
        return list;
    }

    @Override
    public List<Skill> getAllSkills() {
        String key = "skills:all";
        Object cached = redisTemplate.opsForValue().get(key);
        if (cached instanceof List) {
            return (List<Skill>) cached;
        }
        List<Skill> skills = skillMapper.selectList(null);
        redisTemplate.opsForValue().set(key, skills, 60, TimeUnit.MINUTES);
        return skills;
    }

    @Override
    @Transactional
    public Skill createSkill(String name, String category) {
        Skill existing = skillMapper.selectOne(new QueryWrapper<Skill>().eq("name", name));
        if (existing != null) {
            return existing;
        }
        Skill skill = new Skill();
        skill.setName(name);
        skill.setCategory(category);
        skillMapper.insert(skill);
        redisTemplate.delete("skills:all");
        return skill;
    }

    @Override
    @Transactional
    public int importSkills(List<String> names, String category) {
        Set<String> unique = new HashSet<>();
        for (String name : names) {
            if (name != null && !name.trim().isEmpty()) {
                unique.add(name.trim());
            }
        }
        int added = 0;
        for (String name : unique) {
            Skill existing = skillMapper.selectOne(new QueryWrapper<Skill>().eq("name", name));
            if (existing == null) {
                Skill skill = new Skill();
                skill.setName(name);
                skill.setCategory(category);
                skillMapper.insert(skill);
                added++;
            }
        }
        if (added > 0) {
            redisTemplate.delete("skills:all");
        }
        return added;
    }
}