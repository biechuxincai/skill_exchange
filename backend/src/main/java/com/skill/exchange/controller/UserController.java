package com.skill.exchange.controller;

import com.skill.exchange.dto.ApiResponse;
import com.skill.exchange.dto.UserProfileDto;
import com.skill.exchange.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/profile")
    public ApiResponse<UserProfileDto> profile(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        UserProfileDto dto = userService.getProfile(userId);
        return ApiResponse.ok("获取成功", dto);
    }
}