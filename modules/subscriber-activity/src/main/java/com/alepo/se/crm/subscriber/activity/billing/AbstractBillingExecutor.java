package com.alepo.se.crm.subscriber.activity.billing;

import com.alepo.se.crm.subscriber.activity.billing.utils.BillUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.DateUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;


/**
 * Abstract class that provides a skeletal implementation of the BillingExecutor
 * interface. Classes extending this abstract class must implement the logic for executing
 * billing operations for subscribers.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public abstract class AbstractBillingExecutor implements BillingExecutor
{

    private String billLocation;
    /**
     * A static final list that contains the operations which are not related to user
     * billing. This list is used to filter out non-billing related tasks during the
     * execution of billing processes.
     *
     * @AIGeneratedComment.
     */
    public static final List<String> NOT_USER_BILL_OPERATION = new ArrayList<String>()
    {

        {
            add("testuserbill");
            add("proformainvoice");
        }
    };
    protected Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Adds company parameters to the existing array of parameters. If company information
     * cannot be retrieved, returns the original parameters unchanged.
     * 
     * @param existingParams The original array of parameters
     * @return A new array containing all original parameters plus company parameters, or
     *         original array if company info unavailable
     */
    protected String[] addCompanyParameters(String[] existingParams)
    {
        long companyId = CompanyThreadLocal.getCompanyId();
        if (companyId == 0)
        {
            logger.warn("Invalid company ID (0). Returning original parameters.");
            return existingParams;
        }
        String[] extendedParams = Arrays.copyOf(existingParams, existingParams.length + 1);
        extendedParams[existingParams.length] = "/x-company-id=" + companyId;
        return extendedParams;
    }


    /**
     * Constructor for the AbstractBillingExecutor class. Initializes the billing executor
     * with the specified location where billing records or logs should be stored or
     * retrieved from.
     *
     * @param billLocation The file system location or database reference for billing
     *            data.
     *
     * @AIGeneratedComment.
     */
    public AbstractBillingExecutor(String billLocation)
    {
        this.billLocation = billLocation;
    }


    /**
     * Abstract method to execute billing without refreshing any cached data. Implementing
     * classes must provide the logic to perform billing operations based on the current
     * state without reloading data from external sources.
     *
     * @param subscriberId The subscriber's unique identifier.
     * @param runParams An array of parameters that affect how the billing is run.
     * @return The billing response after executing the billing process.
     *
     * @AIGeneratedComment.
     */
    protected abstract BillingResponse executeBillingWithoutRefresh(String subscriberId, String[] runParams);


    /**
     * Executes the billing process for a subscriber with the specified parameters. This
     * method is the entry point for initiating the billing cycle for a user, using the
     * provided run parameters to guide the billing logic.
     *
     * @param subscriberId The subscriber's unique identifier.
     * @param runParams An array of parameters that affect how the billing is run.
     * @return The billing response after executing the billing process.
     *
     * @AIGeneratedComment.
     */
    public BillingResponse executeBilling(String subscriberId, String[] runParams)
    {
        BillingResponse executeBillingResponse = executeBillingWithoutRefresh(subscriberId, runParams);
        if (!NOT_USER_BILL_OPERATION.contains(runParams[1]))
        {
            BillUtil.refreshSubscriberObject(subscriberId);
        }
        return executeBillingResponse;
    }


    /**
     * Generates a new bill for a user with potential discounts applied. This method is
     * used when a new subscriber is added to the system or when a subscriber opts into a
     * new promotion.
     *
     * @param subscriberId The subscriber's unique identifier.
     * @param affiliateName The affiliate name associated with the subscriber.
     * @param promotionalDiscountIndex The index of the promotional discount to apply to
     *            the bill.
     * @return The billing response after generating the new user's bill.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse newUserBill(String subscriberId, String affiliateName, String promotionalDiscountIndex)
    {
        List<String> list = new ArrayList<String>();
        list.add(billLocation);
        list.add("newuser");
        list.add("/u=\"" + subscriberId + "\"");
        list.add("/Aff=" + affiliateName);
        if (StringUtils.isNotEmpty(promotionalDiscountIndex))
        {
            list.add("/DiscountPolicyIndex=" + promotionalDiscountIndex);
        }
        return executeBilling(subscriberId, addCompanyParameters(list.toArray(new String[list.size()])));
    }


    /**
     * Finalizes the billing process for a subscriber. This typically involves closing off
     * the billing period and preparing for the next cycle.
     *
     * @param subscriberId The subscriber's unique identifier.
     * @return The billing response indicating the success or failure of the finalization
     *         process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse finalizeSubscriber(String subscriberId)
    {
        String[] runParams = new String[3];
        runParams[0] = billLocation;
        runParams[1] = "finalizeuser";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Renews the billing cycle for a user based on the subscriber ID. The force renew
     * parameter dictates whether the renewal should be enforced regardless of the current
     * billing cycle state.
     *
     * @param subscriberId The subscriber's unique identifier.
     * @param forceRenew Determines whether the renewal should be forced ('true') or not
     *            ('false').
     * @return The billing response after attempting to renew the user's billing cycle.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse renewUser(String subscriberId, String forceRenew)
    {
        String[] runParams = new String[4];
        runParams[0] = billLocation;
        runParams[1] = "updateuser";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/ForceRenew=" + forceRenew + "";
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Switches the user to a new account with the given parameters and returns the
     * billing response. This method handles the logic for updating the subscriber's
     * account based on the provided account index, affiliate name, and promotion index.
     * It also considers any overage charges and applies them accordingly.
     *
     * @param subscriberId The subscriber's unique identifier.
     * @param accountIndex The index of the new account to switch to.
     * @param affiliateName The affiliate name associated with the new account.
     * @param promotionIndex The index of the promotion to apply.
     * @param dateStamp The date and time when the switch is to be executed.
     * @param overagecharges The charges to be applied for any overages.
     * @return The billing response after the account switch operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse switchUserNewAccount(String subscriberId, String accountIndex, String affiliateName, String promotionIndex, Date dateStamp,
            String overagecharges)
    {
        String[] runParams = new String[8];
        runParams[0] = billLocation;
        runParams[1] = "switchusernewaccount";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/Acct=" + accountIndex;
        runParams[4] = "/dt=" + DateUtil.getDate(dateStamp, "dd-MM-yy:HH:mm:ss", Locale.getDefault());
        runParams[5] = "/PromotionIndex=" + promotionIndex;
        runParams[6] = "/Aff=" + affiliateName;
        runParams[7] = "/overagecharges=" + overagecharges;
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Switches a user to a new account, including parameters for affiliate name and
     * overage charges. This method facilitates the transition of a subscriber's account,
     * allowing for the application of additional charges and affiliate tracking.
     *
     * @param subscriberId The unique identifier of the subscriber.
     * @param accountIndex The index of the new account to switch to.
     * @param affiliateName The name of the affiliate associated with the new account.
     * @param dateStamp The timestamp marking the switch operation.
     * @param overagecharges Any overage charges that need to be applied during the
     *            account switch.
     * @return A BillingResponse object summarizing the account switch process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse switchUserNewAccount(String subscriberId, String accountIndex, String affiliateName, Date dateStamp, String overagecharges)
    {
        String[] runParams = new String[7];
        runParams[0] = billLocation;
        runParams[1] = "switchusernewaccount";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/Acct=" + accountIndex;
        runParams[4] = "/dt=" + DateUtil.getDate(dateStamp, "dd-MM-yy:HH:mm:ss", Locale.getDefault());
        runParams[5] = "/Aff=" + affiliateName;
        runParams[6] = "/overagecharges=" + overagecharges;
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Immediately switches a user to a new account with additional parameters such as
     * affiliate name and promotional discounts. This method is used to handle account
     * transitions that need to occur instantly, typically involving a change in billing
     * or service provisions.
     *
     * @param subscriberId The unique identifier of the subscriber.
     * @param accountIndex The index of the new account to switch to.
     * @param affiliateName The name of the affiliate associated with the new account.
     * @param dateStamp The timestamp marking the switch operation.
     * @param overagecharges Any overage charges that need to be applied during the
     *            account switch.
     * @param promotionalDiscountIndex An index for any promotional discounts to apply
     *            during the switch.
     * @return A BillingResponse object detailing the success of the immediate account
     *         switch.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse switchUserNowNewAccount(String subscriberId, String accountIndex, String affiliateName, Date dateStamp,
            String overagecharges, String promotionalDiscountIndex)
    {
        List<String> list = new ArrayList<String>();
        list.add(billLocation);
        list.add("switchusernewaccount");
        list.add("/u=\"" + subscriberId + "\"");
        list.add("/Acct=" + accountIndex);
        list.add("/dt=" + DateUtil.getDate(dateStamp, "dd-MM-yy:HH:mm:ss", Locale.getDefault()));
        list.add("/Aff=" + affiliateName);
        list.add("/overagecharges=" + overagecharges);
        if (StringUtils.isNotEmpty(promotionalDiscountIndex))
        {
            list.add("/DiscountPolicyIndex=" + promotionalDiscountIndex);
        }
        return executeBilling(subscriberId, addCompanyParameters(list.toArray(new String[list.size()])));
    }


    /**
     * Initiates a new service for a subscriber, including options for cancellations,
     * purchases, and promotional discounts. This method handles the complex process of
     * starting a new service, taking into account existing services to be canceled, new
     * services to be purchased, and any applicable promotional discounts.
     *
     * @param subscriberId The unique identifier of the subscriber.
     * @param canSerXList A list of services to be canceled.
     * @param purSerXList A list of services to be purchased.
     * @param promotionalDiscountIndex An index for any promotional discounts to apply.
     * @param optionSwitch A switch to determine additional options or paths in the
     *            service initiation.
     * @return A BillingResponse object indicating the outcome of the new service
     *         initiation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse newUserService(String subscriberId, String canSerXList, String purSerXList, String promotionalDiscountIndex,
            String optionSwitch)
    {
        List<String> list = new ArrayList<String>();
        list.add(billLocation);
        list.add("newuserservice");
        list.add("/u=\"" + subscriberId + "\"");
        list.add("/CanSerXList=" + canSerXList + "\"");
        list.add("/PurSerXList=" + purSerXList + "\"");
        list.add("/OptionSwitch=" + optionSwitch + "\"");
        if (StringUtils.isNotEmpty(promotionalDiscountIndex))
        {
            list.add("/DiscountPolicyIndex=" + promotionalDiscountIndex);
        }
        return executeBilling(subscriberId, addCompanyParameters(list.toArray(new String[list.size()])));
    }


    /**
     * Finalizes a service for a subscriber, potentially altering the service based on the
     * provided options. This method is used to complete the provisioning of a service and
     * apply any final adjustments or options.
     *
     * @param subscriberId The unique identifier of the subscriber.
     * @param service The service to be finalized.
     * @param serviceTransactionIndex An index used to identify the specific transaction
     *            for the service.
     * @param optionSwitch A switch to determine additional options or paths in service
     *            finalization.
     * @return A BillingResponse object reflecting the results of the service
     *         finalization.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse finalizeService(String subscriberId, String service, String serviceTransactionIndex, String optionSwitch)
    {
        String[] runParams = new String[6];
        runParams[0] = billLocation;
        runParams[1] = "finalizeservice";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/Service=" + service;
        runParams[4] = "/SerivceList=" + serviceTransactionIndex;
        runParams[5] = "/OptionSwitch=" + optionSwitch;
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Automatically approves and generates a bill for a new user. This method is intended
     * for scenarios where immediate billing is required upon user creation, with an
     * automatic approval process in place.
     *
     * @param userId The unique identifier of the new user.
     * @return A BillingResponse object indicating the success of the billing and
     *         auto-approval process.
     *
     * @AIGeneratedComment.
     */
    // method added by shivsagar to pass the charge with userId
    public BillingResponse newUserBill_Autoapprove(String userId)
    {
        String[] runParams = new String[5];
        runParams[0] = billLocation;
        runParams[1] = "newuser";
        runParams[2] = "/u=\"" + userId + "\"";
        runParams[3] = "/Charge=" + "0.000000";
        runParams[4] = "/PerformBalanceCheck=" + "1";
        return executeBilling(userId, addCompanyParameters(runParams));
    }


    /**
     * Generates an invoice based on the provided billing data. This method processes the
     * billing data to create an invoice, which may include multiple billing items and
     * calculations.
     *
     * @param billingData A JSONObject containing the data necessary to generate the
     *            invoice.
     * @return A BillingResponse object with details of the generated invoice.
     * @throws JSONException If there is an error processing the billing data JSON.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse generateInvoice(JSONObject billingData) throws JSONException
    {
        String[] runParams = new String[3];
        runParams[0] = billLocation;
        runParams[1] = "generateinvoice";
        runParams[2] = "/data=" + billingData;
        String subscriberId = billingData.getString("userid");
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Generates an ad-hoc bill for a user without additional event or contract details.
     * This method is utilized for applying manual billing adjustments or one-time charges
     * to a user's account.
     *
     * @param userId The user's unique identifier.
     * @param charge The charge amount to be billed.
     * @param billingFunctionCode The billing function code associated with the charge.
     * @param billEndDate The end date for the billing period.
     * @param glCode The general ledger code for financial tracking.
     * @param remark Remarks or notes associated with the billing entry.
     * @return A BillingResponse object containing the outcome of the ad-hoc billing
     *         operation.
     *
     * @AIGeneratedComment.
     */
    public BillingResponse adHocBill(String userId, String charge, String billingFunctionCode, String billEndDate, String glCode, String remark)
    {
        String[] runParams = new String[8];
        runParams[0] = billLocation;
        runParams[1] = "adhocbill";
        runParams[2] = "/u=\"" + userId + "\"";
        runParams[3] = "/Charge=\"" + charge + "\"";
        runParams[4] = "/BillingFunctionCode=\"" + billingFunctionCode + "\"";
        runParams[5] = "/d=\"" + billEndDate + "\"";
        runParams[6] = "/GLCode=\"" + glCode + "\"";
        runParams[7] = "/Remark=\"" + remark + "\"";
        return executeBilling(userId, addCompanyParameters(runParams));
    }


    /**
     * Generates an ad-hoc bill for a user with additional details such as event ID and
     * contract index. This method allows for manual billing adjustments or one-time
     * charges to be applied to a user's account.
     *
     * @param userId The user's unique identifier.
     * @param charge The charge amount to be billed.
     * @param billingFunctionCode The billing function code associated with the charge.
     * @param billEndDate The end date for the billing period.
     * @param glCode The general ledger code for financial tracking.
     * @param remark Remarks or notes associated with the billing entry.
     * @param eventId An identifier for the event triggering the bill.
     * @param contractIndex The contract index related to the bill.
     * @return A BillingResponse object containing the outcome of the ad-hoc billing
     *         operation.
     *
     * @AIGeneratedComment.
     */
    public BillingResponse adHocBill(String userId, String charge, String billingFunctionCode, String billEndDate, String glCode, String remark,
            String eventId, String contractIndex)
    {
        String[] runParams = new String[10];
        runParams[0] = billLocation;
        runParams[1] = "adhocbill";
        runParams[2] = "/u=\"" + userId + "\"";
        runParams[3] = "/Charge=\"" + charge + "\"";
        runParams[4] = "/BillingFunctionCode=\"" + billingFunctionCode + "\"";
        runParams[5] = "/d=\"" + billEndDate + "\"";
        runParams[6] = "/GLCode=\"" + glCode + "\"";
        runParams[7] = "/Remark=\"" + remark + "\"";
        runParams[8] = "/eventId=\"" + eventId + "\"";
        runParams[9] = "/contractIndex=\"" + contractIndex + "\"";
        return executeBilling(userId, addCompanyParameters(runParams));
    }


    /**
     * Retrieves advance payment information for a given subscriber. This method is used
     * to fetch any advance payments that have been made by the subscriber, which may be
     * considered in the billing cycle.
     *
     * @param subscriberId The unique identifier of the subscriber whose advance payments
     *            are to be fetched.
     * @return A BillingResponse object containing the advance payment details.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse fetchAdvancePayments(String subscriberId)
    {
        String[] runParams = new String[3];
        runParams[0] = billLocation;
        runParams[1] = "fetchadvancepayments";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Simulates a billing process for a user by generating a bill based on a given test
     * target name and date range. The method is useful for testing and validation of
     * billing calculations without affecting live data.
     *
     * @param testTargetName The name of the test target for which the bill is to be
     *            simulated.
     * @param dateRange The range of dates for which the billing is to be simulated.
     * @return A BillingResponse object containing the results of the bill simulation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse testUserBill(String testTargetName, String dateRange)
    {
        String[] runParams = new String[4];
        runParams[0] = billLocation;
        runParams[1] = "testuserbill";
        runParams[2] = "/TestBillTargetName=\"" + testTargetName + "\"";
        runParams[3] = "/dr=\"" + dateRange + "\"";
        logger.info("runParams " + runParams[2] + " " + runParams[3]);
        return executeBilling(testTargetName, addCompanyParameters(runParams));
    }


    /**
     * Unfreezes a subscriber's account based on a specified freeze policy index and date
     * stamp.
     *
     * @param subscriberId The identifier of the subscriber whose account is to be
     *            unfrozen.
     * @param freezepolicyindex The index of the freeze policy to be reversed.
     * @param dateStamp The date and time at which the unfreeze action is to take effect.
     * @return A BillingResponse object indicating the success or failure of the unfreeze
     *         operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse unfreezeSubscriber(String subscriberId, String freezepolicyindex, Date dateStamp)
    {
        String[] runParams = new String[5];
        runParams[0] = billLocation;
        runParams[1] = "unfreezsubscriber";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/FreezPolicy=" + freezepolicyindex;
        runParams[4] = "/dt=" + DateUtil.getDate(dateStamp, "dd-MM-yy:HH:mm:ss", Locale.getDefault());
        logger.info("Freez policy index parameter in unfreezsubscriber billing call: " + runParams[3]);
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Blocks a service for a subscriber using the service transaction and option indices.
     *
     * @param subscriberId The identifier of the subscriber whose service is to be
     *            blocked.
     * @param serviceTransactionIndex The index of the service transaction to be blocked.
     * @param serviceOptionIndex The index of the service option associated with the
     *            transaction.
     * @return A BillingResponse object indicating the success or failure of the blocking
     *         operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse blockSubscriberService(String subscriberId, String serviceTransactionIndex, String serviceOptionIndex)
    {
        String[] runParams = new String[5];
        runParams[0] = billLocation;
        runParams[1] = "blocksubscriberservice";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/Service=\"" + serviceOptionIndex + "\"";
        runParams[4] = "/ServiceInstance=\"" + serviceTransactionIndex + "\"";
        logger.info("Block Subscriber Service called for serviceOptionIndex " + runParams[3]);
        logger.info("Block Subscriber Service called for service transaction " + runParams[4]);
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Unblocks a previously blocked service for a subscriber using the service
     * transaction and option indices.
     *
     * @param subscriberId The identifier of the subscriber whose service is to be
     *            unblocked.
     * @param serviceTransactionIndex The index of the service transaction to be
     *            unblocked.
     * @param serviceOptionIndex The index of the service option associated with the
     *            transaction.
     * @return A BillingResponse object indicating the success or failure of the
     *         unblocking operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse unblockSubscriberService(String subscriberId, String serviceTransactionIndex, String serviceOptionIndex)
    {
        String[] runParams = new String[5];
        runParams[0] = billLocation;
        runParams[1] = "unblocksubscriberservice";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/Service=\"" + serviceOptionIndex + "\"";
        runParams[4] = "/ServiceInstance=\"" + serviceTransactionIndex + "\"";
        logger.info("Unblock Subscriber Service called for serviceOptionIndex " + runParams[3]);
        logger.info("Unblock Subscriber Service called for service transaction " + runParams[4]);
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Generates a simple proforma bill for a subscriber based on their identifier.
     *
     * @param subscriberId The identifier of the subscriber for whom the proforma bill is
     *            generated.
     * @return A BillingResponse object representing the generated proforma bill.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse proformaBill(String subscriberId)
    {
        String[] runParams = new String[3];
        runParams[0] = billLocation;
        runParams[1] = "proformabill";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        logger.info("Proforma Bill called for subscriberId " + runParams[2]);
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Generates a proforma invoice without a contract index based on the provided plan
     * and service options.
     *
     * @param planName The name of the plan for which the proforma invoice is generated.
     * @param serviceOptions The service options associated with the plan.
     * @param subscriberId The identifier of the subscriber.
     * @param eventId The event ID triggering the invoice generation.
     * @param discountPolicyIndex The index of the discount policy to be applied.
     * @param serviceTransIndices The indices of the service transactions.
     * @param items The items to be included in the invoice.
     * @return A BillingResponse object representing the generated proforma invoice.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse proformaInvoice(String planName, String serviceOptions, String subscriberId, String eventId, String discountPolicyIndex,
            String serviceTransIndices, String items, String addressLine1, String city, String state, String zip, String country)
    {
        String[] runParams = new String[14];
        runParams[0] = billLocation;
        runParams[1] = "proformainvoice";
        runParams[2] = "/planname=\"" + planName + "\"";
        runParams[3] = "/serviceoptions=" + serviceOptions;
        runParams[4] = "/userid=" + subscriberId;
        runParams[5] = "/eventid=" + eventId;
        runParams[6] = "/DiscountPolicyIndex=" + discountPolicyIndex;
        runParams[7] = "/ServiceTransIndices=" + serviceTransIndices;
        runParams[8] = "/items=" + items;
        runParams[9] = "/Address1=" + addressLine1;
        runParams[10] = "/City=" + city;
        runParams[11] = "/State=" + state;
        runParams[12] = "/Zip=" + zip;
        runParams[13] = "/Country=" + country;
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Generates a proforma invoice with detailed options and a contract index.
     *
     * @param planName The name of the plan for which the proforma invoice is generated.
     * @param serviceOptions The service options associated with the plan.
     * @param subscriberId The identifier of the subscriber.
     * @param eventId The event ID triggering the invoice generation.
     * @param discountPolicyIndex The index of the discount policy to be applied.
     * @param serviceTransIndices The indices of the service transactions.
     * @param items The items to be included in the invoice.
     * @param contractIndex The index of the contract associated with the invoice.
     * @return A BillingResponse object representing the generated proforma invoice.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse proformaInvoice(String planName, String serviceOptions, String subscriberId, String eventId, String discountPolicyIndex,
            String serviceTransIndices, String items, Long contractIndex, String addressLine1, String city, String state, String zip, String country)
    {
        String[] runParams = new String[15];
        runParams[0] = billLocation;
        runParams[1] = "proformainvoice";
        runParams[2] = "/planname=\"" + planName + "\"";
        runParams[3] = "/serviceoptions=" + serviceOptions;
        runParams[4] = "/userid=" + subscriberId;
        runParams[5] = "/eventid=" + eventId;
        runParams[6] = "/DiscountPolicyIndex=" + discountPolicyIndex;
        runParams[7] = "/ServiceTransIndices=" + serviceTransIndices;
        runParams[8] = "/items=" + items;
        runParams[9] = "/ContractIndex=" + contractIndex;
        runParams[10] = "/Address1=" + addressLine1;
        runParams[11] = "/City=" + city;
        runParams[12] = "/State=" + state;
        runParams[13] = "/Zip=" + zip;
        runParams[14] = "/Country=" + country;
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Cancels an invoice for a given subscriber using the subscriber's index and the
     * invoice's index.
     *
     * @param subscriberId The identifier of the subscriber whose invoice is to be
     *            cancelled.
     * @param subscriberIndex The index of the subscriber in the system.
     * @param billIndex The index of the invoice to be cancelled.
     * @return A BillingResponse object indicating the success or failure of the invoice
     *         cancellation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse cancelInvoice(String subscriberId, long subscriberIndex, String billIndex)
    {
        String[] runParams = new String[5];
        runParams[0] = billLocation;
        runParams[1] = "cancelinvoice";
        runParams[2] = "/userid=" + subscriberId;
        runParams[3] = "/userindex=" + subscriberIndex;
        runParams[4] = "/billindex=" + billIndex;
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Regenerates an invoice based on the provided billing data.
     *
     * @param billingData The JSON object containing billing data required to regenerate
     *            the invoice.
     * @return A BillingResponse object indicating the success or failure of the invoice
     *         regeneration.
     * @throws JSONException If there is an error processing the JSON billing data.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse regenerateInvoice(JSONObject billingData) throws JSONException
    {
        String[] runParams = new String[3];
        runParams[0] = billLocation;
        runParams[1] = "regenerateinvoice";
        runParams[2] = "/data=" + billingData;
        String subscriberId = billingData.getString("userid");
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Creates an invoice for a subscriber with the specified charge, general ledger (GL)
     * code, and remark.
     *
     * @param subscriberId The identifier of the subscriber for whom the invoice is
     *            created.
     * @param charge The charge amount to be invoiced.
     * @param glCode The general ledger code associated with the charge.
     * @param remark Any additional remarks or notes to be included in the invoice.
     * @return A BillingResponse object containing the outcome of the invoice creation
     *         process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public BillingResponse createInvoice(String subscriberId, String charge, String glCode, String remark)
    {
        String[] runParams = new String[6];
        runParams[0] = billLocation;
        runParams[1] = "generateinvoice";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/Charge=\"" + charge + "\"";
        runParams[4] = "/GLCode=\"" + glCode + "\"";
        runParams[5] = "/Remark=\"" + remark + "\"";
        return executeBilling(subscriberId, addCompanyParameters(runParams));
    }


    /**
     * Parses the status string from a response and returns a map of key-value pairs.
     *
     * @param returnmessage The status string to be parsed.
     * @return A map containing key-value pairs extracted from the status string.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> parseResponseFromStatusString(String returnmessage)
    {
        return Collections.emptyMap();
    }
}
