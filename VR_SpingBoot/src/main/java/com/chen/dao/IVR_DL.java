package com.chen.dao;


import com.chen.domain.VR_DL;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 数据访问层接口：用于操作用户表 vr_dl 的数据库操作
 */

@Mapper
public interface IVR_DL {



    @Select("select * from vr_dl ")
    List<VR_DL> getAll();

    @Select("select * from vr_dl where dl_id = #{id}")
    List<VR_DL> getById(int id);

    @Select("select * from vr_dl where dl_accountNumber = #{dl_accountNumber}")
    VR_DL getByAccountNumber(String account);

    @Select("SELECT * FROM vr_dl ORDER BY dl_id ASC LIMIT #{shu} OFFSET #{ye}")
    List<VR_DL> getPage(@Param("shu") int hang, @Param("ye") int ye);

    //模糊查询
    @Select("select * from vr_dl where dl_name LIKE CONCAT('%',#{Shur},'%') ")
    List<VR_DL> getBy(@Param("Shur") String Shur);

    //增加数据
    @Insert("INSERT INTO vr_dl (dl_name, dl_password, dl_accountNumber) VALUES(#{dl_name},#{dl_password},#{dl_accountNumber})")
    @Options(useGeneratedKeys = true,keyProperty = "dl_id")
    int insert(VR_DL wq);

    //修改数据
    @Update("UPDATE vr_dl SET dl_name=#{dl_name},dl_password=#{dl_password},dl_accountNumber=#{dl_accountNumber}  where dl_id = #{dl_id}")
    Boolean update(VR_DL wq);

    //删除数据
    @Delete("DELETE from vr_dl where dl_id=#{dl_id}")
    Boolean delete(Integer id);


    @Select("select * from vr_dl WHERE dl_accountNumber = #{dl_accountNumber}")
    VR_DL getLoginToken(String accountNumber);

    /**
     * 修改用户密码
     *
     * @param vr_dl 用户密码
     * @return 获取到用户输入的新密码
     */

    @Update("UPDATE vr_dl set dl_password = #{dl_password} where dl_accountNumber = #{dl_accountNumber}")
    int PutPassword(VR_DL vr_dl);



    /**
     * 修改用户名称
     * @param vr_dl 用户名称
     * @return 获取到用户输入的新用户名称
     */
    @Update("update vr_dl set dl_name = #{dl_name},dl_sex = #{dl_sex},dl_csrq = #{dl_csrq} where dl_accountNumber = #{dl_accountNumber}")
    int PutName(VR_DL vr_dl);



}
