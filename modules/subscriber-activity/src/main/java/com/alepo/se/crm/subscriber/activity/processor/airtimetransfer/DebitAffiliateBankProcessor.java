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
 * Handles the processing of debit transactions for affiliate bank accounts. This class
 * extends RequestProcessorAbstract to provide specific functionality for processing debit
 * requests, interacting with banking systems, and updating account balances.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DebitAffiliateBankProcessor extends RequestProcessorAbstract
{

    private static final String BALANCE_SUFIX = "_balance";
    private static final String BANK_PREFIX = "bank_";


    /**
     * Constructor for DebitAffiliateBankProcessor. Initializes a new instance of the
     * processor, potentially throwing a custom exception if initialization fails.
     *
     * @throws AlepoCustomException If there is an error during the creation of the
     *             processor instance.
     *
     * @AIGeneratedComment.
     */
    public DebitAffiliateBankProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a request encapsulated by the DelegateContext and returns a response.
     * This protected method is central to handling requests and may involve multiple
     * operations such as validating input, performing transactions, and updating
     * balances.
     *
     * @param ctx The DelegateContext containing all necessary data for processing the
     *            request.
     * @return The DelegateResponse object representing the outcome of the processed
     *         request.
     *
     * @AIGeneratedComment.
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


    /**
     * Sets the attributes related to the operation history in the DelegateContext. This
     * method updates the context with information about the bank operation, including the
     * bank name and balance changes.
     *
     * @param ctx The DelegateContext to be updated with operation history attributes.
     * @param bankName The name of the bank involved in the operation.
     * @param currentBalance The current balance before the operation.
     * @param updatedBalance The updated balance after the operation.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Fetches the amount of balance to be debited from the given DelegateContext. This
     * method calculates or retrieves the specific balance amount that needs to be
     * deducted based on the context.
     *
     * @param ctx The DelegateContext containing information necessary to determine the
     *            debit amount.
     * @return The amount of balance to debit.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves an Affiliates object from the provided DelegateContext. This method is
     * responsible for extracting affiliate information from the context, potentially
     * involving database queries.
     *
     * @param ctx The DelegateContext that contains the affiliate information.
     * @return The Affiliates object extracted from the context.
     * @throws PortalException If there are issues specific to the portal during the
     *             retrieval.
     * @throws SystemException If there is a system-level error encountered during the
     *             retrieval.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Processes the given DelegateContext to perform operations such as balance retrieval
     * or update. This static method acts as a utility for handling various
     * context-related tasks. Exceptions are thrown to indicate issues during the process.
     *
     * @param ctx The DelegateContext to be processed.
     * @return A double value resulting from the processing, which could be a balance or
     *         other calculated value.
     * @throws AlepoRollBackException If processing fails and a rollback is necessary.
     * @throws PortalException If there are portal-specific issues encountered during
     *             processing.
     * @throws SystemException If there is a system-level error during the processing.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Fetches the Subscriber object from the given DelegateContext. This method may
     * involve querying a database or calling external services to obtain the Subscriber
     * information. Exceptions are thrown if there are issues during the retrieval
     * process.
     *
     * @param ctx The DelegateContext from which to fetch the Subscriber.
     * @return The Subscriber object retrieved from the context.
     * @throws AlepoRollBackException If a rollback is necessary due to a failed
     *             operation.
     * @throws PortalException If there are issues specific to the portal during the fetch
     *             operation.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the balance for a specific bank given its name, using the provided
     * DelegateContext. This method may interact with external banking services or
     * databases to fetch the current balance.
     *
     * @param bankName The name of the bank for which to retrieve the balance.
     * @param ctx The DelegateContext containing relevant data and services for this
     *            operation.
     * @return The balance of the specified bank.
     *
     * @AIGeneratedComment.
     */
    private static double getBalance(String bankName, DelegateContext ctx)
    {
        return GetterUtil.getDouble(String.valueOf(ctx.getValue(bankName + BALANCE_SUFIX)));
    }


    /**
     * Validates the given BankInstances object to ensure it meets the required criteria
     * for processing. This may include checks such as verifying the bank status and
     * account validity.
     *
     * @param walletBank The BankInstances object representing the bank to validate.
     * @return true if the bank instance is valid for processing, false otherwise.
     *
     * @AIGeneratedComment.
     */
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
