package com.chen.service.impl;


import com.chen.dao.IVR_Cy;
import com.chen.domain.VR_Cy;
import com.chen.service.VR_CyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VR_CyServiceImpl implements VR_CyService {
    @Autowired
    private IVR_Cy ivr_cy;

    @Override
    public List<VR_Cy> getCyAll(Integer ID){
        return ivr_cy.selectAll(ID);
    }

    @Override
    public VR_Cy getCyById(Integer ID) {
        return ivr_cy.selectCy(ID);
    }


}
