package com.alepo.se.workflow.helper;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.OperationLimits;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsHistoryLocalServiceUtil;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


/**
 * The OperationsHistoryHelper class provides utility methods to assist with tracking and
 * analyzing operation history. It offers functionality to count operations over different
 * timeframes and check operation limits. This class is integral to enforcing business
 * rules related to operation frequency and limits.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class OperationsHistoryHelper
{

    private Log logger = LogFactoryUtil.getLog(OperationsHistoryHelper.class);
    private final String CONFIG_DATE_FORMAT = ConfUtil.get("admin.date.format");


    /**
     * Checks if an operation is permissible under the specified limits. This method uses
     * the DelegateContext for shared data, an OperationsEvent to identify the operation,
     * an OperationLimits object to determine the constraints, and APPLY_FOR to filter the
     * operations.
     *
     * @param ctx The delegate context for accessing shared data.
     * @param operationsEvent The event representing the operation to check.
     * @param operationLimitObj The object containing the operation limits.
     * @param APPLY_FOR The filter to apply when checking the operation's permissibility.
     * @throws OperationLimitExceededException if the operation exceeds the specified
     *             limits. 
 *
 * @AIGeneratedComment.
     */
    public void isAllowedToPerformWithLimit(DelegateContext ctx, OperationsEvent operationsEvent, OperationLimits operationLimitObj, int APPLY_FOR)
            throws AlepoCustomException
    {
        OperationLimitVO limitVO = OperationLimitHelper.getOperationLimitConfiguration(operationLimitObj);
        if (!limitVO.getNonZeroList().isEmpty())
        {
            OperationsHistoryHelper ohHelper = new OperationsHistoryHelper();
            for (String property : limitVO.getNonZeroList())
            {
                switch (property)
                {
                    case "DAY" :
                        int todaysOperationsCount = ohHelper.getDayCount(ctx, operationsEvent, APPLY_FOR);
                        logger.trace("limitPerDay: " + limitVO.getLimitPerDay() + ", todays OperationCount: " + todaysOperationsCount);
                        if (limitVO.getLimitPerDay() <= todaysOperationsCount)
                        {
                            logger.info("The customer has reached the daily limit count & current count is : " + todaysOperationsCount);
                            throw new AlepoCustomException(RestrictionUtil.RESTRICTIONUTIL, AdminErrorCodes.KEY_DAYS_LIMIT_EXHAUSTED);
                        }
                        break;
                    case "WEEK" :
                        int weekOperationsCount = ohHelper.getWeekCount(operationsEvent, ctx, APPLY_FOR);
                        logger.trace("limitPerWeek: " + limitVO.getLimitPerWeek() + ", todays OperationCount: " + weekOperationsCount);
                        if (limitVO.getLimitPerWeek() <= weekOperationsCount)
                        {
                            logger.info("The customer has reached the weekly limit count & current count is : " + weekOperationsCount);
                            throw new AlepoCustomException(RestrictionUtil.RESTRICTIONUTIL, AdminErrorCodes.KEY_WEEKS_LIMIT_EXHAUSTED);
                        }
                        break;
                    case "MONTH" :
                        int monthOperationsCount = ohHelper.getMonthCount(operationsEvent, ctx, APPLY_FOR);
                        logger.trace("limitPerMonth: " + limitVO.getLimitPerMonth() + ", monthlyOperationCount: " + monthOperationsCount);
                        if (limitVO.getLimitPerMonth() <= monthOperationsCount)
                        {
                            logger.info("The customer has reached the monthly limit count & current count is : " + monthOperationsCount);
                            throw new AlepoCustomException(RestrictionUtil.RESTRICTIONUTIL, AdminErrorCodes.KEY_MONTHS_LIMIT_EXHAUSTED);
                        }
                        break;
                    case "YEAR" :
                        int yearOperationsCount = ohHelper.getYearCount(operationsEvent, ctx, APPLY_FOR);
                        logger.trace("limitPerYear: " + limitVO.getLimitPerYear() + ", yearlyOperationCount: " + yearOperationsCount);
                        if (limitVO.getLimitPerYear() <= yearOperationsCount)
                        {
                            logger.info("The customer has reached the yearly limit count & current count is : " + yearOperationsCount);
                            throw new AlepoCustomException(RestrictionUtil.RESTRICTIONUTIL, AdminErrorCodes.KEY_YEAR_LIMIT_EXHAUSTED);
                        }
                        break;
                }
            }
        }
    }


    /**
     * Retrieves the count of days since an OperationsEvent occurred. The method uses the
     * DelegateContext to access context-specific information and APPLY_FOR as a filter
     * for operations.
     *
     * @param ctx The delegate context for accessing necessary data.
     * @param operationsEvent The event to calculate the days from.
     * @param APPLY_FOR The filter to apply for the operation count.
     * @return The number of days since the specified event. 
 *
 * @AIGeneratedComment.
     */
    public int getDayCount(DelegateContext ctx, OperationsEvent operationsEvent, int APPLY_FOR)
    {
        if (operationsEvent.isRelative())
        {
            logger.trace("Day restriction is relative.");
            return getTodaysOperationCount(operationsEvent, ctx, APPLY_FOR);
        }
        else
        {
            logger.trace("Day restriction is start of the Day");
            return getTodaysFixedOperationCount(operationsEvent, ctx, APPLY_FOR);
        }
    }


    /**
     * Computes the total number of operations that have been performed today based on the
     * OperationsEvent. The method leverages the DelegateContext for data access and the
     * APPLY_FOR parameter to filter operations.
     *
     * @param operationsEvent The event that contains the operations to be counted.
     * @param ctx The delegate context for accessing shared resources.
     * @param APPLY_FOR The filter to use when determining the operation count.
     * @return The count of operations carried out today. 
 *
 * @AIGeneratedComment.
     */
    public int getTodaysOperationCount(OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        try
        {
            Calendar calDay = Calendar.getInstance();
            Date date = calDay.getTime();
            Date endRange = date;
            calDay.add(Calendar.DATE, -1);
            Date startRange = calDay.getTime();
            Object object = getCountOnDateRange(startRange, endRange, operationsEvent, ctx, APPLY_FOR);
            return ((Integer) object);
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        return 0;
    }


    /**
     * Determines the fixed number of operations that have occurred today based on the
     * OperationsEvent. The DelegateContext is used for data access and APPLY_FOR serves
     * as a filter for the operations.
     *
     * @param operationsEvent The event that includes the operations to count.
     * @param ctx The delegate context for data retrieval.
     * @param APPLY_FOR The filter used for counting operations.
     * @return The fixed count of today's operations. 
 *
 * @AIGeneratedComment.
     */
    public int getTodaysFixedOperationCount(OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        Calendar calDay = Calendar.getInstance();
        // Clearing time fields for the start of the day.
        calDay.set(Calendar.HOUR_OF_DAY, 0);
        calDay.set(Calendar.MINUTE, 0);
        calDay.set(Calendar.SECOND, 0);
        Date startRange = calDay.getTime();
        // Setting time fields for the end of the day.
        calDay.set(Calendar.HOUR_OF_DAY, 23);
        calDay.set(Calendar.MINUTE, 59);
        calDay.set(Calendar.SECOND, 59);
        Date endRange = calDay.getTime();
        return (Integer) getCountOnDateRange(startRange, endRange, operationsEvent, ctx, APPLY_FOR);
    }


    /**
     * Retrieves the number of weeks since the occurrence of the specified
     * OperationsEvent. It utilizes the DelegateContext for context-specific data and
     * applies the APPLY_FOR filter for precise calculation.
     *
     * @param operationsEvent The event to calculate weeks from.
     * @param ctx The delegate context for accessing necessary data.
     * @param APPLY_FOR The filter to apply for the operation count.
     * @return The number of weeks since the given event. 
 *
 * @AIGeneratedComment.
     */
    public int getWeekCount(OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        if (operationsEvent.isRelative())
        {
            logger.trace("Week restriction is relative.");
            return getWeeksOperationCount(operationsEvent, ctx, APPLY_FOR);
        }
        else
        {
            logger.trace("Week restriction is start of the Day");
            return getWeeksFixedOperationCount(operationsEvent, ctx, APPLY_FOR);
        }
    }


    /**
     * Calculates the count of operations performed within the current week based on the
     * provided OperationsEvent. It uses the DelegateContext to access necessary data and
     * APPLY_FOR to filter the operations accordingly.
     *
     * @param operationsEvent The event containing operations to be counted.
     * @param ctx The delegate context for accessing shared data.
     * @param APPLY_FOR The filter to apply when counting operations.
     * @return The number of operations performed in the current
     *         week. 
 *
 * @AIGeneratedComment.
     */
    public int getWeeksOperationCount(OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        try
        {
            Calendar calWeek = Calendar.getInstance();
            Date date = calWeek.getTime();
            Date endRange = date;
            calWeek.add(Calendar.DAY_OF_WEEK, -7);
            Date startRange = calWeek.getTime();
            Object object = getCountOnDateRange(startRange, endRange, operationsEvent, ctx, APPLY_FOR);
            return ((Integer) object);
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        return 0;
    }


    /**
     * Calculates the count of fixed operations that take place on a weekly basis. The
     * count is influenced by the type of OperationsEvent and the context in which it
     * occurs.
     *
     * @param operationsEvent The OperationsEvent indicating the type of fixed weekly
     *            operations.
     * @param ctx The DelegateContext providing the context for the operation count.
     * @param APPLY_FOR The intended scope of application for the count.
     * @return The count of weekly fixed operations. 
 *
 * @AIGeneratedComment.
     */
    public int getWeeksFixedOperationCount(OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        try
        {
            Calendar calWeek = Calendar.getInstance();
            Date date = calWeek.getTime();
            Date endRange = date;
            calWeek.set(Calendar.DAY_OF_WEEK, calWeek.getFirstDayOfWeek());
            Date startRange = calWeek.getTime();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CONFIG_DATE_FORMAT);
            String startdate = simpleDateFormat.format(startRange);
            String enddate = simpleDateFormat.format(endRange);
            startRange = new SimpleDateFormat(GetterUtil.getString(ConfUtil.get("admin.date.format")) + StringPool.SPACE
                    + GetterUtil.getString(ConfUtil.get("admin.time.format")).trim()).parse(startdate + " 00:00:00 ");
            endRange = new SimpleDateFormat(GetterUtil.getString(ConfUtil.get("admin.date.format")) + StringPool.SPACE
                    + GetterUtil.getString(ConfUtil.get("admin.time.format")).trim()).parse(enddate + " 23:59:59 ");
            Object object = getCountOnDateRange(startRange, endRange, operationsEvent, ctx, APPLY_FOR);
            return ((Integer) object);
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        return 0;
    }


    /**
     * Determines the number of operations conducted within a month based on the provided
     * OperationsEvent and context. This method is typically used for generating monthly
     * reports or performance metrics.
     *
     * @param operationsEvent The event type that categorizes the operations to be
     *            counted.
     * @param ctx The DelegateContext associated with the operations.
     * @param APPLY_FOR The scope of application for the operation count.
     * @return The operation count for the specified month. 
 *
 * @AIGeneratedComment.
     */
    public int getMonthCount(OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        if (operationsEvent.isRelative())
        {
            logger.trace("Month restriction is relative.");
            return getMonthlyOperationCount(operationsEvent, ctx, APPLY_FOR);
        }
        else
        {
            logger.trace("Month restriction is start of the Day");
            return getMonthlyFixedOperationCount(operationsEvent, ctx, APPLY_FOR);
        }
    }


    /**
     * Computes the total number of operations that occurred within a month. This count is
     * based on the type of the OperationsEvent and the provided context.
     *
     * @param operationsEvent The OperationsEvent to consider for the monthly count.
     * @param ctx The DelegateContext relevant to the operations.
     * @param APPLY_FOR The scope of application for the monthly count.
     * @return The monthly operation count. 
 *
 * @AIGeneratedComment.
     */
    public int getMonthlyOperationCount(OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        try
        {
            Calendar calMonth = Calendar.getInstance();
            Date date = calMonth.getTime();
            Date endRange = date;
            calMonth.add(Calendar.MONTH, -1);
            Date startRange = calMonth.getTime();
            Object object = getCountOnDateRange(startRange, endRange, operationsEvent, ctx, APPLY_FOR);
            return ((Integer) object);
        }
        catch (Exception e)
        {
            logger.error(e);
            if (logger.isDebugEnabled())
            {
                logger.debug(e);
            }
        }
        return 0;
    }


    /**
     * Retrieves the count of operations that have a fixed monthly frequency. The count is
     * determined by the OperationsEvent specified and is contextualized by the
     * DelegateContext.
     *
     * @param operationsEvent The event type used to identify fixed monthly operations.
     * @param ctx The DelegateContext for which the operation count is being retrieved.
     * @param APPLY_FOR The application scope for the count.
     * @return The count of fixed monthly operations. 
 *
 * @AIGeneratedComment.
     */
    public int getMonthlyFixedOperationCount(OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        try
        {
            Calendar calMonth = Calendar.getInstance();
            Date date = calMonth.getTime();
            Date endRange = date;
            calMonth.set(Calendar.DAY_OF_MONTH, calMonth.getActualMinimum(Calendar.DAY_OF_MONTH));
            Date startRange = calMonth.getTime();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CONFIG_DATE_FORMAT);
            String startdate = simpleDateFormat.format(startRange);
            String enddate = simpleDateFormat.format(endRange);
            startRange = new SimpleDateFormat(GetterUtil.getString(ConfUtil.get("admin.date.format")) + StringPool.SPACE
                    + GetterUtil.getString(ConfUtil.get("admin.time.format")).trim()).parse(startdate + " 00:00:00 ");
            endRange = new SimpleDateFormat(GetterUtil.getString(ConfUtil.get("admin.date.format")) + StringPool.SPACE
                    + GetterUtil.getString(ConfUtil.get("admin.time.format")).trim()).parse(enddate + " 23:59:59 ");
            Object object = getCountOnDateRange(startRange, endRange, operationsEvent, ctx, APPLY_FOR);
            return ((Integer) object);
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        return 0;
    }


    /**
     * Determines the count of operations within a year, based on the specified
     * OperationsEvent and context. This method is used to gather annual statistics for
     * reporting or analysis purposes.
     *
     * @param operationsEvent The OperationsEvent that defines the type of operations to
     *            count.
     * @param ctx The DelegateContext providing the operational context.
     * @param APPLY_FOR The scope of application for the operation count.
     * @return The annual operation count. 
 *
 * @AIGeneratedComment.
     */
    public int getYearCount(OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        if (operationsEvent.isRelative())
        {
            logger.trace("Year restriction is relative.");
            return getYearlyOperationCount(operationsEvent, ctx, APPLY_FOR);
        }
        else
        {
            logger.trace("Year restriction is start of the Day");
            return getYearlyFixedOperationCount(operationsEvent, ctx, APPLY_FOR);
        }
    }


    /**
     * Calculates the total number of operations conducted over the course of a year. The
     * operations are filtered by the OperationsEvent type and the context provided.
     *
     * @param operationsEvent The type of OperationsEvent to count for the year.
     * @param ctx The DelegateContext for which the count is relevant.
     * @param APPLY_FOR The application scope for the operations count.
     * @return The total count of yearly operations. 
 *
 * @AIGeneratedComment.
     */
    public int getYearlyOperationCount(OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        try
        {
            Calendar calYear = Calendar.getInstance();
            Date date = calYear.getTime();
            Date endRange = date;
            calYear.add(Calendar.YEAR, -1);
            Date startRange = calYear.getTime();
            Object object = getCountOnDateRange(startRange, endRange, operationsEvent, ctx, APPLY_FOR);
            return ((Integer) object);
        }
        catch (Exception e)
        {
            logger.error(e);
            if (logger.isDebugEnabled())
            {
                logger.debug(e);
            }
        }
        return 0;
    }


    /**
     * Retrieves the total count of fixed operations for a given year. This method
     * considers only operations that have a fixed yearly frequency, based on the provided
     * OperationsEvent.
     *
     * @param operationsEvent The OperationsEvent to filter fixed yearly operations.
     * @param ctx The DelegateContext relevant to the operations.
     * @param APPLY_FOR The application scope for the count.
     * @return The yearly count of fixed operations. 
 *
 * @AIGeneratedComment.
     */
    public int getYearlyFixedOperationCount(OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        try
        {
            Calendar calYear = Calendar.getInstance();
            Date date = calYear.getTime();
            Date endRange = date;
            calYear.set(Calendar.DAY_OF_YEAR, calYear.getActualMinimum(Calendar.DAY_OF_YEAR));
            Date startRange = calYear.getTime();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CONFIG_DATE_FORMAT);
            String startdate = simpleDateFormat.format(startRange);
            String enddate = simpleDateFormat.format(endRange);
            startRange = new SimpleDateFormat(GetterUtil.getString(ConfUtil.get("admin.date.format")) + StringPool.SPACE
                    + GetterUtil.getString(ConfUtil.get("admin.time.format")).trim()).parse(startdate + " 00:00:00 ");
            endRange = new SimpleDateFormat(GetterUtil.getString(ConfUtil.get("admin.date.format")) + StringPool.SPACE
                    + GetterUtil.getString(ConfUtil.get("admin.time.format")).trim()).parse(enddate + " 23:59:59 ");
            Object object = getCountOnDateRange(startRange, endRange, operationsEvent, ctx, APPLY_FOR);
            return ((Integer) object);
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        return 0;
    }


    /**
     * Computes the count of operations that occurred within a specific date range. The
     * count is based on the OperationsEvent provided and is filtered by the given
     * context.
     *
     * @param startRange The start date of the range to compute the count.
     * @param endRange The end date of the range to compute the count.
     * @param operationsEvent The OperationsEvent to consider for counting.
     * @param ctx The DelegateContext associated with the operations.
     * @param APPLY_FOR The application scope for the operations count.
     * @return The count of operations within the specified date
     *         range. 
 *
 * @AIGeneratedComment.
     */
    public int getCountOnDateRange(Date startRange, Date endRange, OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        try
        {
            logger.trace("Start Date : " + startRange + " and End Date : " + endRange);
            DynamicQuery dynamicQuery = OperationsHistoryLocalServiceUtil.dynamicQuery();
            dynamicQuery.add(PropertyFactoryUtil.forName("eventDate").ge(startRange));
            dynamicQuery.add(PropertyFactoryUtil.forName("eventDate").le(endRange));
            dynamicQuery.add(PropertyFactoryUtil.forName("operationsEventIndex").eq(operationsEvent.getOperationsEventIndex()));
            dynamicQuery.add(PropertyFactoryUtil.forName("source").ne("Bulk Import"));
            if (APPLY_FOR == 0)
            {
                User user = ctx.getUser();
                String loggendInOpertorId = user.getScreenName();
                dynamicQuery.add(PropertyFactoryUtil.forName("channelId").eq(loggendInOpertorId));
            }
            else if (APPLY_FOR == 1)
            {
                String SYSTEM_USERS_NAME = ConfUtil.get("restrictedUsers");;
                List<String> loggendInOpertorList = new ArrayList<String>();
                loggendInOpertorList = Stream.of(SYSTEM_USERS_NAME.split(",")).collect(Collectors.toList());
                logger.debug("Logged in user's operatorId : " + loggendInOpertorList + " startRange: " + startRange + ", endRange: " + endRange);
                dynamicQuery.add(PropertyFactoryUtil.forName("channelId").in(loggendInOpertorList));
                dynamicQuery.add(PropertyFactoryUtil.forName("userIndex").eq(getSubscriberIndex(ctx)));
            }
            dynamicQuery.setProjection(ProjectionFactoryUtil.count("eventLogIndex"));
            List list = OperationsHistoryLocalServiceUtil.dynamicQuery(dynamicQuery);
            Object object = list.get(0);
            logger.info("Count of operations in given date range: " + object);
            return ((Long) object).intValue();
        }
        catch (Exception e)
        {
            logger.error("Error occurred while getting count of today's operations " + e.getMessage());
            logger.trace(e);
        }
        return 0;
    }


    /**
     * Calculates the count of operations performed within the specified number of days.
     * The count is based on the type of OperationsEvent and context provided.
     *
     * @param days The number of days to look back for operations.
     * @param operationsEvent The type of OperationsEvent to count.
     * @param ctx The DelegateContext for which the count is to be performed.
     * @param APPLY_FOR The application scope for which the count is applicable.
     * @return The count of operations performed within the specified number of
     *         days. 
 *
 * @AIGeneratedComment.
     */
    public int getCountOnDays(int days, OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        try
        {
            Calendar cal = Calendar.getInstance();
            Date date = cal.getTime();
            Date endRange = date;
            cal.add(Calendar.DAY_OF_MONTH, -days);
            Date startRange = cal.getTime();
            Object object = getCountOnDateRange(startRange, endRange, operationsEvent, ctx, APPLY_FOR);
            return ((Integer) object);
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        return 0;
    }


    /**
     * Retrieves the subscriber index from the provided DelegateContext. The index is used
     * internally to identify the subscriber within the current context.
     *
     * @param ctx The DelegateContext containing the subscriber's information.
     * @return The index of the subscriber as a Long, or null if not
     *         found. 
 *
 * @AIGeneratedComment.
     */
    private Long getSubscriberIndex(DelegateContext ctx)
    {
        if (ctx.containsKey("subscriberIndex"))
        {
            return Long.parseLong(String.valueOf(ctx.getValue("subscriberIndex", "-1")));
        }
        else if (ctx.containsKey("subscriberId"))
        {
            try
            {
                List list = (List) DynamicQueryHelper.getListByColumnFilter("subscriberId", ctx.getValue("subscriberId"),
                        Class.forName("com.alepo.se.crm.subscriber.model.Subscriber"));
                if (list != null && !list.isEmpty())
                {
                    Object users = list.get(0);
                    ctx.setValue("subscriberIndex", String.valueOf(UIHelper.getValue(users, "subscriberIndex")));
                }
            }
            catch (Throwable e)
            {
                logger.debug(e);
                return Long.parseLong(String.valueOf(ctx.getValue("subscriberIndex", "-1")));
            }
        }
        return Long.parseLong(String.valueOf(ctx.getValue("subscriberIndex", "-1")));
    }
}
