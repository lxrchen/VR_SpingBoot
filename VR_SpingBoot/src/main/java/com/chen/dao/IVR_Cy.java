package com.chen.dao;


import com.chen.domain.VR_Book;
import com.chen.domain.VR_Cy;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface IVR_Cy {

    @Select("SELECT * FROM vr_book t1 INNER JOIN vr_cy t2 ON t1.book_id = t2.cy_book_id WHERE t1.book_id = #{bookId} ORDER BY cy_id")
    List<VR_Cy> selectAll(Integer t1);

    @Select("select * from vr_cy where cy_id = #{cy_id} ORDER BY cy_id")
    VR_Cy selectCy(Integer cy_id);

}
