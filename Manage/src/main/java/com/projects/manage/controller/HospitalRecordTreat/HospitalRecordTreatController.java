package com.projects.manage.controller.HospitalRecordTreat;


import com.projects.manage.DTO.HospitalRecordTreatPageReq;
import com.projects.manage.auth.RequirePermission;
import com.projects.manage.common.PageResult;
import com.projects.manage.common.Result;
import com.projects.manage.controller.HospitalRecordTreat.VO.HospitalRecordTreatVO;
import com.projects.manage.service.HospitalRecordTreat.HospitalRecordTreatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hospital/record-treat")
@RequirePermission("hospital:treat:view")
public class HospitalRecordTreatController {

    @Autowired
    private HospitalRecordTreatService hospitalRecordTreatService;

    @GetMapping("/page")
    public Result<PageResult<HospitalRecordTreatVO>> getTreatPage(HospitalRecordTreatPageReq hospitalRecordTreatPageReq){
        return Result.success(hospitalRecordTreatService.getTreatPage(hospitalRecordTreatPageReq));
    }

    @GetMapping("/get")
    public Result<HospitalRecordTreatVO> getById(@RequestParam("id") Long treatId){
        return Result.success(hospitalRecordTreatService.getById(treatId));
    }

    @PostMapping("/create")
    @RequirePermission("hospital:treat:edit")
    public Result<HospitalRecordTreatVO> createTreat(@RequestBody HospitalRecordTreatVO hospitalRecordTreatVO){
        if (hospitalRecordTreatService.createTreat(hospitalRecordTreatVO) != 1)
            return Result.error(400,"添加失败");
        return Result.success(hospitalRecordTreatVO);
    }

    @PutMapping("/update")
    @RequirePermission("hospital:treat:edit")
    public Result<HospitalRecordTreatVO> updateTreat(@RequestBody HospitalRecordTreatVO hospitalRecordTreatVO){
        if (hospitalRecordTreatService.updateTreat(hospitalRecordTreatVO) != 1)
            return Result.error(400,"更新失败");
        return Result.success(hospitalRecordTreatVO);
    }
}
