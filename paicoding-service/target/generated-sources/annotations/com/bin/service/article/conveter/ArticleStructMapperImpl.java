package com.bin.service.article.conveter;

import com.bin.api.model.vo.article.SearchArticleReq;
import com.bin.service.article.repository.params.SearchArticleParams;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-01-04T22:16:07+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 21.0.9 (Eclipse Adoptium)"
)
public class ArticleStructMapperImpl implements ArticleStructMapper {

    @Override
    public SearchArticleParams toSearchParams(SearchArticleReq req) {
        if ( req == null ) {
            return null;
        }

        SearchArticleParams searchArticleParams = new SearchArticleParams();

        searchArticleParams.setPageNum( req.getPageNumber() );
        searchArticleParams.setPageSize( req.getPageSize() );
        searchArticleParams.setArticleId( req.getArticleId() );
        searchArticleParams.setOfficalStat( req.getOfficalStat() );
        searchArticleParams.setStatus( req.getStatus() );
        searchArticleParams.setTitle( req.getTitle() );
        searchArticleParams.setToppingStat( req.getToppingStat() );
        searchArticleParams.setUserId( req.getUserId() );
        searchArticleParams.setUserName( req.getUserName() );

        return searchArticleParams;
    }
}
