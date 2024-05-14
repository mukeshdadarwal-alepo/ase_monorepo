package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;


public class AutoTopUpProcessor
{

    private static Log logger_ = LogFactoryUtil.getLog(AutoTopUpProcessor.class);
    private static AutoTopUpProcessor autoTopUpProcessor;
    private final String AUTOTOPUSER = "autotopupusers.list";


    public static AutoTopUpProcessor getInstance() throws Exception
    {
        if (autoTopUpProcessor == null)
            autoTopUpProcessor = new AutoTopUpProcessor();
        return autoTopUpProcessor;
    }


    /**
     * @param noOfDaysBeforeAutoTopUpDate
     */
    public void autoTopUp(int noOfDaysBeforeAutoTopUpDate)
    {
        Long daysBeforeAutoTopUpDate = Long.valueOf(noOfDaysBeforeAutoTopUpDate);
        Date toDayDate = new Date();
        /*
         * LocalDateTime localDateTime = LocalDateTime.ofInstant(toDayDate.toInstant(),
         * ZoneId.systemDefault()).minusDays(daysBeforeAutoTopUpDate); SimpleDateFormat
         * sdf = new SimpleDateFormat("YYYY-MM-dd"); String
         * autotopupDate=sdf.format(Date.from(localDateTime.atZone(ZoneId.systemDefault())
         * .toInstant()));
         */
        Calendar calender = Calendar.getInstance();
        calender.setTime(toDayDate);
        String calenderdate = calender.get(Calendar.YEAR) + "-" + (calender.get(Calendar.MONTH) + 1) + "-" + calender.get(Calendar.DAY_OF_MONTH);
        String query = SqlQueriesUtil.getInstance().getQuery(AUTOTOPUSER);
        String whereClause = "NEXTUPCOMINGTOPUPDATE>=STR_TO_DATE('" + calenderdate
                + " 00:00:00','%Y-%m-%d %H:%i:%s') and NEXTUPCOMINGTOPUPDATE<=STR_TO_DATE('" + calenderdate
                + " 23:59:59','%Y-%m-%d %H:%i:%s') and AutoTopup=2";
        query = query.replace("WHERE_CLAUSE", whereClause);
        logger_.info("Executing query : " + query);
        try
        {
            List<Object> usersIdList = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 10000);
            logger_.info(" usersIdList : " + usersIdList);
            for (Object userId : usersIdList)
            {
                Long userIndex = Long.valueOf(userId.toString());
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(userIndex);
                if (SubscriberState.FINALIZED.getIntValue() != subscriber.getAccountStatus())
                {
                    updateSubscriberNextAutoTopUpDate(subscriber);
                    if (subscriber.getUserActive() && SubscriberState.ACTIVE.getIntValue() == subscriber.getAccountStatus())
                    {
                        // purchaseService api call made
                        purchaseService(subscriber);
                    }
                }
            }
        }
        catch (Exception e)
        {
            logger_.info("Error : " + e.getStackTrace());
            logger_.error("Error occurred: " + e.getMessage());
        }
    }


    /**
     * Update The subscriber Information
     * 
     * @param subscriber
     * @throws NumberFormatException
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    private void updateSubscriberNextAutoTopUpDate(Subscriber subscriber)
            throws NumberFormatException, PortalException, SystemException, AlepoRollBackException
    {
        Calendar calender = Calendar.getInstance();
        calender.setTime(subscriber.getNextUpcomingTopupDate());
        calender.setTime(updateTheNextAutoTopUpDate(calender.getTime(), subscriber.getFrequencyPeriod(), subscriber.getFrequency()));
        String updatedDate = calender.get(Calendar.YEAR) + "/" + (calender.get(Calendar.MONTH) + 1) + "/" + calender.get(Calendar.DAY_OF_MONTH) + " "
                + calender.get(Calendar.HOUR_OF_DAY) + ":" + calender.get(Calendar.MINUTE) + ":" + calender.get(Calendar.SECOND);
        logger_.info("  updatedDate  " + updatedDate);
        DelegateContext ctx = new DelegateContext();
        ctx.setOperationCode("updateSubscriberAdditionalInformation");
        ctx.setValue("subscriberId", subscriber.getSubscriberId());
        ctx.setValue("NEXTUPCOMINGTOPUPDATE", updatedDate);
        logger_.info("-------updateSubscriberAdditionalInformation------------");
        DelegateResponse response = DelegateHandler.getInstance().process(ctx);
        logger_.debug("Response:" + response.getStatusCode() + ">>" + response.getStatusMessage());
    }


    /**
     * @param subscriber
     * @return purchase a service and return DelegateResponse
     * @throws NoSuchServiceOptionsException
     * @throws PortalException
     * @throws SystemException
     */
    private void purchaseService(Subscriber subscriber) throws NoSuchServiceOptionsException, PortalException, SystemException
    {
        DelegateContext ctx = new DelegateContext();
        ctx.setOperationCode("purchaseService");
        Services service = ServicesLocalServiceUtil.getServices(
                (long) ServiceOptionsLocalServiceUtil.getServiceOptions(subscriber.getAutoTopAssociatedServiceOption()).getServiceIndex());
        ctx.setValue("subscriberId", subscriber.getSubscriberId());
        ctx.setValue("service_" + service.getServiceName(), subscriber.getAutoTopAssociatedServiceOption());
        logger_.info("-------purchaseService------------");
        DelegateResponse response = DelegateHandler.getInstance().process(ctx);
        logger_.debug("Response:" + response.getStatusCode() + ">>" + response.getStatusMessage());
        if (response.getStatusCode() == 0)
        {
            sendAutoTopUpSuccessNotification(subscriber);
        }
        else
        {
            sendAutoTopUpFailureNotification(subscriber.getSubscriberIndex());
        }
    }


    /**
     * @param subscriberIndex
     * @throws PortalException
     * @throws SystemException
     */
    private void sendAutoTopUpFailureNotification(Long subscriberIndex) throws PortalException, SystemException
    {
        DelegateContext ctx = new DelegateContext();
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
        ServiceOptionsLocalServiceUtil.getServiceOptions(subscriber.getAutoTopAssociatedServiceOption()).getServiceOptionIndex();
        ctx.setValue("subscriberId", subscriber.getSubscriberId());
        ctx.setValue("username", subscriberDetail.getFirstName());
        ctx.setValue("addon", subscriber.getAutoTopAssociatedServiceOption());
        ctx.setValue("email", subscriberDetail.getEmail());
        int day = LocalDateTime.ofInstant(subscriber.getNextUpcomingTopupDate().toInstant(), ZoneId.systemDefault()).getDayOfMonth();
        Month month = LocalDateTime.ofInstant(subscriber.getNextUpcomingTopupDate().toInstant(), ZoneId.systemDefault()).getMonth();
        int year = LocalDateTime.ofInstant(subscriber.getNextUpcomingTopupDate().toInstant(), ZoneId.systemDefault()).getYear();
        ctx.setValue("nextautotopupdate", day + " " + StringUtils.capitalize(month.toString().toLowerCase()) + " " + year);
        ctx.setValue("mobile", subscriberDetail.getMobile());
        ctx.setOperationCode("autoTopUpFailureNotification");
        logger_.info("-------autoTopUpFailureNotification------------");
        DelegateResponse response = DelegateHandler.getInstance().process(ctx);
        logger_.debug("Response:" + response.getStatusCode() + ">>" + response.getStatusMessage());
    }


    /**
     * @param subscriber
     * @throws PortalException
     * @throws SystemException
     */
    private void sendAutoTopUpSuccessNotification(Subscriber subscriber) throws PortalException, SystemException
    {
        DelegateContext ctx = new DelegateContext();
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        ServiceOptionsLocalServiceUtil.getServiceOptions(subscriber.getAutoTopAssociatedServiceOption()).getServiceOptionIndex();
        ctx.setValue("subscriberId", subscriber.getSubscriberId());
        ctx.setValue("username", subscriberDetail.getFirstName());
        ctx.setValue("addon", subscriber.getAutoTopAssociatedServiceOption());
        ctx.setValue("email", subscriberDetail.getEmail());
        ctx.setValue("mobile", subscriberDetail.getMobile());
        ctx.setOperationCode("autoTopUpSuccessNotification");
        logger_.info("-------autoTopUpSuccessNotification------------");
        DelegateResponse response = DelegateHandler.getInstance().process(ctx);
        logger_.debug("Response:" + response.getStatusCode() + ">>" + response.getStatusMessage());
    }


    /**
     * @param date NextUpcomingTopupDate
     * @param frequencyValue ex. Weekly = 1, Monthly = 2, Bi_Monthly = 3, Quarterly = 4;
     * @param dayOfMonthFreq day of month
     * @return
     */
    private static Date updateTheNextAutoTopUpDate(Date date, int frequencyValue, int dayOfMonthFreq)
    {
        Calendar calender = Calendar.getInstance();
        calender.setTime(date);
        int month = calender.get(Calendar.MONTH) + 1;
        int day = calender.get(Calendar.DAY_OF_MONTH);
        if (frequencyValue == 1)
        {
            calender.add(Calendar.DAY_OF_MONTH, 7);
            return calender.getTime();
        }
        else if (frequencyValue == 2)
        {
            if (month == 2 && dayOfMonthFreq > 28 && (day == 28 || day == 29))
            {
                calender.add(Calendar.MONTH, 1);
                calender.add(Calendar.DAY_OF_MONTH, dayOfMonthFreq - day);
                return calender.getTime();
            }
            else
            {
                if (dayOfMonthFreq == 31 && day == 30 && (month == 4 || month == 6 || month == 9 || month == 11))
                {
                    calender.add(Calendar.MONTH, 1);
                    calender.add(Calendar.DAY_OF_MONTH, 1);
                    return calender.getTime();
                }
                else
                {
                    calender.add(Calendar.MONTH, 1);
                    return calender.getTime();
                }
            }
        }
        else if (frequencyValue == 3)
        {
            if (month == 2 && dayOfMonthFreq > 28 && (day == 28 || day == 29))
            {
                if (dayOfMonthFreq <= 30)
                {
                    calender.add(Calendar.MONTH, 2);
                    calender.add(Calendar.DAY_OF_MONTH, dayOfMonthFreq - day);
                    return calender.getTime();
                }
                else
                {
                    calender.add(Calendar.MONTH, 2);
                    calender.add(Calendar.DAY_OF_MONTH, dayOfMonthFreq - day - 1);
                    return calender.getTime();
                }
            }
            else
            {
                if (dayOfMonthFreq == 31 && day == 30 && (month == 6))
                {
                    calender.add(Calendar.MONTH, 2);
                    calender.add(Calendar.DAY_OF_MONTH, 1);
                    return calender.getTime();
                }
                else
                {
                    calender.add(Calendar.MONTH, 2);
                    return calender.getTime();
                }
            }
        }
        else if (frequencyValue == 4)
        {
            if (month == 2 && dayOfMonthFreq > 28 && (day == 28 || day == 29))
            {
                calender.add(Calendar.MONTH, 3);
                calender.add(Calendar.DAY_OF_MONTH, dayOfMonthFreq - day);
                return calender.getTime();
            }
            else
            {
                if (dayOfMonthFreq == 31 && day == 30 && (month == 4 || month == 9))
                {
                    calender.add(Calendar.MONTH, 3);
                    calender.add(Calendar.DAY_OF_MONTH, 1);
                    return calender.getTime();
                }
                else
                {
                    calender.add(Calendar.MONTH, 3);
                    return calender.getTime();
                }
            }
        }
        return null;
    }
}
