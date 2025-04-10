package com.alepo.se.crm.provisioning.constants;

import com.alepo.se.utils.constants.BasicErrorCodes;


/**
 * The ProvisioningErrorKeys interface defines a set of error codes related to
 * provisioning operations.
 *
 * This interface extends the BasicErrorCodes interface, inheriting its general error
 * codes, and adds specific error codes that are unique to provisioning processes. It
 * serves as a centralized repository for managing error codes used across various
 * provisioning-related components and services, facilitating consistency and
 * maintainability of error handling.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public interface ProvisioningErrorKeys extends BasicErrorCodes
{

    public static final String KEY_UPDATE_PROVISIONING_TARGETS_FAILED = "UPDATE_PROVISIONING_TARGETS_FAILED";
    public static final String KEY_FAIL_TO_ADD_PROVISIONING_TARGETS = "ADD_PROVISIONING_TARGETS_FAIL";
    public static final String KEY_FAIL_TO_UPDATE_PROVISIONING_TARGETS = "UPDATE_PROVISIONING_TARGETS_FAIL";
    public static final String KEY_FAIL_TO_PROCESS_PROVISIONING_TARGETS_PARAMETER = "ADD_PROCESS_PROVISIONING_TARGETS_PARAMETER_FAIL";
    public static final String KEY_FAIL_TO_ADD_PROVISIONING_TARGETS_PARAMETER = "ADD_PROVISIONING_TARGETS_PARAMETER_FAIL";
    public static final String KEY_FAIL_TO_UPDATE_PROVISIONING_TARGETS_PARAMETER = "UPDATE_PROVISIONING_TARGETS_PARAMETER_FAIL";
    public static final String KEY_FAILED_TO_EXECUTE_COMMANDS = "FAILED_TO_EXECUTE_COMMANDS";
    public static final String KEY_SUBSCRIBER_PROVISIONINGCOMMANDFAILED_CODE = "SUBSCRIBER_PROVISIONINGCOMMANDFAILED_CODE";
    public static final String KEY_PROVISIONING_SERVICEINDEX_MISSING = "PROVISIONING_SERVICEINDEX_MISSING";
    public static final String KEY_UNABLE_TO_PARSE_PROVISIONING_COMMAND = "KEY_FAILED_TO_PARSE_PROVISIONING_COMMAND";
    public static final String KEY_NO_SUCH_PROVISIONING_TRAGET_EXISTS = "NO_SUCH_PROVISIONING_TRAGET_EXISTS";
    public static final String KEY_FAIL_TO_DELETE_PROVISIONING_TARGET_PARAMETER = "FAIL_TO_DELETE_PROVISIONING_TARGET_PARAMETER";
    public static final String KEY_NO_SERVICE_TRANSACTION_FOUND = "NO_SERVICE_TRANSACTION_FOUND";
    public static final String KEY_MANDATORY_PARAMETER_FOR_TARGET_MISSING = "MANDATORY_PARAMETER_FOR_TARGET_MISSING";
    public static final String KEY_TARGET_SYSTEM_NOT_AVAILABLE = "TARGET_SYSTEM_NOT_AVAILABLE";
    public static final String KEY_TARGET_SYSTEM_ERROR = "TARGET_SYSTEM_ERROR";
    public static final String KEY_FAILED_TO_ADD_DATAPASS = "FAILED_TO_ADD_DATAPASS";
    public static final String KEY_FAILED_TO_TERMINATE_SESSION = "FAILED_TO_TERMINATE_SESSION";
    public static final String KEY_SESSION_NOT_FOUND = "SESSION_NOT_FOUND";
    public static final String KEY_FAILED_TO_DROP_SESSION = "FAILED_TO_DROP_SESSION";
    public static final String KEY_RESOURCE_NOT_FOUND = "RESOURCE_NOT_FOUND";
    public static final String KEY_FAILED_TO_SET_SUBSCRIBER_DATA_LIMIT = "FAILED_TO_SET_SUBSCRIBER_DATA_LIMIT";
    public static final String KEY_FAILED_TO_UPDATE_PROVISIONINGLOG = "KEY_FAILED_TO_UPDATE_PROVISIONING_LOG";
    public static final String KEY_FAILED_TO_UPDATE_PROVISIONINGLOG_INVALID_TRANSACTIONID = "KEY_FAILED_TO_UPDATE_PROVISIONINGLOG_INVALID_TRANSACTIONID";
    public static final String KEY_FAILED_TO_UPDATE_PROVISIONINGLOG_INVALID_DATE_FORMATE = "KEY_FAILED_TO_UPDATE_PROVISIONINGLOG_INVALID_DATE_FORMATE";
    public static final String KEY_FAILED_TO_RETRY_PROVISIONING = "FAILED_TO_RETRY_PROVISIONING";
    public static final String KEY_FAILED_TO_CREATE_QUEUE = "FAILED_TO_CREATE_QUEUE";
    public static final String KEY_ERROR_CREATING_WEBHOOK = "ERROR_CREATING_WEBHOOK";
    public static final String KEY_ERROR_UPDATING_WEBHOOK = "ERROR_UPDATING_WEBHOOK";
    public static final String KEY_ERROR_DELETING_WEBHOOK = "ERROR_DELETING_WEBHOOK";
}
