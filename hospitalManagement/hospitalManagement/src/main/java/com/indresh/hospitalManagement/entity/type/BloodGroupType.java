package com.indresh.hospitalManagement.entity.type;

import lombok.Getter;

@Getter
public enum BloodGroupType {

    A_POS("A+"),
    A_NEG("A-"),
    B_POS("B+"),
    B_NEG("B-"),
    AB_POS("AB+"),
    AB_NEG("AB-"),
    O_POS("O+"),
    O_NEG("O-");

    private final String value;

    BloodGroupType(String value) {
        this.value = value;
    }
}
