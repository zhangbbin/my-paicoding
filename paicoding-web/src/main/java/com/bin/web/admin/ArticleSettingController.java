package com.bin.web.admin;

import com.bin.api.model.context.ReqInfoContext;
import com.bin.api.model.vo.PageVo;
import com.bin.api.model.vo.ResVo;
import com.bin.api.model.vo.article.ArticlePostReq;
import com.bin.api.model.vo.article.SearchArticleReq;
import com.bin.api.model.vo.article.dto.ArticleAdminDTO;
import com.bin.api.model.vo.article.dto.ArticleDTO;
import com.bin.api.model.vo.article.dto.SimpleArticleDTO;
import com.bin.core.permission.Permission;
import com.bin.core.permission.UserRole;
import com.bin.core.util.NumUtil;
import com.bin.service.article.service.ArticleReadService;
import com.bin.service.article.service.ArticleSettingService;
import com.bin.service.article.service.ArticleWriteService;
import com.bin.web.front.search.vo.SearchArticleVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = {"/admin/article/"})
@Tag(name = "文章管理", description = "文章的增删改查")
public class ArticleSettingController {

    @Autowired
    private ArticleSettingService articleSettingService;

    @Autowired
    private ArticleReadService articleReadService;

    @Autowired
    private ArticleWriteService articleWriteService;

    @PostMapping(path = "list")
    @Operation(summary = "查询文章列表", description = "根据前端查询条件查询文章列表")
    public ResVo<PageVo<ArticleAdminDTO>> list(@RequestBody SearchArticleReq req){
        PageVo<ArticleAdminDTO> articleDTOPageVo = articleSettingService.getArticleList(req);
        return ResVo.ok(articleDTOPageVo);
    }

    @GetMapping(path = "detail")
    @Operation(summary = "查询文章详情", description = "根据文章id查询文章详情")
    public ResVo<ArticleDTO> detail(@RequestParam(name = "articleId", required = false) Long articleId){
        ArticleDTO articleDTO = new ArticleDTO();
        if(articleId != null){
            //查询文章详情
            articleDTO = articleReadService.queryDetailArticleInfo(articleId);
        }
        return ResVo.ok(articleDTO);
    }

    @Permission(role = UserRole.ADMIN)
    @PostMapping(path = "update")
    @Operation(summary = "更新文章", description = "根据请求体进行更新文章")
    public ResVo<String> update(@RequestBody ArticlePostReq req) {
        articleSettingService.updateArticle(req);
        return ResVo.ok();
    }

    @Permission(role = UserRole.ADMIN)
    @GetMapping("delete")
    @Operation(summary = "删除文章", description = "根据文章ID删除文章")
    public ResVo<String> delete(@RequestParam(name = "articleId") Long articleId){
        articleSettingService.deleteArticle(articleId);
        return ResVo.ok();
    }

    @GetMapping(path = "query")
    @Operation(summary = "搜索文章列表", description = "根据关键字搜索文章列表")
    public ResVo<SearchArticleVo> queryArticleList(@RequestParam(name = "key", required = false)String key) {
        List<SimpleArticleDTO> list = articleReadService.querySimpleArticleBySearchKey(key);
        SearchArticleVo vo = new SearchArticleVo();
        vo.setKey(key);
        vo.setItems(list);
        return ResVo.ok(vo);
    }

    @Permission(role = UserRole.ADMIN)
    @PostMapping("save")
    @Operation(summary = "新增或更新文章", description = "新增或更新文章")
    public ResVo<String> save(@RequestBody ArticlePostReq req) {
        if (NumUtil.nullOrZero(req.getArticleId())){
            // 新增文章
            this.articleWriteService.saveArticle(req, ReqInfoContext.getReqInfo().getUserId());
        } else {
            this.articleWriteService.saveArticle(req, null);
        }
        return ResVo.ok();
    }

}
