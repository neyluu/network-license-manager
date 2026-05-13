package org.example.mls.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class MD5LicenceKey
{
    public static String generate(String licenceUserName)
    {
        try
        {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(licenceUserName.getBytes());
            return HexFormat.of().withUpperCase().formatHex(hash);
        }
        catch (NoSuchAlgorithmException e)
        {
            throw new RuntimeException("MD5 algorithm not found");
        }
    }
}
