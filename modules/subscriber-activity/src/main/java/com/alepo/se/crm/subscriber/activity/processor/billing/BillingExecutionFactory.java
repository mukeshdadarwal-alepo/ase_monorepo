package com.alepo.se.crm.subscriber.activity.processor.billing;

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
import com.alepo.se.crm.subscriber.enums.SubscriberType;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.CompletableFuture;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;


/**
 * Provides a factory for creating instances related to the billing execution process.
 * This class encapsulates the instantiation logic for billing executors and ensures that
 * objects are created in a controlled manner.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class BillingExecutionFactory
{

    public static final String NEW_USER_COMMAND = "newuser";
    public static final String RENEW_USER_COMMAND = "renewUser";
    public static final String SWITCH_USER_PROMOTION = "switchPromotional";
    public static final String SWITCH_USER = "switch";
    public static final String PURCHASE_SERVICE = "purchaseService";
    public static final String FINALIZE_SERVICE = "finalizeService";
    public static final String FINALIZE_SUBSCRIBER = "finalizeSubscriber";
    public static final String APPROVE_SUBSCRIBER = "newUserBill_Autoapprove";
    public static final String GENERATE_INVOICE = "generateinvoice";
    public static final String ADHOCBILL = "adHocBill";
    public static final String FETCH_ADVANCE_PAYMENTS = "fetchadvancepayments";
    public static final String TEST_USER_BILL = "testuserbill";
    public static final String UNFREEZE_SUBSCRIBER = "unfreezsubscriber";
    private static BillingExecutionFactory instance;
    protected static final Log LOGGER = LogFactoryUtil.getLog(BillingExecutionFactory.class);
    public static final String BLOCK_SUBSCRIBER_SERVICE = "blocksubscriberservice";
    public static final String UNBLOCK_SUBSCRIBER_SERVICE = "unblocksubscriberservice";
    public static final String PROFORMA_BILL = "proformabill";
    public static final String PROFORMA_INVOICE = "proformainvoice";
    public static final String CANCEL_INVOICE = "cancelinvoice";
    public static final String REGENERATE_INVOICE = "regenerateinvoice";
    public static final String CREATE_INVOICE = "createInvoice";


    /**
     * Private constructor to prevent instantiation of this utility class. This enforces
     * the factory pattern, ensuring that instances of BillingExecutionFactory are
     * controlled and provided through defined factory methods.
     *
     * @AIGeneratedComment.
     */
    private BillingExecutionFactory()
    {
    }


    /**
     * Executes the billing command with the provided context and returns the billing
     * response. This method processes the command using the context provided and produces
     * a response indicative of the billing operation's result.
     *
     * @param command The billing command to execute.
     * @param ctx The context providing additional information required to execute the
     *            command.
     * @return The BillingResponse object containing the outcome of the billing operation.
     *
     * @AIGeneratedComment.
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
            LOGGER.debug("Subscriber object before billing call : \n" + subscriber);
            subscriberState = subscriber.getState();
        }
        if (NEW_USER_COMMAND.equalsIgnoreCase(command))
        {
            String affiliateName = GetterUtil.getString((String) ctx.getValue("affiliateName"));
            if (subscriberState == SubscriberState.UNAPPROVED || subscriberState == SubscriberState.NOT_STARTED)
            {
                LOGGER.info("Skiping billing call for user state " + subscriberState);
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
            String optionSwitch = GetterUtil.getString((String) ctx.getValue("optionSwitch"));
            LOGGER.debug(" Command : " + command + " service :" + service + " servicesTransaction :" + servicesTransaction);
            if (PURCHASE_SERVICE.equalsIgnoreCase(command))
            {
                String purSerXList = GetterUtil.getString((String) ctx.getValue("servicesTransactionIndex"));
                String canSerXList = GetterUtil.getString((String) ctx.getValue("canceledServicesTransactionIndex"));
                billingExecutionStatus = executor.newUserService(subscriberId, canSerXList, purSerXList, promotionalDiscountIndex, optionSwitch);
            }
            else
            {
                billingExecutionStatus = executor.finalizeService(subscriberId, service, servicesTransaction, optionSwitch);
            }
        }
        else if (APPROVE_SUBSCRIBER.equalsIgnoreCase(command))
        {
            if (subscriberState == SubscriberState.NOT_STARTED)
            {
                LOGGER.info("Skiping billing call for user state " + subscriberState);
                return new BillingResponse(0, "SKIPING_BILLING_CALL", null);
            }
            else
            {
                billingExecutionStatus = executor.newUserBill_Autoapprove(subscriberId);
            }
        }
        else if (FINALIZE_SUBSCRIBER.equalsIgnoreCase(command))
        {
            if (subscriber.getType() == SubscriberType.CYCLIC)
            {
                billingExecutionStatus = executor.finalizeSubscriber(subscriberId);
            }
            else
            {
                LOGGER.info("Skipping billing call during subscriber finalization because the subscriber type is " + subscriber.getType());
                return new BillingResponse(0, "SKIPING_BILLING_CALL", null);
            }
        }
        else if (GENERATE_INVOICE.equalsIgnoreCase(command))
        {
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            if (subscriber.isPrepaid())
            {
                LOGGER.info("Billing call skipped for prepaid subscriber.");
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
                LOGGER.info("AdHocBill call for subscriber : " + subscriber.getSubscriberIndex());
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
                LOGGER.info("Success billing call for user " + subscriberId);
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
            LOGGER.info("startDate " + startDate);
            Date endDate = dateFormat1.parse((String) ctx.getValue("effectiveenddate"));
            LOGGER.info("endDate " + endDate);
            String dateRange = dateFormat2.format(startDate) + "_" + dateFormat2.format(endDate);
            LOGGER.info("dateRange " + dateRange);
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
                    LOGGER.info("Billing call skip for prepaid subscriber.");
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
            String serviceTransIndices = StringUtils.isNotBlank(ctx.getStringValue("ServiceTransIndices"))
                    ? ctx.getStringValue("ServiceTransIndices")
                    : "";
            String items = StringUtils.isNotBlank(ctx.getStringValue("items")) ? ctx.getStringValue("items") : "";
            Long contractIndex = Long.parseLong(String.valueOf(ctx.getValue("contractIndex") != null ? ctx.getValue("contractIndex") : 0l));
            String addressLine1 = ctx.containsKey("address1") ? ctx.getStringValue("address1") : StringPoolExt.BLANK;
            String city = ctx.containsKey("city") ? ctx.getStringValue("city") : StringPoolExt.BLANK;
            String state = ctx.containsKey("state") ? ctx.getStringValue("state") : StringPoolExt.BLANK;
            String zip = ctx.containsKey("zip") ? ctx.getStringValue("zip") : StringPoolExt.BLANK;
            String country = ctx.containsKey("country") ? ctx.getStringValue("country") : StringPoolExt.BLANK;
            LOGGER.info("contractIndex : " + contractIndex);
            if (contractIndex > 0)
                billingExecutionStatus = executor.proformaInvoice(planName, serviceOptions, subscriberId, eventId, discountPolicyIndex,
                        serviceTransIndices, items, contractIndex, addressLine1, city, state, zip, country);
            else
                billingExecutionStatus = executor.proformaInvoice(planName, serviceOptions, subscriberId, eventId, discountPolicyIndex,
                        serviceTransIndices, items, addressLine1, city, state, zip, country);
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
                LOGGER.info("Billing call skipped for prepaid subscriber.");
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
        if (!TEST_USER_BILL.equalsIgnoreCase(command) && !PROFORMA_INVOICE.equalsIgnoreCase(command))
        {
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            LOGGER.debug("Subscriber object after billing call :\n" + subscriber);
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

                    /**
                     * Executes the main processing logic of the thread. This method is
                     * invoked when the thread is started and runs the code defined within
                     * it.
                     *
                     * @AIGeneratedComment.
                     */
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
            ctx.setValue("performedBy", LiferayExtensionHelper.getLoggedInUserScreenName());
            // Capture the company ID before async execution
            final long companyId = CompanyThreadLocal.getCompanyId();
            CompletableFuture.runAsync(new Runnable()
            {

                /**
                 * The entry point for executing the thread's task. This method is invoked
                 * when the thread is started and is responsible for carrying out the work
                 * designated to this thread, typically involving asynchronous processing
                 * or background tasks.
                 *
                 * @AIGeneratedComment.
                 */
                @Override
                public void run()
                {
                    // Set the company ID in the async thread context
                    CompanyThreadLocal.setCompanyId(companyId);
                    processPostPaymentValidation(command, ctx, statusMessage);
                }
            });
        }
        return billingExecutionStatus;
    }


    /**
     * Processes validation checks after a post-payment operation based on the status
     * message. This method performs necessary validation and error handling after a
     * payment has been posted, using the status message to determine if the operation was
     * successful or if there were issues.
     *
     * @param commandName The name of the post-payment command.
     * @param ctx The delegate context associated with the post-payment operation.
     * @param statusMessage The status message indicating the result of the post-payment
     *            process.
     *
     * @AIGeneratedComment.
     */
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
        LOGGER.info("Validating post payment for command: " + commandName);
        if (commandName.equalsIgnoreCase(GENERATE_INVOICE))
        {
            if (amount >= 0)
            {
                LOGGER.debug("No post payment required as amount is non-negative for command: " + commandName);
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
                    LOGGER.trace("Unable to fetch the bill details for the bill index " + invoiceNumber);
                    LOGGER.error("Error fetching bill details for invoice number " + invoiceNumber + " : " + e.getMessage());
                }
            }
        }
        else if (amount == 0)
        {
            LOGGER.debug("No post payment required as amount is zero for command: " + commandName);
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
        if (extraPostPayment && extraPostAmount != 0d)
        {
            // Handling surplus amount credit
            doPostPayment(subscriberId, extraPostAmount, invoiceNumber, comment, true, 0, false);
        }
    }


    /**
     * Parses a status message string into a JSON object. This method is used to convert
     * status messages received from external systems or services into a structured JSON
     * format for easier handling and processing within the application.
     *
     * @param statusMessage The status message to be parsed into JSON format.
     * @return A JSONObject representing the parsed status message.
     *
     * @AIGeneratedComment.
     */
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
            LOGGER.trace("Unable to parse the billing response as json " + statusMessage);
            LOGGER.error("Error while parsing the billing response as json " + statusMessage + " : " + e.getMessage());
        }
        return billingResponseJson;
    }


    /**
     * Executes the post-payment logic for a subscriber's payment. This method handles the
     * internal processing of a payment after it has been made, including updating account
     * balances, invoice statuses, and triggering any post-payment actions.
     *
     * @param subscriberId The ID of the subscriber making the payment.
     * @param amount The amount to be posted.
     * @param invoiceNumber The invoice number to which the payment is applied.
     * @param comment Additional comments or notes about the payment.
     * @param postPaymentWithAmount Flag indicating if the payment is with a specific
     *            amount.
     * @param paidAmount The actual amount paid by the subscriber.
     * @param partialInvoicePayment Flag indicating if the payment is a partial payment
     *            for the invoice.
     *
     * @AIGeneratedComment.
     */
    // Handles post-payment operations based on provided parameters.
    private void doPostPayment(String subscriberId, double amount, int invoiceNumber, String comment, boolean postPaymentWithAmount,
            double paidAmount, boolean partialInvoicePayment)
    {
        DelegateContext postPaymentCtx = preparePostPaymentContext(subscriberId, amount, invoiceNumber, comment, postPaymentWithAmount,
                partialInvoicePayment);
        // Execute post payment operation
        DelegateResponse postPaymentResponse = DelegateHandler.getInstance().process(postPaymentCtx);
        LOGGER.debug("Post payment response for subscriber with subscriber id " + subscriberId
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


    /**
     * Updates the unallocated amount field for a payment record identified by the payment
     * number. This method is used to adjust the unallocated amount after a payment has
     * been processed, ensuring that the payment records reflect the correct unallocated
     * balance.
     *
     * @param paidAmount The amount of payment that has been made.
     * @param paymentNumber The unique number identifying the payment record to update.
     *
     * @AIGeneratedComment.
     */
    // Updates the unallocated amount for a payment.
    private void updateUnallocatedAmount(double paidAmount, String paymentNumber)
    {
        try
        {
            Payments payment = PaymentsLocalServiceUtil.getPayments(Long.valueOf(paymentNumber));
            payment.setUnAllocatedAmount(paidAmount);
            PaymentsLocalServiceUtil.updatePayments(payment);
            LOGGER.debug("Payment number - " + paymentNumber + ". Updated unallocated amount with the paid amount.");
        }
        catch (NumberFormatException | PortalException | SystemException e)
        {
            LOGGER.error("Error occurred while updating the unallocated amount for the payment " + e.getMessage());
        }
    }


    /**
     * Prepares the context for a post-payment operation with the given parameters. This
     * method sets up the DelegateContext with all necessary information required to
     * process a post-payment, such as subscriber ID, payment amount, and invoice details.
     *
     * @param subscriberId The ID of the subscriber making the payment.
     * @param amount The amount of payment.
     * @param invoiceNumber The invoice number associated with the payment.
     * @param comment Additional comments or notes about the payment.
     * @param postPaymentWithAmount Flag indicating if the payment is with a specific
     *            amount.
     * @param partialInvoicePayment Flag indicating if the payment is a partial payment
     *            for the invoice.
     * @return The prepared DelegateContext for the post-payment operation.
     *
     * @AIGeneratedComment.
     */
    // Method to prepare the post payment context
    private DelegateContext preparePostPaymentContext(String subscriberId, double amount, int invoiceNumber, String comment,
            boolean postPaymentWithAmount, boolean partialInvoicePayment)
    {
        DelegateContext postPaymentCtx = new DelegateContext();
        postPaymentCtx.setOperationCode("postAmount");
        postPaymentCtx.setValue("subscriberId", subscriberId);
        postPaymentCtx.setValue("paymentReceiver", subscriberId);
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
     * Validates the presence and correctness of a key within the delegate context. This
     * method checks if the provided key is present and valid in the given context,
     * throwing an exception if the validation fails.
     *
     * @param ctx The delegate context to validate against.
     * @param key The key to be validated within the context.
     * @throws AlepoCustomException if the key is invalid or missing in the context.
     *
     * @AIGeneratedComment.
     */
    private void validateKey(DelegateContext ctx, String key) throws AlepoCustomException
    {
        if (!ctx.containsKey(key))
        {
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, key);
        }
    }


    /**
     * Sets the singleton instance of the BillingExecutionFactory. This method allows the
     * replacement of the current instance with a new one, typically used for testing or
     * reconfiguration purposes.
     *
     * @param instanceObj The new BillingExecutionFactory instance to set as the
     *            singleton.
     *
     * @AIGeneratedComment.
     */
    public static void setInstance(BillingExecutionFactory instanceObj)
    {
        instance = instanceObj;
    }


    /**
     * Retrieves the singleton instance of the BillingExecutionFactory. This method
     * ensures that only one instance of the factory is used throughout the application,
     * following the singleton design pattern.
     *
     * @return The single instance of BillingExecutionFactory.
     *
     * @AIGeneratedComment.
     */
    public static BillingExecutionFactory getInstance()
    {
        if (instance == null)
        {
            setInstance(new BillingExecutionFactory());
        }
        return instance;
    }


    /**
     * Invokes the Promotional Manager API with the provided context and discount index.
     * This method is responsible for communicating with the promotional manager service
     * to apply the specified promotional discount to the customer's account.
     *
     * @param context The delegate context containing necessary data for the API call.
     * @param promotionalDiscountIndex The index identifying the promotional discount to
     *            apply.
     *
     * @AIGeneratedComment.
     */
    public void callPromotionalManagerAPI(DelegateContext context, String promotionalDiscountIndex)
    {
        try
        {
            ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("PromotionalManager");
            AlepoRESTClient restClient = ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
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
            LOGGER.info("RESPONSE:" + response);
            if (response.getStatusCode() == 200)
            {
                response.setStatusCode(0);
                LOGGER.info("Promotional Manager Response:" + response.getResponseObject().toString());
            }
        }
        catch (SystemException | PortalException e)
        {
            LOGGER.error("Error occurred while instantiating restclient " + e);
        }
    }
}
