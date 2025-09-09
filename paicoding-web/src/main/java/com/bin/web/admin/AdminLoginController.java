package com.bin.web.admin;

import com.bin.api.model.vo.ResVo;
import com.bin.api.model.vo.constants.StatusEnum;
import com.bin.api.model.vo.user.dto.BaseUserInfoDTO;
import com.bin.core.permission.Permission;
import com.bin.core.permission.UserRole;
import com.bin.core.util.SessionUtil;
import com.bin.service.user.service.LoginService;
import com.bin.service.user.service.UserService;
import com.bin.api.model.context.ReqInfoContext;
import io.swagger.v3.oas.annotations.Operation;
import org.apache.commons.lang3.StringUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping(path = "/admin")
@Tag(name = "后台登录", description = "根据用户名和密码进行登录")
public class AdminLoginController {

    @Autowired
    private LoginService loginService;

    @Autowired
    private UserService userService;

    /**
     * 后台用户名和密码登录
     * @param request
     * @param response
     * @return
     */
    @RequestMapping(path = "login")
    @Operation(summary = "后台用户登录", description = "根据用户名和密码进行登录，将用户信息写入cookie中")
    public ResVo<BaseUserInfoDTO> login(HttpServletRequest request, HttpServletResponse response) {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String session = loginService.loginByUserPwd(username, password);
        if (StringUtils.isNotBlank(session)) {
            // cookie中写入用户登录信息
            response.addCookie(SessionUtil.newCookie(LoginService.SESSION_KEY, session));
            return ResVo.ok(userService.queryBasicUserInfo(ReqInfoContext.getReqInfo().getUserId()));
        } else {
            return ResVo.fail(StatusEnum.LOGIN_FAILED_MIXED, "登录失败，请重试");
        }
    }

    /**
     * 判断是否登录
     * @return
     */
    @RequestMapping(path = "isLogined")
    @Operation(summary = "判断是否登录", description = "判断用户是否登录")
    public ResVo<Boolean> isLogined(){
        return ResVo.ok(ReqInfoContext.getReqInfo().getUserId() != null);
    }

    /**
     * 获取当前用户登录信息
     * @return
     */
    @GetMapping("info")
    @Operation(summary = "获取登录信息", description = "根据上下文获取当前用户的登录信息")
    public ResVo<BaseUserInfoDTO> info(){
        BaseUserInfoDTO user = ReqInfoContext.getReqInfo().getUser();
        return ResVo.ok(user);
    }

    /**
     * 退出登录
     * @param response
     * @return
     */
    @Permission(role = UserRole.LOGIN)
    @GetMapping("logout")
    @Operation(summary = "注销登录", description = "退出登录，销毁session,移除cookie")
    public ResVo<Boolean> logout(HttpServletResponse response) {
        Optional.ofNullable(ReqInfoContext.getReqInfo()).ifPresent(s -> loginService.logout(s.getSession()));

        //移除cookie
        response.addCookie(SessionUtil.delCookie(LoginService.SESSION_KEY));
        return ResVo.ok(true);
    }

}
