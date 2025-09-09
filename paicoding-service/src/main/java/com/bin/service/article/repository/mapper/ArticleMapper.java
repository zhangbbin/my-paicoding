package com.bin.service.article.repository.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bin.api.model.vo.PageParam;
import com.bin.api.model.vo.article.dto.ArticleAdminDTO;
import com.bin.service.article.repository.entity.ArticleDO;
import com.bin.service.article.repository.params.SearchArticleParams;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ArticleMapper extends BaseMapper<ArticleDO> {


    List<ArticleAdminDTO> listArticlesByParams(@Param("searchParams") SearchArticleParams searchArticleParams,
                                               @Param("pageParam") PageParam pageParam);

    Long countArticleByParams(@Param("searchParams") SearchArticleParams searchArticleParams);
}
