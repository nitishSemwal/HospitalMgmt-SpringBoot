package com.indresh.hospitalManagement.service;

import com.indresh.hospitalManagement.entity.Insurance;
import com.indresh.hospitalManagement.entity.Patient;
import com.indresh.hospitalManagement.exceptions.RecordsNotFoundException;
import com.indresh.hospitalManagement.repository.InsuranceRepository;
import com.indresh.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    public InsuranceService(InsuranceRepository insuranceRepository, PatientRepository patientRepository) {
        this.insuranceRepository = insuranceRepository;
        this.patientRepository = patientRepository;
    }

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId) {
        log.info("Exec Begin :: assignInsuranceToPatienet");
        Patient patient = patientRepository.findById(patientId).orElseThrow(()
                -> new RecordsNotFoundException("Patient Not Found"));

        patient.setInsurance(insurance);    // This line will first save Insurance to db if not present

        // just to maintain bidirectional consistency in case this insurance is used again
        // in this same transactional context. Only for this we are adding the below line.
        insurance.setPatient(patient);

//        insuranceRepository.save(insurance);

        log.info("Exec End :: assignInsuranceToPatient");
        return patient;
    }
}
