package com.skill.exchange.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class SaveUserSkillsRequest {
    @NotEmpty
    private List<UserSkillItem> skills;

    public List<UserSkillItem> getSkills() { return skills; }
    public void setSkills(List<UserSkillItem> skills) { this.skills = skills; }
}
