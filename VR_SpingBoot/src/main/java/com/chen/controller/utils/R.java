package com.chen.controller.utils;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 统一响应类，用于封装API的响应结果。
 *
 * @param <T> 泛型类型，表示响应体的数据类型。
 */
@Data
public class R<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    private int code;
    private String msg;

    private T data;

    public R(){}


    /**
     * 成功响应构造器。
     *
     * @param data 业务数据，可以是任何类型的对象。
     * @param <T>  泛型类型，与 R 类中的泛型保持一致。
     * @return 包含成功状态码、消息及业务数据的响应对象。
     */
    public static <T>R<T> ok(T data) {
        R<T> response = new R<>();
        response.setCode(ResponseEnum.SUCCESS.getCode());
        response.setMsg(ResponseEnum.SUCCESS.getMsg());
        response.setData(data);
        return response;
    }



    /**
     * 错误响应构造器，使用默认错误枚举。
     *
     * @param <T> 泛型类型，与 R 类中的泛型保持一致。
     * @return 包含错误状态码、消息（来自 ResponseEnum.ERROR）的响应对象。
     */
    public static <T>R<T> error(ResponseEnum responseEnum) {
        R<T> response = new R<>();
        response.setCode(responseEnum.getCode()); // 使用传入的错误枚举获取代码
        response.setMsg(responseEnum.getMsg());   // 使用传入的错误枚举获取消息
        return response;
    }

    /**
     * 自定义错误响应构造器。
     *
     * @param errorCode 错误码，用来标识具体的错误信息。
     * @param errorMsg  错误消息，描述了错误的原因或详情。
     * @param <T>       泛型类型，与 R 类中的泛型保持一致。
     * @return 包含自定义错误状态码、消息的响应对象。
     */
    public static <T>R<T> error(Integer errorCode, String errorMsg) {
        R<T> response = new R<>();
        response.setCode(errorCode); // 设置自定义错误码
        response.setMsg(errorMsg);   // 设置自定义错误消息
        return response;
    }

    /**
     * 自定义成功响应构造器。
     * @param Code 成功响应码
     * @param Msg  成功信息
     * @return
     * @param <T>泛型类型，与 R 类中的泛型保持一致。
     */
    public static <T>R<T> ok(Integer Code, String Msg) {
        R<T> response = new R<>();
        response.setCode(Code);
        response.setMsg(Msg);
        return response;
    }


}
