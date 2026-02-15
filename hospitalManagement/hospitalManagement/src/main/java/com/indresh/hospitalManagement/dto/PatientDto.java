package com.indresh.hospitalManagement.dto;

import com.indresh.hospitalManagement.entity.type.GenderEnum;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class PatientDto {

    private String id;
    private String name;
    private String gender;
    private String birthdate;
    private String email;
    private String bloodGroup;
    private String createdAt;
    private String patient_insurance_id;
}
