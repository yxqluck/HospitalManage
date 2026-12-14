package com.projects.manage.controller.HospitalPatient;


import com.projects.manage.DTO.HospitalPatientPageReq;
import com.projects.manage.auth.RequirePermission;
import com.projects.manage.common.PageResult;
import com.projects.manage.common.Result;
import com.projects.manage.controller.HospitalPatient.VO.HospitalPatientDetailVO;
import com.projects.manage.controller.HospitalPatient.VO.HospitalPatientVO;
import com.projects.manage.service.HospitalPatient.HospitalPatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hospital/patient")
@RequirePermission("hospital:patient:view")
public class HospitalPatientController {

    @Autowired
    private HospitalPatientService hospitalPatientService;

    @GetMapping("/page")
    public Result<PageResult<HospitalPatientVO>> getPatientPage(HospitalPatientPageReq hospitalPatientPageReq){
        return Result.success(hospitalPatientService.getPatientPage(hospitalPatientPageReq));
    }

    @GetMapping("/list")
    public Result<List<HospitalPatientVO>> getPatientList(){
        return Result.success(hospitalPatientService.getPatientList());
    }

    @GetMapping("/get")
    public Result<HospitalPatientVO> getById(@RequestParam("id") Long patientId){
        return Result.success(hospitalPatientService.getById(patientId));
    }

    @GetMapping("/detail")
    public Result<HospitalPatientDetailVO> getDetailById(@RequestParam("id") Long patientId){
        return Result.success(hospitalPatientService.getDetailById(patientId));
    }

    @PostMapping("/create")
    @RequirePermission("hospital:patient:edit")
    public Result<HospitalPatientVO> createPatient(@RequestBody HospitalPatientVO hospitalPatientVO){
        if (hospitalPatientService.createPatient(hospitalPatientVO) != 1)
            return Result.error(400,"添加失败");
        return Result.success(hospitalPatientVO);
    }

    @PutMapping("/update")
    @RequirePermission("hospital:patient:edit")
    public Result<HospitalPatientVO> updatePatient(@RequestBody HospitalPatientVO hospitalPatientVO){
        if (hospitalPatientService.updatePatient(hospitalPatientVO) != 1)
            return Result.error(400,"更新失败");
        return Result.success(hospitalPatientVO);
    }

    @DeleteMapping("/delete")
    @RequirePermission("hospital:patient:edit")
    public Result<HospitalPatientVO> deletePatient(@RequestParam("id") Long patientId){
        if (hospitalPatientService.deletePatient(patientId) != 1)
            return Result.error(400,"删除失败");
        return Result.success();
    }
}
