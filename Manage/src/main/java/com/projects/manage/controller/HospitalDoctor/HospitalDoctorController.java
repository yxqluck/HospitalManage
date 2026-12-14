package com.projects.manage.controller.HospitalDoctor;


import com.projects.manage.DTO.HospitalDoctorPageReq;
import com.projects.manage.auth.RequirePermission;
import com.projects.manage.common.PageResult;
import com.projects.manage.common.Result;
import com.projects.manage.controller.HospitalDoctor.VO.HospitalDoctorDetailVO;
import com.projects.manage.controller.HospitalDoctor.VO.HospitalDoctorVO;
import com.projects.manage.service.HospitalDoctor.HospitalDoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/hospital/doctor")
@RequirePermission("hospital:doctor:view")
public class HospitalDoctorController {

    @Autowired
    private HospitalDoctorService hospitalDoctorService;

    @GetMapping("/page")
    public Result<PageResult<HospitalDoctorVO>> getDoctorPage(HospitalDoctorPageReq hospitalDoctorPageReq){
        return Result.success(hospitalDoctorService.getDoctorPage(hospitalDoctorPageReq));
    }

    @GetMapping("/list")
    public Result<List<HospitalDoctorVO>> getDoctorList(@RequestParam(value = "status", required = false) Integer status){
        return Result.success(hospitalDoctorService.getDoctorList(status));
    }

    @GetMapping("/get")
    public Result<HospitalDoctorVO> getById(@RequestParam("id") Long docId){
        return Result.success(hospitalDoctorService.getById(docId));
    }

    @GetMapping("/detail")
    public Result<HospitalDoctorDetailVO> getDetailById(@RequestParam("id") Long docId){
        return Result.success(hospitalDoctorService.getDetailById(docId));
    }

    @PostMapping("/create")
    @RequirePermission("hospital:doctor:edit")
    public Result<HospitalDoctorVO> createDoctor(@RequestBody HospitalDoctorVO hospitalDoctorVO){
        if (hospitalDoctorService.createDoctor(hospitalDoctorVO) != 1)
            return Result.error(400,"添加失败");
        return Result.success(hospitalDoctorVO);
    }

    @PutMapping("/update")
    @RequirePermission("hospital:doctor:edit")
    public Result<HospitalDoctorVO> updateDoctor(@RequestBody HospitalDoctorVO hospitalDoctorVO){
        if (hospitalDoctorService.updateDoctor(hospitalDoctorVO) != 1)
            return Result.error(400,"更新失败");
        return Result.success(hospitalDoctorVO);
    }

    @DeleteMapping("/delete")
    @RequirePermission("hospital:doctor:edit")
    public Result<HospitalDoctorVO> deleteDoctor(@RequestParam("id") Long docId){
        if (hospitalDoctorService.deleteDoctor(docId) != 1)
            return Result.error(400,"删除失败");
        return Result.success();
    }

    @PutMapping("/update-status")
    @RequirePermission("hospital:doctor:edit")
    public Result<HospitalDoctorVO> updateStatus(@RequestBody Map<String,Object> map){
        Long docId = Long.valueOf(map.get("id").toString());
        Integer docStatus = Integer.valueOf(map.get("status").toString());

        if (hospitalDoctorService.updateDoctorStatus(docId,docStatus) != 1)
            return Result.error(400,"更新状态失败");
        return Result.success();
    }
}
