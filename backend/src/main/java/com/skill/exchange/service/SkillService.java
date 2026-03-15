package com.skill.exchange.service;

import com.skill.exchange.dto.SaveUserSkillsRequest;
import com.skill.exchange.entity.Skill;
import com.skill.exchange.entity.UserSkill;
import java.util.List;

public interface SkillService {
    void saveUserSkills(Long userId, SaveUserSkillsRequest request);
    List<UserSkill> getUserSkills(Long userId);
    List<Skill> getAllSkills();
    Skill createSkill(String name, String category);
    int importSkills(List<String> names, String category);
}