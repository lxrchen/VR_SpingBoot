package com.chen;

import com.chen.domain.VR_DL;
import com.chen.service.VR_BookService;
import com.chen.service.VR_DLService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class VrSpingBootApplicationTests {


    @Autowired
    private VR_DLService vrDLService;

    @Autowired
    private VR_BookService vrBookService;
    @Test
    public void dl_insert(){
        VR_DL vrDL = new VR_DL();
        vrDL.setDl_name("测试账号1");
        vrDL.setDl_password("11223344");
        vrDL.setDl_accountNumber("2302647106@qq.com");
        vrDLService.insertdl(vrDL);
    }

    @Test
    public void dl_getall(){
        System.out.println(vrDLService.getAlldl());
    }

    @Test
    public void book_getall(){
        System.out.println(vrBookService.getAllBook());
    }

}
