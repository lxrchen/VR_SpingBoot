package com.chen.controller;


import com.chen.controller.utils.R;
import com.chen.domain.VR_Book;
import com.chen.domain.VR_Cy;
import com.chen.domain.VR_DL;
import com.chen.service.VR_CyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class VR_CyController {

    @Autowired
    private VR_CyService cyService;




    @PostMapping("/cyall")    public R<List<VR_Cy>> getAllCy(@RequestBody Map<String, Object> params) {
        Integer bookId = (Integer) params.get("bookId");
        List<VR_Cy> cy = cyService.getCyAll(bookId);
        return R.ok(cy);
    }

    @PostMapping("/cyId")
    public R<VR_Cy> getCyId(@RequestBody Map<String, Object> params) {
        Integer CyId = (Integer) params.get("cy_id");
        VR_Cy cy = cyService.getCyById(CyId);
        return R.ok(cy);
    }


}
