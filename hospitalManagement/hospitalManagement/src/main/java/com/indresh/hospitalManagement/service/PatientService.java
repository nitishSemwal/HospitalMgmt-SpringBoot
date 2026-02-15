package com.indresh.hospitalManagement.service;

import com.indresh.hospitalManagement.dto.PatientDto;
import com.indresh.hospitalManagement.entity.Patient;

import java.util.List;

public interface PatientService {
    public PatientDto saveNewPatient(Patient patient);
    
    public List<PatientDto> returnAllPatients();

    PatientDto getPatientById(Long id);
}
