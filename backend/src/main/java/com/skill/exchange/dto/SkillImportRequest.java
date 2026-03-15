package com.skill.exchange.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class SkillImportRequest {
    @NotEmpty
    private List<String> names;
    private String category;

    public List<String> getNames() { return names; }
    public void setNames(List<String> names) { this.names = names; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}