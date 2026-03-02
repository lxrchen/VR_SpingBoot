package com.chen.service.impl;


import com.chen.controller.utils.R;
import com.chen.controller.utils.ResponseEnum;
import com.chen.dao.IVR_DL;
import com.chen.domain.VR_DL;
import com.chen.service.VR_DLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VR_DLServiceLmpl implements VR_DLService {

    @Autowired
    private IVR_DL ivr_dl;


    @Override
    public Boolean deletedl(Integer id) {
        return ivr_dl.delete(id);
    }

    @Override
    public Boolean updatedl(VR_DL vr_dl) {
        return ivr_dl.update(vr_dl);
    }

    @Override
    public List<VR_DL> getByIddl(Integer id) {
        return ivr_dl.getById(id);
    }

    @Override
    public List<VR_DL> getAlldl() {
        return ivr_dl.getAll();
    }

    @Override
    public List<VR_DL> getPagedl(Integer shu, Integer ye) {
        return ivr_dl.getPage(ye, (shu - 1) * ye);
    }

    @Override
    public int insertdl(VR_DL vr_dl){
        return ivr_dl.insert(vr_dl);
    }

    @Override
    public R<VR_DL> getLoginToken(String accountNumber) {
        return R.ok(ivr_dl.getLoginToken(accountNumber));
    }

    public R<VR_DL> getregister(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            return R.error(ResponseEnum.ACCOUNT_EMPTY.getCode(), ResponseEnum.ACCOUNT_EMPTY.getMsg());
        }

        VR_DL existingUser = ivr_dl.getLoginToken(accountNumber);
        if (existingUser != null) {
            return R.error(ResponseEnum.ACCOUNT_EXIST.getCode(), ResponseEnum.ACCOUNT_EXIST.getMsg());
        }

        // 如果账号有效，则返回成功状态，但 data 可以为 null
        return R.ok(null);
    }



    @Override
    public VR_DL PutPassword(VR_DL vr_dl) {
        ivr_dl.PutPassword(vr_dl);
        return vr_dl;
    }

    @Override
    public VR_DL PutName(VR_DL vr_dl) {
        ivr_dl.PutName(vr_dl);
        return vr_dl;
    }

    @Override
    public VR_DL GetUser(String account){

        return ivr_dl.getByAccountNumber(account);
    }









}
