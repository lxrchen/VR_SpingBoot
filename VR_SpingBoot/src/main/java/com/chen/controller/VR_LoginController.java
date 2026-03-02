package com.chen.controller;

import com.chen.controller.utils.R;
import com.chen.controller.utils.ResponseEnum;
import com.chen.controller.utils.TokenUtil;
import com.chen.dao.IVR_DL;
import com.chen.domain.VR_DL;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 控制器类：处理与用户登录相关的请求
 */
@RestController
@RequestMapping("/user")
public class VR_LoginController {

    /**
     * 自动注入：将数据访问层对象注入到当前控制器中
     */
    @Autowired
    private IVR_DL vrDLMapper;

    /**
     * 登录接口：接收用户名和密码进行验证
     *
     * @param vrDL      用户输入的账号以及密码
     * @return 登录结果封装在 R 对象中返回给前端
     */
    @PostMapping("/login")
    public R<VR_DL> login(@RequestBody VR_DL vrDL) {

        String accountNumber = vrDL.getDl_accountNumber();
        String password = vrDL.getDl_password();
        String name = vrDL.getDl_name();

        // 判断账号或密码是否为空
        if (StringUtils.isEmpty(accountNumber) || StringUtils.isEmpty(password)) {
            return R.error(ResponseEnum.USERNAME_OR_PASSWORD_ERROR);
        }

        // 根据账号从数据库中查找用户信息
        VR_DL user = vrDLMapper.getLoginToken(accountNumber);

        // 如果用户存在且密码匹配，则登录成功
        if (user != null && password.equals(user.getDl_password())) {


            // 生成 token
            String token = TokenUtil.createToken(user);

            // 构造返回对象，只包含 token 字段
            VR_DL responseUser = new VR_DL();
            responseUser.setToken(token);
            responseUser.setDl_accountNumber(accountNumber);
            responseUser.setDl_name(user.getDl_name());
            // 返回成功响应
            return R.ok(responseUser);
        }

        // 否则返回用户名或密码错误
        return R.error(ResponseEnum.USERNAME_OR_PASSWORD_ERROR);
    }



}

