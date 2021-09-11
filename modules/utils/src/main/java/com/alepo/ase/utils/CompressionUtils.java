/*
 * Alepo Copyright
 */
package com.alepo.ase.utils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


// TODO: Auto-generated Javadoc
/**
 * The class CompressionUtils provides utility methods which can be used for the purpose of data compression.
 */
public final class CompressionUtils
{

    /** The Constant LOG. */
    private static final Log LOG = LogFactoryUtil.getLog(CompressionUtils.class);


    /**
     * Instantiates a new compression utils.
     */
    private CompressionUtils()
    {
    }


    /**
     * Compresses the data.
     *
     * @param data the data
     * @return the byte[]
     * @throws IOException Signals that an I/O exception has occurred.
     */
    public static byte[] compress(byte[] data) throws IOException
    {
        Deflater deflater = new Deflater();
        deflater.setInput(data);
        deflater.setLevel(Deflater.BEST_COMPRESSION);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream(data.length);
        deflater.finish();
        byte[] buffer = new byte[1024];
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
     * Decompresses the data.
     *
     * @param data the data
     * @return the byte[]
     * @throws IOException Signals that an I/O exception has occurred.
     * @throws DataFormatException the data format exception
     */
    public static byte[] decompress(byte[] data) throws IOException, DataFormatException
    {
        Inflater inflater = new Inflater();
        inflater.setInput(data);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream(data.length);
        byte[] buffer = new byte[1024];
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
