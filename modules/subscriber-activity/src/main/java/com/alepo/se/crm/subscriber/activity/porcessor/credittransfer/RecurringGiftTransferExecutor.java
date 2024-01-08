package com.alepo.se.crm.subscriber.activity.porcessor.credittransfer;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.SubscriberDetail;


public class RecurringGiftTransferExecutor implements Runnable
{

    private static Log logger = LogFactoryUtil.getLog(RecurringGiftTransferExecutor.class);
    private final String QUERY_ID = "RECURRINGGIFTSUBSCRIBERS";
    private int offset;
    private int limit;
    private String expiryDate;


    public RecurringGiftTransferExecutor(int offset, int limit, String expiryDate)
    {
        this.offset = offset;
        this.limit = limit;
        this.expiryDate = expiryDate;
    }


    @Override
    public void run()
    {
        executeRecurringGiftTransfer();
    }


    private void executeRecurringGiftTransfer()
    {
        String query = SqlQueriesUtil.getInstance().getQuery(QUERY_ID);
        query = query.replace("SELECT_CLAUSE",
                "u.userid, r.gifteeSubscriptionIdentifier, r.gifterSubscriptionIdentifier, r.gifterSubscriberIndex, r.gifteeSubscriberIndex, b.bankname, r.amountToTransfer, r.unit, r.recurringGiftTransferIndex, r.accType, r.comments");
        query = query.replace("[EXPIRYDATE]", "'" + expiryDate + "'");
        logger.info("Executing query:" + query);
        try
        {
            // call a joined query and work with data
            List<Object[]> subscribers = (List) CustomQueryLocalServiceUtil.queryResultSet(query, offset, limit);
            logger.debug("Subscribers count : " + subscribers.size() + " Offset:Limit : " + offset + ":" + limit);
            for (Object[] subscriber : subscribers)
            {
                DelegateContext ctx = new DelegateContext();
                ctx.setOperationCode("giftCredit");
                ctx.setValue("bankTypeToCredit", subscriber[5] + ";;" + subscriber[6]);
                ctx.setValue("gifteeSubscriptionIdentifier", subscriber[1]);
                ctx.setValue("subscriberId", subscriber[0]);
                ctx.setValue("gifterSubscriptionIdentifier", subscriber[2]);
                ctx.setValue("comments", subscriber[10]);
                ctx.setValue("recurringGiftTransferIndex", subscriber[8]);
                ctx.setValue("isParent", subscriber[9].equals("Child") ? 1 : 0);
                ctx.setValue("isRecurring", 1);
                DelegateResponse response = DelegateHandler.getInstance().process(ctx);
                if (SubscriberActivityErrorKeys.KEY_SUCCESS.equals(response.getStatusMessage()))
                {
                    sendSuccessNotification(subscriber[3], subscriber[4], subscriber[6], subscriber[7], subscriber[5]);
                }
            }
        }
        catch (SystemException e)
        {
            logger.error("Error while getting subscribers", e);
        }
    }


    private static void sendSuccessNotification(Object gifterIndex, Object gifteeIndex, Object amount, Object units, Object banktype)
    {
        try
        {
            logger.debug("Sending Gifting Success Notification for Gifter:" + gifterIndex + " Giftee:" + gifteeIndex);
            SubscriberDetail gifter = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.valueOf(String.valueOf(gifterIndex)));
            SubscriberDetail giftee = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.valueOf(String.valueOf(gifteeIndex)));
            DelegateContext gifterCtx = new DelegateContext();
            gifterCtx.setOperationCode("recurringTransferSuccessGifterNotification");
            gifterCtx.setValue("gifterfirstname", gifter.getFirstName());
            gifterCtx.setValue("gifterlastname", gifter.getLastName());
            gifterCtx.setValue("gifteefirstname", giftee.getFirstName());
            gifterCtx.setValue("gifteelastname", giftee.getLastName());
            if (((String) units).equals("$"))
            {
                gifterCtx.setValue("amount", amount);
                gifterCtx.setValue("currancyUnit", units);
                gifterCtx.setValue("unit", "");
            }
            else if (((String) units).equals("B"))
            {
                gifterCtx.setValue("amount", convertDataAmount(Long.parseLong(amount.toString())));
                gifterCtx.setValue("unit", "");
            }
            else if (((String) units).equals("secs"))
            {
                gifterCtx.setValue("amount", timeConversion(Long.parseLong(amount.toString())));
                gifterCtx.setValue("unit", "");
            }
            else
            {
                gifterCtx.setValue("amount", amount);
                gifterCtx.setValue("unit", units);
            }
            gifterCtx.setValue("banktype", banktype);
            gifterCtx.setValue("email", gifter.getEmail());
            gifterCtx.setValue("mobile", gifter.getMobile());
            DelegateResponse gifterResponse = DelegateHandler.getInstance().process(gifterCtx);
            logger.debug("Gifter Response:" + gifterResponse.getStatusCode() + ">>" + gifterResponse.getStatusMessage());
            DelegateContext gifteeCtx = new DelegateContext();
            gifteeCtx.setOperationCode("recurringTransferSuccessGifteeNotification");
            gifteeCtx.setValue("gifterfirstname", gifter.getFirstName());
            gifteeCtx.setValue("gifterlastname", gifter.getLastName());
            gifteeCtx.setValue("gifteefirstname", giftee.getFirstName());
            gifteeCtx.setValue("gifteelastname", giftee.getLastName());
            if (((String) units).equals("$"))
            {
                gifteeCtx.setValue("amount", amount);
                gifteeCtx.setValue("currancyUnit", units);
                gifteeCtx.setValue("unit", "");
            }
            else if (((String) units).equals("B"))
            {
                gifteeCtx.setValue("amount", convertDataAmount(Long.parseLong(amount.toString())));
                gifteeCtx.setValue("unit", "");
            }
            else if (((String) units).equals("secs"))
            {
                gifteeCtx.setValue("amount", timeConversion(Long.parseLong(amount.toString())));
                gifteeCtx.setValue("unit", "");
            }
            else
            {
                gifteeCtx.setValue("amount", amount);
                gifteeCtx.setValue("unit", units);
            }
            gifteeCtx.setValue("banktype", banktype);
            gifteeCtx.setValue("email", giftee.getEmail());
            gifteeCtx.setValue("mobile", giftee.getMobile());
            DelegateResponse gifteeResponse = DelegateHandler.getInstance().process(gifteeCtx);
            logger.debug("Giftee Response:" + gifteeResponse.getStatusCode() + ">>" + gifteeResponse.getStatusMessage());
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Error while fetching subscriber data");
            logger.error(e);
        }
    }


    private static String convertDataAmount(Long amount)
    {
        String cnt_size;
        Long size_kb = amount / 1024;
        Long size_mb = size_kb / 1024;
        Long size_gb = size_mb / 1024;
        if (size_gb >= 1)
        {
            cnt_size = size_gb + " GB";
            return cnt_size;
        }
        else if (size_mb >= 1)
        {
            cnt_size = size_mb + " MB";
            return cnt_size;
        }
        else
        {
            cnt_size = size_kb + " KB";
            return cnt_size;
        }
    }


    private static String timeConversion(Long seconds)
    {
        Long min = seconds / 60;
        Long hr = min / 60;
        String timeConvertionString;
        if (hr >= 1)
        {
            timeConvertionString = hr + " Hours";
            return timeConvertionString;
        }
        else if (min >= 1)
        {
            timeConvertionString = min + " Minutes";
            return timeConvertionString;
        }
        else
        {
            timeConvertionString = seconds + " Seconds";
            return timeConvertionString;
        }
    }
}
