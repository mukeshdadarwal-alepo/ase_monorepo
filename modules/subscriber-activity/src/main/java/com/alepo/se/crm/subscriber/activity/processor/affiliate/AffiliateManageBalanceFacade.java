package com.alepo.se.crm.subscriber.activity.processor.affiliate;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Map;


public final class AffiliateManageBalanceFacade
{

    private String operation = StringPool.BLANK;
    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    private AffiliateManageBalanceFacade()
    {// Default constructor
    }


    private AffiliateManageBalanceFacade(String operation)
    {
        this.operation = operation;
    }


    public static AffiliateManageBalanceFacade getInstance(String operation)
    {
        return new AffiliateManageBalanceFacade(operation);
    }


    /**
     * Debit the affiliates account balance on transfer note.
     * 
     * @param ctx the ctx
     * @return the delegate response
     */
    public DelegateResponse debitAffiliateSubscriberBalance(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "associateAffiliateWithPlan");
            boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
            String ispName = PropsUtil.get("ServiceProviderName");
            String transferFrom = String.valueOf(ctx.getValue("transferFrom"));
            String transferTo = String.valueOf(ctx.getValue("transferTo"));
            double inventoryCostTotal = GetterUtil.getDouble(ctx.getStringValue("chargeAmount"), 0d);
            Affiliates transferFromAffiliate = AffiliatesLocalServiceUtil.getAffiliates(transferFrom);
            Affiliates transferToAffiliate = AffiliatesLocalServiceUtil.getAffiliates(transferTo);
            String currencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
            boolean debitBalanceForPartnerType = debitBalanceForSourceAndDestPartnerType(transferFromAffiliate.getPartnerType(),
                    transferToAffiliate.getPartnerType());
            logger_.debug("checkDebitBalanceForPartnerType : " + debitBalanceForPartnerType + " transferFromAffiliate:" + transferFrom
                    + " transferTo :" + transferTo);
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(transferTo);
            double oldUserPaymentBalance = 0;
            double newUserPaymentBalance = 0;
            if (isAssociateAffiliateWithPlan)
            {
                oldUserPaymentBalance = subscriber.getUserPaymentBalance();
            }
            else
            {
                oldUserPaymentBalance = transferToAffiliate.getUserPaymentBalance();
            }
            ctx.setValue("OLD_USERPAYMENTBALANCE", oldUserPaymentBalance);
            if (!transferTo.equalsIgnoreCase(ispName) && debitBalanceForPartnerType && inventoryCostTotal > 0)
            {
                if (isAssociateAffiliateWithPlan)
                {
                    SubscriberLocalServiceUtil.debitFromUPB(subscriber, inventoryCostTotal);
                    newUserPaymentBalance = subscriber.getUserPaymentBalance();
                }
                else
                {
                    DecimalFormat df = new DecimalFormat(ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf").get("currencyFormat"));
                    double updatedUBP = transferToAffiliate.getUserPaymentBalance() - inventoryCostTotal;
                    transferToAffiliate.setUserPaymentBalance(GetterUtil.getDouble(df.format(updatedUBP), 0));
                    AffiliatesLocalServiceUtil.updateAffiliates(transferToAffiliate);
                    newUserPaymentBalance = transferToAffiliate.getUserPaymentBalance();
                }
                logger_.info("The affiliate account id debited " + currencySymbol + " " + inventoryCostTotal);
            }
            else
            {
                newUserPaymentBalance = oldUserPaymentBalance;
            }
            ctx.setValue("NEW_USERPAYMENTBALANCE", newUserPaymentBalance);
            response.setStatusKey(operation, InventoryErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoCustomException ex)
        {
            logger_.error(ex.getMessage());
            response.setStatus(ex);
        }
        catch (Exception ex)
        {
            logger_.error(ex.getMessage());
            response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_CREATE_TRANSFER_NOTE);
        }
        return response;
    }


    protected DelegateResponse checkAffiliateSubscriberBalance(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        double chargeAmount = GetterUtil.getDouble(ctx.getStringValue("chargeAmount"));
        Subscriber subscriber = null;
        double currentBalance = 0d;
        try
        {
            String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "associateAffiliateWithPlan");
            boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
            String transferFrom = String.valueOf(ctx.getValue("transferFrom"));
            String transferTo = String.valueOf(ctx.getValue("transferTo"));
            String ispName = PropsUtil.get("ServiceProviderName");
            Affiliates transferFromAffiliate = AffiliatesLocalServiceUtil.getAffiliates(transferFrom);
            Affiliates transferToAffiliate = AffiliatesLocalServiceUtil.getAffiliates(transferTo);
            boolean debitBalanceForPartnerType = debitBalanceForSourceAndDestPartnerType(transferFromAffiliate.getPartnerType(),
                    transferToAffiliate.getPartnerType());
            if (!transferTo.equalsIgnoreCase(ispName) && debitBalanceForPartnerType && chargeAmount > 0)
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(String.valueOf(ctx.getValue("subscriberId")));
                if (isAssociateAffiliateWithPlan)
                {
                    currentBalance = subscriber.balanceWithMaxDebt();
                }
                else
                {
                    currentBalance = transferToAffiliate.balanceWithMaxDebt();
                }
                logger_.info("Affiliate current balance : " + currentBalance + " charge amount :+" + chargeAmount
                        + ", effective balance after deduction " + (currentBalance - chargeAmount));
                if (currentBalance < chargeAmount)
                {
                    // insufficient balance
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INSUFFICIENT_BALANCE,
                            String.valueOf(currentBalance), String.valueOf(chargeAmount));
                }
            }
        }
        catch (NoSuchSubscriberException e)
        {
            logger_.trace(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_DETAIL);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_DETAIL);
        }
        catch (Exception e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED, e.getMessage());
        }
        return response;
    }


    /**
     * Returns the debit balance for partner type.
     * 
     * @param j
     * 
     * @param i
     * 
     * @return the debit balance for partner type
     * @throws SystemException the system exception
     * @throws AlepoCustomException the alepo custom exception
     */
    public static boolean debitBalanceForSourceAndDestPartnerType(int sourcePartnerType, int destPartnerType)
            throws SystemException, AlepoCustomException
    {
        Map<String, String> configuration = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "DebitBalanceForPartnerType");
        String debitBalanceForDestPartnerType = configuration.get(String.valueOf(sourcePartnerType));
        return debitBalanceForDestPartnerType != null
                ? Arrays.asList(debitBalanceForDestPartnerType.split(",")).stream().map(s -> Integer.parseInt(s))
                        .anyMatch(i -> (i == destPartnerType))
                : false;
    }


    /**
     * Return check if debit allowed for the given affiliate.
     * 
     * @param j
     * 
     * @param i
     * 
     * @return the debit balance for partner type
     * @throws SystemException the system exception
     * @throws AlepoCustomException the alepo custom exception
     */
    public static boolean debitBalancePartnerType(int sourcePartnerType) throws SystemException, AlepoCustomException
    {
        String configuration = SystemConfigurationsLocalServiceUtil.get("PostAmountDebitBalanceForPartnerType");
        return configuration != null
                && Arrays.asList(configuration.split(",")).stream().map(s -> Integer.parseInt(s)).anyMatch(i -> (i == sourcePartnerType));
    }
}
