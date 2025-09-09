package com.bin.service.user.service.impl;

import com.bin.core.cache.RedisClient;
import com.bin.service.user.service.AuthorWhiteListService;
import org.springframework.stereotype.Service;

@Service
public class AuthorWhiteListServiceImpl implements AuthorWhiteListService {
    /**
     * 实用 redis - set 来存储允许直接发文章的白名单
     */
    private static final String ARTICLE_WHITE_LIST = "auth_article_white_list";

    @Override
    public boolean authorInArticleWhiteList(Long authorId) {
        return RedisClient.sIsMember(ARTICLE_WHITE_LIST, authorId);
    }
}
