/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.porcessor.billing;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.billing.BillingExecutor;
import com.alepo.se.crm.subscriber.activity.billing.BillingExecutorFactory;
import com.alepo.se.crm.subscriber.activity.billing.BillingResponse;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.Subscriber;


// TODO: Auto-generated Javadoc
/**
 * The class BillingExecutionFactory allows to create and perform the operations related
 * to billing.
 */
public final class BillingExecutionFactory
{

    /** The Constant NEW_USER_COMMAND. */
    public static final String NEW_USER_COMMAND = "newuser";
    /** The Constant RENEW_USER_COMMAND. */
    public static final String RENEW_USER_COMMAND = "renewUser";
    /** The Constant SWITCH_USER_PROMOTION. */
    public static final String SWITCH_USER_PROMOTION = "switchPromotional";
    /** The Constant SWITCH_USER. */
    public static final String SWITCH_USER = "switch";
    /** The Constant PURCHASE_SERVICE. */
    public static final String PURCHASE_SERVICE = "purchaseService";
    /** The Constant FINALIZE_SERVICE. */
    public static final String FINALIZE_SERVICE = "finalizeService";
    /** The Constant FINALIZE_SUBSCRIBER. */
    public static final String FINALIZE_SUBSCRIBER = "finalizeSubscriber";
    /** The Constant APPROVE_SUBSCRIBER. */
    public static final String APPROVE_SUBSCRIBER = "newUserBill_Autoapprove";
    /** The Constant GENERATE_INVOICE. */
    public static final String GENERATE_INVOICE = "generateinvoice";
    /** The Constant ADHOCBILL. */
    public static final String ADHOCBILL = "adHocBill";
    /** The Constant Advance Payment. */
    public static final String FETCH_ADVANCE_PAYMENTS = "fetchadvancepayments";
    /** The Constant TEST USER BILL */
    public static final String TEST_USER_BILL = "testuserbill";
    /** The Constant UNFREEZ SUBSCRIBER */
    public static final String UNFREEZE_SUBSCRIBER = "unfreezsubscriber";
    /** The instance. */
    private static BillingExecutionFactory instance;
    /** The listener map. */
    private Map<String, List<BillingCommandListners>> listenerMap;
    /** The logger_. */
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    /** The Constant BLOCK SUBSCRIBER SERVICE */
    public static final String BLOCK_SUBSCRIBER_SERVICE = "blocksubscriberservice";
    /** The Constant UNBLOCK SUBSCRIBER SERVICE */
    public static final String UNBLOCK_SUBSCRIBER_SERVICE = "unblocksubscriberservice";
    /** The Constant PROFORMA BILL */
    public static final String PROFORMA_BILL = "proformabill";
    /** The Constant PROFORMA INVOICE */
    public static final String PROFORMA_INVOICE = "proformainvoice";
    /** The Constant for Cancel Invoice */
    public static final String CANCEL_INVOICE = "cancelinvoice";
    /** The Constant for Regenerate Invoice */
    public static final String REGENERATE_INVOICE = "regenerateinvoice";
    /** The Constant for create Invoice */
    public static final String CREATE_INVOICE = "createInvoice";
    private final static Log logger = LogFactoryUtil.getLog(BillingExecutionFactory.class);


    /**
     * Instantiates a new billing execution factory.
     *
     * @param listenerMap the listener map
     */
    private BillingExecutionFactory(Map<String, List<BillingCommandListners>> listenerMap)
    {
        this.listenerMap = listenerMap;
        BillingExecutionFactory.setInstance(this);
    }


    /**
     * Executes billing.
     *
     * @param command the command
     * @param ctx the ctx
     * @return the billing response
     * @throws AlepoCustomException the alepo custom exception
     * @throws SystemException
     * @throws NoSuchSubscriberException
     * @throws ParseException
     */
    public BillingResponse executeBilling(String command, DelegateContext ctx)
            throws AlepoCustomException, NoSuchSubscriberException, SystemException, ParseException, JSONException, PortalException
    {
        BillingExecutor executor = BillingExecutorFactory.getBillingExecutor();
        BillingResponse billingExecutionStatus = null;
        Subscriber subscriber = null;
        SubscriberState subscriberState = null;
        String subscriberId = null;
        String promotionalDiscountIndex = null;
        if (ctx.containsKey("promotionalDiscountIndex"))
        {
            promotionalDiscountIndex = ctx.getStringValue("promotionalDiscountIndex");
        }
        if (!TEST_USER_BILL.equalsIgnoreCase(command) && !PROFORMA_INVOICE.equalsIgnoreCase(command))
        {
            validateKey(ctx, "subscriberId");
            subscriberId = (String) ctx.getValue("subscriberId");
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            logger_.debug("Subscriber object before billing call : \n" + subscriber);
            logger_.debug("ctx : \n" + ctx.getKeyparamMapForLog());
            subscriberState = subscriber.getState();
        }
        if (NEW_USER_COMMAND.equalsIgnoreCase(command))
        {
            String affiliateName = GetterUtil.getString((String) ctx.getValue("affiliateName"));
            if (subscriberState == SubscriberState.UNAPPROVED || subscriberState == SubscriberState.NOT_STARTED)
            {
                logger_.info("Skiping billing call for user state " + subscriberState);
                return new BillingResponse(0, "SKIPING_BILLING_CALL", null);
            }
            else
            {
                billingExecutionStatus = executor.newUserBill(subscriberId, affiliateName, promotionalDiscountIndex);
            }
        }
        else if (RENEW_USER_COMMAND.equalsIgnoreCase(command))
        {
            billingExecutionStatus = executor.renewUser(subscriberId, String.valueOf(GetterUtil.getInteger((String) ctx.getValue("forceRenew"))));
        }
        else if (SWITCH_USER_PROMOTION.equalsIgnoreCase(command) || SWITCH_USER.equalsIgnoreCase(command))
        {
            String accountIndex = GetterUtil.getString((String) ctx.getValue("accountIndex"));
            String affiliateName = GetterUtil.getString((String) ctx.getValue("affiliateName"));
            Date dateStamp = ctx.getDateStamp();
            String overagecharges = GetterUtil.getString((String) ctx.getValue("overagecharges"));
            if (SWITCH_USER_PROMOTION.equalsIgnoreCase(command))
            {
                String promotionIndex = GetterUtil.getString((String) ctx.getValue("promotionIndex"));
                billingExecutionStatus = executor.switchUserNewAccount(subscriberId, accountIndex, affiliateName, promotionIndex, dateStamp,
                        overagecharges);
            }
            else
            {
                billingExecutionStatus = executor.switchUserNowNewAccount(subscriberId, accountIndex, affiliateName, dateStamp, overagecharges,
                        promotionalDiscountIndex);
            }
        }
        else if (PURCHASE_SERVICE.equalsIgnoreCase(command) || FINALIZE_SERVICE.equalsIgnoreCase(command))
        {
            String service = GetterUtil.getString((String) ctx.getValue("serviceIndex"));
            String servicesTransaction = GetterUtil.getString((String) ctx.getValue("servicesTransactionIndex"));
            logger_.debug(" Command : " + command + " service :" + service + " servicesTransaction :" + servicesTransaction);
            if (PURCHASE_SERVICE.equalsIgnoreCase(command))
            {
                String purSerXList = GetterUtil.getString((String) ctx.getValue("servicesTransactionIndex"));
                String canSerXList = GetterUtil.getString((String) ctx.getValue("canceledServicesTransactionIndex"));
                billingExecutionStatus = executor.newUserService(subscriberId, canSerXList, purSerXList, promotionalDiscountIndex);
            }
            else
            {
                billingExecutionStatus = executor.finalizeService(subscriberId, service, servicesTransaction);
            }
        }
        else if (APPROVE_SUBSCRIBER.equalsIgnoreCase(command))
        {
            if (subscriberState == SubscriberState.NOT_STARTED)
            {
                logger_.info("Skiping billing call for user state " + subscriberState);
                return new BillingResponse(0, "SKIPING_BILLING_CALL", null);
            }
            else
            {
                billingExecutionStatus = executor.newUserBill_Autoapprove(subscriberId);
            }
        }
        else if (FINALIZE_SUBSCRIBER.equalsIgnoreCase(command))
        {
            billingExecutionStatus = executor.finalizeSubscriber(subscriberId);
        }
        else if (GENERATE_INVOICE.equalsIgnoreCase(command))
        {
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            if (subscriber.isPrepaid())
            {
                logger_.info("Billing call skipped for prepaid subscriber.");
                throw new AlepoCustomException(ctx.getOperationCode(), "API is restricted for prepaid users");
            }
            else
            {
                JSONObject reqData = new JSONObject(ctx.getStringValue("invoiceData"));
                reqData.put("userid", subscriberId);
                reqData.put("userindex", subscriber.getSubscriberIndex());
                billingExecutionStatus = executor.generateInvoice(reqData);
            }
        }
        else if (ADHOCBILL.equalsIgnoreCase(command))
        {
            if (ctx.containsKey("ADHOCBILL"))
            {
                logger_.info("AdHocBill call for subscriber : " + subscriber.getSubscriberIndex());
                if (ctx.getStringValue("eventId").equalsIgnoreCase("CONTRACT_TERMINATE")
                        || ctx.getStringValue("eventId").equalsIgnoreCase("CONTRACT_PURCHASE"))
                {
                    billingExecutionStatus = executor.adHocBill(subscriberId, ctx.getStringValue("ChargeAmount"),
                            ctx.getStringValue("billingFunctionCode"), ctx.getStringValue("billEndDate"), ctx.getStringValue("GLCode"),
                            ctx.getStringValue("Remark"), ctx.getStringValue("eventId"), ctx.getStringValue("contractIndex"));
                }
                else
                {
                    billingExecutionStatus = executor.adHocBill(subscriberId, ctx.getStringValue("ChargeAmount"),
                            ctx.getStringValue("billingFunctionCode"), ctx.getStringValue("billEndDate"), ctx.getStringValue("GLCode"),
                            ctx.getStringValue("Remark"));
                }
            }
            else
            {
                logger_.info("Success billing call for user " + subscriberId);
                return new BillingResponse(0, BasicErrorCodes.KEY_SUCCESS, null);
            }
        }
        else if (FETCH_ADVANCE_PAYMENTS.equalsIgnoreCase(command))
        {
            billingExecutionStatus = executor.fetchAdvancePayments(subscriberId);
        }
        else if (TEST_USER_BILL.equalsIgnoreCase(command))
        {
            SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd-MMM-yy");
            SimpleDateFormat dateFormat2 = new SimpleDateFormat("dd-MM-yy");
            Date startDate = dateFormat1.parse((String) ctx.getValue("effectivestartdate"));
            logger_.info("startDate " + startDate);
            Date endDate = dateFormat1.parse((String) ctx.getValue("effectiveenddate"));
            logger_.info("endDate " + endDate);
            String dateRange = dateFormat2.format(startDate) + "_" + dateFormat2.format(endDate);
            logger_.info("dateRange " + dateRange);
            billingExecutionStatus = executor.testUserBill(ctx.getStringValue("testTargetName"), dateRange);
        }
        else if (UNFREEZE_SUBSCRIBER.equalsIgnoreCase(command))
        {
            subscriberId = String.valueOf(ctx.getValue("subscriberId"));
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            try
            {
                if (subscriber.isPrepaid())
                {
                    logger_.info("Billing call skip for prepaid subscriber.");
                    return new BillingResponse(0, BasicErrorCodes.KEY_SUCCESS, null);
                }
                else
                {
                    String freezepolicyindex = String.valueOf(ctx.getValue("freezeAccountPolicyIndex"));
                    Date timestamp = ctx.getDateStamp();
                    billingExecutionStatus = executor.unfreezeSubscriber(subscriberId, freezepolicyindex, timestamp);
                }
            }
            catch (PortalException e)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_BILLING_COMMAND_NOT_SUPPORTED, command);
            }
        }
        else if (BLOCK_SUBSCRIBER_SERVICE.equalsIgnoreCase(command))
        {
            subscriberId = String.valueOf(ctx.getValue("subscriberId"));
            String serviceTransactionIndex = String.valueOf(ctx.getValue("serviceTransactionIndex"));
            String serviceOptionIndex = String.valueOf(ctx.getValue("serviceOptionIndex"));
            billingExecutionStatus = executor.blockSubscriberService(subscriberId, serviceTransactionIndex, serviceOptionIndex);
        }
        else if (UNBLOCK_SUBSCRIBER_SERVICE.equalsIgnoreCase(command))
        {
            subscriberId = String.valueOf(ctx.getValue("subscriberId"));
            String serviceTransactionIndex = String.valueOf(ctx.getValue("serviceTransactionIndex"));
            String serviceOptionIndex = String.valueOf(ctx.getValue("serviceOptionIndex"));
            billingExecutionStatus = executor.unblockSubscriberService(subscriberId, serviceTransactionIndex, serviceOptionIndex);
        }
        else if (PROFORMA_BILL.equalsIgnoreCase(command))
        {
            subscriberId = String.valueOf(ctx.getValue("subscriberId"));
            billingExecutionStatus = executor.proformaBill(subscriberId);
        }
        else if (PROFORMA_INVOICE.equalsIgnoreCase(command))
        {
            subscriberId = ctx.getStringValue("subscriberId");
            String planName = String.valueOf(ctx.getValue("planName"));
            String serviceOptions = String.valueOf(ctx.getValue("serviceOptions"));
            String eventId = ctx.getStringValue("eventId");
            String discountBillingPolicyIndex = ctx.getStringValue("discountpolicyindex");
            String discountPolicyIndex = StringUtils.isNotBlank(discountBillingPolicyIndex) ? discountBillingPolicyIndex : "0";
            Long contractIndex = Long.parseLong(String.valueOf(ctx.getValue("contractIndex") != null ? ctx.getValue("contractIndex") : 0l));
            logger.info("contractIndex : " + contractIndex);
            if (contractIndex > 0)
                billingExecutionStatus = executor.proformaInvoice(planName, serviceOptions, subscriberId, eventId, discountPolicyIndex,
                        contractIndex);
            else
                billingExecutionStatus = executor.proformaInvoice(planName, serviceOptions, subscriberId, eventId, discountPolicyIndex);
        }
        else if (CANCEL_INVOICE.equalsIgnoreCase(command))
        {
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            String userId = subscriber.getSubscriberId();
            long userIndex = subscriber.getSubscriberIndex();
            String billIndex = ctx.getStringValue("billIndex");
            billingExecutionStatus = executor.cancelInvoice(userId, userIndex, billIndex);
        }
        else if (REGENERATE_INVOICE.equalsIgnoreCase(command))
        {
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            if (subscriber.isPrepaid())
            {
                logger_.info("Billing call skipped for prepaid subscriber.");
                throw new AlepoCustomException(ctx.getOperationCode(), "API is restricted for prepaid users");
            }
            else
            {
                JSONObject reqData = new JSONObject(ctx.getStringValue("invoiceData"));
                reqData.put("userid", subscriberId);
                reqData.put("userindex", subscriber.getSubscriberIndex());
                billingExecutionStatus = executor.regenerateInvoice(reqData);
            }
        }
        else if (CREATE_INVOICE.equalsIgnoreCase(command))
        {
            billingExecutionStatus = executor.createInvoice(subscriberId, ctx.getStringValue("Charge"), ctx.getStringValue("GLCode"),
                    ctx.getStringValue("Remark"));
        }
        else
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_BILLING_COMMAND_NOT_SUPPORTED, command);
        }
        executePostBillingActions(command, billingExecutionStatus, ctx);
        if (!TEST_USER_BILL.equalsIgnoreCase(command) && !PROFORMA_INVOICE.equalsIgnoreCase(command))
        {
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            logger_.debug("Subscriber object after billing call :\n" + subscriber);
        }
        if (ctx.containsKey("promotionalDiscountIndex"))
        {
            promotionalDiscountIndex = ctx.getStringValue("promotionalDiscountIndex");
            ctx.setValue("promotionType", "DiscountBased");
            ctx.setValue("promotionRule", "promotionServicePurchase");
            if (billingExecutionStatus.getStatusCode() == 0)
            {
                new Thread(new Runnable()
                {

                    public void run()
                    {
                        callPromotionalManagerAPI(ctx, ctx.getStringValue("promotionalDiscountIndex"));
                    }
                }).start();
            }
        }
        if ((command.equalsIgnoreCase(CANCEL_INVOICE) || command.equalsIgnoreCase(REGENERATE_INVOICE) || command.equalsIgnoreCase(GENERATE_INVOICE))
                && billingExecutionStatus.getStatusCode() == 0)
        {
            String statusMessage = billingExecutionStatus.getStatusMessage();
            CompletableFuture.runAsync(new Runnable()
            {

                @Override
                public void run()
                {
                    processPostPaymentValidation(command, ctx, statusMessage);
                }
            });
        }
        return billingExecutionStatus;
    }


    // Method to validate the necessity of post payment
    private void processPostPaymentValidation(String commandName, DelegateContext ctx, String statusMessage)
    {
        JSONObject billingResponseJson = parseStatusMessageAsJson(statusMessage);
        double amount = billingResponseJson.optDouble("upbdelta", 0.0);
        int invoiceNumber = billingResponseJson.optInt("oldbillindex", 0);
        double paidAmount = billingResponseJson.optDouble("paidamount", 0.0);
        String subscriberId = billingResponseJson.optString("userid", "");
        boolean postPaymentWithAmount = true;
        boolean partialInvoicePayment = false;
        boolean extraPostPayment = false;
        double extraPostAmount = 0d;
        String comment = "";
        logger.info("Validating post payment for command: " + commandName);
        if (commandName.equalsIgnoreCase(GENERATE_INVOICE))
        {
            if (amount >= 0)
            {
                logger.debug("No post payment required as amount is non-negative for command: " + commandName);
                return;
            }
            int newBillIndex = billingResponseJson.optInt("newbillindex", 0);;
            comment = "Posted against the invoice #" + newBillIndex;
            if (invoiceNumber > 0)
            {
                postPaymentWithAmount = false;
                try
                {
                    // Fetching the bill for the old bill index
                    Bills oldBill = BillsLocalServiceUtil.getBills(Long.parseLong(String.valueOf(invoiceNumber)));
                    if (oldBill.getTotal() > Math.abs(amount))
                    {
                        partialInvoicePayment = true;
                    }
                    else
                    {
                        // Handling surplus amount as credit
                        extraPostPayment = true;
                        // Adjusting for negative amount, treated as credit in our logic
                        extraPostAmount = -(Math.abs(amount) - oldBill.getTotal());
                    }
                }
                catch (NumberFormatException | PortalException | SystemException e)
                {
                    logger.trace("Unable to fetch the bill details for the bill index " + invoiceNumber);
                    logger.error("Error fetching bill details for invoice number " + invoiceNumber + " : " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }
        else if (amount == 0)
        {
            logger.debug("No post payment required as amount is zero for command: " + commandName);
            return;
        }
        else
        {
            if (CANCEL_INVOICE.equals(commandName))
            {
                invoiceNumber = Integer.parseInt(StringUtils.defaultIfEmpty(ctx.getStringValue("billIndex"), "0"));
            }
            comment = "Posted against the cancellation of invoice #" + invoiceNumber;
            if (amount < 0)
            {
                postPaymentWithAmount = false;
            }
        }
        // Initiating post payment process
        doPostPayment(subscriberId, amount, invoiceNumber, comment, postPaymentWithAmount, paidAmount, partialInvoicePayment);
        if (extraPostPayment)
        {
            // Handling surplus amount credit
            doPostPayment(subscriberId, extraPostAmount, invoiceNumber, comment, true, 0, false);
        }
    }


    // Parses status message into a JSON object.
    private JSONObject parseStatusMessageAsJson(String statusMessage)
    {
        JSONObject billingResponseJson = null;
        try
        {
            billingResponseJson = new JSONObject(statusMessage);
        }
        catch (JSONException e)
        {
            logger.trace("Unable to parse the billing response as json " + statusMessage);
            logger.error("Error while parsing the billing response as json " + statusMessage + " : " + e.getMessage());
            e.printStackTrace();
        }
        return billingResponseJson;
    }


    // Handles post-payment operations based on provided parameters.
    private void doPostPayment(String subscriberId, double amount, int invoiceNumber, String comment, boolean postPaymentWithAmount,
            double paidAmount, boolean partialInvoicePayment)
    {
        DelegateContext postPaymentCtx = preparePostPaymentContext(subscriberId, amount, invoiceNumber, comment, postPaymentWithAmount,
                partialInvoicePayment);
        // Execute post payment operation
        DelegateResponse postPaymentResponse = DelegateHandler.getInstance().process(postPaymentCtx);
        logger.debug("Post payment response for subscriber with subscriber id " + subscriberId
                + (postPaymentWithAmount
                        ? (" for amount " + amount)
                        : (" for " + (partialInvoicePayment ? "partial" : "full") + " payment of invoice number " + invoiceNumber))
                + " : " + postPaymentResponse.getStatusMessage());
        if (paidAmount > 0 && postPaymentResponse.getStatusCode() == 0)
        {
            // Updating the unallocated amount for the post payment done
            updateUnallocatedAmount(paidAmount, String.valueOf(postPaymentResponse.getKeyparamMap().get("paymentNumber")));
        }
    }


    // Updates the unallocated amount for a payment.
    private void updateUnallocatedAmount(double paidAmount, String paymentNumber)
    {
        try
        {
            Payments payment = PaymentsLocalServiceUtil.getPayments(Long.valueOf(paymentNumber));
            payment.setUnAllocatedAmount(paidAmount);
            PaymentsLocalServiceUtil.updatePayments(payment);
            logger.debug("Payment number - " + paymentNumber + ". Updated unallocated amount with the paid amount.");
        }
        catch (NumberFormatException | PortalException | SystemException e)
        {
            logger.error("Error occurred while updating the unallocated amount for the payment " + e.getMessage());
        }
    }


    // Method to prepare the post payment context
    private DelegateContext preparePostPaymentContext(String subscriberId, double amount, int invoiceNumber, String comment,
            boolean postPaymentWithAmount, boolean partialInvoicePayment)
    {
        DelegateContext postPaymentCtx = new DelegateContext();
        postPaymentCtx.setOperationCode("postAmount");
        postPaymentCtx.setValue("subscriberId", subscriberId);
        if (postPaymentWithAmount)
        {
            // When the amount is positive, we will do a debit post payment .
            // Conversely, if the amount is negative, we will do a credit.
            postPaymentCtx.setValue("amount", Math.abs(amount));
            postPaymentCtx.setValue("transactionType", amount > 0 ? "Debit" : "Credit");
        }
        else
        {
            postPaymentCtx.setValue("invoiceNumber", invoiceNumber);
            postPaymentCtx.setValue("transactionType", "Credit");
            if (partialInvoicePayment)
            {
                postPaymentCtx.setValue("partialInvoiceAmount", Math.abs(amount));
            }
            else
            {
                postPaymentCtx.setValue("settleCancelledInvoice", "true");
            }
        }
        postPaymentCtx.setValue("operationComment", comment);
        postPaymentCtx.setValue("description", comment);
        postPaymentCtx.setValue("paymentMethod", 0);
        return postPaymentCtx;
    }


    /**
     * Executes the post billing actions.
     *
     * @param command the command
     * @param billingExecutionStatus the billing execution status
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
     */
    private void executePostBillingActions(String command, BillingResponse billingExecutionStatus, DelegateContext ctx) throws AlepoCustomException
    {
        if (listenerMap.containsKey(command))
        {
            List<BillingCommandListners> listeners = listenerMap.get(command);
            for (BillingCommandListners listener : listeners)
            {
                listener.processAction(command, billingExecutionStatus, ctx);
            }
        }
    }


    /**
     * Validates the key.
     *
     * @param ctx the ctx
     * @param key the key
     * @throws AlepoCustomException the alepo custom exception
     */
    private void validateKey(DelegateContext ctx, String key) throws AlepoCustomException
    {
        if (!ctx.containsKey(key))
        {
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, key);
        }
    }


    /**
     * Sets the instance.
     *
     * @param instanceObj the new instance
     */
    public static void setInstance(BillingExecutionFactory instanceObj)
    {
        instance = instanceObj;
    }


    /**
     * Returns the single instance of billing execution factory.
     *
     * @return single instance of BillingExecutionFactory
     */
    public static BillingExecutionFactory getInstance()
    {
        return instance;
    }


    public void callPromotionalManagerAPI(DelegateContext context, String promotionalDiscountIndex)
    {
        try
        {
            ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("PromotionalManager");
            // TODO: compilation issue resolution
            AlepoRESTClient restClient = null;//ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(context.getStringValue("subscriberId"));
            restClient.addParameter("subscriberId", subscriber.getSubscriberId());
            restClient.addParameter("userIndex", String.valueOf(subscriber.getSubscriberIndex()));
            restClient.addParameter("operationName", context.getOperationCode());
            if (StringUtils.isNotEmpty(context.getStringValue("ProductName")))
                restClient.addParameter("purchasedPlanOrService", context.getStringValue("ProductName"));
            else
                restClient.addParameter("purchasedPlanOrService", "TurboBooster");
            restClient.addParameter("promotionType", "Discounted promotion");
            if (context.getOperationCode().equals("addSubscriber"))
                restClient.addParameter("promotionRule", "promotionRegistration");
            else if (context.getOperationCode().equals("purchaseService"))
                restClient.addParameter("promotionRule", "promotionServicePurchase");
            else if (context.getOperationCode().equals("SwitchProduct"))
                restClient.addParameter("promotionRule", "promotionPlanSwitch");
            else
                restClient.addParameter("promotionRule", "promotionServiceAddOn");
            if (StringUtils.isNotEmpty(context.getStringValue("promotionalCode")))
                restClient.addParameter("promotionName", context.getStringValue("promotionalCode"));
            else if (StringUtils.isNotEmpty(context.getStringValue("promotioncode")))
                restClient.addParameter("promotionName", context.getStringValue("promotioncode"));
            else
                restClient.addParameter("promotionName", "DUMMY_PROMOTION_CODE");
            if (StringUtils.isNotEmpty(context.getStringValue("promotionalOfferName")))
                restClient.addParameter("offerName", context.getStringValue("promotionalOfferName"));
            else
                restClient.addParameter("offerName", "DUMMY_OFFER");
            String autoPurchaseOfferURL = provisioningTargets.getWebServiceEndPoint() + "/discountUsage";
            RestResponse response = restClient.put(autoPurchaseOfferURL);
            logger.info("RESPONSE:" + response);
            if (response.getStatusCode() == 200)
            {
                response.setStatusCode(0);
                logger.info("Promotional Manager Response:" + response.getResponseObject().toString());
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Error occurred while instantiating restclient " + e);
        }
    }
}
