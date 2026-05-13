package mls;

import org.example.mls.utils.MD5LicenceKey;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MD5LicenceKeyTest
{
    @Test
    public void validMessage()
    {
        String hash = MD5LicenceKey.generate("GBHNMUEW");
        IO.println(hash);

        assertEquals("9F51C2C43A21EE5C8C8302E9075C52E6", hash);
    }
}
