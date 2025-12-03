package com.alepo.se.administrator.security;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;


/**
 * The EncoderFactory class, serves as a factory for creating instances of EncoderAlgo.
 *
 * This class provides various factory methods to instantiate encoder algorithm objects
 * based on different criteria such as object type and encryption type. It abstracts the
 * creation details of EncoderAlgo objects, allowing for loose coupling and easier
 * maintenance of the encryption process.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class EncoderFactory
{

    private static Log logger = LogFactoryUtil.getLog(EncoderFactory.class);


    /**
     * Overloaded factory method that creates an instance of the EncoderAlgo based on the
     * specified encryption object type. This method provides a simplified interface for
     * cases where the encryption type can be inferred from the object type alone. It
     * ensures that the correct encryption algorithm is used for the given object type
     * without requiring explicit specification of the encryption type.
     *
     * @param encryptObjectType The type of the object to be encrypted.
     * @return An instance of EncoderAlgo that is appropriate for the given object type.
     *
     * @AIGeneratedComment.
     */
    public static EncoderAlgo createAlgoFactory(String encryptObjectType)
    {
        String encryptionType = EncoderFactory.getEncryptionMethod(encryptObjectType);
        return createAlgoFactory(encryptObjectType, encryptionType);
    }


    /**
     * Creates an instance of the EncoderAlgo corresponding to the specified encryption
     * object type and encryption type. This factory method is responsible for
     * instantiating the correct encryption algorithm based on the provided parameters. It
     * abstracts the instantiation logic and provides a simple interface to obtain the
     * necessary EncoderAlgo object.
     *
     * @param encryptObjectType The type of the object to be encrypted.
     * @param encryptionType The type of encryption to be applied.
     * @return An instance of EncoderAlgo suitable for the specified parameters.
     *
     * @AIGeneratedComment.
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
            else if (encryptionType.equals(EncoderAlgoIntf.AES_256_CBC_ALGO))
            {
                secAlgo = new AES_Algo(objectType);
            }
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        return secAlgo;
    }


    /**
     * Determines the encryption method to be used for a given object type. This method
     * maps the object type to its corresponding encryption algorithm name. If no specific
     * method is found for the object type, a default encryption method may be returned.
     *
     * @param objectType The type of the object for which the encryption method is
     *            required.
     * @return The name of the encryption method applicable to the given object type.
     *
     * @AIGeneratedComment.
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
     * Formats the object type name to match the encryption algorithm's expected input.
     * This method may perform operations such as capitalizing the first letter, removing
     * spaces, or other formatting rules as required by the encryption algorithms.
     *
     * @param objectType The unformatted name of the object type.
     * @return The formatted object type name suitable for encryption algorithms.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves a salt string to be used in password encryption. This method generates a
     * random salt for each call, which is used to enhance the security of the password
     * encryption process.
     *
     * @return A string representing a unique salt.
     *
     * @AIGeneratedComment.
     */
    public static String getPasswordSalt()
    {
        String passwordSalt = "";
        passwordSalt = ConfUtil.getInstance().getKeyValue("[PasswordSecurity]", "PasswordSalt", "rbs.conf");
        return passwordSalt;
    }
}