package com.chen.controller;


import com.chen.controller.utils.R;
import com.chen.controller.utils.ResponseEnum;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/error")
public class VR_ErrorController {

    @PostMapping("/token")
    public R<?> token() {

        return R.error(ResponseEnum.NO_TOKEN);

    }

    @PostMapping("/tokenError")
    public R<?> tokenError() {
        return R.error(ResponseEnum.TOKEN_VERIFY_ERROR);

    }
}
