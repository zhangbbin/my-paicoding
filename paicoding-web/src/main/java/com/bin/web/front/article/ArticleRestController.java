package com.bin.web.front.article;

import com.bin.api.model.context.ReqInfoContext;
import com.bin.api.model.enums.DocumentTypeEnum;
import com.bin.api.model.enums.OperateTypeEnum;
import com.bin.api.model.vo.ResVo;
import com.bin.api.model.vo.Status;
import com.bin.api.model.vo.constants.StatusEnum;
import com.bin.core.mdc.MdcDot;
import com.bin.core.permission.Permission;
import com.bin.core.permission.UserRole;
import com.bin.service.article.repository.entity.ArticleDO;
import com.bin.service.article.service.ArticleReadService;
import com.bin.service.user.service.UserFootService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping(path = "article")
public class ArticleRestController {

    @Autowired
    private ArticleReadService articleReadService;

    @Autowired
    private UserFootService userFootService;

    /**
     * 收藏、点赞等相关操作
     *
     * @param articleId
     * @param type
     * @return
     */
    @Permission(role = UserRole.LOGIN)
    @GetMapping(path = "favor")
    @MdcDot(bizCode = "#articleId")
    public ResVo<Boolean> favor(@RequestParam(name = "articleId") Long articleId,
                                @RequestParam(name = "type") Integer type) {
        OperateTypeEnum operate = OperateTypeEnum.fromCode(type);
        if (operate == OperateTypeEnum.EMPTY) {
            return ResVo.fail(StatusEnum.ILLEGAL_ARGUMENTS_MIXED, type + "非法");
        }

        //要求文章必须存在
        ArticleDO article = articleReadService.queryBasicArticle(articleId);
        if (article == null) {
            return ResVo.fail(StatusEnum.ILLEGAL_ARGUMENTS_MIXED, "文章不存在");
        }

        // 更新用户与文章的点赞/收藏状态
        userFootService.favorArticleComment(DocumentTypeEnum.ARTICLE, articleId, article.getUserId(),
                ReqInfoContext.getReqInfo().getUserId(), operate);
        return ResVo.ok(true);
    }
}
