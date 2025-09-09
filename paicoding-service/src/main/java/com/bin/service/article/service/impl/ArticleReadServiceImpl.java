package com.bin.service.article.service.impl;

import com.bin.api.model.exception.ExceptionUtil;
import com.bin.api.model.vo.article.dto.ArticleDTO;
import com.bin.api.model.vo.article.dto.CategoryDTO;
import com.bin.api.model.vo.article.dto.SimpleArticleDTO;
import com.bin.api.model.vo.constants.StatusEnum;
import com.bin.service.article.repository.dao.ArticleDao;
import com.bin.service.article.repository.dao.ArticleTagDao;
import com.bin.service.article.repository.entity.ArticleDO;
import com.bin.service.article.service.ArticleReadService;
import com.bin.service.article.service.CategoryService;
import io.micrometer.common.util.StringUtils;
import jodd.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 文章查询相关业务
 */
@Slf4j
@Service
public class ArticleReadServiceImpl implements ArticleReadService {

    @Autowired
    private ArticleDao articleDao;

    @Autowired
    private ArticleTagDao articleTagDao;

    @Autowired
    private CategoryService categoryService;

    @Override
    public ArticleDTO queryDetailArticleInfo(Long articleId) {
        //查询文章基本信息
        ArticleDTO article = articleDao.queryArticleDetail(articleId);
        if (article == null) {
            throw ExceptionUtil.of(StatusEnum.ARTICLE_NOT_EXISTS, articleId);
        }

        //查询分类信息
        CategoryDTO category = article.getCategory();
        category.setCategory(categoryService.queryCategoryName(category.getCategoryId()));

        //查询标签信息
        article.setTags(articleTagDao.queryArticleTagDetails(articleId));

        return article;
    }

    @Override
    public List<SimpleArticleDTO> querySimpleArticleBySearchKey(String key) {
        // todo 当key为空时，返回热门推荐
        if(StringUtils.isBlank(key)) {
            return Collections.emptyList();
        }

        key = key.trim();
        List<ArticleDO> records = articleDao.listSimpleArticlesByBySearchKey(key);
        return records.stream().map(s -> new SimpleArticleDTO().setId(s.getId()).setTitle(s.getTitle()))
                .collect(Collectors.toList());
    }

    @Override
    public ArticleDO queryBasicArticle(Long articleId) {
        return articleDao.getById(articleId);
    }
}
