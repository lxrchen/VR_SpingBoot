package com.chen.service;

import com.chen.controller.utils.R;
import com.chen.domain.VR_DL;

import java.util.List;

public interface VR_DLService {
    int insertdl(VR_DL vr_dl);
    Boolean deletedl(Integer id);
    Boolean updatedl(VR_DL vr_dl);
    List<VR_DL> getByIddl(Integer id);
    List<VR_DL> getAlldl();
    List<VR_DL> getPagedl(Integer shu ,Integer ye);

    R<VR_DL> getLoginToken(String accountNumber);

    R<VR_DL> getregister(String accountNumber);

    VR_DL PutPassword(VR_DL vr_dl);
    VR_DL PutName(VR_DL vr_dl);


    VR_DL GetUser(String account);
}
