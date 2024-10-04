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


public class QRCodeGenerator
{

    private String data;
    private static Log logger = LogFactoryUtil.getLog(QRCodeGenerator.class);


    public QRCodeGenerator(String qrData)
    {
        this.data = qrData;
    }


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


    public byte[] getQrByteArray(ByteArrayOutputStream baos)
    {
        return baos.toByteArray();
    }
}
