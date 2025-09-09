package com.bin.service.notify.service.impl;

import com.bin.service.notify.service.NotifyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotifyServiceImpl implements NotifyService {


    @Override
    public int queryUserNotifyMsgCount(Long userId) {
        return 0;
    }
}
