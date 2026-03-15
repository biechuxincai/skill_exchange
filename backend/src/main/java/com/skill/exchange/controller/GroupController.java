package com.skill.exchange.controller;

import com.skill.exchange.dto.ApiResponse;
import com.skill.exchange.dto.GroupConfirmRequest;
import com.skill.exchange.dto.GroupDetailDto;
import com.skill.exchange.dto.GroupJoinRequest;
import com.skill.exchange.service.GroupService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/group")
public class GroupController {
    private final GroupService groupService;

    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    @PostMapping("/join")
    public ApiResponse<String> join(@Valid @RequestBody GroupJoinRequest request, HttpServletRequest http) {
        Long userId = (Long) http.getAttribute("userId");
        groupService.joinGroup(userId, request.getGroupId());
        return ApiResponse.ok("加入成功", "joined");
    }

    @PostMapping("/confirm")
    public ApiResponse<String> confirm(@Valid @RequestBody GroupConfirmRequest request, HttpServletRequest http) {
        Long userId = (Long) http.getAttribute("userId");
        groupService.confirmGroup(userId, request.getGroupId());
        return ApiResponse.ok("确认成功", "confirmed");
    }

    @GetMapping("/detail/{id}")
    public ApiResponse<GroupDetailDto> detail(@PathVariable("id") Long id) {
        return ApiResponse.ok("获取成功", groupService.getGroupDetail(id));
    }
}