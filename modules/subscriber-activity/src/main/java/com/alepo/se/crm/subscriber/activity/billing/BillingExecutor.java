package com.alepo.se.crm.subscriber.activity.billing;

import java.util.Date;

import org.json.JSONException;
import org.json.JSONObject;


/**
 * Provides the necessary methods for executing billing operations.
 *
 * This interface defines the contract for classes that will handle the logic for billing
 * calculations, invoice generation, and payment processing.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface BillingExecutor
{

    BillingResponse newUserBill(String subscriberId, String affiliateName, String promotionalDiscountIndex);


    BillingResponse renewUser(String subscriberId, String forceRenew);


    // method added to call billing for promotional offer product switch
    BillingResponse switchUserNewAccount(String subscriberId, String accountIndex, String affiliateName, String promotionIndex, Date dateStamp,
            String overagecharges);


    BillingResponse switchUserNewAccount(String subscriberId, String accountIndex, String affiliateName, Date dateStamp, String overagecharges);


    BillingResponse switchUserNowNewAccount(String subscriberId, String accountIndex, String affiliateName, Date dateStamp, String overagecharges,
            String promotionalDiscountIndex);


    BillingResponse newUserService(String subscriberId, String service, String servicesTransaction, String promotionalDiscountIndex,
            String optionSwitch);


    BillingResponse finalizeService(String subscriberId, String service, String serviceTransactionIndex, String optionSwitch);


    BillingResponse newUserBill_Autoapprove(String subscriberId);


    BillingResponse finalizeSubscriber(String subscriberId);


    BillingResponse generateInvoice(JSONObject billingData) throws JSONException;


    BillingResponse adHocBill(String userId, String chargeAmount, String billingFunctionCode, String billEndDate, String glCode, String remark);


    BillingResponse adHocBill(String userId, String chargeAmount, String billingFunctionCode, String billEndDate, String glCode, String remark,
            String eventId, String contractIndex);


    BillingResponse fetchAdvancePayments(String subscriberId);


    BillingResponse unfreezeSubscriber(String subscriberId, String freezepolicyindex, Date dateStamp);


    BillingResponse testUserBill(String testTargetName, String dateRange);


    BillingResponse blockSubscriberService(String subscriberId, String serviceTransactionIndex, String serviceOptionIndex);


    BillingResponse unblockSubscriberService(String subscriberId, String serviceTransactionIndex, String serviceOptionIndex);


    BillingResponse proformaBill(String subscriberId);


    BillingResponse proformaInvoice(String planName, String serviceOptions, String subscriberId, String eventId, String discountPolicyIndex,
            String serviceTransIndices, String items, String addressLine1, String city, String state, String zip, String country);


    BillingResponse proformaInvoice(String planName, String serviceOptions, String subscriberId, String eventId, String discountPolicyIndex,
            String serviceTransIndices, String items, Long contractIndex, String addressLine1, String city, String state, String zip, String country);


    BillingResponse cancelInvoice(String subscriberId, long subscriberIndex, String billIndex);


    BillingResponse regenerateInvoice(JSONObject billingData) throws JSONException;


    BillingResponse createInvoice(String subscriberId, String charge, String glCode, String remark);
}