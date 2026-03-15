package com.skill.exchange.dto;

import jakarta.validation.constraints.NotNull;

public class GroupConfirmRequest {
    @NotNull
    private Long groupId;

    public Long getGroupId() { return groupId; }
    public void setGroupId(Long groupId) { this.groupId = groupId; }
}
