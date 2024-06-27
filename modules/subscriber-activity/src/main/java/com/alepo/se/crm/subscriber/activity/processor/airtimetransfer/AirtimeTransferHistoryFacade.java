package com.alepo.se.crm.subscriber.activity.processor.airtimetransfer;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.model.AirtimeTransaction;
import com.alepo.se.crm.inventory.processor.InventoryTransferData;
import com.alepo.se.crm.inventory.service.AirtimeTransactionLocalServiceUtil;
import com.alepo.se.crm.inventory.service.persistence.AirtimeTransactionUtil;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsErrorHistoryUtil;
import com.alepo.se.crm.subscriber.model.AirtimeTransferHistory;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.service.AirtimeTransferHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.persistence.AirtimeTransferHistoryUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.DecimalFormat;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * The AirtimeTransferHistoryFacade class provides a facade for managing airtime transfer
 * history records.
 *
 * This class encapsulates the logic for creating, updating, and logging airtime transfer
 * history within the system. It serves as an intermediary between the system's data layer
 * and the business logic layer, ensuring that airtime transfer operations are recorded
 * accurately and efficiently.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class AirtimeTransferHistoryFacade
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    /**
     * A protected DecimalFormat instance initialized with the currency format specified
     * in the constants map. This formatter is used throughout the class to ensure
     * consistent currency formatting for monetary values.
     *
     * @AIGeneratedComment.
     */
    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    protected DecimalFormat df = new DecimalFormat(constantsMap.get("currencyFormat"));
    protected String currencySymbol = constantsMap.get("CurrencySymbol");
    private static final int AIRTIME_B2B = 0;
    private static final int AIRTIME_B2C = 1;
    private static final int COMMISSION_B2B = 2;


    /**
     * Logs the operation history and returns a DelegateResponse with the outcome. This
     * method is the public-facing API that triggers the logging of operation history
     * within the delegate context. It wraps the private logOperationHistory method and
     * returns a DelegateResponse that captures the result.
     *
     * @param ctx The delegate context containing environmental data.
     * @return A DelegateResponse indicating the success or failure of the operation
     *         history logging.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse LogOperationHistory(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        long errorCode = GetterUtil.getLong(String.valueOf(ctx.getValue("errorCode", "0")));
        delegateResponse.setStatusKey(ctx.getOperationCode(), errorCode + StringPool.BLANK);
        try
        {
            String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "associateAffiliateWithPlan");
            boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
            if (errorCode != 0)
            {
                SubscriberOperationsErrorHistoryUtil errorHistory = new SubscriberOperationsErrorHistoryUtil();
                errorHistory.writeErrorHistory(ctx, delegateResponse);
            }
            else
            {
                logAirTimeTransactionHistory(ctx, isAssociateAffiliateWithPlan);
                addAirtimeTrasaction(ctx, isAssociateAffiliateWithPlan);
                delegateResponse = logOperationHistory(ctx);
            }
        }
        catch (SystemException | PortalException e)
        {
            delegateResponse
                    .setStatus(new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e, e.getMessage()));
        }
        return delegateResponse;
    }


    /**
     * Adds an airtime transaction to the system and optionally associates it with an
     * affiliate plan. This method is responsible for the creation and recording of a new
     * airtime transaction within the system's context. It also provides the option to
     * associate this transaction with an affiliate's plan based on a boolean flag.
     *
     * @param ctx The delegate context containing environmental data.
     * @param isAssociateAffiliateWithPlan A flag indicating whether to associate the
     *            transaction with an affiliate plan.
     * @throws SystemException If a system-related exception occurs.
     *
     * @AIGeneratedComment.
     */
    private void addAirtimeTrasaction(DelegateContext ctx, boolean isAssociateAffiliateWithPlan) throws SystemException
    {
        InventoryTransferData data = (InventoryTransferData) ctx.getValue("calculatedData");
        long bankTypeIndex = 0;
        if (isAssociateAffiliateWithPlan)
        {
            BankInstances sourceWalletBank = (BankInstances) ctx.getValue("sourceWalletBank");
            bankTypeIndex = sourceWalletBank.getBankTypeIndex();
        }
        else
        {
            AffiliateAllowances sourceWalletBank = (AffiliateAllowances) ctx.getValue("sourceWalletBank");
            bankTypeIndex = sourceWalletBank.getBankTypeIndex();
        }
        Affiliates srcAff = AffiliatesLocalServiceUtil.getAffiliates(ctx.getStringValue("transferFrom"));
        Affiliates destAff = AffiliatesLocalServiceUtil.getAffiliates(ctx.getStringValue("transferTo"));
        AirtimeTransaction airtimeTrasaction = AirtimeTransactionUtil.create(CounterLocalServiceUtil.increment(AirtimeTransaction.class.getName()));
        double transferFee = GetterUtil.getDouble(ctx.getStringValue("chargeAmount"));
        airtimeTrasaction.setCost(GetterUtil.getDouble(df.format(data.cost), 0));
        airtimeTrasaction.setDiscount(GetterUtil.getDouble(df.format(data.discount), 0));
        airtimeTrasaction.setDiscounttype(data.discountType);
        airtimeTrasaction.setQuantity(GetterUtil.getDouble(df.format(data.count), 0));
        airtimeTrasaction.setCalculatedDiscount(GetterUtil.getDouble(df.format(data.calculatedDiscount), 0));
        airtimeTrasaction.setTax(GetterUtil.getDouble(df.format(data.tax), 0));
        airtimeTrasaction.setCalculatedTax(GetterUtil.getDouble(df.format(data.calculatedTax), 0));
        airtimeTrasaction.setTotal(GetterUtil.getDouble(df.format(transferFee), 0));
        airtimeTrasaction.setTaxExclusiveAmount(GetterUtil.getDouble(df.format(data.taxExclusiveAmount), 0));
        airtimeTrasaction.setHistoryIndex(GetterUtil.getLong(ctx.getStringValue("historyIndex"), 0));
        airtimeTrasaction.setAfiliateIndex(srcAff.getAffiliateIndex());
        airtimeTrasaction.setBanktypeIndex(Math.toIntExact(bankTypeIndex));
        airtimeTrasaction.setTaxTypeIndex(data.taxTypeIndex);
        airtimeTrasaction.setSenderMobile(srcAff.getPhone());
        airtimeTrasaction.setReceiverMobile(destAff.getPhone());
        logger_.info("airtimeTrasaction: " + airtimeTrasaction);
        AirtimeTransactionLocalServiceUtil.addAirtimeTransaction(airtimeTrasaction);
    }


    /**
     * Logs the operation history in the delegate context and returns a response object.
     * This private method captures the history of operations performed within the
     * delegate context and provides feedback via a DelegateResponse object, which may
     * contain status and additional information about the operation.
     *
     * @param ctx The delegate context containing environmental data.
     * @return A DelegateResponse object encapsulating the result of the logging
     *         operation.
     * @throws PortalException If a portal-related exception occurs.
     * @throws SystemException If a system-related exception occurs.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse logOperationHistory(DelegateContext ctx) throws PortalException, SystemException
    {
        DelegateResponse response = new DelegateResponse();
        DelegateContext context = new DelegateContext();
        context.setOperationCode("airtimeTransferHistory");
        context.setValue("subscriberId", ctx.getValue("transferFrom"));
        context.setValue("SubscriberIndex",
                String.valueOf(SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("transferFrom")).getSubscriberIndex()));
        context.setValue("AirtimeBalance", getBalance(Double.parseDouble(ctx.getStringValue("transactionValue"))));
        context.setValue("AirTimeOperationType", "Debit");
        response = DelegateHandler.getInstance().process(context);
        if (response.getStatusCode() == 0)
        {
            context.setValue("subscriberId", ctx.getValue("transferTo"));
            context.setValue("AirTimeOperationType", "credit");
            context.setValue("SubscriberIndex",
                    String.valueOf(SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("transferTo")).getSubscriberIndex()));
            response = DelegateHandler.getInstance().process(context);
        }
        return response;
    }


    /**
     * Logs the airtime transaction history with an option to associate the affiliate with
     * a plan. This method is a private utility that handles the logging of airtime
     * transactions, and it can also associate the affiliate with a specific plan based on
     * the provided boolean flag.
     *
     * @param ctx The delegate context containing environmental data.
     * @param isAssociateAffiliateWithPlan A flag indicating whether to associate the
     *            affiliate with a plan during logging.
     * @throws SystemException If a system-related exception occurs.
     * @throws PortalException If a portal-related exception occurs.
     *
     * @AIGeneratedComment.
     */
    private void logAirTimeTransactionHistory(DelegateContext ctx, boolean isAssociateAffiliateWithPlan) throws SystemException, PortalException
    {
        AirtimeTransferHistory airtimeTransferHistory = AirtimeTransferHistoryUtil
                .create(CounterLocalServiceUtil.increment(AirtimeTransferHistory.class.getName()));
        if (isAssociateAffiliateWithPlan)
        {
            BankInstances destinationWalletBank = (BankInstances) ctx.getValue("destinationWalletBank");
            BankInstances sourceWalletBank = (BankInstances) ctx.getValue("sourceWalletBank");
            airtimeTransferHistory = setAirtimeTransactionHistoryData(airtimeTransferHistory, ctx, destinationWalletBank.getBankName(),
                    destinationWalletBank.getBankTypeIndex(), sourceWalletBank.getBalance(), destinationWalletBank.getBalance(), sourceWalletBank);
        }
        else
        {
            AffiliateAllowances destinationWalletBank = (AffiliateAllowances) ctx.getValue("destinationWalletBank");
            AffiliateAllowances sourceWalletBank = (AffiliateAllowances) ctx.getValue("sourceWalletBank");
            airtimeTransferHistory = setAirtimeTransactionHistoryData(airtimeTransferHistory, ctx, destinationWalletBank.getBankName(),
                    destinationWalletBank.getBankTypeIndex(), sourceWalletBank.getBalance(), destinationWalletBank.getBalance(), null);
        }
        airtimeTransferHistory = AirtimeTransferHistoryLocalServiceUtil.addAirtimeTransferHistory(airtimeTransferHistory);
        ctx.setValue("historyIndex", airtimeTransferHistory.getHistoryIndex());
        logger_.info("Transfer history logged: " + airtimeTransferHistory);
    }


    /**
     * Sets the airtime transaction history data for a given airtime transfer history
     * record. This method populates the airtimeTransferHistory object with transaction
     * details such as source and destination balances, bank names, and the bank instance
     * from which the airtime was transferred.
     *
     * @param airtimeTransferHistory The AirtimeTransferHistory object to populate with
     *            transaction data.
     * @param ctx The delegate context containing environmental data.
     * @param destBankName The name of the destination bank.
     * @param destBankTypeIndex The index type of the destination bank.
     * @param srcBalance The balance of the source before the transaction.
     * @param destBalance The balance of the destination after the transaction.
     * @param srcWalletBank The bank instance from which the airtime was transferred.
     * @return The updated AirtimeTransferHistory object with set transaction data.
     *
     * @AIGeneratedComment.
     */
    private AirtimeTransferHistory setAirtimeTransactionHistoryData(AirtimeTransferHistory airtimeTransferHistory, DelegateContext ctx,
            String destBankName, Long destBankTypeIndex, Double srcBalance, Double destBalance, BankInstances srcWalletBank)
            throws SystemException, PortalException
    {
        double value = GetterUtil.getDouble(ctx.getStringValue("transactionValue"));
        Affiliates srcAff = AffiliatesLocalServiceUtil.getAffiliates(ctx.getStringValue("transferFrom"));
        Affiliates destAff = AffiliatesLocalServiceUtil.getAffiliates(ctx.getStringValue("transferTo"));
        double transferFee = GetterUtil.getDouble(ctx.getStringValue("chargeAmount"));
        String comments = ctx.getStringValue("comments");
        logger_.info("BankName:" + destBankName + "Value:" + value);
        String bankType = "";
        Map<String, String> bankCategoryMap = ConfUtil.getInstance().getKeyValues("[BankCategory]", "admin.conf");
        long bankCategory = BankTypesLocalServiceUtil.getBankCategory(destBankTypeIndex);
        bankType = bankCategoryMap.get(String.valueOf(bankCategory));
        StringBuilder remark = new StringBuilder();
        remark.append(bankType + " transferred from [");
        remark.append(srcAff.getAffiliateName());
        remark.append("] to [");
        remark.append(destAff.getAffiliateName());
        remark.append("]");
        double senderOldBalance = value + srcBalance.doubleValue();
        double senderNewBalance = srcBalance.doubleValue();
        double receiverNewBalance = destBalance.doubleValue();
        double receiverOldBalance = destBalance.doubleValue() - value;
        airtimeTransferHistory.setBalanceTransferred(GetterUtil.getDouble(df.format(value), 0));
        airtimeTransferHistory.setBanktypeIndex(destBankTypeIndex);
        airtimeTransferHistory.setRemark(remark.toString());
        airtimeTransferHistory.setTransferFrom(ctx.getStringValue("transferFrom"));
        airtimeTransferHistory.setTransferTo(ctx.getStringValue("transferTo"));
        airtimeTransferHistory.setPerformedBy(ctx.getSource());
        airtimeTransferHistory.setTransactionDate(ctx.getDateStamp());
        airtimeTransferHistory.setTransferfee(GetterUtil.getDouble(df.format(transferFee), 0));
        airtimeTransferHistory.setSenderOldBalance(getBalance(senderOldBalance));
        airtimeTransferHistory.setSenderNewBalance(getBalance(senderNewBalance));
        airtimeTransferHistory.setReceiverNewBalance(getBalance(receiverNewBalance));
        airtimeTransferHistory.setReceiverOldBalance(getBalance(receiverOldBalance));
        // Airtime Transaction type: 0 - Airtime B-B, 1 - Airtime B-C, 2 - Commission
        // srcWalletBank (Type-BankInstances) will always be null for the new flow (not
        // associating plan with affiliate)
        if (srcWalletBank != null)
        {
            BankTypes type = BankTypesLocalServiceUtil.getBankTypes(srcWalletBank.getBankTypeIndex());
            if (type != null && StringUtils.isNotBlank(type.getCreditLimitTokenLabel())
                    && "commission".equalsIgnoreCase(type.getCreditLimitTokenLabel()))
            {
                airtimeTransferHistory.setTransfertype(COMMISSION_B2B);
            }
        }
        else
        {
            airtimeTransferHistory.setTransfertype(AIRTIME_B2B);
        }
        airtimeTransferHistory.setComments(comments);
        return airtimeTransferHistory;
    }


    /**
     * Retrieves a string representation of the balance after formatting it according to
     * predefined standards. This method may apply formatting such as rounding, decimal
     * places, or currency symbols based on the system's settings.
     *
     * @param balance The numerical balance to be formatted.
     * @return A string representing the formatted balance.
     *
     * @AIGeneratedComment.
     */
    public String getBalance(double balance)
    {
        try
        {
            return currencySymbol + df.format(balance);
        }
        catch (Exception ex)
        {
            logger_.info(ex.getMessage());
        }
        return balance + "";
    }


    /**
     * Logs the airtime transaction history for a given affiliate and bank instance with
     * the specified value. This method is responsible for recording the details of
     * airtime transactions such as the affiliate ID, bank instance, and the transaction
     * value into the system's history log.
     *
     * @param ctx The delegate context containing environmental data.
     * @param affiliateId The ID of the affiliate for whom the transaction is being
     *            logged.
     * @param bankInstance The bank instance involved in the transaction.
     * @param value The monetary value of the airtime transaction.
     *
     * @AIGeneratedComment.
     */
    public void logAirTimeTransactionHistory(DelegateContext ctx, String affiliateId, BankInstances bankInstance, double value)
            throws SystemException, PortalException
    {
        double transferFee = 0d;
        String comments = ctx.getStringValue("comments");
        logger_.info("BankName:" + bankInstance.getBankName() + "Value:" + value);
        String bankType = "";
        Map<String, String> bankCategoryMap = ConfUtil.getInstance().getKeyValues("[BankCategory]", "admin.conf");
        long bankCategory = BankTypesLocalServiceUtil.getBankCategory(bankInstance.getBankTypeIndex());
        bankType = bankCategoryMap.get(String.valueOf(bankCategory));
        StringBuilder remark = new StringBuilder();
        remark.append(bankType + " transferred from [");
        remark.append(affiliateId);
        remark.append("] to [");
        remark.append(ctx.getStringValue("subscriberId"));
        remark.append("]");
        AirtimeTransferHistory airtimeTransferHistory = AirtimeTransferHistoryUtil
                .create(CounterLocalServiceUtil.increment(AirtimeTransferHistory.class.getName()));
        airtimeTransferHistory.setBalanceTransferred(GetterUtil.getDouble(df.format(value), 0));
        airtimeTransferHistory.setBanktypeIndex(bankInstance.getBankTypeIndex());
        airtimeTransferHistory.setRemark(remark.toString());
        airtimeTransferHistory.setTransferFrom(affiliateId);
        airtimeTransferHistory.setTransferTo(ctx.getStringValue("subscriberId"));
        airtimeTransferHistory.setPerformedBy(ctx.getSource());
        airtimeTransferHistory.setTransactionDate(ctx.getDateStamp());
        airtimeTransferHistory.setTransferfee(GetterUtil.getDouble(df.format(transferFee), 0));
        airtimeTransferHistory.setTransfertype(AIRTIME_B2C);
        airtimeTransferHistory.setComments(comments);
        // airtimeTransferHistory =
        // AirtimeTransferHistoryLocalServiceUtil.addAirtimeTransferHistory(airtimeTransferHistory);
        logger_.info("Transfer history skipped logged" + airtimeTransferHistory);
    }
}
