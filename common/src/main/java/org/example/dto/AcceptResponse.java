package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;

public record AcceptResponse(
    @JsonProperty("LicenceUserName")    String licenceUserName,
    @JsonProperty("Licence")            boolean licence,
    @JsonProperty("Expired")            Instant expired
) {}
