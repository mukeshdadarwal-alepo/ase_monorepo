package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;


/**
 * The AutoTopUpNotificationProcessor class is responsible for managing the notifications
 * sent to users regarding automatic account top-ups.
 *
 * This class handles the logic for determining when and how to notify users about
 * upcoming auto top-ups, ensuring they are aware of any pending account charges.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class AutoTopUpNotificationProcessor
{

    private static Log logger = LogFactoryUtil.getLog(AutoTopUpNotificationProcessor.class);
    private static AutoTopUpNotificationProcessor autoTopUpNotificationProcessor;
    private final String AUTOTOPUSER = "autotopupusers.list";


    /**
     * Retrieves the singleton instance of AutoTopUpNotificationProcessor. If the instance
     * does not exist, it is created. This method ensures that only one instance of the
     * processor is active.
     *
     * @return The singleton instance of AutoTopUpNotificationProcessor.
     * @throws AlepoCustomException If there is an error creating the instance.
     *
     * @AIGeneratedComment.
     */
    public static AutoTopUpNotificationProcessor getInstance() throws AlepoCustomException
    {
        if (autoTopUpNotificationProcessor == null)
            autoTopUpNotificationProcessor = new AutoTopUpNotificationProcessor();
        return autoTopUpNotificationProcessor;
    }


    /**
     * Sends a notification to the user a specified number of days before an automatic
     * top-up is scheduled. This method is used to alert the user in advance of an
     * upcoming charge or account change.
     *
     * @param noOfDaysBeforeAutoTopUp The number of days before the auto top-up when the
     *            notification should be sent.
     *
     * @AIGeneratedComment.
     */
    public void sendNotificationToUserBeforeAutoTopUp(int noOfDaysBeforeAutoTopUp)
    {
        Long daysBeforeAutoTopUp = Long.valueOf(noOfDaysBeforeAutoTopUp);
        Date date = new Date();
        LocalDateTime localDateTime = LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault()).plusDays(daysBeforeAutoTopUp);
        SimpleDateFormat sdf = new SimpleDateFormat("YYYY-MM-dd hh:mm:ss");
        String currDate = sdf.format(date);
        String autotopupDate = sdf.format(Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant()));
        String query = SqlQueriesUtil.getInstance().getQuery(AUTOTOPUSER);
        String whereClause = "NEXTUPCOMINGTOPUPDATE>=STR_TO_DATE('" + currDate + "','%Y-%m-%d %H:%i:%s') and NEXTUPCOMINGTOPUPDATE<=STR_TO_DATE('"
                + autotopupDate + "','%Y-%m-%d %H:%i:%s')";
        query = query.replace("WHERE_CLAUSE", whereClause);
        logger.info("Executing query : " + query);
        try
        {
            List<Object> usersIdList = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 10000);
            logger.info(" usersIdList : " + usersIdList);
            for (Object userId : usersIdList)
            {
                Long userIndex = Long.valueOf(userId.toString());
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(userIndex + StringPool.BLANK));
                if (subscriber.getAutoTopup() == 2)
                {
                    DelegateContext ctx = new DelegateContext();
                    SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
                    ServiceOptionsLocalServiceUtil.getServiceOptions(subscriber.getAutoTopAssociatedServiceOption()).getServiceOptionIndex();
                    ctx.setValue("username", subscriberDetail.getFirstName());
                    ctx.setValue("addon", subscriber.getAutoTopAssociatedServiceOption());
                    ctx.setValue("nextautotopupdate", subscriber.getNextUpcomingTopupDate());
                    ctx.setValue("email", subscriberDetail.getEmail());
                    ctx.setValue("mobile", subscriberDetail.getMobile());
                    ctx.setOperationCode("sendNotificationBeforeAutoTopup");
                    logger.info("-------sendNotificationBeforeAutoTopup------------");
                    DelegateResponse response = DelegateHandler.getInstance().process(ctx);
                    logger.debug("Response:" + response.getStatusCode() + ">>" + response.getStatusMessage());
                }
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Error while excuting query : " + e.getMessage());
        }
    }
}
