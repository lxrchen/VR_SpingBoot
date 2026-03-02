package com.chen.service.impl;

import com.chen.dao.IVR_Book;
import com.chen.domain.VR_Book;
import com.chen.service.VR_BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.util.List;


@Service
public class VR_BookServiceImpL implements VR_BookService {


    @Autowired
    private IVR_Book ivrBook;
    @Override
    public List<VR_Book> getAllBook() {
        return ivrBook.selectBookAll();
    }

}
