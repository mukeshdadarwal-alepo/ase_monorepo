package com.alepo.se.administrator.utils;

import com.liferay.petra.string.StringPool;


/**
 * The Status class represents the state of an operation or process within the system.
 *
 * It encapsulates a status code, a status key, and a status message. The code is meant
 * for programmatic use, while the key and message can be used for displaying
 * user-friendly information or for localization purposes.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class Status
{

    private long statusCode;
    private String statusMessage = StringPool.BLANK;
    private String statusKey = StringPool.BLANK;


    /**
     * Retrieves the status code of the current status object. The status code is
     * typically used in program logic to handle different statuses.
     *
     * @return The status code as a long integer.
     *
     * @AIGeneratedComment.
     */
    public long getStatusCode()
    {
        return statusCode;
    }


    /**
     * Sets the status code for the current status object. This code is typically a
     * numerical value used for programmatically handling specific statuses.
     *
     * @param statusCode The numerical code representing the status.
     *
     * @AIGeneratedComment.
     */
    public void setStatusCode(long statusCode)
    {
        this.statusCode = statusCode;
    }


    /**
     * Retrieves the status message of the current status object. The status message
     * provides additional context or information regarding the status.
     *
     * @return The status message as a String.
     *
     * @AIGeneratedComment.
     */
    public String getStatusMessage()
    {
        return statusMessage;
    }


    /**
     * Sets the status message for the current status object. This message provides
     * additional information about the status and can be displayed to the user.
     *
     * @param statusMessage The descriptive message representing the status.
     *
     * @AIGeneratedComment.
     */
    public void setStatusMessage(String statusMessage)
    {
        this.statusMessage = statusMessage;
    }


    /**
     * Retrieves the status key of the current status object. The status key is a unique
     * identifier that can be used for lookups or translations.
     *
     * @return The status key as a String.
     *
     * @AIGeneratedComment.
     */
    public String getStatusKey()
    {
        return statusKey;
    }


    /**
     * Sets the status key for the current status object. This key is used to uniquely
     * identify the status and can be used for lookups or translations.
     *
     * @param statusKey The unique key representing the status.
     *
     * @AIGeneratedComment.
     */
    public void setStatusKey(String statusKey)
    {
        this.statusKey = statusKey;
    }
}
