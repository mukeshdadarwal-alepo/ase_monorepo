package com.alepo.se.crm.subscriber.activity.porcessor.airtimetransfer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.ase.utils.PipelineOperationsConstants;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.affiliate.AffiliateAllowanceTransferProcessor;
import com.alepo.product.ase.common.utils.LiferayExtensionHelper;
import com.alepo.product.ase.model.AffiliateAllowances;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.product.ase.model.BankInstances;
import com.alepo.product.ase.model.OperationsEvent;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.SubscriptionIdentifier;
import com.alepo.product.ase.service.AffiliateAllowancesLocalServiceUtil;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.BankInstancesLocalServiceUtil;
import com.alepo.product.ase.service.BankTypesLocalServiceUtil;
import com.alepo.product.ase.service.OperationsEventLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.product.ase.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.product.ase.vo.helper.PostCreditLineUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.ResellerErrorCode;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.activity.porcessor.history.SubscriberOperationsHistoryUtil;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.security.auth.UserObjectThreadLocal;


/**
 * The class DebitAffiliateBankProcessor is used to debit Airtime wallet.
 */
public class DebitAffiliateBankProcessor extends RequestProcessor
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
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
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
                
                String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "associateAffiliateWithPlan");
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
					String allowanceToUse = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "allowanceToUseForAirtimeTransfer");
					logger_.info(allowanceToUse);
					List<AffiliateAllowances> sourceAffiliateAllowanceList = AffiliateAllowancesLocalServiceUtil.findByAffiliateIndex(affiliate.getAffiliateIndex());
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
		                sourceWalletAllowance = sourceFilteredAllowanceList != null && !sourceFilteredAllowanceList.isEmpty() ? sourceFilteredAllowanceList.get(0) : null;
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
                        response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_CREDIT_SHARING_INSUFFICIENT_BALANCE, String.valueOf(totalbalanceToDebit));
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
        Map valueMap = new HashMap<String, String>();
        valueMap.put("Bank old value", currentBalance);
        valueMap.put("Bank new value", updatedBalance);
        changedAttributes.put(bankName, valueMap);
        DelegateContext ctxNew = new DelegateContext();
        ctxNew.setValue("affiliateName", ctx.getValue("affiliateName"));
        ctxNew.setValue("changedAttributes", changedAttributes);
        ctxNew.setUser(UserObjectThreadLocal.getObject().getUser());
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
