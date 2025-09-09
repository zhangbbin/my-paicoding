package com.bin.service.user.service.impl;

import com.bin.api.model.context.ReqInfoContext;
import com.bin.api.model.exception.ExceptionUtil;
import com.bin.api.model.vo.constants.StatusEnum;
import com.bin.api.model.vo.user.UserPwdLoginReq;
import com.bin.service.user.repository.dao.UserDao;
import com.bin.service.user.repository.entity.UserDO;
import com.bin.service.user.service.LoginService;
import com.bin.service.user.service.UserAiService;
import com.bin.service.user.service.help.UserPwdEncoder;
import com.bin.service.user.service.help.UserSessionHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 基于验证码，用户名密码的登录方式
 */
@Service
@Slf4j
public class LoginServiceImpl implements LoginService {

    @Autowired
    private UserDao userDao;

    @Autowired
    private UserPwdEncoder userPwdEncoder;

    @Autowired
    private UserAiService userAiService;

    @Autowired
    private UserSessionHelper userSessionHelper;

    /**
     * 用户名密码方式登录
     *
     * @param username
     * @param password
     * @return
     */
    @Override
    public String loginByUserPwd(String username, String password) {
        UserDO user = userDao.getUserByUserName(username);
        if (user == null) {
            throw ExceptionUtil.of(StatusEnum.USER_NOT_EXISTS, "userName=" + username);
        }

        // passwordEncoder.matches(password, user.getPassword());

        if (!userPwdEncoder.match(password, user.getPassword())) {
            throw ExceptionUtil.of(StatusEnum.USER_PWD_ERROR);
        }

        Long userId = user.getId();
        // 1. 为了兼容历史数据，对于首次登录成功的用户，初始化ai信息
        userAiService.initOrUpdateAiInfo(new UserPwdLoginReq().setUserId(userId).setUsername(username).setPassword(password));

        // 登录成功，返回对应的session
        ReqInfoContext.getReqInfo().setUserId(userId);
        return userSessionHelper.genSession(userId);
    }

    /**
     * 退出登录
     * @param session 用户会话
     */
    @Override
    public void logout(String session) {
        userSessionHelper.removeSession(session);
    }
}
