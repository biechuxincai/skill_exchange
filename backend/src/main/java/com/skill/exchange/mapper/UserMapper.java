package com.skill.exchange.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.skill.exchange.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
