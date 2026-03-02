package com.chen.controller.utils;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResponseEnum {


    SUCCESS(200,"操作成功"),

    FAIL(300,"获取数据失败"),

    USER_EX(301,"用户不存在,请重新登录"),

    ERROR(302,"请求失败"),

    USERNAME_OR_PASSWORD_ERROR(303,"用户名或密码错误"),

    NO_TOKEN(400,"无Token,请重新登录"),

    TOKEN_VERIFY_ERROR(401,"Token验证失败，请重新登录"),

    TOKEN_EX(402,"Token已过期"),
    ACCOUNT_EMPTY(304, "账号不能为空"),
    ACCOUNT_EXIST(305, "账号已存在"),
    SYSTEM_ERROR(500, "系统错误");

    private final Integer code;
    private final String msg;

}
