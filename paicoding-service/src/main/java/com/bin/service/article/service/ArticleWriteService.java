package com.bin.service.article.service;

import com.bin.api.model.vo.article.ArticlePostReq;

public interface ArticleWriteService {

    /**
     * 保存or更新文章
     * @param req       上传的文章
     * @param author    作者
     * @return          返回文章主键
     */
    Long saveArticle(ArticlePostReq req, Long author);
}
