package com.skill.exchange.service;

import com.skill.exchange.dto.UserProfileDto;

public interface UserService {
    UserProfileDto getProfile(Long userId);
}
