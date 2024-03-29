/**
 * 
 */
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
 * @author kailas.chougule
 *
 */
public final class OperationsHistoryHelper
{

    /** The LOGGER. */
    private Log logger = LogFactoryUtil.getLog(OperationsHistoryHelper.class);
    /** The _config date format. */
    private final String CONFIG_DATE_FORMAT = ConfUtil.get("admin.date.format");


    /**
     * This method check the customer / system user role operations count based on the
     * configured DAY/WEEK/MONTH/YEAR values. If limit is reached then will throw an
     * exception.
     * 
     * @param ctx
     * @param operationsEvent
     * @param operationLimitObj
     * @throws AlepoCustomException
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
     * 
     * 
     * @param ctx
     * @param operationsEvent
     * @param APPLY_FOR
     * @return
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
     * Returns the number of times operation has been performed in past 24 hours from
     * current time.
     *
     * @param operationsEvent the operations event
     * @param ctx the ctx
     * @param APPLY_FOR
     * @return the todays operation count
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
     * Returns the number of times operation has been performed between today 00:00:00 to
     * 23:59:59.
     *
     * @param operationsEvent the operations event
     * @param ctx the ctx
     * @return the todays fixed operation count
     */
    public int getTodaysFixedOperationCount(OperationsEvent operationsEvent, DelegateContext ctx, int APPLY_FOR)
    {
        try
        {
            Calendar calDay = Calendar.getInstance();
            Date date = calDay.getTime();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CONFIG_DATE_FORMAT);
            String startdate = simpleDateFormat.format(date);
            Date startRange = new SimpleDateFormat(GetterUtil.getString(ConfUtil.get("admin.date.format")) + StringPool.SPACE
                    + GetterUtil.getString(ConfUtil.get("admin.time.format")).trim()).parse(startdate + " 00:00:00 ");
            Date endRange = new SimpleDateFormat(GetterUtil.getString(ConfUtil.get("admin.date.format")) + StringPool.SPACE
                    + GetterUtil.getString(ConfUtil.get("admin.time.format")).trim()).parse(startdate + " 23:59:59 ");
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
     * 
     * 
     * @param operationsEvent
     * @param ctx
     * @param APPLY_FOR
     * @return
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
     * Returns the number of times operation has been performed in past week from current
     * time.
     *
     * @param operationsEvent the operations event
     * @param ctx the ctx
     * @return the weeks operation count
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
     * Returns the number of times operation has been performed in past week from current
     * day.
     *
     * @param operationsEvent the operations event
     * @param ctx the ctx
     * @return the weeks fixed operation count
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
     * 
     * 
     * @param operationsEvent
     * @param ctx
     * @param APPLY_FOR
     * @return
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
     * Returns the number of times operation has been performed one month back from
     * current time.
     *
     * @param operationsEvent the operations event
     * @param ctx the ctx
     * @return the monthly operation count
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
     * Returns the number of times operation has been performed between current month's
     * day first [00:00:00] to last day [23:59:59].
     *
     * @param operationsEvent the operations event
     * @param ctx the ctx
     * @return the monthly fixed operation count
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
     * 
     * @param operationsEvent
     * @param ctx
     * @param APPLY_FOR
     * @return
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
     * Returns the number of times operation has been performed one year back from current
     * time.
     *
     * @param operationsEvent the operations event
     * @param ctx the ctx
     * @return the monthly operation count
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
     * Returns the number of times operation has been performed between current year day
     * first [00:00:00] to last day [23:59:59].
     *
     * @param operationsEvent the operations event
     * @param ctx the ctx
     * @return the monthly fixed operation count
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
     * Returns the number of times operation has been performed between the date range
     * specified in input.
     *
     * @param startRange the start range
     * @param endRange the end range
     * @param operationsEvent the operations event
     * @param ctx the ctx
     * @param aPPLY_FOR
     * @return the count on date range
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
                /*
                 * if (ctx.containsKey("subscriberId")) {
                 * loggendInOpertorList.add(ctx.getStringValue("subscriberId")); }
                 */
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
     * Returns the number of times operation has been performed in last X days where X
     * days is the input.
     *
     * @param days the days
     * @param operationsEvent the operations event
     * @param ctx the ctx
     * @return the count on days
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
     * Returns the user index.
     *
     * @param ctx the ctx
     * @return the user index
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
                        Class.forName("com.alepo.se.administrator.model.Subscriber"));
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
