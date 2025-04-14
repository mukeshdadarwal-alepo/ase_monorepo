package com.alepo.se.crm.subscriber.activity.service.schedulers;

import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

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


/**
 * The PromotionalAllowancesExecutor class is responsible for executing promotional
 * allowance logic for users.
 *
 * It implements the Runnable interface, allowing instances of this class to be executed
 * by a thread. The class handles the processing of promotional allowances, including
 * fetching bank instances, calculating validity, writing operation history, and checking
 * promotion expiration.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PromotionalAllowancesExecutor implements Runnable
{

    /**
     * The date format used for parsing and formatting dates in database operations. This
     * static variable holds a SimpleDateFormat instance configured to match the date and
     * time format used by the database, ensuring consistency in date-related operations.
     *
     * @AIGeneratedComment.
     */
    private static DateFormat dbDateFormate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static Log logger = LogFactoryUtil.getLog(PromotionalAllowancesExecutor.class);
    private Object userToProcess;
    private Map<String, JSONArray> promotionalServiceOpts;
    private String instancesQuery;
    private OperationsEvent event;
    private final UserThreadObject userThreadObject;
    private long companyId;


    /**
     * Constructs a PromotionalAllowancesExecutor with the necessary information to
     * process users. This constructor initializes the executor with the query to fetch
     * instances, the event details, the specific user to process, and the promotional
     * service options.
     *
     * @param instancesQuery The query to fetch instances for processing.
     * @param event The operations event triggering the execution.
     * @param userToProcess The specific user object to be processed.
     * @param promotionalServiceOpts The options and configurations for promotional
     *            services.
     * @param userThreadObject
     *
     * @AIGeneratedComment.
     */
    public PromotionalAllowancesExecutor(String instancesQuery, OperationsEvent event, Object userToProcess,
            Map<String, JSONArray> promotionalServiceOpts, UserThreadObject userThreadObject, long companyId)
    {
        this.instancesQuery = instancesQuery;
        this.event = event;
        this.userToProcess = userToProcess;
        this.promotionalServiceOpts = promotionalServiceOpts;
        this.userThreadObject = userThreadObject;
        this.companyId = companyId;
    }


    @Override
    /**
     * The entry point for executing the promotional allowances logic in a separate
     * thread. This method is invoked when the thread starts and it orchestrates the
     * various steps involved in processing promotional allowances for users.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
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
        finally
        {
            this.instancesQuery = null;
            this.event = null;
            this.userToProcess = null;
            this.promotionalServiceOpts = null;
            this.companyId = 0;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }


    /**
     * Converts the transaction start date object to a Date type. This method is
     * responsible for parsing the transaction start date from an object to a Date type.
     * It ensures that the date is in the correct format for further processing.
     *
     * @param txnStartDate The object representing the transaction start date.
     * @return The parsed Date object, or null if the conversion fails.
     *
     * @AIGeneratedComment.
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
     * Determines if a promotion has expired based on the transaction start date and
     * promotion duration. This method calculates the expiration date by adding the number
     * of promotion days to the transaction start date and checks if the current date is
     * past the expiration date.
     *
     * @param txnStartDate The start date of the transaction.
     * @param promotionDays The number of days the promotion is valid for.
     * @return The expiration date of the promotion, or null if the promotion is not
     *         expired.
     *
     * @AIGeneratedComment.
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
     * Records the history of operations by comparing changed and original attributes.
     * This method is used to log changes made to attributes, providing a history of
     * operations performed on user data, identified by a user index.
     *
     * @param changedAttributes A sorted map of attributes after changes have been
     *            applied.
     * @param originalAttributes A sorted map of attributes before any changes were made.
     * @param userIndex An object representing the index or identifier of the user whose
     *            attributes were changed.
     *
     * @AIGeneratedComment.
     */
    private void writeOperationsHistory(SortedMap<String, Object> changedAttributes, SortedMap<String, Object> originalAttributes, Object userIndex)
    {
        try
        {
            UserObjectThreadLocal.setObject(userThreadObject);
            DelegateContext ctx = new DelegateContext();
            ctx.setValue("changedAttributes", changedAttributes);
            ctx.setValue("originalAttributes", originalAttributes);
            ctx.setUser(userThreadObject.getUser());
            ctx.setValue("subscriberIndex", String.valueOf(userIndex));
            if (event != null && event.isOperationHistorySupported() && !changedAttributes.isEmpty())
                SubscriberOperationsHistoryUtil.writeOperationsHistory(event.getCommandName(), event, ctx);
        }
        finally
        {
            UserObjectThreadLocal.remove();
        }
    }


    /**
     * Calculates the validity period as a string based on the given validity value
     * object. This method interprets the validity value and converts it into a string
     * representation that indicates the duration of validity.
     *
     * @param validityValue The object representing the validity value to be calculated.
     * @return A string representation of the validity period.
     *
     * @AIGeneratedComment.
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
     * Retrieves a list of bank instances based on user items and their corresponding
     * allowances. This method is responsible for fetching and constructing bank instances
     * from provided user items and mapping them with the allowances.
     *
     * @param userItems An array of user items used to fetch bank instances.
     * @param allowances A map of user item identifiers to their JSON allowance data.
     * @return A list of bank instances associated with the user items and allowances.
     *
     * @AIGeneratedComment.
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
