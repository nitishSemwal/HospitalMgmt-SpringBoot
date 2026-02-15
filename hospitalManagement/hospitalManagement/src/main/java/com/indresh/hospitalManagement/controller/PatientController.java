package com.indresh.hospitalManagement.controller;

import com.indresh.hospitalManagement.dto.PatientDto;
import com.indresh.hospitalManagement.entity.Patient;
import com.indresh.hospitalManagement.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    PatientService patientService;
    @PostMapping("/add")
    public ResponseEntity<PatientDto> saveNewPatient(@RequestBody Patient patient) {
        PatientDto patient1 = patientService.saveNewPatient(patient);
        return ResponseEntity.status(HttpStatus.CREATED).body(patient1);
    }

    @GetMapping("/")
    public ResponseEntity<List<PatientDto>> getAllPatients() {
        return ResponseEntity.status(HttpStatus.OK).body(patientService.returnAllPatients());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientDto> findPatientById(@PathVariable Long id) {
        PatientDto patient = patientService.getPatientById(id);
        return ResponseEntity.status(HttpStatus.OK).body(patient);
    }
}
