package com.alepo.se.utils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;


/**
 * The CompressionUtils class provides static utility methods for compressing and
 * decompressing data. These methods are commonly used for handling data that needs to be
 * efficiently stored or transmitted.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class CompressionUtils
{

    private static final Log LOG = LogFactoryUtil.getLog(CompressionUtils.class);


    /**
     * Private constructor to prevent instantiation of the utility class. Utility classes
     * should not have public constructors, as they are a collection of static methods and
     * fields.
     *
     * @AIGeneratedComment.
     */
    private CompressionUtils()
    {
    }


    /**
     * Compresses a byte array using the deflate algorithm. This method is useful for
     * reducing the size of data for storage or transmission purposes.
     *
     * @param data The byte array to be compressed.
     * @return The resulting compressed byte array.
     * @throws IOException If an I/O error occurs during compression.
     *
     * @AIGeneratedComment.
     */
    public static byte[] compress(byte[] data) throws IOException
    {
        Deflater deflater = new Deflater();
        deflater.setInput(data);
        deflater.setLevel(Deflater.BEST_COMPRESSION);
        // Pre-allocate with estimated compressed size (typically 50-70% of original)
        int initialSize = Math.max(data.length / 2, 1024);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream(initialSize);
        deflater.finish();
        // Increased buffer size from 1024 to 8192 for better performance
        byte[] buffer = new byte[8192];
        while (!deflater.finished())
        {
            int count = deflater.deflate(buffer); // returns the generated code... index
            outputStream.write(buffer, 0, count);
        }
        outputStream.close();
        byte[] output = outputStream.toByteArray();
        deflater.end();
        LOG.debug("Original: " + data.length / 1024 + " Kb");
        LOG.debug("Compressed: " + output.length / 1024 + " Kb");
        return output;
    }


    /**
     * Decompresses a byte array that was previously compressed using the deflate
     * algorithm. This method is typically used to decompress data that has been
     * transmitted or stored in a compressed format to save space.
     *
     * @param data The compressed byte array to be decompressed.
     * @return The decompressed byte array.
     * @throws IOException If an I/O error occurs while decompressing.
     * @throws DataFormatException If the compressed data format is invalid or corrupt.
     *
     * @AIGeneratedComment.
     */
    public static byte[] decompress(byte[] data) throws IOException, DataFormatException
    {
        Inflater inflater = new Inflater();
        inflater.setInput(data);
        // Pre-allocate with estimated decompressed size (typically 2-3x compressed size)
        int initialSize = Math.max(data.length * 2, 1024);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream(initialSize);
        // Increased buffer size from 1024 to 8192 for better performance
        byte[] buffer = new byte[8192];
        while (!inflater.finished())
        {
            int count = inflater.inflate(buffer);
            outputStream.write(buffer, 0, count);
        }
        outputStream.close();
        byte[] output = outputStream.toByteArray();
        inflater.end();
        LOG.debug("Original: " + data.length);
        LOG.debug("Uncompressed: " + output.length);
        return output;
    }
}
