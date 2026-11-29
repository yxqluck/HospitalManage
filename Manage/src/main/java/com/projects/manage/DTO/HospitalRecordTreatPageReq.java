package com.projects.manage.DTO;

import lombok.Data;

@Data
public class HospitalRecordTreatPageReq {
    private Integer pageNo = 1;

    private Integer pageSize = 10;

    /**
     * 病案号 / 病人姓名 / 诊断 关键字
     */
    private String keyword;

    private Long docId;

    private String beginTime;

    private String endTime;
}
