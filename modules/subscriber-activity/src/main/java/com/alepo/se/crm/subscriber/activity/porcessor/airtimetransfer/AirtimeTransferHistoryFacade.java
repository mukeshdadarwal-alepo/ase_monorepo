package com.alepo.se.crm.subscriber.activity.porcessor.airtimetransfer;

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
import com.alepo.se.crm.subscriber.activity.porcessor.history.SubscriberOperationsErrorHistoryUtil;
import com.alepo.se.crm.subscriber.service.AirtimeTransferHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.persistence.AirtimeTransferHistoryUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.DecimalFormat;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.AirtimeTransferHistory;
import com.alepo.se.crm.subscriber.model.BankInstances;


/**
 * The AirtimeTransferHistoryFacade class logs operation history for both destination and
 * source. It also inserts record in the airtimeTransferHistory.
 */
public class AirtimeTransferHistoryFacade
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    protected DecimalFormat df = new DecimalFormat(constantsMap.get("currencyFormat"));
    protected String currencySymbol = constantsMap.get("CurrencySymbol");
    private static final int AIRTIME_B2B = 0;
    private static final int AIRTIME_B2C = 1;
    private static final int COMMISSION_B2B = 2;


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
