package com.bin.service.user.service;

/**
 * 专栏后台接口
 */
public interface ColumnSettingService {
    /**
     * 将文章保存到对应的专栏中
     * @param articleId
     * @param columnId
     */
    void saveColumnArticle(Long articleId, Long columnId);
}
