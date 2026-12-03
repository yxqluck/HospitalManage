package com.projects.manage.controller.HospitalStatistics.VO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HospitalOverviewVO {
    Long inHospitalCount;

//    Long patientCount;

//    Long doctorCount;

//    Long bedTotal;

    Long bedFree;

//    Long bedOccupied;

//    Long bedRepair;

    Integer bedUsageRate;

    Long todayAdmissionCount;
}
