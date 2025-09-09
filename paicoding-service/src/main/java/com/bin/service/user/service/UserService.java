package com.bin.service.user.service;

import com.bin.api.model.vo.user.dto.BaseUserInfoDTO;

/**
 * 用户service接口
 */
public interface UserService {
    /**
     * 查询用户基本信息
     * @param userId
     * @return
     */
    BaseUserInfoDTO queryBasicUserInfo(Long userId);

    /**
     * 获取登录的用户信息,并更行丢对应的ip信息
     *
     * @param session  用户会话
     * @param clientIp 用户最新的登录ip
     * @return 返回用户基本信息
     */
    BaseUserInfoDTO getAndUpdateUserIpInfoBySessionId(String session, String clientIp);
}
