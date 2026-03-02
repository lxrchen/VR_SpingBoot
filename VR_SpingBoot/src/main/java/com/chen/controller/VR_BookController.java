package com.chen.controller;


import com.chen.controller.utils.R;
import com.chen.domain.VR_Book;
import com.chen.service.VR_BookService;
import com.chen.service.impl.VR_BookServiceImpL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.print.Book;
import java.util.List;

@RestController
@RequestMapping("/user")
public class VR_BookController {

    @Autowired
    private VR_BookService vrBookService;
    @Autowired
    private VR_BookServiceImpL vrBookServiceImpL;

    //@Auth
    @GetMapping("/bookall")
    public R<List<VR_Book>> VR_BookAll(){

        List<VR_Book> vrBooks= vrBookService.getAllBook();

        return R.ok(vrBooks);
    }


}
