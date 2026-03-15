package com.skill.exchange.controller;

import com.skill.exchange.dto.ApiResponse;
import com.skill.exchange.dto.SaveUserSkillsRequest;
import com.skill.exchange.entity.Skill;
import com.skill.exchange.entity.UserSkill;
import com.skill.exchange.service.SkillService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/skills")
public class SkillController {
    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    @PostMapping("/user")
    public ApiResponse<String> saveUserSkills(@Valid @RequestBody SaveUserSkillsRequest request, HttpServletRequest http) {
        Long userId = (Long) http.getAttribute("userId");
        skillService.saveUserSkills(userId, request);
        return ApiResponse.ok("saved");
    }

    @GetMapping("/user")
    public ApiResponse<List<UserSkill>> getUserSkills(HttpServletRequest http) {
        Long userId = (Long) http.getAttribute("userId");
        return ApiResponse.ok(skillService.getUserSkills(userId));
    }

    @GetMapping("/all")
    public ApiResponse<List<Skill>> getAllSkills() {
        return ApiResponse.ok(skillService.getAllSkills());
    }
}
