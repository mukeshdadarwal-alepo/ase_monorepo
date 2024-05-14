package com.alepo.se.crm.subscriber.activity.processor.password;

import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class PinExpiryNotificationExecutor implements Runnable
{

    private final Log LOGGER = LogFactoryUtil.getLog(this.getClass());
    private List<Object[]> subscriberPinExpiry = new ArrayList<>();
    private long validity = 0;
    private SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");


    public PinExpiryNotificationExecutor(List<Object[]> subscriberPinExpiry, long validity)
    {
        super();
        this.subscriberPinExpiry = subscriberPinExpiry;
        this.validity = validity;
    }


    @Override
    public void run()
    {
        fetchSubscriberAndSendNotification();
    }


    public void fetchSubscriberAndSendNotification()
    {
        try
        {
            for (Object[] subscriberData : subscriberPinExpiry)
            {
                LOGGER.debug("User Id :" + subscriberData[0]);
                sendNotification(Long.valueOf(Integer.toString((Integer) subscriberData[0])), (Date) subscriberData[1]);
            }
        }
        catch (Exception e)
        {
            LOGGER.error("Error while sending notifications");
            LOGGER.error(e);
        }
    }


    private void sendNotification(Long userIndex, Date expiry)
    {
        try
        {
            String expiryDate = LocalDate.parse(formatter.format(expiry)).plusDays(validity).toString();
            LOGGER.debug("Sending Notification for " + userIndex + " with expiry date " + expiryDate);
            SubscriberDetail subscriberDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(userIndex);
            DelegateContext ctx = new DelegateContext();
            ctx.setOperationCode("sendPinExpiryNotification");
            ctx.setValue("firstname", subscriberDetails.getFirstName());
            ctx.setValue("lastname", subscriberDetails.getLastName());
            ctx.setValue("expirydate", expiryDate);
            ctx.setValue("email", subscriberDetails.getEmail());
            ctx.setValue("mobile", subscriberDetails.getMobile());
            DelegateResponse response = DelegateHandler.getInstance().process(ctx);
            LOGGER.debug("Response:" + response);
        }
        catch (SystemException | PortalException e)
        {
            LOGGER.error("Error while fetching subscriber data for subscriber id:" + userIndex);
            LOGGER.error(e);
        }
    }
}
