package com.skill.exchange.controller;

import com.skill.exchange.dto.ApiResponse;
import com.skill.exchange.dto.SaveUserSkillsRequest;
import com.skill.exchange.dto.SkillCreateRequest;
import com.skill.exchange.dto.SkillImportRequest;
import com.skill.exchange.entity.Skill;
import com.skill.exchange.entity.User;
import com.skill.exchange.entity.UserSkill;
import com.skill.exchange.mapper.UserMapper;
import com.skill.exchange.service.SkillService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/skills")
public class SkillController {
    private final SkillService skillService;
    private final UserMapper userMapper;

    public SkillController(SkillService skillService, UserMapper userMapper) {
        this.skillService = skillService;
        this.userMapper = userMapper;
    }

    @PostMapping("/user")
    public ApiResponse<String> saveUserSkills(@Valid @RequestBody SaveUserSkillsRequest request, HttpServletRequest http) {
        Long userId = (Long) http.getAttribute("userId");
        skillService.saveUserSkills(userId, request);
        return ApiResponse.ok("保存成功", "saved");
    }

    @GetMapping("/user")
    public ApiResponse<List<UserSkill>> getUserSkills(HttpServletRequest http) {
        Long userId = (Long) http.getAttribute("userId");
        return ApiResponse.ok("获取成功", skillService.getUserSkills(userId));
    }

    @GetMapping("/all")
    public ApiResponse<List<Skill>> getAllSkills() {
        return ApiResponse.ok("获取成功", skillService.getAllSkills());
    }

    @PostMapping("/admin/create")
    public ApiResponse<Skill> createSkill(@Valid @RequestBody SkillCreateRequest request, HttpServletRequest http) {
        if (!isAdmin(http)) {
            return ApiResponse.error("无权限");
        }
        return ApiResponse.ok("创建成功", skillService.createSkill(request.getName(), request.getCategory()));
    }

    @PostMapping("/admin/import")
    public ApiResponse<Map<String, Object>> importSkills(@Valid @RequestBody SkillImportRequest request, HttpServletRequest http) {
        if (!isAdmin(http)) {
            return ApiResponse.error("无权限");
        }
        int added = skillService.importSkills(request.getNames(), request.getCategory());
        Map<String, Object> result = new HashMap<>();
        result.put("added", added);
        return ApiResponse.ok("导入成功", result);
    }

    private boolean isAdmin(HttpServletRequest http) {
        Long userId = (Long) http.getAttribute("userId");
        if (userId == null) {
            return false;
        }
        User user = userMapper.selectById(userId);
        return user != null && "ADMIN".equalsIgnoreCase(user.getRole());
    }
}