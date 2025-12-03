package com.alepo.se.notification.constants;

import com.alepo.se.utils.constants.BasicErrorCodes;


/**
 * Defines a set of error keys specific to notification operations.
 *
 * This interface extends BasicErrorCodes to include error codes that are unique to the
 * notification system, such as those for failed delivery or invalid message content.
 * Implementations should provide the actual error code values.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface NotificationErrorKeys extends BasicErrorCodes
{

    public static String KEY_FAILD_TO_TRIGGER = "FAILD_TO_TRIGGER";// ="Failed to add
                                                                   // trigger request to
    public static int CODE_SUCCESS = 0;
    public static int CODE_FAIL = -1;
    public static String MESSAGE_SEND_EMAIL_SUCCESSFULLY = "Send Email successfully";
    public static String MESSAGE_FAILED_TO_SEND_EMAIL = "Failed to send Email";
    public static String MESSAGE_SEND_SMS_SUCCESSFULLY = "Send SMS successfully";
    public static String MESSAGE_FAILED_TO_SEND_SMS = "Failed to send SMS";
    public static String MESSAGE_USERNOT_FOUND = "User not found";
    public static String MESSAGE_NO_USER_FOUND_IN_CRITERIA = "No user found in defined criteria";
    public static String MESSAGE_QUERY_NOT_CONFIGURED = "Query not configured";
    public static String MESSAGE_EVENT_NOT_PRESENT = "Event not present";
    public static String MESSAGE_USER_EMAILID_NOTFOUND = "User email id not found";
    public static String MESSAGE_USER_MOBILE_NO_NOTFOUND = "User mobile number not found";
}
