/*
 * Alepo Copyright
 */
package com.alepo.se.crm.billing.constants;

import com.alepo.se.utils.constants.BasicErrorCodes;


/**
 * The class BillingErrorKeys provides information on error messages with a specified
 * detail.
 */
public interface BillingErrorKeys extends BasicErrorCodes
{

    /** The Constant KEY_INVALID_INVOICE_NO. */
    public static final String KEY_INVALID_INVOICE_NO = "INVALID_INVOICE_NO";
    /** The Constant KEY_FAILED_TO_FETCH_PROVISIONING_TRANSACTION. */
    public static final String KEY_FAILED_TO_FETCH_PROVISIONING_TRANSACTION = "FAILED_TO_FETCH_PROVISIONING_TRANSACTION";
    /** The Constant KEY_NO_EXCHANGERATES_DEFINED. */
    public static final String KEY_NO_EXCHANGERATES_DEFINED = "NO_EXCHANGERATES_DEFINED";
    /** The Constant KEY_PAYMENT_ALREADY_DONE_AGAINST_INVOICE. */
    public static final String KEY_PAYMENT_ALREADY_DONE_AGAINST_INVOICE = "PAYMENT_ALREADY_DONE_AGAINST_INVOICE";
    public static final String KEY_PASS_ONLY_AMOUNT_OR_INVOICENUMBER = "PASS_ONLY_AMOUNT_OR_INVOICENUMBER";
    public static final String KEY_SUBSCRIBER_HAS_OUTSTANDING_INVOCIES = "SUBSCRIBER_HAS_OUTSTANDING_INVOCIES";
    public static final String KEY_PAYMENT_AGAINST_CANCEL_INVOICE = "PAYMENT_AGAINST_CANCEL_INVOICE";
    public static final String KEY_NO_BILL_EXISTS_FOR_BILL_INDEX = "NO_BILL_EXISTS_FOR_BILL_INDEX";
}
