/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;
import java.util.stream.Collectors;


/**
 * The class FetchSubscriberProcessor extends a request processor class to fetch the
 * subscriber details.
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateAirtimeRechargeProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates and fetches a new subscriber processor.
     *
     * @throws Exception the exception
     */
    public ValidateAirtimeRechargeProcessor() throws Exception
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
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return ValidateAirtimeRechargeProcessor(ctx);
    }


    /**
     * Fetches the subscriber details.
     *
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse ValidateAirtimeRechargeProcessor(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        if (ctx.containsKey("affiliateId"))
        {
            String affiliateId = ctx.getStringValue("affiliateId");
            Double transactionValue = GetterUtil.getDouble(ctx.getStringValue("transactionValue"), 0);
            double currentBalance = 0;
            boolean airtimeBankFound = false;
            boolean isWalletBank = false;
            boolean isUnlimitedBank = false;
            boolean sufficientCredit = false;
            try
            {
                Affiliates aff = AffiliatesLocalServiceUtil.getAffiliates(affiliateId);
                String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                        "associateAffiliateWithPlan");
                boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
                if (isAssociateAffiliateWithPlan)
                {
                    List<BankInstances> sourceAffiliateBankList = BankInstancesLocalServiceUtil.getAllBanksOfSubscriber(aff.getUserIndex());
                    BankInstances sourceWalletBank = sourceAffiliateBankList != null && !sourceAffiliateBankList.isEmpty()
                            ? sourceAffiliateBankList.get(0)
                            : null;
                    logger_.info("Affiliate Bank to be used: " + sourceWalletBank);
                    airtimeBankFound = (sourceWalletBank == null) ? false : true;
                    if (airtimeBankFound)
                    {
                        isWalletBank = sourceWalletBank.isWalletBank();
                        isUnlimitedBank = sourceWalletBank.getIsUnlimitedBank() == 1 ? true : false;
                        currentBalance = sourceWalletBank.getBalance();
                        sufficientCredit = currentBalance < transactionValue ? false : true;
                    }
                }
                else
                {
                    String allowanceToUse = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                            "allowanceToUseForAirtimeTransfer");
                    logger_.info(allowanceToUse);
                    List<AffiliateAllowances> sourceAffiliateAllowanceList = AffiliateAllowancesLocalServiceUtil
                            .findByAffiliateIndex(aff.getAffiliateIndex());
                    AffiliateAllowances sourceWalletAllowance = null;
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
                    logger_.info("Affiliate Bank to be used: " + sourceWalletAllowance);
                    airtimeBankFound = (sourceWalletAllowance == null) ? false : true;
                    if (airtimeBankFound)
                    {
                        isWalletBank = sourceWalletAllowance.isWalletBank();
                        isUnlimitedBank = sourceWalletAllowance.getIsUnlimitedBank();
                        currentBalance = sourceWalletAllowance.getBalance();
                        sufficientCredit = currentBalance < transactionValue ? false : true;
                    }
                }
                if (!airtimeBankFound || !isWalletBank)
                {
                    logger_.info(affiliateId + " don't have airtime (wallet bank).");
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_AIRTIME_BANK_NOT_FOUND, affiliateId);
                }
                else if (isUnlimitedBank)
                {
                    logger_.info("Unlimited Wallet Bank associated with " + affiliateId + " is not allowed.");
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_AIRTIME_BANKS_CANNOT_BE_USED, "Wallet Bank", affiliateId);
                }
                else if (!sufficientCredit)
                {
                    logger_.info("Insufficient balance, required greater than " + transactionValue);
                    response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_CREDIT_SHARING_INSUFFICIENT_BALANCE,
                            String.valueOf(transactionValue));
                }
            }
            catch (SystemException | PortalException e)
            {
                logger_.info("Failed to fetch the required data from the database.");
                response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_FAILED_TO_FETCH_THE_DATA_FROM_DB);
            }
        }
        return response;
    }
}
