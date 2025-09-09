package com.bin.service.notify.service;

import com.rabbitmq.client.BuiltinExchangeType;

public interface RabbitmqService {
    boolean enabled();

    /**
     * 发布消息
     *
     * @param exchange
     * @param exchangeType
     * @param routingKey
     * @param message
     */
    void publishMsg(String exchange, BuiltinExchangeType exchangeType, String routingKey, String message);

}
