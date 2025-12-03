package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * The AutoTopUpProcessor class is responsible for managing the automatic top-up of
 * subscribers' accounts.
 *
 * This class includes methods to update the next auto top-up date, send notifications
 * upon top-up success or failure, and perform the auto top-up action based on certain
 * conditions. It ensures that subscribers' accounts are automatically recharged according
 * to their preferences and settings.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class AutoTopUpProcessor
{

    private static Log logger_ = LogFactoryUtil.getLog(AutoTopUpProcessor.class);
    private static AutoTopUpProcessor autoTopUpProcessor;
    private final String AUTOTOPUSER = "autotopupusers.list";


    /**
     * Retrieves the singleton instance of the AutoTopUpProcessor class. This method
     * ensures that only one instance of the AutoTopUpProcessor is created and used
     * throughout the application.
     *
     * @return The singleton instance of the AutoTopUpProcessor.
     * @throws Exception if there is an error creating the instance.
     *
     * @AIGeneratedComment.
     */
    public static AutoTopUpProcessor getInstance() throws Exception
    {
        if (autoTopUpProcessor == null)
            autoTopUpProcessor = new AutoTopUpProcessor();
        return autoTopUpProcessor;
    }


    /**
     * Initiates the auto top-up process for subscribers who are due for top-up within the
     * specified number of days. This method scans through all subscribers and triggers
     * the top-up for those whose next top-up date falls within the given time frame.
     *
     * @param noOfDaysBeforeAutoTopUpDate The number of days before the actual auto top-up
     *            date to start processing.
     *
     * @AIGeneratedComment.
     */
    public void autoTopUp(int noOfDaysBeforeAutoTopUpDate)
    {
        Long daysBeforeAutoTopUpDate = Long.valueOf(noOfDaysBeforeAutoTopUpDate);
        Date toDayDate = new Date();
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
            logger_.error("Error occurred: " + e.getMessage());
        }
    }


    /**
     * Updates the subscriber's next auto top-up date in the system. This method
     * calculates the next auto top-up date based on the subscriber's current settings and
     * updates the subscriber record.
     *
     * @param subscriber The subscriber whose next auto top-up date is to be updated.
     *
     * @AIGeneratedComment.
     */
    private void updateSubscriberNextAutoTopUpDate(Subscriber subscriber)
            throws NumberFormatException, PortalException, SystemException, AlepoRollBackException
    {
        Calendar calender = Calendar.getInstance();
        calender.setTime(subscriber.getNextUpcomingTopupDate());
        calender.setTime(updateTheNextAutoTopUpDate(calender.getTime(), subscriber.getFrequencyPeriod(), subscriber.getFrequency()));
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
        String updatedDate = dateFormat.format(calender.getTime());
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
     * Processes the purchase of a service for a given subscriber. This method involves
     * updating subscriber records and performing necessary actions to activate the
     * service.
     *
     * @param subscriber The subscriber for whom the service is to be purchased.
     * @throws NoSuchServiceOptionsException if the service options are not available or
     *             invalid.
     * @throws PortalException if there is a portal-specific exception during the purchase
     *             process.
     * @throws SystemException if there is a system-level exception during the purchase
     *             process.
     *
     * @AIGeneratedComment.
     */
    private void purchaseService(Subscriber subscriber) throws NoSuchServiceOptionsException, PortalException, SystemException
    {
        ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(subscriber.getAutoTopAssociatedServiceOption());
        Services service = ServicesLocalServiceUtil.getServices((long) serviceOption.getServiceIndex());
        DynamicQuery queryToGetOldTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriber.getSubscriberIndex()))
                .add(PropertyFactoryUtil.forName("serviceIndex").eq(serviceOption.getServiceIndex()))
                .add(PropertyFactoryUtil.forName("serviceOptionIndex").eq((int) serviceOption.getServiceOptionIndex()))
                .add(PropertyFactoryUtil.forName("planIndex").eq(subscriber.getProductIndex()))
                .addOrder(OrderFactoryUtil.desc("serviceTransactionIndex"));
        List<Object> listOfServiceTransactions = ServicesTransactionsLocalServiceUtil.dynamicQuery(queryToGetOldTransaction, 0, 1);
        if (listOfServiceTransactions.size() > 0)
        {
            ServicesTransactions serviceTransaction = (ServicesTransactions) listOfServiceTransactions.get(0);
            StringBuilder serviceParamsToPurchaseService = new StringBuilder();
            Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
            if (serviceParamMap != null)
            {
                for (Map.Entry<String, ServiceParameters> entry : serviceParamMap.entrySet())
                {
                    ServiceParameters serviceParameter = entry.getValue();
                    if (serviceParameter.getStoreValueIn().contains("ServicesTransactions"))
                    {
                        String paramValue = (String) UIHelper.getValue(serviceTransaction, serviceParameter.getServiceTransactionColumn(), true);
                        logger_.info("ServiceParameter: " + serviceParameter.getParameterName() + " value: " + paramValue);
                        serviceParamsToPurchaseService.append(serviceParameter.getParameterName()).append("=").append(paramValue).append(";");
                    }
                }
            }
            DelegateContext ctx = new DelegateContext();
            ctx.setOperationCode("purchaseService");
            ctx.setValue("subscriberId", subscriber.getSubscriberId());
            ctx.setValue("service_" + service.getServiceName(), serviceOption.getServiceOptionName());
            if (StringUtils.isNotBlank(serviceParamsToPurchaseService.toString()))
            {
                ctx.setValue(service.getServiceName() + "_Parameters", serviceParamsToPurchaseService.toString());
            }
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
        else
        {
            logger_.error("No service transaction exists for serviceOption associated with AutoTop");
        }
    }


    /**
     * Sends a notification to the subscriber indicating the failure of an auto top-up
     * operation. This method identifies the subscriber based on the subscriberIndex and
     * sends a failure notification message.
     *
     * @param subscriberIndex The index of the subscriber to whom the failure notification
     *            will be sent.
     * @throws PortalException if there is a portal-specific exception during notification
     *             sending.
     * @throws SystemException if there is a system-level exception during notification
     *             sending.
     *
     * @AIGeneratedComment.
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
     * Sends a notification to the subscriber indicating the success of an auto top-up
     * operation. This method constructs and sends a notification message to the provided
     * subscriber's contact details.
     *
     * @param subscriber The subscriber to whom the success notification will be sent.
     * @throws PortalException if there is a portal-specific exception during notification
     *             sending.
     * @throws SystemException if there is a system-level exception during notification
     *             sending.
     *
     * @AIGeneratedComment.
     */
    private void sendAutoTopUpSuccessNotification(Subscriber subscriber) throws PortalException, SystemException
    {
        DelegateContext ctx = new DelegateContext();
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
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
     * Updates the next auto top-up date based on the provided date, frequency value, and
     * day of the month frequency. This method calculates the next date for auto top-up to
     * occur by adding the frequency value to the current date or setting it to a specific
     * day of the month based on the dayOfMonthFreq parameter.
     *
     * @param date The current date from which to calculate the next auto top-up date.
     * @param frequencyValue The number of days to add to the current date for the next
     *            auto top-up.
     * @param dayOfMonthFreq The day of the month to set as the next auto top-up date if
     *            applicable.
     * @return The calculated next auto top-up date.
     *
     * @AIGeneratedComment.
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
