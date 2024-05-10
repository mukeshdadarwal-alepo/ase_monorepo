package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.RefillHistoryAllowance;
import com.alepo.se.crm.subscriber.model.RefillHistoryLog;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.RefillHistoryAllowanceLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.RefillHistoryLogLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


@Component(service = RequestProcessorAbstract.class)
public class RefillHistoryLogProcessor extends RequestProcessorAbstract
{

    private static final Log logger = LogFactoryUtil.getLog(RefillHistoryLogProcessor.class);
    private static final JSONParser parser = new JSONParser();


    public RefillHistoryLogProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
        if ("getRefillLogHistory".equals(ctx.getOperationCode()))
        {
            getRefillHistoryLog(ctx, delegateResponse);
        }
        else
        {
            createRefillHistoryLog(ctx, delegateResponse);
        }
        return delegateResponse;
    }


    private void getRefillHistoryLog(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("logrefillhistory.list");
            query = query.replace("[SELECT_CLAUSE]",
                    "r.refillhistoryindex, pcofferid, offercost, eventlogIndex, refilldate, userindex, userid, subscriptionidentifier, affiliateindex, dispatchorderdetailindex, performedby, sources, remark, allowances, banktypeindex, validity");
            query = query.replace("[USERINDEX]", ctx.getStringValue("subscriberindex"));
            query = query.replace("[FROMDATE]", "'" + ctx.getStringValue("fromdate") + "'");
            query = query.replace("[TODATE]", "'" + ctx.getStringValue("todate") + "'");
            logger.info("Query:" + query);
            List<Object[]> dataList = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 50);
            Map<String, Object> responseMap = new HashMap<String, Object>();
            Map<String, String>[] rowMap = new Map[dataList.size()];
            int i = 0;
            for (Object[] data : dataList)
            {
                Map<String, String> tempMap = new HashMap<String, String>();
                tempMap.put("refillhistoryindex", String.valueOf(data[0]));
                tempMap.put("pcofferid", String.valueOf(data[1]));
                tempMap.put("offercost", String.valueOf(data[2]));
                tempMap.put("eventlogIndex", String.valueOf(data[3]));
                tempMap.put("refilldate", String.valueOf(data[4]));
                tempMap.put("userindex", String.valueOf(data[5]));
                tempMap.put("userid", String.valueOf(data[6]));
                tempMap.put("subscriptionidentifier", String.valueOf(data[7]));
                tempMap.put("affiliateindex", String.valueOf(data[8]));
                tempMap.put("dispatchorderdetailindex", String.valueOf(data[9]));
                tempMap.put("performedby", String.valueOf(data[10]));
                tempMap.put("sources", String.valueOf(data[11]));
                tempMap.put("remark", String.valueOf(data[12]));
                tempMap.put("allowances", String.valueOf(data[13]));
                tempMap.put("banktypeindex", String.valueOf(data[14]));
                tempMap.put("validity", String.valueOf(data[15]));
                rowMap[i++] = tempMap;
            }
            responseMap.put("rowMap", rowMap);
            delegateResponse.putKeyparamMap(responseMap);
        }
        catch (SystemException e)
        {
            logger.error("Error while logging refill history", e);
        }
    }


    private void createRefillHistoryLog(DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            long counter = CounterLocalServiceUtil.increment(RefillHistoryLog.class.getName());
            RefillHistoryLog refillHistoryLog = RefillHistoryLogLocalServiceUtil.createRefillHistoryLog(counter);
            refillHistoryLog.setPcofferid(ctx.containsKey("OfferId") ? ctx.getStringValue("OfferId") : null);
            refillHistoryLog.setOffercost(ctx.containsKey("OfferCost") ? Double.valueOf(ctx.getStringValue("OfferCost")) : null);
            refillHistoryLog.setEventlogIndex(0l);
            refillHistoryLog.setRefilldate(new Date());
            refillHistoryLog.setDispatchorderdetailindex(
                    ctx.containsKey("dispatchOrderDetailIndex") ? Long.valueOf(ctx.getStringValue("dispatchOrderDetailIndex")) : null);
            refillHistoryLog.setPerformedby(ctx.containsKey("Actor") ? ctx.getStringValue("Actor") : null);
            refillHistoryLog.setSources(ctx.getSource());
            refillHistoryLog.setRemark("");
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            refillHistoryLog.setUserid(ctx.getStringValue("subscriberId"));
            refillHistoryLog.setUserindex(subscriber.getSubscriberIndex());
            if (ctx.containsKey("serviceIdentifierKey") && ctx.containsKey("serviceIdentifierValue"))
            {
                refillHistoryLog
                        .setSubscriptionidentifier(ctx.getStringValue("serviceIdentifierKey") + ";;" + ctx.getStringValue("serviceIdentifierValue"));
            }
            if (ctx.containsKey("affiliateId"))
            {
                Subscriber affiliate = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("affiliateId"));
                refillHistoryLog.setAffiliateindex(affiliate.getSubscriberIndex());
            }
            RefillHistoryLogLocalServiceUtil.addRefillHistoryLog(refillHistoryLog);
            if (ctx.containsKey("Allowances"))
            {
                String allowances = ctx.getStringValue("Allowances");
                processAllowance(allowances, counter);
            }
        }
        catch (SystemException | NoSuchSubscriberException e)
        {
            logger.error("Error while logging refill history", e);
        }
        catch (NoSuchBankTypesException e)
        {
            logger.error("No such bank", e);
        }
    }


    private void processAllowance(String input, long index) throws NoSuchBankTypesException, SystemException
    {
        try
        {
            JSONArray inputJArray = (JSONArray) parser.parse(input);
            for (int i = 0; i < inputJArray.size(); i++)
            {
                JSONObject jo = (JSONObject) inputJArray.get(i);
                if (jo.get("bank") != null)
                {
                    long allowanceCounter = CounterLocalServiceUtil.increment(RefillHistoryAllowance.class.getName());
                    RefillHistoryAllowance allowances = RefillHistoryAllowanceLocalServiceUtil.createRefillHistoryAllowance(allowanceCounter);
                    allowances.setRefillhistoryindex(index);
                    for (Object key : jo.keySet())
                    {
                        if ("bank".equals(key))
                        {
                            allowances.setAllowances(jo.get(key).toString() + ";;" + getAmount(jo));
                            String bankName = jo.get(key).toString();
                            BankTypes bankType = BankTypesLocalServiceUtil.getBankType(bankName);
                            allowances.setBanktypeindex(bankType.getBankTypeIndex());
                        }
                        if ("validity".equals(key))
                        {
                            allowances.setValidity(getValidity(jo.get(key).toString()));
                        }
                    }
                    RefillHistoryAllowanceLocalServiceUtil.addRefillHistoryAllowance(allowances);
                }
            }
        }
        catch (ParseException e)
        {
            logger.error("Error while parsing Allowance data sent from FFM", e);
        }
    }


    private static String getAmount(JSONObject jo)
    {
        String amount = null;
        if (jo.get("callingminutes") != null)
        {
            amount = jo.get("callingminutes").toString().replace("days", "").replace("hrs", "").replace("mins", "").trim();
        }
        if (jo.get("sms") != null)
        {
            amount = jo.get("sms").toString();
        }
        if (jo.get("walletbank") != null)
        {
            amount = jo.get("walletbank").toString().replace("$", "").trim();
        }
        if (jo.get("moneyCredit") != null)
        {
            amount = jo.get("moneyCredit").toString().replace("$", "").trim();
        }
        if (jo.get("ocsDataBank") != null)
        {
            amount = jo.get("ocsDataBank").toString().replace("bytes", "").replace("MB", "").replace("GB", "").trim();
        }
        if (jo.get("pcrfDataBank") != null)
        {
            amount = jo.get("pcrfDataBank").toString().replace("bytes", "").replace("MB", "").replace("GB", "").trim();
        }
        return amount;
    }


    private static Date getValidity(String validityString_)
    {
        String validityString = validityString_;
        Double validity = 0.0;
        if (validityString.contains("days"))
        {
            validityString = validityString.replace("days", "").trim();
            validity = Double.valueOf(validityString);
            validity = validity * 24 * 60;
        }
        else if (validityString.contains("hrs"))
        {
            validityString = validityString.replace("hrs", "").trim();
            validity = Double.valueOf(validityString);
            validity = validity * 60;
        }
        else if (validityString.contains("mins"))
        {
            validityString = validityString.replace("mins", "").trim();
            validity = Double.valueOf(validityString);
        }
        LocalDateTime localDateTime = LocalDateTime.now().plusMinutes(validity.longValue());
        Date date = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
        return date;
    }
}
