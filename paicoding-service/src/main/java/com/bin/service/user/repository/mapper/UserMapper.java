package com.bin.service.user.repository.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bin.service.user.repository.entity.UserDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户登录mapper接口
 */
public interface UserMapper extends BaseMapper<UserDO> {
}
