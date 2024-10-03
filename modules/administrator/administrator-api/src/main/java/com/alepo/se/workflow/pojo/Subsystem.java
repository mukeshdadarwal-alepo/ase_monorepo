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
 * The Subsystem class represents a distinct functional block within a larger system.
 *
 * This class is designed to encapsulate all the functionalities and characteristics of a
 * subsystem, allowing for modular design and easier management of complex systems. It is
 * typically used in conjunction with other subsystems to build a coherent system
 * architecture.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class Subsystem
{

    private static Log logger_ = LogFactoryUtil.getLog(Subsystem.class);
    private static String NONE = "none";
    private String subSystem_;
    private String source_;
    private String operator_;
    private String authType_;
    private String password_;
    private String salt_;
    private int iteration_;
    private boolean isWsrc_;
    public static final String INSTANCE_ID = GetterUtil.get(System.getenv("INSTANCE_ID"), StringPool.BLANK);
    public static final String ALLOWED_API_ROLES_FOR_API = GetterUtil.get(PortalUtil.getPortalProperties().getProperty("allowedRolesForApi"), "API");


    /**
     * Constructor for the Subsystem class, responsible for initializing a new instance of
     * a Subsystem with a given name. The name of the subsystem is passed as an argument
     * and is used to identify the subsystem within a larger system architecture.
     *
     * @param subSystem The name of the subsystem to be created. 
 *
 * @AIGeneratedComment.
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
     * Acquires the subsystem identifier associated with the user. This identifier can be
     * used to determine the specific subsystem or service within the larger platform that
     * the user is primarily interacting with.
     *
     * @return The subsystem identifier for the user, or null if no subsystem is
     *         associated. 
 *
 * @AIGeneratedComment.
     */
    public String getSubSystem()
    {
        return subSystem_;
    }


    /**
     * Retrieves the source identifier for the user. This information can be used for
     * analytics, tracking the registration source or determining the user's initial point
     * of contact with the system.
     *
     * @return The source identifier for the user, or null if no source has been
     *         set. 
 *
 * @AIGeneratedComment.
     */
    public String getSource()
    {
        return source_;
    }


    /**
     * Sets the source identifier for the user. The source can be used to track the origin
     * of the user's data or the entry point through which the user was registered.
     *
     * @param source The source identifier to set for the user. 
 *
 * @AIGeneratedComment.
     */
    public void setSource(String source)
    {
        this.source_ = source;
    }


    /**
     * Retrieves the operator identifier associated with the user. This is used to
     * identify which operator the user belongs to in systems that support multiple
     * operators or service providers.
     *
     * @return The operator identifier for the user, or null if no operator is
     *         associated. 
 *
 * @AIGeneratedComment.
     */
    public String getOperator()
    {
        return operator_;
    }


    /**
     * Assigns an operator identifier to the user. This identifier can be used to
     * associate the user with a particular operator in multi-operator systems or
     * platforms.
     *
     * @param operator The operator identifier to assign to the user. 
 *
 * @AIGeneratedComment.
     */
    public void setOperator(String operator)
    {
        this.operator_ = operator;
    }


    /**
     * Retrieves the type of authentication associated with the user. This information is
     * used to determine the method required for user authentication.
     *
     * @return The type of authentication for the user, or null if not
     *         set. 
 *
 * @AIGeneratedComment.
     */
    public String getAuthType()
    {
        return authType_;
    }


    /**
     * Sets the type of authentication used for the user. This could be a value like
     * 'password', 'token', 'biometric', etc., defining how the user is expected to
     * authenticate.
     *
     * @param authType The type of authentication to set for the
     *            user. 
 *
 * @AIGeneratedComment.
     */
    public void setAuthType(String authType)
    {
        this.authType_ = authType;
    }


    /**
     * Retrieves the hashed password of the user. This method is typically used in the
     * context of authentication, where the hashed password retrieved is compared with a
     * hash of the supplied password during login.
     *
     * @return The hashed password of the user. 
 *
 * @AIGeneratedComment.
     */
    public String getPassword()
    {
        return password_;
    }


    /**
     * Sets the user's password for authentication purposes. This method should ensure the
     * password is stored in a secure manner, typically by hashing the password along with
     * a cryptographic salt.
     *
     * @param password The password to set for the user. 
 *
 * @AIGeneratedComment.
     */
    public void setPassword(String password)
    {
        this.password_ = password;
    }


    /**
     * Retrieves a string representing the cryptographic salt used for hashing the user's
     * password. The salt is used to add additional security to the password by preventing
     * dictionary attacks and rainbow table attacks.
     *
     * @return A string representing the cryptographic salt, or null if no salt has been
     *         set. 
 *
 * @AIGeneratedComment.
     */
    public String getSalt()
    {
        return salt_;
    }


    /**
     * Sets the salt value to be used in password hashing. This method allows the
     * specification of a salt, which is a random data that is used as an additional input
     * to a one-way function that hashes a password or passphrase. Salts are used to
     * safeguard passwords in storage against dictionary attacks.
     *
     * @param salt The salt value to set. 
 *
 * @AIGeneratedComment.
     */
    public void setSalt(String salt)
    {
        this.salt_ = salt;
    }


    /**
     * Retrieves the current number of hash iterations used in password hashing. This
     * method returns the iteration count, which determines how many times the hash
     * function is applied when hashing passwords. A higher number increases security but
     * also increases processing time.
     *
     * @return The current number of hash iterations. 
 *
 * @AIGeneratedComment.
     */
    public int getIteration()
    {
        return iteration_;
    }


    /**
     * Sets the number of hash iterations to be used in password hashing. This method
     * allows the configuration of the hash iteration count, which is a parameter that
     * affects the strength and computation time of the hash function used in password
     * security.
     *
     * @param iteration The number of hash iterations to set. 
 *
 * @AIGeneratedComment.
     */
    public void setIteration(int iteration)
    {
        this.iteration_ = iteration;
    }


    /**
     * Authenticates a user by comparing the provided password to the stored hash. This
     * method takes a plain text password, salts it, and hashes it for the specified
     * number of iterations. The resulting hash is then compared to the stored hash to
     * determine if the password is correct.
     *
     * @param password The plain text password to authenticate.
     * @param salt The salt to use when hashing the password.
     * @param iteration The number of hash iterations to perform.
     * @return true if the password is correct; false otherwise. 
 *
 * @AIGeneratedComment.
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
     * Generates a hash value using the specified number of iterations and salt. This
     * private method is typically used for password hashing, where the salt adds
     * additional security against dictionary attacks, and the iterations increase the
     * complexity of the hash.
     *
     * @param iterationNb The number of hash iterations to perform.
     * @param salt The salt to use in the hash computation.
     * @return The resulting hash as a byte array.
     * @throws NoSuchAlgorithmException If the specified hash algorithm is not available.
     * @throws UnsupportedEncodingException If the encoding specified is not
     *             supported. 
 *
 * @AIGeneratedComment.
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
     * Converts a Base64 encoded string back to a byte array. This method decodes a Base64
     * encoded string into its original binary form as a byte array. It is commonly used
     * to decode data that was previously encoded to Base64 string format for transmission
     * or storage.
     *
     * @param data The Base64 encoded string to decode.
     * @return The decoded byte array.
     * @throws IOException If the input is not a valid Base64 encoded
     *             string. 
 *
 * @AIGeneratedComment.
     */
    public byte[] base64ToByte(String data) throws IOException
    {
        // BASE64Decoder decoder = new BASE64Decoder();
        // decoder.decodeBuffer(data);
        return Base64.getDecoder().decode(data);
    }


    /**
     * Converts a byte array to a Base64 encoded string. This method takes a byte array as
     * input and converts it to a Base64 encoded string, which is commonly used for
     * encoding binary data as text to be easily transmitted over communication channels.
     *
     * @param data The byte array to encode.
     * @return The Base64 encoded string representation of the byte
     *         array. 
 *
 * @AIGeneratedComment.
     */
    public String byteToBase64(byte[] data)
    {
        // BASE64Encoder endecoder = new BASE64Encoder();
        // endecoder.encode(data);
        byte[] decodedBytes = Base64.getDecoder().decode(data);
        return new String(decodedBytes);
    }


    /**
     * Sets the WSRC status for the current system. This method accepts a string that
     * indicates whether the system should be marked as a WSRC ('true' or 'false') and
     * updates the system's status accordingly.
     *
     * @param isWsrc The string indicating WSRC status to set ('true' or
     *            'false'). 
 *
 * @AIGeneratedComment.
     */
    public void setIsWsrc(String isWsrc)
    {
        isWsrc_ = Boolean.parseBoolean(isWsrc);
    }


    /**
     * Determines if the current system is a WSRC (Web Service Resource Center). This
     * method returns a boolean value indicating whether the system has been marked as a
     * WSRC.
     *
     * @return true if the system is a WSRC; false otherwise. 
 *
 * @AIGeneratedComment.
     */
    public boolean isWsrc()
    {
        return isWsrc_;
    }


    /**
     * Checks if the current system is part of the provided subsystems. This method
     * iterates through the array of subsystem IDs and checks if the current system's ID
     * matches any of the IDs in the array.
     *
     * @param subsystemsIds An array of subsystem IDs to check against.
     * @return true if the current system's ID is found in the array; false
     *         otherwise. 
 *
 * @AIGeneratedComment.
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
