package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RefuseResponse(
    @JsonProperty("LicenceUserName")    String licenceUserName,
    @JsonProperty("Licence")            boolean licence,
    @JsonProperty("Description")        String description
) {}
