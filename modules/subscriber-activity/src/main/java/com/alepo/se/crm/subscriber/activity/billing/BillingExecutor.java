/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.billing;

import java.util.Date;

import org.json.JSONException;
import org.json.JSONObject;


/**
 * This is the interface for BillingExecutor. The interface executes the submitted billing
 * tasks and returns its result.
 */
public interface BillingExecutor
{

    /**
     * Gets the new user bill.
     *
     * @param subscriberId the subscriber id
     * @param affiliateName the affiliate name
     * @return the billing response
     */
    BillingResponse newUserBill(String subscriberId, String affiliateName, String promotionalDiscountIndex);


    /**
     * Renews the user.
     *
     * @param subscriberId the subscriber id
     * @param forceRenew the force renew
     * @return the billing response
     */
    BillingResponse renewUser(String subscriberId, String forceRenew);


    /**
     * Switches the new account of the user.
     *
     * @param subscriberId the subscriber id
     * @param accountIndex the account index
     * @param affiliateName the affiliate name
     * @param promotionIndex the promotion index
     * @param dateStamp the date stamp
     * @param overagecharges the overagecharges
     * @return the billing response
     */
    // method added to call billing for promotional offer product switch
    BillingResponse switchUserNewAccount(String subscriberId, String accountIndex, String affiliateName, String promotionIndex, Date dateStamp,
            String overagecharges);


    /**
     * Switches the new account of the user.
     *
     * @param subscriberId the subscriber id
     * @param accountIndex the account index
     * @param affiliateName the affiliate name
     * @param dateStamp the date stamp
     * @param overagecharges the overagecharges
     * @return the billing response
     */
    BillingResponse switchUserNewAccount(String subscriberId, String accountIndex, String affiliateName, Date dateStamp, String overagecharges);


    /**
     * @param subscriberId
     * @param accountIndex
     * @param affiliateName
     * @param dateStamp
     * @param overagecharges
     * @param promotionalDiscountIndex
     * @return switches the user
     */
    BillingResponse switchUserNowNewAccount(String subscriberId, String accountIndex, String affiliateName, Date dateStamp, String overagecharges,
            String promotionalDiscountIndex);


    /**
     * Gets the new user service.
     *
     * @param subscriberId the subscriber id
     * @param service the service
     * @param servicesTransaction the services transaction
     * @return the billing response
     */
    BillingResponse newUserService(String subscriberId, String service, String servicesTransaction, String promotionalDiscountIndex,
            String optionSwitch);


    /**
     * Finalizes the service.
     *
     * @param subscriberId the subscriber id
     * @param service the service
     * @param serviceTransactionIndex the service transaction index
     * @return the billing response
     */
    BillingResponse finalizeService(String subscriberId, String service, String serviceTransactionIndex, String optionSwitch);


    /**
     * Gets the new auto approved user bill.
     *
     * @param subscriberId the subscriber id
     * @return the billing response
     */
    BillingResponse newUserBill_Autoapprove(String subscriberId);


    /**
     * Finalizes the subscriber.
     *
     * @param subscriberId the subscriber id
     * @return the billing response
     */
    BillingResponse finalizeSubscriber(String subscriberId);


    /**
     * Generate the invoice as per the given values.
     * 
     * @throws JSONException
     *
     */
    BillingResponse generateInvoice(JSONObject billingData) throws JSONException;


    /**
     * Activation fees should be charged in advance even if billing cycle is postpaid.
     *
     * @param userId the user id
     * @param chargetype the chargetype
     * @param chargeamount the charge amount
     * @param biling function code the billing function code
     * @param billing type the billing type
     * @param bill end date the bill end date
     * @param glCode the gl code
     */
    BillingResponse adHocBill(String userId, String chargeAmount, String billingFunctionCode, String billEndDate, String glCode, String remark);


    BillingResponse adHocBill(String userId, String chargeAmount, String billingFunctionCode, String billEndDate, String glCode, String remark,
            String eventId, String contractIndex);


    /**
     * Fetch Advance payments API that will return response string like cycle=<no of
     * cycle>:proratecoeff=<proration coefficient>:periodfee=<sum of auto renewable
     * services recurring fee>:discount=<total discount>:tax=<total tax>
     * 
     * @param subscriberId
     * @return
     */
    BillingResponse fetchAdvancePayments(String subscriberId);


    /**
     * This method is used to call unfreezeSubscriber API
     *
     * @param subscriberId the subscriber id
     * @param freezpolicyindex the freeze account policy index
     * @param dateStamp the date stamp
     */
    BillingResponse unfreezeSubscriber(String subscriberId, String freezepolicyindex, Date dateStamp);


    BillingResponse testUserBill(String testTargetName, String dateRange);


    BillingResponse blockSubscriberService(String subscriberId, String serviceTransactionIndex, String serviceOptionIndex);


    BillingResponse unblockSubscriberService(String subscriberId, String serviceTransactionIndex, String serviceOptionIndex);


    /**
     * Proforma Invoice
     */
    BillingResponse proformaBill(String subscriberId);


    /**
     * Proforma Invoice New from PlanName & ServiceOptions
     */
    BillingResponse proformaInvoice(String planName, String serviceOptions, String subscriberId, String eventId, String discountPolicyIndex,
            String serviceTransIndices, String items);


    BillingResponse proformaInvoice(String planName, String serviceOptions, String subscriberId, String eventId, String discountPolicyIndex,
            String serviceTransIndices, String items, Long contractIndex);


    /**
     * Cancel the invoice ase per the billindex & subscriberId
     */
    BillingResponse cancelInvoice(String subscriberId, long subscriberIndex, String billIndex);


    /**
     * generate the invoice as per the value passed in the request
     * 
     * @throws JSONException
     */
    BillingResponse regenerateInvoice(JSONObject billingData) throws JSONException;


    /**
     * Creates the invoice.
     *
     * @param subscriberId the subscriber id
     * @param charge the charge
     * @param glCode the gl code
     * @param remark the remark
     * @return the billing response
     */
    BillingResponse createInvoice(String subscriberId, String charge, String glCode, String remark);
}