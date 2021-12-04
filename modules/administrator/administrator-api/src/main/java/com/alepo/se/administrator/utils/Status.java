/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.utils;

import com.liferay.petra.string.StringPool;


// TODO: Auto-generated Javadoc
/**
 * The class Status provides information on status code, status key and status message.
 */
public class Status
{

    /** The status code. */
    private long statusCode;
    /** The status message. */
    private String statusMessage = StringPool.BLANK;
    /** The status key. */
    private String statusKey = StringPool.BLANK;


    /**
     * Gets the status code.
     *
     * @return the status code
     */
    public long getStatusCode()
    {
        return statusCode;
    }


    /**
     * Sets the status code.
     *
     * @param statusCode the new status code
     */
    public void setStatusCode(long statusCode)
    {
        this.statusCode = statusCode;
    }


    /**
     * Gets the status message.
     *
     * @return the status message
     */
    public String getStatusMessage()
    {
        return statusMessage;
    }


    /**
     * Sets the status message.
     *
     * @param statusMessage the new status message
     */
    public void setStatusMessage(String statusMessage)
    {
        this.statusMessage = statusMessage;
    }


    /**
     * Gets the status key.
     *
     * @return the status key
     */
    public String getStatusKey()
    {
        return statusKey;
    }


    /**
     * Sets the status key.
     *
     * @param statusKey the new status key
     */
    public void setStatusKey(String statusKey)
    {
        this.statusKey = statusKey;
    }
}
