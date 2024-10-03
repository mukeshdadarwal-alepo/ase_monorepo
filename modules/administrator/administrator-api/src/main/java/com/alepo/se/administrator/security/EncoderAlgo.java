package com.alepo.se.administrator.security;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.apache.commons.lang.StringUtils;


/**
 * The EncoderAlgo class serves as an abstract base for classes implementing encoding
 * algorithms.
 *
 * It provides a framework for encoding operations, ensuring that all derived encoder
 * classes conform to a common interface and behavior pattern. This abstraction
 * facilitates the addition of new encoding algorithms while maintaining interoperability
 * with existing system components.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public abstract class EncoderAlgo implements EncoderAlgoIntf
{

    private static final String STATIC_ENCRYPT_STRING = "Password can't be decrypted";
    protected static final Log _log = LogFactoryUtil.getLog(EncoderAlgo.class);


    /**
     * Compares an entered password with its encrypted counterpart to determine if they
     * match. This method is typically used for verifying user credentials during the
     * authentication process. An exception is thrown if the comparison process encounters
     * an error.
     *
     * @param enteredPassword The plain text password entered by the user.
     * @param encryptedPassword The encrypted password stored in the system.
     * @return true if the entered password matches the encrypted password, false
     *         otherwise.
     * @throws Exception If an error occurs during the password comparison process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public boolean matches(String enteredPassword, String encryptedPassword) throws Exception
    {
        return encryptedPassword.equals(encrypt(enteredPassword));
    }


    /**
     * Fetches a user-defined key specific to the given object type. This key is used to
     * customize the encoding process for different types of objects, allowing for a more
     * flexible and adaptable encoding strategy.
     *
     * @param objectType The type of object for which the user-defined key is requested.
     * @return The user-defined key associated with the specified object type.
     *
     * @AIGeneratedComment.
     */
    public String getUserDefinedKey(String objectType)
    {
        String userDefinedKey = ConfUtil.getInstance().getKeyValue("PasswordSecurity", "PasswordKey" + objectType, "rbs.conf");
        if (StringUtils.isEmpty(userDefinedKey))
        {
            userDefinedKey = ConfUtil.getInstance().getKeyValue("PasswordSecurity", "PasswordKey", "rbs.conf");
            if (userDefinedKey == null)
            {
                return "24";
            }
        }
        return userDefinedKey;
    }


    /**
     * Retrieves a predefined constant string used in the encoding algorithm. This string
     * is typically a fixed component in the encoding process that remains constant across
     * different encoding operations.
     *
     * @return The constant string used by the encoding algorithm.
     *
     * @AIGeneratedComment.
     */
    public String getAlgoConstantString()
    {
        return STATIC_ENCRYPT_STRING;
    }
}
