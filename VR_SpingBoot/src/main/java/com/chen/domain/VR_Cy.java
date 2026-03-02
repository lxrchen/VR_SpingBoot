package com.chen.domain;


import lombok.Data;


@Data
public class VR_Cy {
    private int cy_id;              //草药ID
    private String cy_cn_name;      //草药中文名
    private String cy_cn_name2;     //草药中文别名
    private String cy_ld_name;      //拉丁名
    private String cy_jie;          //界
    private String cy_men;          //门
    private String cy_gang;         //纲
    private String cy_mu;           //目
    private String cy_ke;           //科
    private String cy_shu;          //属
    private String cy_zhong;        //种
    private String cy_distribution; //分布地区
    private String cy_habitat;      //栖息环境
    private String cy_img;          //草药图片
    private String cy_xqjs;         //详细介绍
    private int cy_book_id;         //所在书籍ID

}
