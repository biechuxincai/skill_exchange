package com.skill.exchange.service;

import com.skill.exchange.dto.GroupDetailDto;

public interface GroupService {
    void joinGroup(Long userId, Long groupId);
    void confirmGroup(Long userId, Long groupId);
    GroupDetailDto getGroupDetail(Long groupId);
}
