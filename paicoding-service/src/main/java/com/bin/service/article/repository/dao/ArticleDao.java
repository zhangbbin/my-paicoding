package com.bin.service.article.repository.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bin.api.model.context.ReqInfoContext;
import com.bin.api.model.enums.PushStatusEnum;
import com.bin.api.model.enums.YesOrNoEnum;
import com.bin.api.model.vo.PageParam;
import com.bin.api.model.vo.article.dto.ArticleAdminDTO;
import com.bin.api.model.vo.article.dto.ArticleDTO;
import com.bin.api.model.vo.article.dto.TagDTO;
import com.bin.api.model.vo.user.dto.BaseUserInfoDTO;
import com.bin.core.permission.UserRole;
import com.bin.service.article.conveter.ArticleConverter;
import com.bin.service.article.repository.entity.ArticleDO;
import com.bin.service.article.repository.entity.ArticleDetailDO;
import com.bin.service.article.repository.mapper.ArticleDetailMapper;
import com.bin.service.article.repository.mapper.ArticleMapper;
import com.bin.service.article.repository.params.SearchArticleParams;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.thymeleaf.util.StringUtils;

import java.util.List;
import java.util.Objects;

@Repository
public class ArticleDao extends ServiceImpl<ArticleMapper, ArticleDO> {

    @Resource
    private ArticleMapper articleMapper;
    @Autowired
    private ArticleDetailMapper articleDetailMapper;

    /**
     * 文章列表
     *
     * @param params
     * @return
     */
    public List<ArticleAdminDTO> listArticlesByParams(SearchArticleParams params) {
        return articleMapper.listArticlesByParams(params,
                PageParam.newPageInstance(params.getPageNum(), params.getPageSize()));
    }

    /**
     * 文章总数
     *
     * @param searchArticleParams
     * @return
     */
    public Long countArticleByParams(SearchArticleParams searchArticleParams) {
        return articleMapper.countArticleByParams(searchArticleParams);
    }

    /**
     * 查询文章详情
     *
     * @param articleId
     * @return
     */
    public ArticleDTO queryArticleDetail(Long articleId) {
        ArticleDO article = baseMapper.selectById(articleId);
        if (article == null || Objects.equals(article.getDeleted(), YesOrNoEnum.YES.getCode())) {
            return null;
        }

        // 将ArticleDO转换为ArticleDTO
        ArticleDTO dto = ArticleConverter.toDto(article);
        if (showReviewContent(article)) {
            ArticleDetailDO detail = findLatestDetail(articleId);
            dto.setContent(detail.getContent());
        } else {
            // 对于审核中的文章，只有作者本人才能看到原文
            dto.setContent("### 文章审核中，请稍后再看");
        }
        return dto;
    }

    /**
     * 更正文章正文
     *
     * @param articleId
     * @param content
     * @param update    true 表示更新最后一条记录； false 表示新插入一个新的记录
     */
    public void updateArticleContent(Long articleId, String content, boolean update) {
        if (update) {
            articleDetailMapper.updateContent(articleId, content);
        } else {
            ArticleDetailDO latest = findLatestDetail(articleId);
            latest.setVersion(latest.getVersion() + 1);
            latest.setId(null);
            latest.setContent(content);
            articleDetailMapper.insert(latest);
        }
    }

    /**
     * 判断文章处于审核中还是可以发布的
     *
     * @param article
     * @return
     */
    private boolean showReviewContent(ArticleDO article) {
        if (article.getStatus() != PushStatusEnum.REVIEW.getCode()) {
            return true;
        }
        BaseUserInfoDTO user = ReqInfoContext.getReqInfo().getUser();
        if (user == null) {
            return false;
        }

        //作者本人和admin超管可以看到审核内容
        return user.getUserId().equals(article.getUserId()) || (user.getRole() != null && user.getRole().equalsIgnoreCase(UserRole.ADMIN.name()));
    }

    /**
     * 查询文章正文
     *
     * @param articleId
     * @return
     */
    private ArticleDetailDO findLatestDetail(long articleId) {
        LambdaQueryWrapper<ArticleDetailDO> contentQuery = Wrappers.lambdaQuery();
        contentQuery.eq(ArticleDetailDO::getArticleId, articleId)
                .eq(ArticleDetailDO::getDeleted, YesOrNoEnum.NO.getCode())
                .orderByDesc(ArticleDetailDO::getVersion);
        return articleDetailMapper.selectList(contentQuery).get(0);
    }

    /**
     * 根据关键字搜索文章列表
     *
     * @param key
     * @return
     */
    public List<ArticleDO> listSimpleArticlesByBySearchKey(String key) {
        LambdaQueryWrapper<ArticleDO> query = Wrappers.lambdaQuery();
        query.eq(ArticleDO::getDeleted, YesOrNoEnum.NO.getCode())
                .eq(ArticleDO::getStatus, PushStatusEnum.ONLINE.getCode())
                .and(!StringUtils.isEmpty(key), v -> v.like(ArticleDO::getTitle, key)
                        .or()
                        .like(ArticleDO::getShortTitle, key));
        query.select(ArticleDO::getId, ArticleDO::getTitle, ArticleDO::getShortTitle)
                .last("limit 10")
                .orderByDesc(ArticleDO::getId);
        return baseMapper.selectList(query);
    }

    /**
     * 保存文章正文
     * @param articleId
     * @param content
     */
    public Long saveArticleContent(Long articleId, String content) {
        ArticleDetailDO detail = new ArticleDetailDO();
        detail.setArticleId(articleId);
        detail.setContent(content);
        detail.setVersion(1L);
        articleDetailMapper.insert(detail);
        return detail.getId();
    }
}
