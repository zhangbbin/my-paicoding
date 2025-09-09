package com.bin.service;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * @author YiHui
 * @date 2022/7/6
 */
@Configuration
@ComponentScan("com.bin.service")
@MapperScan(basePackages = {
        "com.bin.service.article.repository.mapper",
        "com.bin.service.user.repository.mapper",
        "com.bin.service.image.oss"
})
public class ServiceAutoConfig {


}
