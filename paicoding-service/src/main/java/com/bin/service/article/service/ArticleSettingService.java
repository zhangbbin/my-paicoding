package com.bin.service.article.service;

import com.bin.api.model.vo.PageVo;
import com.bin.api.model.vo.article.ArticlePostReq;
import com.bin.api.model.vo.article.SearchArticleReq;
import com.bin.api.model.vo.article.dto.ArticleAdminDTO;

/**
 * 后台文章接口
 */
public interface ArticleSettingService {
    /**
     * 分页获取文章列表
     * @param req
     * @return
     */
    PageVo<ArticleAdminDTO> getArticleList(SearchArticleReq req);

    /**
     * 更新文章
     * @param req
     */
    void updateArticle(ArticlePostReq req);

    /**
     * 删除文章
     * @param articleId
     */
    void deleteArticle(Long articleId);
}
