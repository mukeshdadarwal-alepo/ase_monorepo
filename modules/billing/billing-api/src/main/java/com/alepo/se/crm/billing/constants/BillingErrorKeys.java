package com.alepo.se.crm.billing.constants;

import com.alepo.se.utils.constants.BasicErrorCodes;


/**
 * Defines a set of error keys specific to billing operations.
 *
 * This interface extends BasicErrorCodes to include error codes related to billing
 * processes. It provides a centralized definition of error codes that are used across
 * various components of the billing system to maintain consistency and readability in
 * error handling.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface BillingErrorKeys extends BasicErrorCodes
{

    public static final String KEY_INVALID_INVOICE_NO = "INVALID_INVOICE_NO";
    public static final String KEY_FAILED_TO_FETCH_PROVISIONING_TRANSACTION = "FAILED_TO_FETCH_PROVISIONING_TRANSACTION";
    public static final String KEY_NO_EXCHANGERATES_DEFINED = "NO_EXCHANGERATES_DEFINED";
    public static final String KEY_PAYMENT_ALREADY_DONE_AGAINST_INVOICE = "PAYMENT_ALREADY_DONE_AGAINST_INVOICE";
    public static final String KEY_PASS_ONLY_AMOUNT_OR_INVOICENUMBER = "PASS_ONLY_AMOUNT_OR_INVOICENUMBER";
    public static final String KEY_SUBSCRIBER_HAS_OUTSTANDING_INVOCIES = "SUBSCRIBER_HAS_OUTSTANDING_INVOCIES";
    public static final String KEY_PAYMENT_AGAINST_CANCEL_INVOICE = "PAYMENT_AGAINST_CANCEL_INVOICE";
    public static final String KEY_PAYMENT_ALREADY_REVERSED_AGAINST_PAYMENTNO = "PAYMENT_ALREADY_REVERSED_AGAINST_PAYMENTNO";
    public static final String KEY_PAYMENT_REVERSED_AGAINST_PAYMENTNO = "PAYMENT_REVERSED_AGAINST_PAYMENTNO";
    public static final String KEY_INVALID_PAYMENTNO = "INVALID_PAYMENTNO";
    public static final String KEY_NO_BILL_EXISTS_FOR_BILL_INDEX = "NO_BILL_EXISTS_FOR_BILL_INDEX";
    public static final String KEY_PAYMENT_REVERSE_AGAINST_INVALID_PAYMENT_METHOD = "PAYMENT_REVERSE_AGAINST_INVALID_PAYMENT_METHOD";
    public static final String KEY_PAYMENT_REVERSAL_DAILY_COUNT_LIMIT = "PAYMENT_REVERSAL_DAILY_COUNT_LIMIT";
    public static final String KEY_PAYMENT_REVERSAL_DAILY_AMOUNT_LIMIT = "PAYMENT_REVERSAL_DAILY_AMOUNT_LIMIT";
    public static final String KEY_PAYMENT_REVERSAL_PER_TRANSACTION_LIMIT = "PAYMENT_REVERSAL_PER_TRANSACTION_LIMIT";
    public static final String KEY_PAYMENT_REVERSAL_TIME_WINDOW_RESTRICTION = "PAYMENT_REVERSAL_TIME_WINDOW_RESTRICTION";

}
