package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Request (
    @JsonProperty("LicenceUserName")    String licenceUserName,
    @JsonProperty("LicenceKey")         String licenceKey
){}
