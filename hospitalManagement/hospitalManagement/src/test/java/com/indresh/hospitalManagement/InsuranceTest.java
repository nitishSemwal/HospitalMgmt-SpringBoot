package com.indresh.hospitalManagement;

import com.indresh.hospitalManagement.entity.Insurance;
import com.indresh.hospitalManagement.entity.Patient;
import com.indresh.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    InsuranceService insuranceService;

//    @Test
//    public void testAddingNewInsurance() {
//        Insurance insurance = new Insurance();
//        insurance.setPolicyNumber("PL4737282331");
//        insurance.setProvider("New India Insurance");
//        insurance.setValidUntil(LocalDate.of(2029, 10, 02));
//
//        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
//        System.out.println(patient);
//    }
}
