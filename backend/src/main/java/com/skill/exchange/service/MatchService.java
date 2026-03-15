package com.skill.exchange.service;

import com.skill.exchange.dto.MatchGroupDto;
import java.util.List;

public interface MatchService {
    List<MatchGroupDto> getRecommendedGroups(Long userId);
    void generateCandidateGroups();
}
