package com.projects.manage.controller.HospitalStatistics.VO;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class HospitalBedUsageVO {
    Long roomId;

    String dept;

    String location;

    BigDecimal fee;

    Long total;

    Long free;

    Long occupied;

    Long repair;

    Integer usageRate;
}
