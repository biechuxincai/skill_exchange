package com.skill.exchange.controller;

import com.skill.exchange.dto.ApiResponse;
import com.skill.exchange.dto.MatchGroupDto;
import com.skill.exchange.service.MatchService;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/match")
public class MatchController {
    private final MatchService matchService;

    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }

    @GetMapping("/groups")
    public ApiResponse<List<MatchGroupDto>> getGroups(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        return ApiResponse.ok("获取成功", matchService.getRecommendedGroups(userId));
    }

    @PostMapping("/refresh")
    public ApiResponse<String> refresh() {
        matchService.generateCandidateGroups();
        return ApiResponse.ok("重新匹配完成", "ok");
    }
}