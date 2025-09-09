package com.bin.service.article.service;

import com.bin.api.model.vo.article.dto.ArticleDTO;
import com.bin.api.model.vo.article.dto.SimpleArticleDTO;
import com.bin.service.article.repository.entity.ArticleDO;

import java.util.List;

public interface ArticleReadService {
    /**
     * 根据文章id查询文章详情
     *
     * @param articleId
     * @return
     */
    ArticleDTO queryDetailArticleInfo(Long articleId);

    /**
     * 根据关键词匹配标题，查询用于推荐的文章列表，只返回 articleId + title
     *
     * @param key
     * @return
     */
    List<SimpleArticleDTO> querySimpleArticleBySearchKey(String key);

    /**
     * 查询基础的文章信息
     *
     * @param articleId
     * @return
     */
    ArticleDO queryBasicArticle(Long articleId);
}
