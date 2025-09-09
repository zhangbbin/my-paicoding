package com.bin.service.article.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.bin.api.model.enums.ArticleEventEnum;
import com.bin.api.model.enums.PushStatusEnum;
import com.bin.api.model.enums.YesOrNoEnum;
import com.bin.api.model.event.ArticleMsgEvent;
import com.bin.api.model.exception.ExceptionUtil;
import com.bin.api.model.vo.PageVo;
import com.bin.api.model.vo.article.ArticlePostReq;
import com.bin.api.model.vo.article.SearchArticleReq;
import com.bin.api.model.vo.article.dto.ArticleAdminDTO;
import com.bin.api.model.vo.constants.StatusEnum;
import com.bin.core.util.SpringUtil;
import com.bin.service.article.conveter.ArticleStructMapper;
import com.bin.service.article.repository.dao.ArticleDao;
import com.bin.service.article.repository.dao.ColumnArticleDao;
import com.bin.service.article.repository.entity.ArticleDO;
import com.bin.service.article.repository.entity.ColumnArticleDO;
import com.bin.service.article.repository.params.SearchArticleParams;
import com.bin.service.article.service.ArticleSettingService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 文章后台
 */
@Service
public class ArticleSettingServiceImpl implements ArticleSettingService {

    @Autowired
    private ArticleDao articleDao;

    @Autowired
    private ColumnArticleDao columnArticleDao;

    @Override
    public PageVo<ArticleAdminDTO> getArticleList(SearchArticleReq req) {
        // 转换参数，从前端获取的参数转换为数据库查询参数
        SearchArticleParams searchArticleParams = ArticleStructMapper.INSTANCE.toSearchParams(req);

        // 查询文章列表，并且分页
        List<ArticleAdminDTO> articleDTOS = articleDao.listArticlesByParams(searchArticleParams);

        //查询文章总数
        Long totalCount = articleDao.countArticleByParams(searchArticleParams);

        return PageVo.build(articleDTOS, req.getPageSize(), req.getPageNumber(), totalCount);
    }

    @Override
    @CacheEvict(key = "'sideBar_' + #req.articleId", cacheManager = "caffeineCacheManager", cacheNames = "article")
    public void updateArticle(ArticlePostReq req) {
        // 判断发布状态
        if (req.getStatus() != PushStatusEnum.OFFLINE.getCode()
        && req.getStatus() != PushStatusEnum.ONLINE.getCode()
        && req.getStatus() != PushStatusEnum.REVIEW.getCode()) {
            throw ExceptionUtil.of(StatusEnum.ILLEGAL_ARGUMENTS_MIXED, "发布状态不合法!");
        }

        // 判断是否存在该文章
        ArticleDO article = articleDao.getById(req.getArticleId());
        if (article == null) {
            throw ExceptionUtil.of(StatusEnum.RECORDS_NOT_EXISTS, "文章不存在！");
        }

        //设置文章标题和短标题
        if(StringUtils.isNoneBlank(req.getTitle())){
            article.setTitle(req.getTitle());
        }

        if(StringUtils.isNoneBlank(req.getShortTitle())){
            article.setShortTitle(req.getShortTitle());
        }

        ArticleEventEnum operateEvent = null;
        if(req.getStatus() != null) {
            article.setStatus(req.getStatus());
            if (req.getStatus() == PushStatusEnum.OFFLINE.getCode()) {
                operateEvent = ArticleEventEnum.OFFLINE;
            } else if (req.getStatus() == PushStatusEnum.REVIEW.getCode()) {
                operateEvent = ArticleEventEnum.REVIEW;
            } else if (req.getStatus() == PushStatusEnum.ONLINE.getCode()) {
                operateEvent = ArticleEventEnum.ONLINE;
            }
        }
        articleDao.updateById(article);

        if (operateEvent != null) {
            // 发布文章待审核、上线、下线事件
            SpringUtil.publishEvent(new ArticleMsgEvent<>(this, operateEvent, article));
        }
    }

    /**
     * 删除文章
     * @param articleId
     */
    @Override
    public void deleteArticle(Long articleId) {
        ArticleDO dto = articleDao.getById(articleId);
        if (dto != null && dto.getDeleted() != YesOrNoEnum.YES.getCode()) {
            // 查询文章是否关联了教程，如果失联了， 则不能删除
            long count = columnArticleDao.count(
                    Wrappers.<ColumnArticleDO>lambdaQuery().eq(ColumnArticleDO::getArticleId, articleId));

            if (count > 0) {
                throw ExceptionUtil.of(StatusEnum.ARTICLE_RELATION_TUTORIAL, articleId, "请先解除文章与教程的关联关系");
            }

            dto.setDeleted(YesOrNoEnum.YES.getCode());
            articleDao.updateById(dto);

            // 发布文章删除事件
            SpringUtil.publishEvent(new ArticleMsgEvent<>(this, ArticleEventEnum.DELETE, dto));
        } else {
            throw ExceptionUtil.of(StatusEnum.ARTICLE_NOT_EXISTS, articleId );
        }
    }
}
