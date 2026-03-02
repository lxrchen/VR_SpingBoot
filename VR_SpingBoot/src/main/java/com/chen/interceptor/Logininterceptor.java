package com.chen.interceptor;

import com.chen.annotation.Auth;
import com.chen.controller.utils.TokenUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.autoconfigure.web.servlet.error.BasicErrorController;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

public class Logininterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if(handler instanceof HandlerMethod){
            HandlerMethod handlerMethod = (HandlerMethod)handler;
            if (handlerMethod.getBean() instanceof BasicErrorController) {

                return true;

            }

            Auth auth = handlerMethod.getMethod().getAnnotation(Auth.class);
            if (auth != null && auth.required()) {

                String token = request.getHeader("token");

                if (StringUtils.isNotBlank(token)) {
                    //token list 校验 token
                    if (TokenUtil.verifyToken(token)) {
                        return true;
                    } else {
                        request.getRequestDispatcher("/error/tokenError").forward(request, response);
                    }

                }else {

                    request.getRequestDispatcher("/error/token").forward(request, response);
                }

            } else {

                return true;
            }


        } else {
            return true;
        }



        return HandlerInterceptor.super.preHandle(request, response, handler);
    }
}
