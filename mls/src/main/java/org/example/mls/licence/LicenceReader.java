package org.example.mls.licence;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class LicenceReader
{
    public record LicenceEntry(
            @JsonProperty("LicenceUserName")    String licenceUserName,
            @JsonProperty("ValidationTime")     int validationTime
    ) {}
    public record LicenceResponse(List<LicenceEntry> payload) {}

    private final String licencesFile = "licences.json";
    private List<LicenceEntry> licences = null;
    private List<ActiveLicence> activeLicences;

    public void load() throws IOException
    {
        final ObjectMapper mapper = new ObjectMapper();
        final InputStream file = getClass().getClassLoader().getResourceAsStream(licencesFile);
        LicenceResponse data = mapper.readValue(file, LicenceResponse.class);
        licences = data.payload();

        activeLicences = licences.stream()
                .map(ActiveLicence::new)
                .toList();
    }

    public List<LicenceEntry> getLicences()
    {
        return licences;
    }

    public List<ActiveLicence> getActiveLicences()
    {
        return activeLicences;
    }
}
