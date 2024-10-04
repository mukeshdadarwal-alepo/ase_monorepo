package com.alepo.se.administrator.utils;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.imageio.ImageIO;


/**
 * The QRCodeGenerator class provides methods to generate QR codes and retrieve them in
 * various formats. It encapsulates the data and the logic required to create QR codes
 * from provided data strings.
 *
 * @AIGeneratedComment.
 *
 * @author lovish.kalra
 */
public class QRCodeGenerator
{

    private String data;
    private static Log logger = LogFactoryUtil.getLog(QRCodeGenerator.class);


    /**
     * Constructs a QRCodeGenerator instance with the specified data to be encoded in the
     * QR code.
     *
     * @param qrData The string data to be encoded into the QR code.
     *
     * @AIGeneratedComment.
     */
    public QRCodeGenerator(String qrData)
    {
        this.data = qrData;
    }


    /**
     * Generates a QR code with the specified dimensions and format, then returns it as a
     * ByteArrayOutputStream.
     *
     * @param width The width of the QR code in pixels.
     * @param height The height of the QR code in pixels.
     * @param format The image format for the QR code (e.g., 'PNG', 'JPG').
     * @return The ByteArrayOutputStream containing the generated QR code.
     * @throws IOException If an I/O error occurs during QR code generation.
     *
     * @AIGeneratedComment.
     */
    public ByteArrayOutputStream generateQRCodeBuffer(int width, int height, String format) throws IOException
    {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try
        {
            Map<EncodeHintType, ErrorCorrectionLevel> hints = new HashMap<>();
            hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(this.data, BarcodeFormat.QR_CODE, width, height, hints);
            logger.info("Recieved Data :" + this.data);
            // Create a BufferedImage from the QR code matrix
            BufferedImage qrImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            for (int x = 0; x < width; x++)
            {
                for (int y = 0; y < height; y++)
                {
                    qrImage.setRGB(x, y, bitMatrix.get(x, y) ? 0xFF000000 : 0xFFFFFFFF);
                }
            }
            // Convert the BufferedImage to a byte array
            ImageIO.write(qrImage, format, baos);
        }
        catch (Exception e)
        {
            logger.info(e.getMessage());
            e.printStackTrace();
        }
        return baos;
    }


    /**
     * Converts the ByteArrayOutputStream to a byte array that represents a QR code.
     *
     * @param baos The ByteArrayOutputStream containing QR code data.
     * @return A byte array representing the QR code.
     *
     * @AIGeneratedComment.
     */
    public byte[] getQrByteArray(ByteArrayOutputStream baos)
    {
        return baos.toByteArray();
    }
}
