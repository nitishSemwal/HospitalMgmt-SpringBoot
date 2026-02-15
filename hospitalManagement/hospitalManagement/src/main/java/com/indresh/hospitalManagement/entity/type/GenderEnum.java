package com.indresh.hospitalManagement.entity.type;

import lombok.Getter;

@Getter
public enum GenderEnum {
    MALE("M"),
    FEMALE("F");
    private final String value;

    GenderEnum(String value) {
        this.value = value;
    }
}