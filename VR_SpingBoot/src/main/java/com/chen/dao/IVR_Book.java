package com.chen.dao;


import com.chen.domain.VR_Book;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;


import java.util.List;

@Mapper
public interface IVR_Book {


    @Select("SELECT * FROM vr_book")
    List<VR_Book> selectBookAll();
}
