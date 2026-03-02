package com.chen.domain;


import lombok.Data;

import java.util.Date;

@Data
public class VR_DL {
    private int dl_id;                  // id
    private String dl_name;             //用户姓名
    private String dl_accountNumber;    //用户账号
    private String dl_password;         //用户密码
    private String dl_sex;              //用户性别
    private Date dl_csrq;               //用户出生日期
    private String loinStatus;          //用户状态

    private String token;
}
