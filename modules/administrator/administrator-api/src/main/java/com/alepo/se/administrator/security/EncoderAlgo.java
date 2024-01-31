/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.security;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class EncoderAlgo is used for the purpose of encrypting the password and maintain
 * the password security.
 */
public abstract class EncoderAlgo implements EncoderAlgoIntf
{

    /** The Constant STATIC_ENCRYPT_STRING. */
    private static final String STATIC_ENCRYPT_STRING = "Password can't be decrypted";
    /** The Constant _log. */
    protected static final Log _log = LogFactoryUtil.getLog(EncoderAlgo.class);


    /*
     * Matches the password.
     * 
     * @see com.alepo.security.EncoderAlgoIntf#matches(java.lang.String, java.lang.String)
     */
    @Override
    public boolean matches(String enteredPassword, String encryptedPassword) throws Exception
    {
        return encryptedPassword.equals(encrypt(enteredPassword));
    }


    /**
     * Returns the user defined key.
     * 
     * @param objectType the object type
     * @return the user defined key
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
     * Returns the algo constant string.
     * 
     * @return the algo constant string
     */
    public String getAlgoConstantString()
    {
        return STATIC_ENCRYPT_STRING;
    }
}
