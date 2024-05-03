/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.paymentpromotion;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.billing.exception.NoSuchCashRegisterException;
import com.alepo.se.crm.billing.model.CashRegister;
import com.alepo.se.crm.billing.service.CashRegisterLedgerLocalServiceUtil;
import com.alepo.se.crm.billing.service.CashRegisterLocalServiceUtil;
import com.alepo.se.crm.inventory.model.AirtimeReversals;
import com.alepo.se.crm.inventory.service.AirtimeReversalsLocalServiceUtil;
import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * @author alepo
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class PostPaymentCashRegisterProcessor extends RequestProcessorAbstract
{

    private final String UPDATE_DISPATCH_ORDER = "updateDispatchOrder";
    private final String UPDATE_AIRTIME_REVERSAL = "updateAirtimeReversal";
    private static Log logger = LogFactoryUtil.getLog(PostPaymentCashRegisterProcessor.class);


    /**
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public PostPaymentCashRegisterProcessor() throws AlepoCustomException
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
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
        String transactionType = String.valueOf(ctx.getValue("transactionType"));
        String remarks = String.valueOf(ctx.getValue("operationComment"));
        String subscriberId = String.valueOf(ctx.getValue("subscriberId"));
        Affiliates affiliates = null;
        try
        {
            if (StringUtils.isNotEmpty(subscriberId))
            {
                affiliates = AffiliatesLocalServiceUtil.getAffiliates(subscriberId);
            }
            if (affiliates == null)
            {
                if (operation.equalsIgnoreCase("postAmount"))
                {
                    remarks += " This payment is made against postpayment with  payment number = " + ctx.getValue("paymentNumber", "");
                    int paymentNumber = Integer.parseInt(ctx.getValue("paymentNumber").toString());
                    double amount = GetterUtil.getDouble(ctx.getValue("amount").toString());
                    int paymentMethod = GetterUtil.getInteger(ctx.getValue("paymentMethod").toString());
                    validateAndlogCashLegder(paymentNumber, remarks, transactionType, amount, paymentMethod, null, 0d);
                }
                else if (ctx.containsKey("paymentMethod"))
                {
                    String subscribeIndex = String.valueOf(ctx.getValue("subscriberIndex"));
                    if (ctx.getStringValue("transactionType").equalsIgnoreCase("Credit"))
                        setDispatchOrderRewardPoint(ctx, subscribeIndex);
                    else if (ctx.getStringValue("transactionType").equalsIgnoreCase("Debit")
                            && ctx.getOperationCode().equalsIgnoreCase("reverseAirtime"))
                    {
                        setAirtimeReversalRewardPoint(ctx, subscribeIndex);
                        setOperationHistoryAttributesForAirtimeReversal(ctx);
                    }
                    JSONArray paymethodArray = JSONFactoryUtil.createJSONArray(ctx.getValue("paymentMethod").toString());
                    logger_.info("array..." + paymethodArray.length());
                    remarks = ctx.getValue("remark", "") + ". " + remarks;
                    for (int i = 0; i < paymethodArray.length(); i++)
                    {
                        JSONObject jsonObjects = paymethodArray.getJSONObject(i);
                        int paymentMethod = Integer.parseInt(jsonObjects.getString("PaymentMethod"));
                        double amount = GetterUtil.getDouble(jsonObjects.getString("Amount"));
                        double changeReturn = paymentMethod == 0 ? GetterUtil.getDouble(jsonObjects.getString("CashReturn"), 0d) : 0d;
                        String number = jsonObjects.getString("Number");
                        int dispatchOrderIndex = Integer.parseInt(String.valueOf(ctx.getValue("DispatchOrderIndex")));
                        validateAndlogCashLegder(dispatchOrderIndex, remarks, transactionType, amount, paymentMethod, number, changeReturn);
                    }
                }
            }
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error Occurred while creating cash ledger :" + e.getMessage());
            response.setStatus(e);
        }
        catch (NoSuchCashRegisterException e)
        {
            logger_.info("Cash Register not registerd so skipping payment in cash register..");
            response.setStatusKey(operation, SubscriberActivityErrorKeys.NO_CASH_REGISTER_NOT_ASSIGNED, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error("Error Occurred while creating cash ledger :" + e.getMessage());
            response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED, e.getMessage());
        }
        catch (PortalException e)
        {
            logger_.error("Error Occurred while creating cash ledger :" + e.getMessage());
            response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger.error(e);
        }
        return response;
    }


    private void validateAndlogCashLegder(int reference, String remarks, String transactionType, double amount, int paymentMethod, String number,
            double changeReturn) throws AlepoCustomException, NoSuchCashRegisterException, SystemException, PortalException
    {
        long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
        double logAmount = amount;
        if (loggedInAffiliateIndex > 0)
        {
            Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(loggedInAffiliateIndex);
            if (affiliate.getPartnerType() != 3)
            {
                if ("Debit".equalsIgnoreCase(transactionType))
                {
                    logAmount = -logAmount;
                }
                String screenName = LiferayExtensionHelper.getLoggedInUserScreenName();
                CashRegister cashRegister = CashRegisterLocalServiceUtil.getCashRegisterAsignee(screenName);
                if (cashRegister.getStatus() == 0)
                {
                    throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_REGISTER_CLOCKIN_ERROR,
                            cashRegister.getCashRegisterId());
                }
                if (paymentMethod == 0)
                {
                    cashRegister.setCurrentBalance(cashRegister.getCurrentBalance() + logAmount - changeReturn);
                }
                CashRegisterLocalServiceUtil.updateCashRegister(cashRegister);
                CashRegisterLedgerLocalServiceUtil.logCashRegisterLedger(cashRegister.getPrimaryKey(), logAmount, transactionType, remarks, null,
                        screenName, operation, reference, paymentMethod, number, changeReturn);
            }
            else
            {
                logger_.info("Cash Register functionality is aplicable for internal affiliates only");
            }
        }
        else
        {
            logger_.info("Cash Register functionality is aplicable for internal affilaites");
        }
    }


    private void setAirtimeReversalRewardPoint(DelegateContext ctx, String subscribeIndex) throws AlepoRollBackException
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery(UPDATE_AIRTIME_REVERSAL);
            query = query.replace("REWARD_POINT", "'" + getRewardPoint(subscribeIndex) + "'");
            query = query.replace("AIRTIME_REVERSAL_INDEX", ctx.getStringValue("AIRTIMEREVERSALINDEX"));
            logger.info("Executing query:" + query);
            int count = CustomQueryLocalServiceUtil.queryExecute(query, null);
            if (count > 0)
                logger.info("Updated 1 record in Airtime Reversal table under index:" + ctx.getStringValue("AIRTIMEREVERSALINDEX"));
        }
        catch (SystemException e)
        {
            logger.error(e);
        }
    }


    private void setDispatchOrderRewardPoint(DelegateContext ctx, String subscribeIndex) throws AlepoRollBackException
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery(UPDATE_DISPATCH_ORDER);
            query = query.replace("REWARD_POINT", "'" + getRewardPoint(subscribeIndex) + "'");
            query = query.replace("DISPATCH_ORDER_INDEX", String.valueOf(ctx.getValue("dispatchOrderIndex")));
            logger.info("Executing query:" + query);
            int count = CustomQueryLocalServiceUtil.queryExecute(query, null);
            if (count > 0)
                logger.info("Updated 1 record in dispatch order table under index:" + String.valueOf(ctx.getValue("dispatchOrderIndex")));
        }
        catch (SystemException e)
        {
            logger.error(e);
        }
    }


    private String getRewardPoint(String subscribeIndex) throws SystemException
    {
        StringBuffer str = new StringBuffer("");
        if (!StringUtils.isBlank(subscribeIndex) && !subscribeIndex.equalsIgnoreCase("null"))
        {
            List<SubscriberRewardPoint> rewardPoints = SubscriberRewardPointLocalServiceUtil.getActiveRewardPoints(Long.valueOf(subscribeIndex));
            logger.info("REWARD POINTS:" + rewardPoints);
            if (!rewardPoints.isEmpty())
            {
                for (SubscriberRewardPoint rewardPoint : rewardPoints)
                {
                    str.append(rewardPoint.getRewardPoint());
                    str.append(" valid up to ");
                    str.append(rewardPoint.getExpiryDateString());
                    str.append(",");
                }
            }
            else
            {
                str.append("0");
            }
        }
        else
        {
            str.append("0");
        }
        return str.toString();
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    private void setOperationHistoryAttributesForAirtimeReversal(DelegateContext ctx) throws PortalException, SystemException
    {
        DelegateResponse response = new DelegateResponse();
        String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                "associateAffiliateWithPlan");
        boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
        try
        {
            Affiliates affiliate = (Affiliates) ctx.getValue("affiliate");
            long subscriberIndex = GetterUtil.getLong(ctx.getStringValue("subscriberIndex"), 0);
            String bankName = ctx.getStringValue("bankname");
            List<BankInstances> subscribersFilteredBankList = null;
            if (affiliate != null && subscriberIndex > 0)
            {
                double costTotal = 0;
                if (StringUtils.isNotBlank(ctx.getStringValue("costTotal")))
                    costTotal = Double.valueOf(ctx.getStringValue("costTotal"));
                List<BankInstances> subscribersBankListBankList = BankInstancesLocalServiceUtil.getAllBanksOfSubscriber(subscriberIndex);
                BankInstances subscribersWalletBank = null;
                if (subscribersBankListBankList.size() > 0)
                {
                    subscribersFilteredBankList = subscribersBankListBankList.stream().filter(subscriberBank -> {
                        try
                        {
                            if (subscriberBank.isWalletBank() && subscriberBank.getBankName().equals(bankName))
                                return true;
                            return false;
                        }
                        catch (Exception e)
                        {
                            return false;
                        }
                    }).collect(Collectors.toList());
                    subscribersWalletBank = subscribersFilteredBankList != null && !subscribersFilteredBankList.isEmpty()
                            ? subscribersFilteredBankList.get(0)
                            : null;
                }
                if (subscribersWalletBank != null)
                {
                    int airtimeReversalIndex = GetterUtil.getInteger(ctx.getStringValue("AIRTIMEREVERSALINDEX"), 0);
                    AirtimeReversals airtimereversals = AirtimeReversalsLocalServiceUtil.getAirtimeReversals(airtimeReversalIndex);
                    String comments = "";
                    if (airtimereversals != null)
                        comments = airtimereversals.getComments();
                    SortedMap<String, Object> changedAttributes = new TreeMap<String, Object>();
                    SortedMap<String, Object> originalAttributes = new TreeMap<String, Object>();
                    Map<String, Object> changedAttributesMap = new HashMap<String, Object>();
                    Map<String, Object> originalAttributesMap = new HashMap<String, Object>();
                    originalAttributesMap.put("Bank old value", subscribersWalletBank.getBalance() + costTotal);
                    originalAttributesMap.put("Balance", subscribersWalletBank.getBalance() + costTotal);
                    changedAttributesMap.put("Bank new value", (subscribersWalletBank.getBalance()));
                    changedAttributesMap.put("Balance", (subscribersWalletBank.getBalance()));
                    originalAttributes.put(subscribersWalletBank.getBankName(), originalAttributesMap);
                    changedAttributes.put(subscribersWalletBank.getBankName(), changedAttributesMap);
                    DelegateContext ctxNew = new DelegateContext();
                    ctxNew.setValue("operationComment", comments);
                    ctxNew.setValue("subscriberIndex", String.valueOf(subscriberIndex));
                    ctxNew.setValue("changedAttributes", changedAttributes);
                    ctxNew.setValue("originalAttributes", originalAttributes);
                    ctxNew.setUser(UserObjectThreadLocal.getObject().getUser());
                    ctxNew.setOperationCode(ctx.getOperationCode());
                    ctxNew.setSource(ctx.getSource());
                    OperationsEvent event = OperationsEventLocalServiceUtil.getOperationsEvent(ctx.getOperationCode());
                    if (event != null && event.isOperationHistorySupported())
                    {
                        SubscriberOperationsHistoryUtil.writeOperationsHistory(event.getCommandName(), event, ctxNew);
                    }
                    changedAttributes = new TreeMap<String, Object>();
                    originalAttributes = new TreeMap<String, Object>();
                    changedAttributesMap = new HashMap<String, Object>();
                    originalAttributesMap = new HashMap<String, Object>();
                    costTotal = Double.valueOf(ctx.getStringValue("affiliateCreditedAmount"));
                    if (isAssociateAffiliateWithPlan)
                    {
                        List<BankInstances> affiliateBankList = BankInstancesLocalServiceUtil.getAllBanksOfSubscriber(affiliate.getUserIndex());
                        BankInstances affiliateWalletBank = affiliateBankList != null && !affiliateBankList.isEmpty()
                                ? affiliateBankList.get(0)
                                : null;
                        originalAttributesMap.put("Bank old value", affiliateWalletBank.getBalance() - costTotal);
                        originalAttributesMap.put("Balance", affiliateWalletBank.getBalance() - costTotal);
                        changedAttributesMap.put("Bank new value", (affiliateWalletBank.getBalance()));
                        changedAttributesMap.put("Balance", (affiliateWalletBank.getBalance()));
                        changedAttributes.put(affiliateWalletBank.getBankName(), changedAttributesMap);
                        originalAttributes.put(affiliateWalletBank.getBankName(), originalAttributesMap);
                    }
                    else
                    {
                        AffiliateAllowances sourceWalletAllowance = null;
                        String allowanceToUse = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                                "allowanceToUseForAirtimeTransfer");
                        List<AffiliateAllowances> sourceAffiliateAllowanceList = AffiliateAllowancesLocalServiceUtil
                                .findByAffiliateIndex(affiliate.getAffiliateIndex());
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
                        }
                        originalAttributesMap.put("Bank old value", subscribersWalletBank.getBalance() - costTotal);
                        originalAttributesMap.put("Balance", subscribersWalletBank.getBalance() - costTotal);
                        changedAttributesMap.put("Bank new value", (sourceWalletAllowance.getBalance()));
                        changedAttributesMap.put("Balance", (sourceWalletAllowance.getBalance()));
                        originalAttributes.put(sourceWalletAllowance.getBankName(), originalAttributesMap);
                        changedAttributes.put(sourceWalletAllowance.getBankName(), changedAttributesMap);
                    }
                    logger.info("Changed values: " + changedAttributes);
                    ctxNew = new DelegateContext();
                    ctxNew.setValue("operationComment", comments);
                    ctxNew.setValue("affiliateName", affiliate.getAffiliateName());
                    ctxNew.setValue("changedAttributes", changedAttributes);
                    ctxNew.setValue("originalAttributes", originalAttributes);
                    ctxNew.setUser(UserObjectThreadLocal.getObject().getUser());
                    logger_.info("ctx..." + ctx.getKeyparamMap());
                    ctxNew.setOperationCode(ctx.getOperationCode());
                    ctxNew.setSource(ctx.getSource());
                    event = OperationsEventLocalServiceUtil.getOperationsEvent(PipelineOperationsConstants.CREDITAFFILIATEWALLET);
                    if (event != null && event.isOperationHistorySupported())
                    {
                        SubscriberOperationsHistoryUtil.writeOperationsHistory(event.getCommandName(), event, ctxNew);
                    }
                }
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.error(e.getMessage());
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e, e.getMessage()));
        }
    }
}
