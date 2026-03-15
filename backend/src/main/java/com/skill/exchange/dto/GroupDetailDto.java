package com.skill.exchange.dto;

import java.util.List;

public class GroupDetailDto {
    private Long id;
    private String status;
    private Double matchScore;
    private List<GroupMemberDto> members;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Double getMatchScore() { return matchScore; }
    public void setMatchScore(Double matchScore) { this.matchScore = matchScore; }
    public List<GroupMemberDto> getMembers() { return members; }
    public void setMembers(List<GroupMemberDto> members) { this.members = members; }
}
