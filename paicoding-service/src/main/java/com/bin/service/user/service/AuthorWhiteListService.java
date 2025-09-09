package com.bin.service.user.service;

public interface AuthorWhiteListService {
    /**
     * 判断作者是否在文章发布的白名单中
     * 这个白名单主要是用于控制作者发文章之后是否需要进行审核
     *
     * @param authorId
     * @return
     */
    boolean authorInArticleWhiteList(Long authorId);
}
