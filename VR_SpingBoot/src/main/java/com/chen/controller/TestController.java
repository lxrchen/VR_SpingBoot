package com.chen.controller;


import com.chen.annotation.Auth;
import com.chen.controller.utils.R;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/test")
public class TestController {


    @Auth
    @PostMapping("/hello")
    public R<?> hello() {
        return R.ok("登录1成功");
    }


    @PostMapping("/hi")
    public R<?> hi() {
        return R.ok("hi");
    }

}
