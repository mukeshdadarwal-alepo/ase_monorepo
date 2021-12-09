/*
 * Alepo Copyright
 */
package com.alepo.se.notification.constants;

// TODO: Auto-generated Javadoc
/**
 * This is the EmailRuleStatusCodeInterface.
 * 
 */
public interface EmailRuleStatusCodeInterface
{

    /** The code success. */
    int CODE_SUCCESS = 0; 
    
    /** The code fail. */
    int CODE_FAIL = -1;
    
    /** The message send email successfully. */
    String MESSAGE_SEND_EMAIL_SUCCESSFULLY = "Send Email successfully";
    
    /** The message failed to send email. */
    String MESSAGE_FAILED_TO_SEND_EMAIL = "Failed to send Email";
    
    /** The message send sms successfully. */
    String MESSAGE_SEND_SMS_SUCCESSFULLY = "Send SMS successfully";
    
    /** The message failed to send sms. */
    String MESSAGE_FAILED_TO_SEND_SMS = "Failed to send SMS";
    
    /** The message usernot found. */
    String MESSAGE_USERNOT_FOUND = "User not found";
    
    /** The message no user found in criteria. */
    String MESSAGE_NO_USER_FOUND_IN_CRITERIA = "No user found in defined criteria";
    
    /** The message query not configured. */
    String MESSAGE_QUERY_NOT_CONFIGURED = "Query not configured";
    
    /** The message event not present. */
    String MESSAGE_EVENT_NOT_PRESENT = "Event not present";
    
    /** The message user emailid notfound. */
    String MESSAGE_USER_EMAILID_NOTFOUND = "User email id not found";
    
    /** The message user mobile no notfound. */
    String MESSAGE_USER_MOBILE_NO_NOTFOUND = "User mobile number not found";
}
