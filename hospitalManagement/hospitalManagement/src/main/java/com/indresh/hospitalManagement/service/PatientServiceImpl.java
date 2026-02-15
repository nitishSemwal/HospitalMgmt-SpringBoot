package com.indresh.hospitalManagement.service;

import com.indresh.hospitalManagement.dto.PatientDto;
import com.indresh.hospitalManagement.entity.Patient;
import com.indresh.hospitalManagement.exceptions.RecordsNotFoundException;
import com.indresh.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService{

    private final PatientRepository patientRepository;
    @Autowired
    private ModelMapper modelMapper;

    public PatientServiceImpl(PatientRepository patientRepository, ModelMapper modelMapper) {
        this.patientRepository = patientRepository;
        this.modelMapper = modelMapper;
    }


    @Transactional
    public PatientDto getPatientById(Long id) {
         Patient p1 = patientRepository.findById(id).orElseThrow(() ->
                 new RecordsNotFoundException("The record does not exist"));
         PatientDto patientDto = modelMapper.map(p1, PatientDto.class);
         return patientDto;
    }

    @Override
    public PatientDto saveNewPatient(Patient patient) {
        Patient patient1 = patientRepository.save(patient);
        PatientDto patientDto = modelMapper.map(patient1, PatientDto.class);
        return patientDto;
    }

    @Override
    public List<PatientDto> returnAllPatients() {
        List<Patient> patientList = patientRepository.findAll();
        List<PatientDto> patientDtos = patientList.stream().map(patient ->
                modelMapper.map(patient, PatientDto.class)).toList();
        return patientDtos;
    }

}
