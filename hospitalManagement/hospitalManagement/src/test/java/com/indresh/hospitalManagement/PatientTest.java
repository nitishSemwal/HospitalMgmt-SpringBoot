package com.indresh.hospitalManagement;

import com.indresh.hospitalManagement.entity.Patient;
import com.indresh.hospitalManagement.entity.type.BloodGroupType;
import com.indresh.hospitalManagement.entity.type.GenderEnum;
import com.indresh.hospitalManagement.repository.PatientRepository;
import com.indresh.hospitalManagement.service.PatientServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientServiceImpl patientService;

//    @Test
//    public void testAddingNewPatient() {
//        Patient patient = new Patient().builder().
//                name("ALex Marquee").
//                gender(GenderEnum.MALE).
//                birthdate(LocalDate.of(1990, 2, 24)).
//                email("alexmarqee211@gmail.com").
//                bloodGroup(BloodGroupType.A_NEG).build();
//        patientService.saveNewPatient(patient);
//    }
//
//
//    @Test
//    public void testPatientRepository() {
//        List<Patient> patientList = patientRepository.findAll();
//        for (Patient ele : patientList) {
//            System.out.println(ele);
//        }
//    }
}
