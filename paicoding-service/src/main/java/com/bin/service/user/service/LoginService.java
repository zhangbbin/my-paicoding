package com.bin.service.user.service;

public interface LoginService {
    String SESSION_KEY = "f-session";
    String USER_DEVICE_KEY = "f-device";

    /**
     * 用户名密码方式登录
     * @param username
     * @param password
     * @return
     */
    String loginByUserPwd(String username, String password);

    /**
     * 退出登录
     * @param session 用户会话
     */
    void logout(String session);
}
