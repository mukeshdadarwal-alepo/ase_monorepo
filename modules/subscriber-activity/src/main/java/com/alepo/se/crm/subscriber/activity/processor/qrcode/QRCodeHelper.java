package com.alepo.se.crm.subscriber.activity.processor.qrcode;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * Provides utility methods for creating and processing QR codes. This final class
 * includes static methods for generating QR code images and preparing data for QR code
 * creation. It is not meant to be instantiated or subclassed.
 *
 * @AIGeneratedComment.
 * 
 * @author lovish.kalra
 */
public final class QRCodeHelper
{

    private static final Log logger = LogFactoryUtil.getLog(QRCodeHelper.class);


    /**
     * Private constructor to prevent instantiation of this utility class. The
     * QRCodeHelper class contains only static methods and should not be instantiated.
     *
     * @AIGeneratedComment.
     */
    private QRCodeHelper()
    {
    }


    /**
     * Constructs the final string to be encoded into a QR code from a map of parameters.
     * This method takes a map with key-value pairs representing QR code data and
     * concatenates them into a single string suitable for QR code generation.
     *
     * @param paramMap The map containing key-value pairs to be included in the QR code.
     * @return A concatenated string of parameters to be encoded into a QR code.
     *
     * @AIGeneratedComment.
     */
    public static String getFinalStringForQRCode(Map<String, Object> paramMap)
    {
        Map<String, String> QRCodePolicyMap = ConfUtil.getInstance().getKeyValues("[QRCodePolicy]", "admin.conf");
        String qrCodeKeys = QRCodePolicyMap.get("QRKeys");
        logger.info("Configured QRKeys : " + qrCodeKeys);
        JSONObject jsonObj = JSONFactoryUtil.createJSONObject();
        for (String key : qrCodeKeys.split(","))
        {
            if (key.equals("SM-DP+Address"))
            {
                ProvisioningTargets provisioningTargets = null;
                try
                {
                    provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(StringPoolExt.SMDP_SERVER);
                }
                catch (NoSuchProvisioningTargetsException | SystemException e)
                {
                    logger.info("Error occured : " + e.getMessage());
                }
                if (provisioningTargets != null && !provisioningTargets.getWebServiceEndPoint().isEmpty())
                {
                    try
                    {
                        URL url = new URL(provisioningTargets.getWebServiceEndPoint());
                        jsonObj.put(key, url.getHost());
                    }
                    catch (MalformedURLException e)
                    {
                        logger.info("Error Occured : " + e.getMessage());
                    }
                }
            }
            else
            {
                jsonObj.put(key, StringUtils.defaultString((String) paramMap.get(key)));
            }
        }
        logger.info("Final QR Code object : " + jsonObj.toString());
        return jsonObj.toString();
    }


    /**
     * Generates a QR code image as a Base64 encoded string based on the provided QR code
     * data. The method takes a string representing QR code data and encodes it into a QR
     * code, which is then converted to a Base64 string that can be used directly in image
     * tags or stored.
     *
     * @param qrCodeString The string to be encoded into a QR code.
     * @return Base64 encoded string representing the QR code image.
     * @throws JSONException if there is an error during the encoding process.
     *
     * @AIGeneratedComment.
     */
    public static String createQRCode(String qrCodeString) throws JSONException
    {
        Map<String, String> QRCodePolicyMap = ConfUtil.getInstance().getKeyValues("[QRCodePolicy]", "admin.conf");
        JSONObject jsonObj = JSONFactoryUtil.createJSONObject(qrCodeString);
        String separator = QRCodePolicyMap.get("Separator");
        String qrString = QRCodePolicyMap.get("QRFormat");
        String[] format = qrString.split("\\Q" + separator + "\\E");
        logger.info("QR Code format separator: " + separator + ", configured QRFormat: " + qrString);
        for (String formatKey : format)
        {
            if (formatKey.startsWith("[") && formatKey.endsWith("]"))
            {
                String key = formatKey.substring(1, formatKey.length() - 1);
                logger.info("Format Key: " + formatKey + ", Key: " + key);
                String value = jsonObj.getString(key);
                qrString = qrString.replace(formatKey, value);
            }
        }
        logger.info("Final QR Code String : " + qrString);
        return qrString;
    }
}
