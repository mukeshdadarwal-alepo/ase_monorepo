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
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Map;


/**
 * The AffiliateManageBalanceFacade class is responsible for handling balance management
 * operations for affiliate subscribers. It provides methods to check and debit balances,
 * ensuring business rules and validations are enforced.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class AffiliateManageBalanceFacade
{

    private String operation = StringPool.BLANK;
    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Private default constructor for AffiliateManageBalanceFacade. Prevents
     * instantiation from outside the class to maintain singleton pattern.
     *
     * @AIGeneratedComment.
     */
    private AffiliateManageBalanceFacade()
    {// Default constructor
    }


    /**
     * Private constructor for AffiliateManageBalanceFacade that initializes an instance
     * with a specific operation. This is used internally to create instances with
     * predefined operations.
     *
     * @param operation The operation to associate with this instance.
     *
     * @AIGeneratedComment.
     */
    private AffiliateManageBalanceFacade(String operation)
    {
        this.operation = operation;
    }


    /**
     * Retrieves an instance of AffiliateManageBalanceFacade for a specific operation.
     * This method ensures that the correct instance is used for the given operation type.
     *
     * @param operation The name of the operation for which the instance is required.
     * @return An instance of AffiliateManageBalanceFacade tailored for the specified
     *         operation.
     *
     * @AIGeneratedComment.
     */
    public static AffiliateManageBalanceFacade getInstance(String operation)
    {
        return new AffiliateManageBalanceFacade(operation);
    }

    /**
     * Get tenant-specific ISP affiliate name using CompanyThreadLocal.
     * Multi-tenant: Constructs ISP name from company webId (e.g., "samsung" -> "samsungISP")
     *
     * @return ISP affiliate name for the current tenant
     */
    private String getIspAffiliateName()
    {
        try
        {
            long companyId = CompanyThreadLocal.getCompanyId();
            Company company = CompanyLocalServiceUtil.getCompany(companyId);
            String webId = company.getWebId();
            if (webId != null)
            {
                StringBuilder builder = new StringBuilder();
                int dotIndex = webId.indexOf('.');
                if (dotIndex > 0)
                {
                    builder.append(webId, 0, dotIndex);
                }
                else
                {
                    builder.append(webId);
                }
                builder.append("ISP");
                return builder.toString();
            }
        }
        catch (Exception e)
        {
            logger_.error("Error getting ISP affiliate name for companyId: " + CompanyThreadLocal.getCompanyId(), e);
        }
        return "rootISP";
    }


    /**
     * Debits the balance of an affiliate subscriber based on the provided context. This
     * method performs the actual balance deduction after necessary validations.
     *
     * @param ctx The context with information required to perform the debit operation.
     * @return A response object with the result of the debit operation.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse debitAffiliateSubscriberBalance(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "associateAffiliateWithPlan");
            boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
            String ispName = getIspAffiliateName();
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


    /**
     * Checks the balance of an affiliate subscriber within a given context. This method
     * is used to verify if the subscriber has sufficient balance before proceeding with
     * an operation.
     *
     * @param ctx The context containing affiliate subscriber information.
     * @return A response object with the result of the balance check.
     *
     * @AIGeneratedComment.
     */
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
            String ispName = getIspAffiliateName();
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
     * Debits the balance for both source and destination partner types. This method
     * ensures that transactions affecting both partners are processed.
     *
     * @param sourcePartnerType The source partner type for the debit operation.
     * @param destPartnerType The destination partner type for the debit operation.
     * @return True if the debit operation is successful for both partners, false
     *         otherwise.
     *
     * @AIGeneratedComment.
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
     * Attempts to debit the balance for a given source partner type. This method checks
     * if the balance is sufficient and performs the debit operation.
     *
     * @param sourcePartnerType The partner type whose balance is to be debited.
     * @return True if the balance was successfully debited, false if insufficient
     *         balance.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoCustomException If there is a custom exception defined by Alepo.
     *
     * @AIGeneratedComment.
     */
    public static boolean debitBalancePartnerType(int sourcePartnerType) throws SystemException, AlepoCustomException
    {
        String configuration = SystemConfigurationsLocalServiceUtil.get("PostAmountDebitBalanceForPartnerType");
        return configuration != null
                && Arrays.asList(configuration.split(",")).stream().map(s -> Integer.parseInt(s)).anyMatch(i -> (i == sourcePartnerType));
    }
}
