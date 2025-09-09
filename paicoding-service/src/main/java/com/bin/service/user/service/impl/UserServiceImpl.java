package com.bin.service.user.service.impl;

import com.bin.api.model.exception.ExceptionUtil;
import com.bin.api.model.vo.constants.StatusEnum;
import com.bin.api.model.vo.user.dto.BaseUserInfoDTO;
import com.bin.core.util.IpUtil;
import com.bin.service.user.converter.UserConverter;
import com.bin.service.user.repository.dao.UserAiDao;
import com.bin.service.user.repository.dao.UserDao;
import com.bin.service.user.repository.entity.IpInfo;
import com.bin.service.user.repository.entity.UserAiDO;
import com.bin.service.user.repository.entity.UserInfoDO;
import com.bin.service.user.service.UserService;
import com.bin.service.user.service.help.UserSessionHelper;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserDao userDao;

    @Resource
    private UserAiDao userAiDao;

    @Autowired
    private UserSessionHelper userSessionHelper;

    /**
     * 查询用户基本信息
     * @param userId
     * @return
     */
    @Override
    public BaseUserInfoDTO queryBasicUserInfo(Long userId) {
        UserInfoDO user = userDao.getByUserId(userId);
        if (user == null) {
            throw ExceptionUtil.of(StatusEnum.USER_NOT_EXISTS, "userId=" + userId);
        }
        return UserConverter.toDTO(user);
    }

    @Override
    public BaseUserInfoDTO getAndUpdateUserIpInfoBySessionId(String session, String clientIp) {
        if (StringUtils.isBlank(session)) {
            return null;
        }

        Long userId = userSessionHelper.getUserIdBySession(session);
        if (userId == null) {
            return null;
        }

        // 查询用户信息，并更新最后一次使用的ip
        UserInfoDO user = userDao.getByUserId(userId);
        if (user == null) {
            // 常见于：session中记录的用户被删除了，直接移除缓存中的session，走重新登录流程
            userSessionHelper.removeSession(session);
            return null;
        }

        IpInfo ip = user.getIp();
        if (clientIp != null && !Objects.equals(ip.getLatestIp(), clientIp)) {
            // ip不同，需要更新
            ip.setLatestIp(clientIp);
            ip.setLatestRegion(IpUtil.getLocationByIp(clientIp).toRegionStr());

            if (ip.getFirstIp() == null) {
                ip.setFirstIp(clientIp);
                ip.setFirstRegion(ip.getLatestRegion());
            }
            userDao.updateById(user);
        }

        // 查询 user_ai信息，标注用户是否为星球专属用户
        UserAiDO userAiDO = userAiDao.getByUserId(userId);
        return UserConverter.toDTO(user, userAiDO);
    }
}
