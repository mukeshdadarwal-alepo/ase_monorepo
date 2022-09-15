/*
 * Alepo Copyright
 */
package com.alepo.se.taglib.util;

import java.util.HashMap;
import java.util.Map;


// TODO: Auto-generated Javadoc
/**
 * The class OTPIPBindingSettingsVO is used to bind the OTP IP settings by enabling the OTP IP binding methods.
 */
public class OTPIPBindingSettingsVO
{

    /** The otp enabled. */
    private boolean otpEnabled;
    
    /** The otp methods. */
    private String otpMethods;
    
    /** The ip binding enabled. */
    private boolean ipBindingEnabled;
    
    /** The ip binding methods. */
    private Map<String, String> ipBindingMethods = new HashMap<String, String>();


    /**
     * Sets the otp as enabled.
     *
     * @param otpEnabled the new otp enabled
     */
    public void setOtpEnabled(boolean otpEnabled)
    {
        this.otpEnabled = otpEnabled;
    }


    /**
     * Returns the enabled otp.
     *
     * @return the otp enabled
     */
    public boolean getOtpEnabled()
    {
        return otpEnabled;
    }


    /**
     * Sets the otp method.
     *
     * @param otpMethods the new otp methods
     */
    public void setOtpMethods(String otpMethods)
    {
        this.otpMethods = otpMethods;
    }


    /**
     * Returns the otp method.
     *
     * @return the otp methods
     */
    public String getOtpMethods()
    {
        return otpMethods;
    }


    /**
     * Sets the ip binding as enabled.
     *
     * @param ipBindingEnabled the new ip binding enabled
     */
    public void setIpBindingEnabled(boolean ipBindingEnabled)
    {
        this.ipBindingEnabled = ipBindingEnabled;
    }


    /**
     * Returns the enabled ip binding.
     *
     * @return the ip binding enabled
     */
    public boolean getIpBindingEnabled()
    {
        return ipBindingEnabled;
    }


    /**
     * Sets the ip binding method.
     *
     * @param ipBindingMethods the ip binding methods
     */
    public void setIpBindingMethods(Map<String, String> ipBindingMethods)
    {
        this.ipBindingMethods = ipBindingMethods;
    }


    /**
     * Returns the ip binding method.
     *
     * @return the ip binding methods
     */
    public Map<String, String> getIpBindingMethods()
    {
        return ipBindingMethods;
    }
}
