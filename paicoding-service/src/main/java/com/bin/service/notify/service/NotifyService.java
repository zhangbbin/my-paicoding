package com.bin.service.notify.service;

/**
 * 消息通知服务类
 */
public interface NotifyService {

    /**
     * 查询用户未读消息数量
     *
     * @param userId
     * @return
     */
    int queryUserNotifyMsgCount(Long userId);
}
