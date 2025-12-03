package com.alepo.se.rest.api.helper;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;


public class Base64FileHandler
{

    private static final String BASE64_PATTERN = "^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$";


    public static boolean isBase64Encoded(File file) throws IOException
    {
        try (FileInputStream fis = new FileInputStream(file))
        {
            return isBase64Encoded(fis);
        }
    }


    private static boolean isBase64Encoded(InputStream inputStream) throws IOException
    {
        String content = IOUtils.toString(inputStream, StandardCharsets.UTF_8);
        return Pattern.matches(BASE64_PATTERN, content.trim());
    }


    public static void decodeAndWriteFile(File inputFile, File outputFile) throws IOException
    {
        try (FileInputStream fis = new FileInputStream(inputFile); FileOutputStream fos = new FileOutputStream(outputFile))
        {
            decodeAndWrite(fis, fos);
        }
    }


    public static void decodeAndWrite(InputStream inputStream, OutputStream outputStream) throws IOException
    {
        byte[] inputBytes = IOUtils.toByteArray(inputStream);
        if (!isBase64Encoded(new ByteArrayInputStream(inputBytes)))
        {
            throw new IllegalArgumentException("Input stream is not Base64 encoded");
        }
        byte[] decodedContent = Base64.decodeBase64(inputBytes);
        IOUtils.write(decodedContent, outputStream);
    }
}