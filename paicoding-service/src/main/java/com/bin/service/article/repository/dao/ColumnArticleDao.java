package com.bin.service.article.repository.dao;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bin.service.article.repository.entity.ColumnArticleDO;
import com.bin.service.article.repository.mapper.ColumnArticleMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Repository;

/**
 * 文章教程
 */
@Repository
public class ColumnArticleDao extends ServiceImpl<ColumnArticleMapper, ColumnArticleDO> {
    @Resource
    private ColumnArticleMapper columnArticleMapper;

    /**
     * 返回专栏最大更新章节数
     *
     * @param columnId
     * @return 专栏内无文章时，返回0；否则返回当前最大的章节数
     */
    public int selectMaxSection(Long columnId) {
        return columnArticleMapper.selectMaxSection(columnId);
    }
}
