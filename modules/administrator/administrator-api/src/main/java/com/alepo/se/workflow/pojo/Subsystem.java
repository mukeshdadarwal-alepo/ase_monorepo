/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.pojo;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Base64;


/**
 * The class Subsystem displays the information related to a sub system type with
 * additional information on the parameter value.
 */
public class Subsystem
{

    /** The logger_. */
    private static Log logger_ = LogFactoryUtil.getLog(Subsystem.class);
    /** The none. */
    private static String NONE = "none";
    /** The sub system_. */
    private String subSystem_;
    /** The source_. */
    private String source_;
    /** The operator_. */
    private String operator_;
    /** The auth type_. */
    private String authType_;
    /** The password_. */
    private String password_;
    /** The salt_. */
    private String salt_;
    /** The iteration_. */
    private int iteration_;
    /** The is wsrc_. */
    private boolean isWsrc_;
    public static final String INSTANCE_ID = GetterUtil.get(PortalUtil.getPortalProperties().getProperty("instanceId"), StringPool.BLANK);
    public static final String ALLOWED_API_ROLES_FOR_API = GetterUtil.get(PortalUtil.getPortalProperties().getProperty("allowedRolesForApi"), "API");


    /**
     * Instantiates a new subsystem.
     * 
     * @param subSystem the sub system
     */
    public Subsystem(String subSystem)
    {
        subSystem_ = subSystem;
        this.operator_ = subSystem;
        this.source_ = subSystem;
        this.authType_ = NONE;
        this.iteration_ = 0;
        this.password_ = "password";
        this.salt_ = "";
        isWsrc_ = false;
    }


    /**
     * Returns the sub system.
     * 
     * @return the sub system
     */
    public String getSubSystem()
    {
        return subSystem_;
    }


    /**
     * Returns the source.
     * 
     * @return the source
     */
    public String getSource()
    {
        return source_;
    }


    /**
     * Sets the source.
     * 
     * @param source the new source
     */
    public void setSource(String source)
    {
        this.source_ = source;
    }


    /**
     * Returns the operator.
     * 
     * @return the operator
     */
    public String getOperator()
    {
        return operator_;
    }


    /**
     * Sets the operator.
     * 
     * @param operator the new operator
     */
    public void setOperator(String operator)
    {
        this.operator_ = operator;
    }


    /**
     * Returns the auth type.
     * 
     * @return the auth type
     */
    public String getAuthType()
    {
        return authType_;
    }


    /**
     * Sets the auth type.
     * 
     * @param authType the new auth type
     */
    public void setAuthType(String authType)
    {
        this.authType_ = authType;
    }


    /**
     * Returns the password.
     * 
     * @return the password
     */
    public String getPassword()
    {
        return password_;
    }


    /**
     * Sets the password.
     * 
     * @param password the new password
     */
    public void setPassword(String password)
    {
        this.password_ = password;
    }


    /**
     * Returns the salt.
     * 
     * @return the salt
     */
    public String getSalt()
    {
        return salt_;
    }


    /**
     * Sets the salt.
     * 
     * @param salt the new salt
     */
    public void setSalt(String salt)
    {
        this.salt_ = salt;
    }


    /**
     * Returns the iteration.
     * 
     * @return the iteration
     */
    public int getIteration()
    {
        return iteration_;
    }


    /**
     * Sets the iteration.
     * 
     * @param iteration the new iteration
     */
    public void setIteration(int iteration)
    {
        this.iteration_ = iteration;
    }


    /**
     * Authenticates the password.
     * 
     * @param password the password
     * @param salt the salt
     * @param iteration the iteration
     * @return true, if successful
     */
    public boolean authenticate(String password, String salt, int iteration)
    {
        if ("none".equalsIgnoreCase(authType_))
        {
            return (password.equals(password_));
        }
        else
        {
            try
            {
                byte[] actualDigest = getHash(iteration, base64ToByte(salt));
                logger_.trace("digested password: " + byteToBase64(actualDigest));
                return Arrays.equals(base64ToByte(password), actualDigest);
            }
            catch (Exception e)
            {
                logger_.error("Exception while validating password ", e);
            }
        }
        return false;
    }


    /**
     * Returns the hash.
     * 
     * @param iterationNb the iteration nb
     * @param salt the salt
     * @return the hash
     * @throws NoSuchAlgorithmException the no such algorithm exception
     * @throws UnsupportedEncodingException the unsupported encoding exception
     */
    private byte[] getHash(int iterationNb, byte[] salt) throws NoSuchAlgorithmException, UnsupportedEncodingException
    {
        MessageDigest digest = MessageDigest.getInstance(authType_);
        digest.reset();
        digest.update(salt);
        byte[] input = digest.digest(password_.getBytes("UTF-8"));
        for (int i = 0; i < iterationNb; i++)
        {
            digest.reset();
            input = digest.digest(input);
        }
        return input;
    }


    /**
     * Converts the base64 to byte.
     * 
     * @param data the data
     * @return the byte[]
     * @throws IOException Signals that an I/O exception has occurred.
     */
    private byte[] base64ToByte(String data) throws IOException
    {
        // BASE64Decoder decoder = new BASE64Decoder();
        // decoder.decodeBuffer(data);
        return Base64.getDecoder().decode(data);
    }


    /**
     * Converts the byte to base64.
     * 
     * @param data the data
     * @return the string
     */
    private String byteToBase64(byte[] data)
    {
        // BASE64Encoder endecoder = new BASE64Encoder();
        // endecoder.encode(data);
        byte[] decodedBytes = Base64.getDecoder().decode(data);
        // String decodedString = new String(decodedBytes);
        return new String(decodedBytes);
    }


    /**
     * Sets the check to wsrc.
     * 
     * @param isWsrc the new checks if is wsrc
     */
    public void setIsWsrc(String isWsrc)
    {
        isWsrc_ = Boolean.parseBoolean(isWsrc);
    }


    /**
     * Checks whether its wsrc.
     * 
     * @return true, if is wsrc
     */
    public boolean isWsrc()
    {
        return isWsrc_;
    }


    /**
     * Checks if given array contains sub system id.
     * 
     * @param subsystemsIds array of susbsystem to check within
     * @return true or false
     */
    public boolean in(String[] subsystemsIds)
    {
        if (subsystemsIds != null)
        {
            for (String str : subsystemsIds)
            {
                if (str != null && str.equals(subSystem_))
                {
                    return true;
                }
            }
        }
        return false;
    }
}
