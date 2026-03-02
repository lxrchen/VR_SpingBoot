package com.chen.domain;

import lombok.Data;



@Data
public class VR_Book {

    private int book_id;      //书籍ID

    private String book_name; //书籍名称

    private String book_xq;   //书籍详情
    private String book_img;  //书籍封面图片
}
