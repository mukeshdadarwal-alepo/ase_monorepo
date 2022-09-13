/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.security;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class EncoderFactory acts as a factory for creating encoder objects.
 * 
 */
public class EncoderFactory
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(EncoderFactory.class);


    public static EncoderAlgo createAlgoFactory(String encryptObjectType)
    {
        String encryptionType = EncoderFactory.getEncryptionMethod(encryptObjectType);
        return createAlgoFactory(encryptObjectType, encryptionType);
    }


    /**
     * Creates a new encoder object.
     * 
     * @param encryptObjectType the encrypt object type
     * @return the encoder algo
     */
    public static EncoderAlgo createAlgoFactory(String encryptObjectType, String encryptionType)
    {
        EncoderAlgo secAlgo = null;
        try
        {
            String objectType = formatObjectTypeName(GetterUtil.getString(encryptObjectType));
            if (encryptionType.equals(EncoderAlgoIntf.PLAIN_ALGO))
            {
                secAlgo = new PlainAlgo(objectType);
            }
            else if (encryptionType.equals(EncoderAlgoIntf.XOR_ALGO))
            {
                secAlgo = new XOR_Algo(objectType);
            }
            else if (encryptionType.equals(EncoderAlgoIntf.DES_ALGO))
            {
                secAlgo = new DES_Algo(objectType);
            }
            else if (encryptionType.equals(EncoderAlgoIntf.MD5_ALGO))
            {
                if (objectType.equalsIgnoreCase("Users") || objectType.equalsIgnoreCase("AAAUsers"))
                {
                    secAlgo = new MD5_Algo(objectType);
                }
                else
                {
                    secAlgo = new PlainAlgo(objectType);
                }
            }
            else if (encryptionType.equals(EncoderAlgoIntf.CRYPT_ALGO))
            {
                secAlgo = new Crypt_Algo(objectType);
            }
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        return secAlgo;
    }


    /**
     * Returns the encryption method.
     * 
     * @param objectType the object type
     * @return the encryption method
     */
    public static String getEncryptionMethod(String objectType)
    {
        String resultObjectType = formatObjectTypeName(objectType);
        String encryptionMethod = ConfUtil.getInstance().getKeyValue("PasswordSecurity", "PasswordEncryptMethod" + resultObjectType, "rbs.conf");
        if (StringUtils.isEmpty(encryptionMethod))
        {
            encryptionMethod = ConfUtil.getInstance().getKeyValue("PasswordSecurity", "PasswordEncryptMethod", "rbs.conf");
        }
        return GetterUtil.getString(encryptionMethod);
    }


    /**
     * Formats the object type name.
     * 
     * @param objectType the object type
     * @return the string
     */
    private static String formatObjectTypeName(String objectType)
    {
        String resultObjectType = "";
        if (objectType != null)
        {
            resultObjectType = objectType.replace("Impl", "");
            resultObjectType = resultObjectType.substring(resultObjectType.lastIndexOf("."));
            resultObjectType = resultObjectType.replace(".", "");
            return resultObjectType;
        }
        return "";
    }


    public static String getPasswordSalt()
    {
        String passwordSalt = "";
        passwordSalt = ConfUtil.getInstance().getKeyValue("[PasswordSecurity]", "PasswordSalt", "rbs.conf");
        return passwordSalt;
    }
}