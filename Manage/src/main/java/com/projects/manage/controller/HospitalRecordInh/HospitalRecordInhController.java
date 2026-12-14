package com.projects.manage.controller.HospitalRecordInh;


import com.projects.manage.DTO.HospitalRecordInhPageReq;
import com.projects.manage.auth.RequirePermission;
import com.projects.manage.common.PageResult;
import com.projects.manage.common.Result;
import com.projects.manage.controller.HospitalRecordInh.VO.HospitalRecordInhDetailVO;
import com.projects.manage.controller.HospitalRecordInh.VO.HospitalRecordInhVO;
import com.projects.manage.service.HospitalRecordInh.HospitalRecordInhService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/hospital/record-inh")
@RequirePermission("hospital:inpatient:view")
public class HospitalRecordInhController {

    @Autowired
    private HospitalRecordInhService hospitalRecordInhService;

    @GetMapping("/page")
    public Result<PageResult<HospitalRecordInhVO>> getRecordPage(HospitalRecordInhPageReq hospitalRecordInhPageReq){
        return Result.success(hospitalRecordInhService.getRecordPage(hospitalRecordInhPageReq));
    }

    @GetMapping("/get")
    public Result<HospitalRecordInhDetailVO> getById(@RequestParam("id") Long inhId){
        return Result.success(hospitalRecordInhService.getRecordDetail(inhId));
    }

    @GetMapping("/in-hospital-list")
    public Result<List<HospitalRecordInhVO>> getInHospitalList(){
        return Result.success(hospitalRecordInhService.getInHospitalList());
    }

    @GetMapping("/ledger")
    public Result<List<HospitalRecordInhVO>> getLedger(HospitalRecordInhPageReq hospitalRecordInhPageReq){
        return Result.success(hospitalRecordInhService.getLedger(hospitalRecordInhPageReq));
    }

    @PostMapping("/admission")
    @RequirePermission("hospital:inpatient:admit")
    public Result<Long> createRecord(@RequestBody HospitalRecordInhVO hospitalRecordInhVO){
        if (hospitalRecordInhService.createRecord(hospitalRecordInhVO) != 1)
            return Result.error(400,"入院登记失败");
        return Result.success(hospitalRecordInhVO.getInhId());
    }

    @PutMapping("/discharge")
    @RequirePermission("hospital:inpatient:discharge")
    public Result<HospitalRecordInhVO> dischargeRecord(@RequestBody Map<String,Object> map){
        Long inhId = Long.valueOf(map.get("id").toString());
        String outTime = map.get("outTime") == null ? null : map.get("outTime").toString();

        if (hospitalRecordInhService.dischargeRecord(inhId,outTime) != 1)
            return Result.error(400,"出院办理失败");
        return Result.success();
    }

    @PutMapping("/change-bed")
    @RequirePermission("hospital:inpatient:change-bed")
    public Result<HospitalRecordInhVO> changeRecordBed(@RequestBody HospitalRecordInhVO hospitalRecordInhVO){
        if (hospitalRecordInhService.changeRecordBed(hospitalRecordInhVO) != 1)
            return Result.error(400,"换床失败");
        return Result.success();
    }
}
