package com.hoaiphong.validationdemo.util;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum StudentGender {
    @JsonProperty("male")
    MALE,
    @JsonProperty("female")
    FEMALE,
    @JsonProperty("other")
    OTHER
}
