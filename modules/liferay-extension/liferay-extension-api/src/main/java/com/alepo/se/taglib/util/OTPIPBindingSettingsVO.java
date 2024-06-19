package com.alepo.se.taglib.util;

import java.util.HashMap;
import java.util.Map;


/**
 * Represents the settings for OTP and IP binding.
 *
 * This class encapsulates all settings related to OTP (One-Time Password) and IP binding,
 * providing methods to retrieve and update these settings. It is used to manage the
 * configuration of security mechanisms for user authentication.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class OTPIPBindingSettingsVO
{

    private boolean otpEnabled;
    private String otpMethods;
    private boolean ipBindingEnabled;
    /**
     * A map to hold IP binding methods. This private variable stores the available IP
     * binding methods with their identifiers as keys and descriptive names as values.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> ipBindingMethods = new HashMap<String, String>();


    /**
     * Sets the OTP enabled state. This method enables or disables OTP based on the
     * provided boolean value.
     *
     * @param otpEnabled A boolean value indicating whether to enable or disable OTP.
     *
     * @AIGeneratedComment.
     */
    public void setOtpEnabled(boolean otpEnabled)
    {
        this.otpEnabled = otpEnabled;
    }


    /**
     * Checks if OTP is enabled. This method returns a boolean indicating whether OTP
     * (One-Time Password) is currently enabled or not.
     *
     * @return True if OTP is enabled, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean getOtpEnabled()
    {
        return otpEnabled;
    }


    /**
     * Sets the OTP methods. This method updates the current OTP methods with the provided
     * string. The input string should contain the OTP methods in a format that is
     * recognized by the system.
     *
     * @param otpMethods A string representing the OTP methods to be configured.
     *
     * @AIGeneratedComment.
     */
    public void setOtpMethods(String otpMethods)
    {
        this.otpMethods = otpMethods;
    }


    /**
     * Retrieves the OTP methods as a string. This method is used to get the current OTP
     * methods configured in the system. It returns a string which may contain multiple
     * OTP methods concatenated or formatted in a specific way.
     *
     * @return A string representing the configured OTP methods.
     *
     * @AIGeneratedComment.
     */
    public String getOtpMethods()
    {
        return otpMethods;
    }


    /**
     * Sets the IP binding enabled state. This method enables or disables IP binding based
     * on the provided boolean value.
     *
     * @param ipBindingEnabled A boolean value indicating whether to enable or disable IP
     *            binding.
     *
     * @AIGeneratedComment.
     */
    public void setIpBindingEnabled(boolean ipBindingEnabled)
    {
        this.ipBindingEnabled = ipBindingEnabled;
    }


    /**
     * Checks if IP binding is enabled. This method returns a boolean indicating whether
     * IP binding is currently enabled or not.
     *
     * @return True if IP binding is enabled, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean getIpBindingEnabled()
    {
        return ipBindingEnabled;
    }


    /**
     * Sets the available IP binding methods. This method updates the current IP binding
     * methods with the provided map. The map should contain method identifiers as keys
     * and their descriptive names as values.
     *
     * @param ipBindingMethods A map containing the IP binding method identifiers and
     *            their descriptive names.
     *
     * @AIGeneratedComment.
     */
    public void setIpBindingMethods(Map<String, String> ipBindingMethods)
    {
        this.ipBindingMethods = ipBindingMethods;
    }


    /**
     * Retrieves a map of IP binding methods available. The key represents the method
     * identifier, and the value represents the method's descriptive name. This can be
     * used to display the available IP binding methods to the user or to validate the
     * methods.
     *
     * @return A map of IP binding method identifiers to their descriptive names.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getIpBindingMethods()
    {
        return ipBindingMethods;
    }
}
