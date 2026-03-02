package com.chen.service;


import com.chen.domain.VR_Cy;

import java.util.List;

public interface VR_CyService {

    List<VR_Cy> getCyAll(Integer ID);

    VR_Cy getCyById(Integer ID);
}
