package com.alepo.se.notification.constants;

/**
 * The EmailRuleStatusCodeInterface defines a set of constants representing the status
 * codes for email rule processing. Implementing classes can use these constants to
 * standardize the representation of email rule statuses throughout the application.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface EmailRuleStatusCodeInterface
{

    int CODE_SUCCESS = 0;
    int CODE_FAIL = -1;
    String MESSAGE_SEND_EMAIL_SUCCESSFULLY = "Send Email successfully";
    String MESSAGE_FAILED_TO_SEND_EMAIL = "Failed to send Email";
    String MESSAGE_SEND_SMS_SUCCESSFULLY = "Send SMS successfully";
    String MESSAGE_FAILED_TO_SEND_SMS = "Failed to send SMS";
    String MESSAGE_USERNOT_FOUND = "User not found";
    String MESSAGE_NO_USER_FOUND_IN_CRITERIA = "No user found in defined criteria";
    String MESSAGE_QUERY_NOT_CONFIGURED = "Query not configured";
    String MESSAGE_EVENT_NOT_PRESENT = "Event not present";
    String MESSAGE_USER_EMAILID_NOTFOUND = "User email id not found";
    String MESSAGE_USER_MOBILE_NO_NOTFOUND = "User mobile number not found";
}
