/*
 * Alepo Copyright
 */
package com.alepo.se.notification.constants;

import com.alepo.se.utils.constants.BasicErrorCodes;


// TODO: Auto-generated Javadoc
/**
 * The class NotificationErrorKeys provides information on error messages with a specified
 * detail.
 */
public interface NotificationErrorKeys extends BasicErrorCodes
{

    /** The Constant KEY_FAILD_TO_TRIGGER. */
    public static String KEY_FAILD_TO_TRIGGER = "FAILD_TO_TRIGGER";// ="Failed to add
                                                                   // trigger request to
    /** The code success. */
    public static int CODE_SUCCESS = 0;
    /** The code fail. */
    public static int CODE_FAIL = -1;
    /** The message send email successfully. */
    public static String MESSAGE_SEND_EMAIL_SUCCESSFULLY = "Send Email successfully";
    /** The message failed to send email. */
    public static String MESSAGE_FAILED_TO_SEND_EMAIL = "Failed to send Email";
    /** The message send sms successfully. */
    public static String MESSAGE_SEND_SMS_SUCCESSFULLY = "Send SMS successfully";
    /** The message failed to send sms. */
    public static String MESSAGE_FAILED_TO_SEND_SMS = "Failed to send SMS";
    /** The message usernot found. */
    public static String MESSAGE_USERNOT_FOUND = "User not found";
    /** The message no user found in criteria. */
    public static String MESSAGE_NO_USER_FOUND_IN_CRITERIA = "No user found in defined criteria";
    /** The message query not configured. */
    public static String MESSAGE_QUERY_NOT_CONFIGURED = "Query not configured";
    /** The message event not present. */
    public static String MESSAGE_EVENT_NOT_PRESENT = "Event not present";
    /** The message user emailid notfound. */
    public static String MESSAGE_USER_EMAILID_NOTFOUND = "User email id not found";
    /** The message user mobile no notfound. */
    public static String MESSAGE_USER_MOBILE_NO_NOTFOUND = "User mobile number not found";
}
