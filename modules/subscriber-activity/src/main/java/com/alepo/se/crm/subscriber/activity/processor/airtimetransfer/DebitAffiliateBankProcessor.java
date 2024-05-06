package com.alepo.se.crm.subscriber.activity.processor.airtimetransfer;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.processor.AffiliateAllowanceTransferProcessor;
import com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.helper.PostCreditLineUtil;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The class DebitAffiliateBankProcessor is used to debit Airtime wallet.
 */
@Component(service = RequestProcessorAbstract.class)
public class DebitAffiliateBankProcessor extends RequestProcessorAbstract
{

    private static final String BALANCE_SUFIX = "_balance";
    private static final String BANK_PREFIX = "bank_";


    /**
     * Instantiates a new DebitAffiliateBankProcessor processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public DebitAffiliateBankProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        if (!ctx.containsKey("isDebitAffiliateWallet"))
        {
            return response;
        }
        try
        {
            Affiliates affiliate = fetchAffiliateFromContext(ctx);
            if (affiliate != null)
            {
                ctx.setValue("affiliateName", affiliate.getAffiliateName());
                String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                        "associateAffiliateWithPlan");
                boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
                double currentBalance = 0;
                String bankName = null;
                BankInstances affiliateWalletBank = null;
                AffiliateAllowances sourceWalletAllowance = null;
                if (isAssociateAffiliateWithPlan)
                {
                    List<BankInstances> affiliateBankList = BankInstancesLocalServiceUtil.getAllBanksOfSubscriber(affiliate.getUserIndex());
                    affiliateWalletBank = affiliateBankList != null && !affiliateBankList.isEmpty() ? affiliateBankList.get(0) : null;
                    if (affiliateWalletBank == null || !validateBanks(affiliateWalletBank))
                    {
                        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_AIRTIME_BANK_NOT_FOUND, affiliate.getAffiliateName());
                        return response;
                    }
                    currentBalance = affiliateWalletBank.getBalance();
                    bankName = affiliateWalletBank.getBankName();
                }
                else
                {
                    String allowanceToUse = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                            "allowanceToUseForAirtimeTransfer");
                    logger_.info(allowanceToUse);
                    List<AffiliateAllowances> sourceAffiliateAllowanceList = AffiliateAllowancesLocalServiceUtil
                            .findByAffiliateIndex(affiliate.getAffiliateIndex());
                    logger_.info(sourceAffiliateAllowanceList);
                    if (sourceAffiliateAllowanceList != null && !sourceAffiliateAllowanceList.isEmpty())
                    {
                        List<AffiliateAllowances> sourceFilteredAllowanceList = sourceAffiliateAllowanceList.stream().filter(allowance -> {
                            try
                            {
                                if (allowance.getBankName().equals(allowanceToUse) && allowance.isWalletBank())
                                {
                                    return true;
                                }
                                return false;
                            }
                            catch (Exception e)
                            {
                                return false;
                            }
                        }).collect(Collectors.toList());
                        sourceWalletAllowance = sourceFilteredAllowanceList != null && !sourceFilteredAllowanceList.isEmpty()
                                ? sourceFilteredAllowanceList.get(0)
                                : null;
                    }
                    if (sourceWalletAllowance == null || !sourceWalletAllowance.isWalletBank())
                    {
                        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_AIRTIME_BANK_NOT_FOUND, affiliate.getAffiliateName());
                        return response;
                    }
                    logger_.info(sourceWalletAllowance);
                    currentBalance = sourceWalletAllowance.getBalance();
                    bankName = sourceWalletAllowance.getBankName();
                }
                double totalbalanceToDebit = fetchBalanceToDebit(ctx);
                if (totalbalanceToDebit != 0)
                {
                    if (currentBalance < totalbalanceToDebit)
                    {
                        response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_CREDIT_SHARING_INSUFFICIENT_BALANCE,
                                String.valueOf(totalbalanceToDebit));
                        return response;
                    }
                    logger_.info("Debiting amount..." + totalbalanceToDebit);
                    double updatedBalance = currentBalance - totalbalanceToDebit;
                    setOperationHistoryAttributes(ctx, bankName, currentBalance, updatedBalance);
                    if (isAssociateAffiliateWithPlan)
                    {
                        BankInstancesLocalServiceUtil.adjustBank(affiliateWalletBank, affiliate.getUserIndex(), "Debit", totalbalanceToDebit);
                    }
                    else
                    {
                        new AffiliateAllowanceTransferProcessor().adjustAllowance(sourceWalletAllowance, "Debit", totalbalanceToDebit);
                    }
                    ctx.setValue("skipPayment", "true");
                }
            }
            else
            {
                throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_AFFILIATE_NOT_FOUND_WITH_IDENTIFIER,
                        "affiliateMSISDN", "affiliateId");
            }
        }
        catch (SystemException | PortalException e)
        {
            logger_.info(e.getMessage());
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e, e.getMessage()));
        }
        catch (AlepoRollBackException e)
        {
            logger_.info(e.getMessage());
            response.setStatus(e);
        }
        catch (AlepoCustomException e)
        {
            logger_.info(e.getMessage());
            response.setStatus(e);
        }
        return response;
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    private void setOperationHistoryAttributes(DelegateContext ctx, String bankName, double currentBalance, double updatedBalance)
            throws PortalException, SystemException
    {
        SortedMap<String, Object> changedAttributes = new TreeMap<String, Object>();
        SortedMap<String, Object> originalAttributes = new TreeMap<String, Object>();
        Map<String, Object> changedAttributesMap = new HashMap<String, Object>();
        Map<String, Object> originalAttributesMap = new HashMap<String, Object>();
        changedAttributesMap.put("Bank new value", updatedBalance);
        changedAttributesMap.put("Balance", updatedBalance);
        originalAttributesMap.put("Bank old value", currentBalance);
        originalAttributesMap.put("Balance", currentBalance);
        changedAttributes.put(bankName, changedAttributesMap);
        originalAttributes.put(bankName, originalAttributesMap);
        DelegateContext ctxNew = new DelegateContext();
        ctxNew.setValue("affiliateName", ctx.getValue("affiliateName"));
        ctxNew.setValue("changedAttributes", changedAttributes);
        ctxNew.setValue("originalAttributes", originalAttributes);
        ctxNew.setUser(UserObjectThreadLocal.getObject().getUser());
        ctxNew.setOperationCode(ctx.getOperationCode());
        ctxNew.setSource(ctx.getSource());
        OperationsEvent event = OperationsEventLocalServiceUtil.getOperationsEvent(PipelineOperationsConstants.DEBITAFFILIATEWALLET);
        if (event != null && event.isOperationHistorySupported())
        {
            SubscriberOperationsHistoryUtil.writeOperationsHistory(event.getCommandName(), event, ctxNew);
        }
    }


    private double fetchBalanceToDebit(DelegateContext ctx)
    {
        if (ctx.containsKey("itemCostTotal"))
        {
            return GetterUtil.getDouble(ctx.getStringValue("itemCostTotal"), 0);
        }
        else if (ctx.containsKey("debitAmount"))
        {
            return GetterUtil.getDouble(ctx.getStringValue("debitAmount"), 0);
        }
        return 0;
    }


    private Affiliates fetchAffiliateFromContext(DelegateContext ctx) throws PortalException, SystemException
    {
        long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
        if (loggedInAffiliateIndex > 0)
        {
            return AffiliatesLocalServiceUtil.getAffiliates(loggedInAffiliateIndex);
        }
        else if (ctx.containsKey("affiliateMSISDN"))
        {
            return AffiliatesLocalServiceUtil.getAffiliatesByServiceIdentifier(ctx.getStringValue("affiliateMSISDN"));
        }
        else if (ctx.containsKey("affiliateId"))
        {
            return AffiliatesLocalServiceUtil.getAffiliates(ctx.getStringValue("affiliateId"));
        }
        return null;
    }


    public static double processContext(DelegateContext ctx) throws AlepoRollBackException, PortalException, SystemException
    {
        double walletBalance = 0d;
        Map<String, Object> ctxRequestMap = ctx.getKeyparamMap();
        if (MapUtils.isNotEmpty(ctxRequestMap))
        {
            for (Entry<String, Object> entry : ctxRequestMap.entrySet())
            {
                if (PostCreditLineUtil.containsBankName(entry))
                {
                    String bankName = entry.getKey().replace(BANK_PREFIX, "");
                    if (BankTypesLocalServiceUtil.getBankType(bankName).isWalletBank())
                    {
                        walletBalance += getBalance(bankName, ctx);
                    }
                }
            }
        }
        return walletBalance;
    }


    public Subscriber fetchSubscriber(DelegateContext ctx) throws AlepoRollBackException, PortalException, SystemException
    {
        Subscriber subscriber = null;
        String identifierValue = ctx.getStringValue("affiliateMSISDN");
        if (StringUtils.isNotEmpty(identifierValue) && !identifierValue.equalsIgnoreCase("null"))
        {
            SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                    .getSubscriptionIdentifierByIdentifierKeyAndValue("MSISDN", identifierValue);
            if (subscriptionIdentifier == null)
            {
                DelegateResponse delegateResp = new DelegateResponse();
                delegateResp.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_AFFILIATE_NOT_FOUND_WITH_IDENTIFIER, "MSISDN", identifierValue);
                throw new AlepoRollBackException(delegateResp);
            }
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriptionIdentifier.getSubscriberIndex());
        }
        else if (ctx.containsKey("affiliateId"))
        {
            String affiliateId = ctx.getStringValue("affiliateId");
            Affiliates affiliates = null;
            affiliates = AffiliatesLocalServiceUtil.getAffiliates(affiliateId);
            if (affiliates == null)
            {
                throw new AlepoRollBackException(ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND, affiliateId);
            }
            subscriber = SubscriberLocalServiceUtil.getSubscriber(affiliates.getUserIndex());
        }
        logger_.info("Affiliate got from context ::" + subscriber);
        return subscriber;
    }


    private static double getBalance(String bankName, DelegateContext ctx)
    {
        return GetterUtil.getDouble(String.valueOf(ctx.getValue(bankName + BALANCE_SUFIX)));
    }


    private boolean validateBanks(BankInstances walletBank)
    {
        try
        {
            if (walletBank.isWalletBank())
            {
                return true;
            }
        }
        catch (SystemException | PortalException e)
        {
            logger_.info(e.getMessage());
        }
        return false;
    }
}
