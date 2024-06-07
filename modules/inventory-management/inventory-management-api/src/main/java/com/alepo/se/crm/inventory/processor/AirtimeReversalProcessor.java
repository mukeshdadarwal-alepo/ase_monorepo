package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.AirtimeReversals;
import com.alepo.se.crm.inventory.model.DispatchOrder;
import com.alepo.se.crm.inventory.model.DispatchOrderDetail;
import com.alepo.se.crm.inventory.service.AirtimeReversalsLocalServiceUtil;
import com.alepo.se.crm.inventory.service.DispatchOrderDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.DispatchOrderLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.model.AirTimeReversalPolicy;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AirTimeReversalPolicyLocalServiceUtil;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.simple.JSONArray;
import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class AirtimeReversalProcessor extends RequestProcessor
{

    private static Log logger = LogFactoryUtil.getLog(AirtimeReversalProcessor.class);
    private final static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final String TIMELIMIT_QUERY_ID = "airtimereversal.timelimit";
    private final String BALANCE_QUERY_ID = "airtimereversal.balance";
    private final String NEWFLOW_BALANCE_QUERY_ID = "airtimereversal.newflowbalance";
    private final String USER_QUERY_ID = "airtimereversal.userid";
    private final String AFFILIATE_QUERY_ID = "airtimereversal.affiliatedata";
    private final String SUBSCRIBER_QUERY_ID = "airtimereversal.userindex";
    private final String LOGREFILLHISTORY_ALLOWANCE_QUERYID = "logrefillhistory.allowance";
    private final String LOGREFILLHISTORY_QUERYID = "logrefillhistory";
    private boolean isAssociateAffiliateWithPlan;


    public AirtimeReversalProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
        validateAirtimeReversal(ctx, delegateResponse);
        if (delegateResponse.getStatusKey().equalsIgnoreCase(InventoryErrorKeys.KEY_SUCCESS))
        {
            debitCreditBalance(ctx, delegateResponse);
        }
        if (delegateResponse.getStatusKey().equalsIgnoreCase(InventoryErrorKeys.KEY_SUCCESS))
        {
            setContextForPostPaymentCashRegisterProcessor(ctx, delegateResponse);
        }
        return delegateResponse;
    }


    private void validateAirtimeReversal(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        try
        {
            String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "associateAffiliateWithPlan");
            isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
            long dispatchItemIndex = Long.parseLong(ctx.getStringValue("dispatchItemIndex"));
            DispatchOrderDetail dipatchOrderDetails = DispatchOrderDetailLocalServiceUtil.getDispatchOrderDetail(dispatchItemIndex);
            AirtimeReversals ar = AirtimeReversalsLocalServiceUtil.fetchBydispatchOrderDetailIndex(dispatchItemIndex);
            if (ar != null)
            {
                logger.debug("Airtime for the dispatch order detail index " + dispatchItemIndex + " is already reversed");
                delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_OBJECT_NOT_FOUND, "Selected airtime is already reversed");
                return;
            }
            long dispatchOrderIndex = dipatchOrderDetails.getDispatchOrderIndex();
            DispatchOrder dispatchOrder = DispatchOrderLocalServiceUtil.getDispatchOrder(dispatchOrderIndex);
            long affiliateIndex = dispatchOrder.getAffiliateIndex();
            Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
            if (!validatePolicySet(ctx, delegateResponse, affiliate))
            {
                return;
            }
            DynamicQuery query = AirTimeReversalPolicyLocalServiceUtil.dynamicQuery()
                    .add(RestrictionsFactoryUtil.eq("affiliateIndex", affiliateIndex));
            List<AirTimeReversalPolicy> airtimeReversalPolicyList = (List) AirTimeReversalPolicyLocalServiceUtil.dynamicQuery(query);
            AirTimeReversalPolicy airtimeReversalPolicy = null;
            if (airtimeReversalPolicyList.size() > 0)
                airtimeReversalPolicy = airtimeReversalPolicyList.get(0);
            else
                airtimeReversalPolicy = AirTimeReversalPolicyLocalServiceUtil.getAirTimeReversalPolicy(affiliate.getAirtimeReversalPolicyIndex());
            if (!validateReversalExceeded(ctx, delegateResponse, dispatchOrder, airtimeReversalPolicy))
            {
                return;
            }
            if (!validateReversalTimeLimit(ctx, delegateResponse, airtimeReversalPolicy, affiliateIndex))
            {
                return;
            }
            if (!validateSufficientBalance(ctx, delegateResponse, affiliate.getUserIndex(), dispatchOrder, dipatchOrderDetails))
            {
                return;
            }
            createAirtimeReversal(dipatchOrderDetails, dispatchOrder, ctx.getStringValue("remarks"), ctx);
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Error while getting dispatch order details", e);
            delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_OBJECT_NOT_FOUND, "Airtime Reversal Details not found");
        }
    }


    private boolean validatePolicySet(DelegateContext ctx, DelegateResponse delegateResponse, Affiliates affiliate)
    {
        if (affiliate.getAirtimeReversalPolicyIndex() == null || affiliate.getAirtimeReversalPolicyIndex() == 0)
        {
            logger.error("No Airtime reversal policy linked to this affiliate");
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_AIRTIME_REVERSAL_POLICY_NOT_SET);
            return false;
        }
        return true;
    }


    private boolean validateReversalExceeded(DelegateContext ctx, DelegateResponse delegateResponse, DispatchOrder dispatchOrder,
            AirTimeReversalPolicy airtimeReversalPolicy)
    {
        long time = airtimeReversalPolicy.getReversalTimeLimit() * 60;
        int unit = airtimeReversalPolicy.getReversalTimeUnit();
        if (unit == 0)
        {// Hours
            time = time * 60;
        }
        LocalDateTime dispatchDate = LocalDateTime.ofInstant(dispatchOrder.getDispatchDate().toInstant(), ZoneId.systemDefault()).plusSeconds(time);
        if (!dispatchDate.isAfter(LocalDateTime.now()))
        {
            logger.error("Airtime reversal time exceeded");
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_AIRTIME_REVERSAL_TIME_EXCEEDED);
            return false;
        }
        return true;
    }


    private boolean validateReversalTimeLimit(DelegateContext ctx, DelegateResponse delegateResponse, AirTimeReversalPolicy airtimeReversalPolicy,
            long affiliateId) throws SystemException
    {
        Long day = airtimeReversalPolicy.getLimitPerDay();
        Long month = airtimeReversalPolicy.getLimitPerMonth();
        LocalDateTime monthStart = LocalDateTime.now().withDayOfMonth(1).withHour(0).withMinute(0).withSecond(0);
        LocalDateTime monthEnd = monthStart.plusMonths(1).withDayOfMonth(1).minusSeconds(1);
        LocalDateTime dayStart = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0);
        LocalDateTime dayEnd = dayStart.plusDays(1).minusSeconds(1);
        String query = SqlQueriesUtil.getInstance().getQuery(TIMELIMIT_QUERY_ID);
        if (day > 0)
        {
            String dayQuery = query.replace("SELECT_CLAUSE", "COUNT(*)");
            dayQuery = dayQuery.replace("WHERE_CLAUSE",
                    "AFFILIATEINDEX=" + affiliateId + " and TRANSACTIONDATE between '" + dayStart.format(dtf) + "' AND '" + dayEnd.format(dtf) + "'");
            logger.info("Executing query:" + dayQuery);
            List<Object> count = (List) CustomQueryLocalServiceUtil.queryResultSet(dayQuery, 0, 10);
            String countString = String.valueOf(count.get(0));
            logger.info("Daily Count :" + countString);
            if (countString != null && (Long.parseLong(countString) >= day))
            {
                logger.error("Airtime reversal daily limit reached");
                delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_AIRTIME_REVERSAL_LIMIT_REACHED, day.toString(), "day");
                return false;
            }
        }
        if (month > 0)
        {
            String monthQuery = query.replace("SELECT_CLAUSE", "COUNT(*)");
            monthQuery = monthQuery.replace("WHERE_CLAUSE", "AFFILIATEINDEX=" + affiliateId + " and TRANSACTIONDATE between '"
                    + monthStart.format(dtf) + "' AND '" + monthEnd.format(dtf) + "'");
            logger.info("Executing query:" + monthQuery);
            List<Object> count = (List) CustomQueryLocalServiceUtil.queryResultSet(monthQuery, 0, 10);
            String countString = String.valueOf(count.get(0));
            logger.info("Monthly Count :" + countString);
            if (countString != null && (Long.parseLong(countString) >= month))
            {
                logger.error("Airtime reversal monthly limit reached");
                delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_AIRTIME_REVERSAL_LIMIT_REACHED, month.toString(),
                        "month");
                return false;
            }
        }
        return true;
    }


    @SuppressWarnings("unchecked")
    private boolean validateSufficientBalance(DelegateContext ctx, DelegateResponse delegateResponse, long affiliateUserIndex,
            DispatchOrder dispatchOrder, DispatchOrderDetail dipatchOrderDetails) throws SystemException
    {
        String query;
        logger_.info(dispatchOrder);
        if (isAssociateAffiliateWithPlan)
        {
            query = SqlQueriesUtil.getInstance().getQuery(BALANCE_QUERY_ID);
            query = query.replace("[AFFILIATEIDX]", "'" + affiliateUserIndex + "'");
        }
        else
        {
            query = SqlQueriesUtil.getInstance().getQuery(NEWFLOW_BALANCE_QUERY_ID);
            query = query.replace("[AFFILIATEIDX]", "'" + dispatchOrder.getAffiliateIndex() + "'");
        }
        query = query.replace("[IDENVALUE]", "'" + dispatchOrder.getCustomerMobile() + "'");
        logger.info("Executing query:" + query);
        List<Object[]> balanceData = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
        Object[] data = balanceData.get(0);
        Double balance = Double.valueOf(String.valueOf(data[1]));
        String bankName = String.valueOf(data[0]);
        // SER-9225
        long dispatchItemIndex = Long.parseLong(ctx.getStringValue("dispatchItemIndex"));
        String query1 = SqlQueriesUtil.getInstance().getQuery(LOGREFILLHISTORY_ALLOWANCE_QUERYID);
        query1 = query1.replace("SELECT_CLAUSE", "SUBSTRING_INDEX(allowances,\";;\",-1)");
        query1 = query1.replace("WHERE_CLAUSE", String.valueOf(dispatchItemIndex));
        logger.info("Executing query for getting reversal amount:" + query1);
        List<Object> allowance = (List) CustomQueryLocalServiceUtil.queryResultSet(query1, 0, 10);
        String allowanceString = String.valueOf(allowance.get(0));
        logger.info("Bank Name : " + bankName + " Balance :" + balance + " allowanceString :" + allowanceString);
        ctx.setValue("bankname", bankName);
        if (Double.valueOf(allowanceString) > balance)
        {
            logger.error("Not sufficient balance for reversal");
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_AIRTIME_REVERSAL_INSUFFICIENT_AMOUNT);
            return false;
        }
        return true;
    }


    private void createAirtimeReversal(DispatchOrderDetail dispatchOrderDetails, DispatchOrder dispatchOrder, String remarks, DelegateContext ctx)
            throws SystemException
    {
        try
        {
            Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(dispatchOrder.getAffiliateIndex());
            String query = SqlQueriesUtil.getInstance().getQuery(SUBSCRIBER_QUERY_ID);
            query = query.replace("WHERE_CLAUSE", "IDENTIFIERVALUE=" + dispatchOrder.getCustomerMobile());
            logger.info("Executing query:" + query);
            List<Object> balanceData = CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
            Object data = balanceData.get(0);
            String userIndex = data.toString();
            long counter = CounterLocalServiceUtil.increment(AirtimeReversals.class.getName());
            AirtimeReversals airtimereversals = AirtimeReversalsLocalServiceUtil.createAirtimeReversals(counter);
            airtimereversals.setAffiliateIndex(dispatchOrder.getAffiliateIndex());
            airtimereversals.setDispatchOrderDetailIndex(dispatchOrderDetails.getDispatchOrderDetailIndex());
            airtimereversals.setSalesOrderIndex(dispatchOrder.getSalesOrderIndex());
            airtimereversals.setSerialNumber(dispatchOrderDetails.getSerialNumber());
            airtimereversals.setSystemUserIndex(dispatchOrder.getSystemUserIndex());
            airtimereversals.setTransactionDate(new Date());
            airtimereversals.setComments(remarks);
            airtimereversals.setDebitedFrom(Long.valueOf(userIndex));
            airtimereversals.setCreditedTo(affiliates.getUserIndex());
            airtimereversals.setGlCode(535);
            ctx.setValue("subscriberIndex", userIndex);
            ctx.setValue("userIndex", userIndex);
            ctx.setValue("AIRTIMEREVERSALINDEX", airtimereversals.getAirtimeReversalIndex());
            ctx.setValue("dispatchOrderIndex", dispatchOrder.getDispatchOrderIndex());
            ctx.setValue("affiliateUserIndex", affiliates.getUserIndex());
            String currencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
            ctx.setValue("currencySymbol", currencySymbol);
            AirtimeReversalsLocalServiceUtil.addAirtimeReversals(airtimereversals);
            markAsReturnedAndUpdateDetail(dispatchOrderDetails);
        }
        catch (PortalException e)
        {
            logger.error(e);
        }
    }


    private void markAsReturnedAndUpdateDetail(DispatchOrderDetail dispatchOrderDetail)
    {
        dispatchOrderDetail.setIsReturned(true);
        DispatchOrderDetailLocalServiceUtil.updateDispatchOrderDetail(dispatchOrderDetail);
    }


    private void debitCreditBalance(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        try
        {
            long dispatchItemIndex = Long.parseLong(ctx.getStringValue("dispatchItemIndex"));
            DispatchOrderDetail dipatchOrderDetails = DispatchOrderDetailLocalServiceUtil.getDispatchOrderDetail(dispatchItemIndex);
            long dispatchOrderIndex = dipatchOrderDetails.getDispatchOrderIndex();
            DispatchOrder dispatchOrder = DispatchOrderLocalServiceUtil.getDispatchOrder(dispatchOrderIndex);
            long affiliateIndex = dispatchOrder.getAffiliateIndex();
            Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
            ctx.setValue("affiliate", affiliate);
            ctx.setValue("dipatchOrderDetails", dipatchOrderDetails);
            ctx.setValue("dispatchOrder", dispatchOrder);
            String query = SqlQueriesUtil.getInstance().getQuery(LOGREFILLHISTORY_ALLOWANCE_QUERYID);
            query = query.replace("SELECT_CLAUSE", "SUBSTRING_INDEX(allowances,\";;\",-1)");
            query = query.replace("WHERE_CLAUSE", String.valueOf(dispatchItemIndex));
            logger.info("Executing query:" + query);
            List<Object> allowance = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
            String allowanceString = String.valueOf(allowance.get(0));
            logger.info("Allowance Value :" + allowanceString);
            ctx.setValue("costTotal", allowanceString);
            DelegateResponse debitUserResponse = debitAirtimeFromSubscriber(ctx, dispatchOrder, dipatchOrderDetails, allowanceString);
            if (debitUserResponse.getStatusCode() == 0)
            {
                creditAirtimeToAffiliate(ctx, dispatchOrder, dipatchOrderDetails, affiliate.getUserIndex(), allowanceString);
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Error while processing debit credit", e);
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SYSTEM_ERROR, "Error while debit-credit of balance");
        }
    }


    private DelegateResponse debitAirtimeFromSubscriber(DelegateContext ctx, DispatchOrder dispatchOrder, DispatchOrderDetail dipatchOrderDetails,
            String allowance) throws SystemException
    {
        logger.debug("Debiting subscribers account");
        String query = SqlQueriesUtil.getInstance().getQuery(USER_QUERY_ID);
        query = query.replace("[IDENVALUE]", "'" + dispatchOrder.getCustomerMobile() + "'");
        logger.info("Executing query:" + query);
        List<Object> data = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
        String userId = String.valueOf(data.get(0));
        logger.info("User Id :" + userId);
        DelegateContext debitAdjustBank = new DelegateContext();
        debitAdjustBank.setOperationCode("adjustBank");
        debitAdjustBank.setValue("subscriberId", userId);
        debitAdjustBank.setValue("BankName", ctx.getStringValue("bankname"));
        debitAdjustBank.setValue("TransactionType", "Debit");
        debitAdjustBank.setValue("TransactionValue", allowance);
        debitAdjustBank.setValue("operationComment", "Debiting due to incorrect credit");
        debitAdjustBank.setValue("msisdn", dispatchOrder.getCustomerMobile());
        DelegateResponse response = DelegateHandler.getInstance().process(debitAdjustBank);
        logger.debug("Response:" + response.getStatusCode() + ":" + response.getStatusMessage());
        return response;
    }


    private void creditAirtimeToAffiliate(DelegateContext ctx, DispatchOrder dispatchOrder, DispatchOrderDetail dipatchOrderDetails,
            long affiliateUserIndex, String allowance) throws SystemException, PortalException
    {
        logger.debug("Crediting affiliate account");
        DelegateContext creditAdjustBank = new DelegateContext();
        if (isAssociateAffiliateWithPlan)
        {
            String query = SqlQueriesUtil.getInstance().getQuery(AFFILIATE_QUERY_ID);
            query = query.replace("[AFFILIATEIDX]", "'" + affiliateUserIndex + "'");
            logger.info("Executing query:" + query);
            List<Object[]> affiliateData = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
            Object[] data = affiliateData.get(0);
            String userId = String.valueOf(data[0]);
            String identifier = String.valueOf(data[1]);
            logger.info("Affiliate Name : " + userId + ", MSISDN :" + identifier);
            creditAdjustBank.setOperationCode("adjustBank");
            creditAdjustBank.setValue("msisdn", identifier);
            creditAdjustBank.setValue("subscriberId", userId);
        }
        else
        {
            Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(dispatchOrder.getAffiliateIndex());
            logger.info("Affiliate Name : " + affiliate.getAffiliateName());
            creditAdjustBank.setOperationCode("adjustBankForAffiliate");
            creditAdjustBank.setValue("subscriberId", affiliate.getAffiliateName());
        }
        String query = SqlQueriesUtil.getInstance().getQuery(LOGREFILLHISTORY_QUERYID);
        query = query.replace("SELECT_CLAUSE", "offercost");
        query = query.replace("WHERE_CLAUSE", String.valueOf(dipatchOrderDetails.getDispatchOrderDetailIndex()));
        logger.info("Executing query:" + query);
        List<Object> list = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
        String transactionValue = String.valueOf(list.get(0));
        ctx.setValue("affiliateCreditedAmount", transactionValue);
        creditAdjustBank.setValue("BankName", ctx.getStringValue("bankname"));
        creditAdjustBank.setValue("TransactionType", "Credit");
        creditAdjustBank.setValue("TransactionValue", transactionValue);
        creditAdjustBank.setValue("operationComment", "Crediting as part of airtime reversal");
        DelegateResponse response = DelegateHandler.getInstance().process(creditAdjustBank);
        logger.debug("Response:" + response.getStatusCode() + ":" + response.getStatusMessage());
    }


    private void setContextForPostPaymentCashRegisterProcessor(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        try
        {
            long dispatchItemIndex = Long.parseLong(ctx.getStringValue("dispatchItemIndex"));
            DispatchOrderDetail dipatchOrderDetails = DispatchOrderDetailLocalServiceUtil.getDispatchOrderDetail(dispatchItemIndex);
            long dispatchOrderIndex = dipatchOrderDetails.getDispatchOrderIndex();
            DispatchOrder dispatchOrder = DispatchOrderLocalServiceUtil.getDispatchOrder(dispatchOrderIndex);
            String comment = "This debit payment is done against airtime reversal for dispatch order index : " + dispatchOrderIndex + " for 1 item";
            Map<String, String> paymentMethodItem = new HashMap<>();
            paymentMethodItem.put("Amount", String.valueOf(dipatchOrderDetails.getItemTotal()));
            paymentMethodItem.put("PaymentMethod", String.valueOf(dispatchOrder.getPaymentMethod()));
            List<Map<String, String>> paymentMethodList = new ArrayList<>();
            paymentMethodList.add(paymentMethodItem);
            String paymentMethodValue = JSONArray.toJSONString(paymentMethodList);
            ctx.setValue("transactionType", "Debit");
            ctx.setValue("operationComment", comment);
            ctx.setValue("paymentMethod", paymentMethodValue);
            ctx.setValue("DispatchOrderIndex", String.valueOf(dispatchOrderIndex));
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Error while setting context", e);
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SYSTEM_ERROR, "Error while refunding cash register");
        }
    }
}