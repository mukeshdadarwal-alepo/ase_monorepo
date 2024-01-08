package com.alepo.se.crm.subscriber.activity.service.schedulers;

import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.porcessor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

import org.json.JSONArray;
import org.json.JSONObject;


public class PromotionalAllowancesExecutor implements Runnable
{

    private static Log logger = LogFactoryUtil.getLog(PromotionalAllowancesExecutor.class);
    private static DateFormat dbDateFormate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private Object userToProcess;
    private Map<String, JSONArray> promotionalServiceOpts;
    private String instancesQuery;
    private OperationsEvent event;


    public PromotionalAllowancesExecutor(String instancesQuery, OperationsEvent event, Object userToProcess,
            Map<String, JSONArray> promotionalServiceOpts)
    {
        this.instancesQuery = instancesQuery;
        this.event = event;
        this.userToProcess = userToProcess;
        this.promotionalServiceOpts = promotionalServiceOpts;
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Runnable#run()
     */
    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void run()
    {
        try
        {
            Object[] userItems = (Object[]) this.userToProcess;
            Date txnStartDate = getDate(userItems[2]);
            Map<String, JSONObject> allowances = new HashMap<String, JSONObject>();
            List<Object> instancesList = fetchBankInstances(userItems, allowances);
            logger.debug("instancesList :" + instancesList.size());
            SortedMap<String, Object> changedAttributes = new TreeMap<String, Object>();
            SortedMap<String, Object> originalAttributes = new TreeMap<String, Object>();
            Map valueMap = new HashMap<String, String>();
            for (Object instance : instancesList)
            {
                Object[] instanceItems = (Object[]) instance;
                JSONObject banksAllowance = allowances.get(instanceItems[1]);
                Date promotionalDate = isPromotionExpired(txnStartDate, banksAllowance.get("promotionalValidity"));
                if (promotionalDate == null)
                    continue;
                String validityDate = calculateValidity(banksAllowance.get("cyclicValidity"));
                if (validityDate == null)
                    continue;
                logger.debug("bank validityDate :" + validityDate);
                Map<String, Object> filterClause = new HashMap<String, Object>();
                Map<String, Object> values = new HashMap<String, Object>();
                values.put("balance", banksAllowance.get("balance"));
                values.put("VALIDITYDATE", "'" + validityDate + "'");
                filterClause.put("bankinstanceIndex", instanceItems[0]);
                int count = CustomQueryLocalServiceUtil.executeUpdate("bankinstances", values, filterClause);
                if (count > 0)
                {
                    valueMap.put("Bank old balance", instanceItems[3]);
                    valueMap.put("Bank old validity", instanceItems[2]);
                    originalAttributes.put(String.valueOf(instanceItems[1]), valueMap.toString());
                    valueMap.clear();
                    valueMap.put("Bank new balance", banksAllowance.get("balance"));
                    valueMap.put("Bank new validity", validityDate);
                    valueMap.put("Promotional validity", promotionalDate.toString());
                    changedAttributes.put(String.valueOf(instanceItems[1]), valueMap.toString());
                    valueMap.clear();
                }
            }
            writeOperationsHistory(changedAttributes, originalAttributes, userItems[0]);
        }
        catch (Exception e)
        {
            logger.trace(e);
        }
    }


    /**
     * @param userIndex
     * @return
     */
    private Date getDate(Object txnStartDate)
    {
        try
        {
            return dbDateFormate.parse(String.valueOf(txnStartDate));
        }
        catch (Exception e)
        {
            logger.trace(e);
        }
        return null;
    }


    /**
     * @param instanceItems
     * @param promotionDays
     */
    @SuppressWarnings("deprecation")
    private Date isPromotionExpired(Date txnStartDate, Object promotionDays)
    {
        try
        {
            Date bankStartDate = txnStartDate;
            bankStartDate.setHours(0);
            bankStartDate.setSeconds(0);
            bankStartDate.setMinutes(0);
            Calendar promotionalValidity = Calendar.getInstance();
            promotionalValidity.setTime(bankStartDate);
            promotionalValidity.add(Calendar.DAY_OF_MONTH, Integer.parseInt(String.valueOf(promotionDays)));
            Date currentDate = new Date();
            currentDate.setHours(0);
            currentDate.setSeconds(0);
            currentDate.setMinutes(0);
            logger.debug("promotionalValidity:" + promotionalValidity.getTime());
            if (promotionalValidity.getTime().after(currentDate))
                return promotionalValidity.getTime();
        }
        catch (Exception e)
        {
            logger.trace(e);
        }
        return null;
    }


    /**
     * @param changedAttributes
     * @param userIndex
     */
    private void writeOperationsHistory(SortedMap<String, Object> changedAttributes, SortedMap<String, Object> originalAttributes, Object userIndex)
    {
        DelegateContext ctx = new DelegateContext();
        ctx.setValue("changedAttributes", changedAttributes);
        ctx.setValue("originalAttributes", originalAttributes);
        ctx.setUser(UserObjectThreadLocal.getObject().getUser());
        ctx.setValue("subscriberIndex", String.valueOf(userIndex));
        if (event != null && event.isOperationHistorySupported() && !changedAttributes.isEmpty())
            SubscriberOperationsHistoryUtil.writeOperationsHistory(event.getCommandName(), event, ctx);
    }


    /**
     * @param validityValue
     * @param bankValidity
     * @return
     */
    private String calculateValidity(Object validityValue)
    {
        try
        {
            Date bankValidityDate = new Date();
            Calendar cal = Calendar.getInstance();
            cal.setTime(bankValidityDate);
            cal.add(Calendar.DAY_OF_MONTH, Integer.parseInt(String.valueOf(validityValue)));
            return dbDateFormate.format(cal.getTime());
        }
        catch (Exception e)
        {
            logger.trace(e);
            return null;
        }
    }


    /**
     * @param allowances
     * @param txnItems
     * @return
     */
    private List<Object> fetchBankInstances(Object[] userItems, Map<String, JSONObject> allowances)
    {
        try
        {
            StringBuilder banks = new StringBuilder();
            JSONArray arr = promotionalServiceOpts.get(String.valueOf(userItems[1]).trim());
            int bnks = arr.length();
            for (int index = 0; index < bnks; index++)
            {
                JSONObject bank = (JSONObject) arr.get(index);
                banks.append(StringPool.COMMA);
                banks.append(StringPool.APOSTROPHE);
                banks.append(bank.getString("bankName"));
                banks.append(StringPool.APOSTROPHE);
                allowances.put(bank.getString("bankName"), bank);
            }
            String queryToExecute = instancesQuery + userItems[0] + " and bkt.BANKNAME in ("
                    + banks.toString().replaceFirst(StringPool.COMMA, StringPool.BLANK) + ")";
            logger.debug("query to execute : " + queryToExecute);
            return CustomQueryLocalServiceUtil.queryResultSet(queryToExecute, 999999999);
        }
        catch (Exception e)
        {
            logger.debug(e);
            return (List<Object>) Collections.EMPTY_LIST;
        }
    }
}
