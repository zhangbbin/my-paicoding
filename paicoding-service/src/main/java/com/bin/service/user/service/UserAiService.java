package com.bin.service.user.service;

import com.bin.api.model.vo.user.UserPwdLoginReq;

public interface UserAiService {
    /**
     * 重建用户绑定的星球编号
     * @param loginReq
     */
    void initOrUpdateAiInfo(UserPwdLoginReq loginReq);

}
