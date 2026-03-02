package com.chen.controller;


import com.chen.annotation.Auth;
import com.chen.controller.utils.R;
import com.chen.controller.utils.ResponseEnum;
import com.chen.domain.VR_DL;
import com.chen.service.VR_DLService;
import com.chen.service.impl.VR_DLServiceLmpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class VR_YhController {

    @Autowired
    private VR_DLService vrDLService;
    @Autowired
    private VR_DLServiceLmpl vrDLServiceLmpl;

    /**
     * 注册功能接口
     * @param vrDL 传输用户名，账号，密码
     * @return
     */
    @PostMapping("/register")
    public R<VR_DL> register(@RequestBody VR_DL vrDL) {
// 从请求体中获取用户输入的账号信息
        String accountNumber = vrDL.getDl_accountNumber();

// 调用服务层方法，检查账号是否有效（非空、唯一等）
// 返回值为统一响应对象 R<VR_DL>，包含状态码、消息和数据
        R<VR_DL> validityCheckResult = vrDLServiceLmpl.getregister(accountNumber);

// 判断账号有效性检查结果
// 如果返回的消息不是 "操作成功"，表示账号无效或存在异常
        if (!"操作成功".equals(validityCheckResult.getMsg())) {
            // 直接将服务层返回的错误信息转发给前端
            return R.error(validityCheckResult.getCode(), validityCheckResult.getMsg());
        }

// 如果账号校验通过，继续执行注册逻辑
        try {
            // 调用服务层插入新用户到数据库
            vrDLServiceLmpl.insertdl(vrDL);

            // 注册成功后返回统一的成功响应
            // 使用 R.ok(200, "注册成功") 方法封装返回结果
            return R.ok(200, "注册成功");
        } catch (Exception e) {
            // 捕获所有异常（如数据库异常、空指针等）

            // 打印异常堆栈信息（可选，便于调试）
            e.printStackTrace();

            // 返回系统错误提示，隐藏具体异常细节给前端
            return R.error(ResponseEnum.SYSTEM_ERROR.getCode(), ResponseEnum.SYSTEM_ERROR.getMsg());
        }
    }


    /**
     * 修改密码接口
     * @param vrDL 传输vrDL.accountNumber,vrDL.password
     * @return 返回vrDL组，状态码，错误信息
     */
    @Auth
    @PutMapping("/pswd")
    public R<VR_DL> putPassword(@RequestBody VR_DL vrDL) {
        String password = vrDL.getDl_password();
        // 检查是否为 null 或者只包含空白字符
        if (password == null || password.trim().isEmpty()) {
            return R.error(306, "密码不能为空或仅含空白字符");
        }

        // 使用正则表达式检查密码中是否包含空格
        if (password.matches(".*\\s+.*")) {  // \\s 匹配任何空白字符，包括空格、制表符、换页符等
            return R.error(306, "密码不能为空或仅含空白字符");
        }
        System.out.println(vrDL.toString());
        vrDLServiceLmpl.PutPassword(vrDL);
        return R.ok(vrDLServiceLmpl.PutPassword(vrDL));
    }

    /**
     * 修改用户名接口
     * @param vrDL 传输vrDL.ID,vrDL.name
     * @return 返回vrDL组，状态码，错误信息
     */
    @Auth
    @PutMapping("/pname")
    public R<VR_DL> putName(@RequestBody VR_DL vrDL) {
        String Username = vrDL.getDl_name();
        // 检查是否为 null 或者只包含空白字符
        if (Username == null || Username.trim().isEmpty()) {
            return R.error(306, "账号不能为空或仅含空白字符1");
        }
        if (Username.matches(".*\\s+.*")) {  // \\s 匹配任何空白字符，包括空格、制表符、换页符等
            return R.error(306, "账号不能为空或仅含空白字符2");
        }

        return R.ok(vrDLServiceLmpl.PutName(vrDL));
    }

    /**
     * 通过账号查询用户数据
     * @param dl_accountNumber 传参dl_accountNumber字段
     * @return 返回查询到的用户数据
     */
    @Auth
    @GetMapping()
    public R<VR_DL> Getuser(@RequestParam String dl_accountNumber) {
        VR_DL vrDl = vrDLServiceLmpl.GetUser(dl_accountNumber);
        if (vrDl == null) {
            return R.error(ResponseEnum.ERROR.getCode(), ResponseEnum.ERROR.getMsg());
        }
        return R.ok(vrDl);
    }



}
