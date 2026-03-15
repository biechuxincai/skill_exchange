package com.skill.exchange.dto;

import jakarta.validation.constraints.NotNull;

public class UserSkillItem {
    @NotNull
    private Long skillId;
    @NotNull
    private String type;
    @NotNull
    private Integer level;

    public Long getSkillId() { return skillId; }
    public void setSkillId(Long skillId) { this.skillId = skillId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Integer getLevel() { return level; }
    public void setLevel(Integer level) { this.level = level; }
}
