package com.alepo.se.crm.pc.constants;

import com.alepo.se.utils.constants.BasicErrorCodes;


/**
 * Defines a set of error keys specific to the product catalog module. This interface
 * extends BasicErrorCodes to include more fine-grained error information that can be used
 * when dealing with product catalog operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface ProductCatalogErrorKeys extends BasicErrorCodes
{

    public static final String KEY_FAIED_ADD_SERVICE_TAG = "ADD_TAG_FAIL";
    public static final String KEY_FAIED_UPDATE_SERVICE_TAG = "UPDATE_TAG_FAIL";
    public static final String KEY_GIFT_POLICY_PLAN_ALREADY_USED = "GIFT_POLICY_PLAN_ALREADY_USED";
    public static final String KEY_FAIED_ADD_SERVICEOPATON_BANK = "ADD_BANK_FAIL";
    public static final String KEY_FAIED_ADD_REDEEMPTION_BANK = "ADD_REDEEMPTION_BANK_FAIL";
    public static final String KEY_NO_SUCH_REDEEMPTION_OFFER = "NO_SUCH_REDEEMPTION_OFFER_FAIL";
    public static final String KEY_FAIED_ADD_SERVICE_ASSOCIATION = "FAIED_ADD_SERVICE_ASSOCIATION";
    public static final String KEY_DUPLIATE_DISCOUNT_TYPE = "DUPLICATE_DISCOUNT_TYPE";
    public static final String KEY_DISCOUNT_POLICY_NOT_DELETE = "DISCOUNT_NOT_DELETED";
    public static final String KEY_PLAN_NOT_DELETE = "PLAN_NOT_DELETED";
    public static final String KEY_SERVICEOPTION_NOT_DELETE = "SERVICEOPTION_NOT_DELETED";
    public static final String KEY_SERVICE_NOT_DELETED = "SERVICE_NOT_DELETED";
    public static final String KEY_TAX_POLICY_ASSOCIATED = "TAX_POLICY_ASSOCIATED";
    public static final String KEY_NO_TAX_TYPE_EXIST = "NO_TAX_TYPE_EXIST";
    public static final String KEY_DUPLICATE_PARAMETER_NMAE = "DUPLICATE_PARAMETER_NMAE";
    public static final String KEY_DUPLICATE_DISPLAY_ORDER = "DUPLICATE_DISPLAY_ORDER";
    public static final String KEY_PARAMETER_NOT_DELETED = "PARAMETER_NOT_DELETED";
    public static final String KEY_BILLING_POLICY_ASSOCIATED_WITH_PLAN = "BILLING_POLICY_ASSOCIATED_WITH_PLAN";
    public static final String KEY_FAIL_TO_ASSOCIATE_PLAN = "FAIL_TO_ASSOCIATE_PLAN";
    public static final String KEY_FAIL_TO_ASSOCIATE_SERVICE_OPTION = "FAIL_TO_ASSOCIATE_SERVICE_OPTION";
    public static final String KEY_INCORRECT_BANK_VALUES = "INCORRECT_BANK_VALUES";
    public static final String KEY_INVALID_REQUIRED_TOKENS = "INVALID_REQUIRED_TOKENS";
    public static final String KEY_NOT_ALLOWED_TO_PURCHASE = "NOT_ALLOWED_TO_PURCHASE";
    public static final String KEY_PURCHASE_COUNT_VALIDATION_ERROR = "PURCHASE_COUNT_VALIDATION_ERROR";
    public static final String KEY_PURCHASE_COUNT_QUERY_FAILED = "PURCHASE_COUNT_QUERY_FAILED";
    public static final String KEY_AVAILABLE_CHECK_QUERY_FAILED = "AVAILABLE_CHECK_QUERY_FAILED";
    public static final String KEY_SERVICE_OPTION_NOT_AVAILABLE = "SERVICE_OPTION_NOT_AVAILABLE";
    public static final String KEY_INACTIVE_PLAN = "INACTIVE_PLAN";
    public static final String KEY_PLAN_IS_NOT_ALIVALABLE_TO_USE = "PLAN_IS_NOT_ALIVALABLE_TO_USE";
    public static final String KEY_PLAN_IS_NOT_ALLOWED_ON_THIS_DAY = "PLAN_IS_NOT_ALLOWED_ON_THIS_DAY";
    public static final String KEY_INACTIVE_SERVICEOPTION = "INACTIVE_SERVICEOPTION";
    public static final String KEY_SERVICEOPTION_IS_NOT_ALIVALABLE_TO_USE = "SERVICEOPTION_IS_NOT_ALIVALABLE_TO_USE";
    public static final String KEY_BILLING_POLICY_NOT_ALLOWED_UPADTE_ASSOCIATED_SUBSCRIBER = "BILLING_POLICY_NOT_ALLOWED_UPADTE_ASSOCIATED_SUBSCRIBER";
    public static final String KEY_SERVICE_OPTION_NOT_ASSOCIATED_WITH_PLAN = "SERVICE_OPTION_NOT_ASSOCIATED_WITH_PLAN";
    public static final String KEY_UNABLE_TO_CONVERT_SERVICE_TYPE_VALUE_IN_JSON = "UNABLE_TO_CONVERT_SERVICE_TYPE_VALUE_IN_JSON";
    public static final String KEY_FAIL_TO_CLONE_SERVICE_OPTION = "FAIL_TO_CLONE_SERVICE_OPTION";
    public static final String KEY_SERVICE_OPTION_ALREADY_EXIST = "SERVICE_OPTION_ALREADY_EXIST";
    public static final String KEY_FAIL_TO_CLONE_PLAN = "FAIL_TO_CLONE_PLAN";
    public static final String KEY_FAIL_TO_ADD_SERVICE_OPATON_CONTRACT_FEES = "FAIL_TO_ADD_SERVICE_OPATON_CONTRACT_FEES";
    public static final String KEY_FAIL_TO_ADD_SERVICE_OPATON_FEES = "FAIL_TO_ADD_SERVICE_OPATON_FEES";
    public static final String KEY_FAIL_ASSOCIATE_CONTRACT_WITH_PLAN = "FAIL_ASSOCIATE_CONTRACT_WITH_PLAN";
    public static final String KEY_PLAN_NAME_ALREADY_EXIST = "PLAN_NAME_ALREADY_EXIST";
    public static final String KEY_FAILED_TO_GET_PARAMETERS = "FAILED_TO_GET_PARAMETERS";
    public static final String KEY_SUBSCRIPTION_IDENTIFIER_PARAMETER_NOT_FOUND = "SUBSCRIPTION_IDENTIFIER_PARAMETER_NOT_FOUND";
    public static final String KEY_BILLING_POLICY_IS_WITHDRAWAN = "BILLING_POLICY_IS_WITHDRAWAN";
    public static final String KEY_TAX_DESCRIPTION_NOT_UNIQUE = "TAX_DESCRIPTION_NOT_UNIQUE";
    public static final String KEY_CANNOT_DELETE_ROLLOVERPOLICY = "CANNOT_DELETE_ROLLOVERPOLICY";
    public static final String KEY_DUPLICATE_ROLLOVER_POLICY_NAME = "DUPLICATE_ROLLOVER_POLICY_NAME";
    public static final String KEY_FAILED_TO_ASSOCIATE_DISCOUNT_POLICY = "FAILED_TO_ASSOCIATE_DISCOUNT_POLICY";
    public static final String KEY_BILLING_POLICY_NOT_NULL = "BILLING_POLICY_NOT_NULL";
    public static final String KEY_FAILED_TO_GET_BILLING_POLICY = "FAILED_TO_GET_BILLING_POLICY";
    public static final String KEY_CANNOT_REMOVE_CITY_ACTIVE_SUBSCRIBERS = "CANNOT_REMOVE_CITY_ACTIVE_SUBSCRIBERS";
    public static final String KEY_FAILED_TO_VALIDATE_CITY_REMOVAL = "FAILED_TO_VALIDATE_CITY_REMOVAL";
    public static final String KEY_PLAN_RULE_EVALUATION_FAILED = "PLAN_RULE_EVALUATION_FAILED";
}
