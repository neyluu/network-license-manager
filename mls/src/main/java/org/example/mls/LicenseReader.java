package org.example.mls;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class LicenseReader
{
    public record LicenceEntry(String LicenseUserName, int ValidationTime) {}
    public record LicenceResponse(List<LicenceEntry> payload) {}

    private final String licencesFile = "licences.json";
    private List<LicenceEntry> licences = null;

    public LicenseReader() {}

    public void load() throws IOException
    {
        final ObjectMapper mapper = new ObjectMapper();
        final InputStream file = getClass().getClassLoader().getResourceAsStream(licencesFile);
        LicenceResponse data = mapper.readValue(file, LicenceResponse.class);
        licences = data.payload();
    }

    public List<LicenceEntry> getLicences()
    {
        return licences;
    }
}
