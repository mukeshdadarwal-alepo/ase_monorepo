package com.alepo.se.crm.subscriber.activity.processor.invoice;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.billing.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.notification.service.NotificationServiceUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * Handles the batch sending of invoices to subscribers. This final class is designed to
 * manage the process of sending invoices in batches, which includes generating,
 * formatting, and dispatching invoices for multiple subscribers at once. It follows the
 * singleton pattern to ensure a single point of operation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class BatchInvoiceSender
{

    private static Log logger = LogFactoryUtil.getLog(BatchInvoiceSender.class);
    public static final long PAPER = 2;


    /**
     * Private constructor for BatchInvoiceSender to prevent instantiation. As part of the
     * singleton pattern, this constructor is private to prevent other classes from
     * creating new instances of BatchInvoiceSender.
     *
     * @AIGeneratedComment.
     */
    private BatchInvoiceSender()
    {
    }


    /**
     * Provides access to the singleton instance of the BatchInvoiceSender. This method
     * ensures that only one instance of the BatchInvoiceSender exists throughout the
     * application, following the singleton design pattern.
     *
     * @return The singleton instance of the BatchInvoiceSender.
     *
     * @AIGeneratedComment.
     */
    public static BatchInvoiceSender getInstance()
    {
        return new BatchInvoiceSender();
    }


    /**
     * Initiates the process of sending invoices for a specific event and type. This
     * method might involve selecting the relevant subscribers, generating invoice
     * details, and dispatching the invoices through appropriate channels (email, SMS,
     * etc.) based on the event name and type.
     *
     * @param eventName The name of the event triggering the invoice sending process.
     * @param type The type of invoice to send, which could determine its format or
     *            content.
     *
     * @AIGeneratedComment.
     */
    public void sendInvoice(String eventName, String type)
    {
        // String eventName = "SEND_INVOICE";
        List<Object> billList = new ArrayList<Object>();
        try
        {
            String key = "invoice.getinvoicelist.query";
            // billList =
            // CustomQueryLocalServiceUtil.queryResultSet(ConfUtil.getInstance().getKeyValue("PipelineConfig",
            // key, StringPool.BLANK), 1);
            // logger.info("Number of count: " + billList);
            key = "invoice.thread.query";
            String queryStr = ConfUtil.getInstance().getKeyValue("PipelineConfig", key, StringPool.BLANK);
            Map classMap = new HashMap();
            classMap.put("Bills", UIHelper.returnEntityIMPL(Bills.class));
            String[] billsFilter = {};
            billList = (List) CustomQueryLocalServiceUtil.queryResultSet(queryStr, billsFilter, classMap, null, 0, 9999);
            long count = 0;
            String invoicePath = StringPool.BLANK;
            for (Iterator iterator = billList.iterator(); iterator.hasNext();)
            {
                Bills bills = (Bills) iterator.next();
                invoicePath = bills.getInvoicePath();
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(bills.getUserIndex() + StringPool.BLANK));
                SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
                if (!StringUtils.isEmpty(type) && type.equalsIgnoreCase("email"))
                {
                    if (!StringUtils.isEmpty(subscriberDetail.getEmail()) && subscriberDetail.getInvoicePreference() != PAPER)
                    {
                        if (!bills.isEmailed())
                        {
                            sendMail(subscriber, subscriberDetail.getEmail(), bills, invoicePath, eventName);
                        }
                        else
                        {
                            logger.info("Invoice Already Sent to emailId:" + subscriberDetail.getEmail() + ", subscriberId:"
                                    + subscriber.getSubscriberId());
                        }
                    }
                    else
                    {
                        logger.info("Email Id is empty , SubscriberID:" + subscriber.getSubscriberId());
                    }
                }
                else if (!StringUtils.isEmpty(type) && type.equalsIgnoreCase("sms"))
                {
                    if (!StringUtils.isEmpty(subscriberDetail.getMobile()))
                    {
                        if (bills.getExported3() != 1)
                        {
                            sendSMS(subscriber, subscriberDetail.getMobile(), bills, eventName);
                        }
                        else
                        {
                            logger.info("Invoice Already Sent to mobile: " + subscriberDetail.getMobile() + "+,subscriberID:"
                                    + subscriber.getSubscriberId());
                        }
                    }
                    else
                    {
                        logger.info("Mobile number is empty, SubscriberID:" + subscriber.getSubscriberId());
                    }
                }
            }
        }
        catch (Exception ex)
        {
            logger.error(ex.getMessage());
            logger.debug(ex);
        }
    }


    /**
     * Sends an SMS message to the specified recipient based on the subscriber's details
     * and bills information. The content of the SMS is determined by the specified email
     * event, despite the name suggesting email. This method is static, indicating that it
     * can be called without an instance of the class.
     *
     * @param subscriber The subscriber whose details are to be included in the SMS.
     * @param smsTO The phone number to which the SMS will be sent.
     * @param bills The bills information to be included in the SMS content.
     * @param emailEvent_ The event based on which the SMS content is tailored.
     * @return True if the SMS was sent successfully, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public static boolean sendSMS(Subscriber subscriber, String smsTO, Bills bills, String emailEvent_)
    {
        long count = bills.getBillIndex();
        boolean smsSent = false;
        Object eventName = emailEvent_;
        try
        {
            /**
             * The formatter is used to format dates in the standard 'yyyy-MM-dd' format.
             * This is typically used for converting Date objects into a consistent string
             * format for display or storage purposes.
             *
             * @AIGeneratedComment.
             */
            final SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            TriggerResponse[] respArray = new TriggerResponse[1];
            TriggerRequest[] request = new TriggerRequest[1];
            TriggerRequest notif = new TriggerRequest();
            notif.setEventName(String.valueOf(eventName));
            notif.setPriority(4);
            notif.setTimeToLive(0L);
            notif.setSync(false);
            DataItem dataItem = new DataItem("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
            DataItem dataItem3 = new DataItem("subscriberId", String.valueOf(subscriber.getSubscriberId()));
            DataItem dataItem1 = new DataItem("BILLINDEX", String.valueOf(count));
            DataItem dataItem2 = new DataItem("smsTO", smsTO);
            DataItem dataItem5 = new DataItem("BILLSAMOUNT", String.valueOf(bills.getTotal()));
            DataItem dataItem6 = new DataItem("BILLSDUEDATE", bills.getDueDate() != null ? String.valueOf(formatter.format(bills.getDueDate())) : "");
            DataItem dataItem7 = new DataItem("BILLSCREATEDATE", String.valueOf(formatter.format(bills.getCreateDate())));
            DataItem[] dataItems = new DataItem[]{dataItem, dataItem2, dataItem1, dataItem5, dataItem6, dataItem7, dataItem3};
            notif.setDataItems(dataItems);
            request[0] = notif;
            respArray = NotificationServiceUtil.trigger(request);
            if (respArray != null)
            {
                logger.debug("Response array lenght is: " + respArray.length);
                if (respArray.length > 0)
                {
                    logger.debug("Response code from notification is: " + respArray[0].getStatusCode());
                    // obj.put("statusCode", respArray[0].getStatusCode());
                    if (respArray[0].getStatusCode() == 102)
                    {
                        bills.setExported3(1);
                        smsSent = true;
                        BillsLocalServiceUtil.updateBills(bills);
                        logger.info("send sms method called successfully, subscriberId:" + subscriber.getSubscriberId());
                    }
                    else
                    {
                        smsSent = false;
                    }
                }
            }
        }
        catch (Exception e)
        {
            logger.error("Initiating Event [" + eventName + "] Failed", e);
            smsSent = false;
        }
        return smsSent;
    }


    /**
     * Sends an email to the specified recipient with the given content and attachment.
     * This method composes the email based on the details of the subscriber, the bills
     * information, and the specified email event. It then sends the email to the
     * 'emailTo_' address with the 'attachment_' if provided.
     *
     * @param subscriber The subscriber whose details are to be included in the email.
     * @param emailTo_ The email address to which the email will be sent.
     * @param bills The bills information to be included in the email content.
     * @param attachment_ The file path of the attachment to be sent with the email.
     * @param emailEvent_ The event based on which the email content is tailored.
     * @return True if the email was sent successfully, false otherwise.
     * @throws Exception If there is an error during the email sending process.
     *
     * @AIGeneratedComment.
     */
    public boolean sendMail(Subscriber subscriber, String emailTo_, Bills bills, String attachment_, String emailEvent_) throws Exception
    {
        boolean mailSent = false;
        // DelegateResponse response = getNewResponseObject();
        Object emailTo = emailTo_;
        Object eventName = emailEvent_;
        Object attachment = attachment_;
        logger.debug("input value for emailTo " + emailTo);
        logger.debug("input value for eventName " + eventName);
        try
        {
            if (emailTo == null)
            {
                logger.info("value of emailTo is Null");
            }
            else if (eventName == null)
            {
                logger.info("value of eventName is Null");
            }
            else
            {
                String[] emailToArray;
                if (emailTo instanceof String)
                {
                    emailToArray = new String[]{(String) emailTo};
                    logger.info("emailToArray is an String");
                }
                else
                {
                    emailToArray = (String[]) emailTo;
                    logger.info("emailToArray is an Array");
                }
                logger.debug("Initiating Event [" + eventName + "] with Parameter [to=" + Arrays.toString(emailToArray) + "]");
                try
                {
                    TriggerRequest[] request = new TriggerRequest[1];
                    TriggerRequest notif = new TriggerRequest();
                    notif.setEventName(String.valueOf(eventName));
                    notif.setPriority(4);
                    notif.setTimeToLive(0L);
                    notif.setSync(false);
                    TriggerResponse[] respArray = new TriggerResponse[1];
                    String emailToString = StringPool.BLANK;
                    StringBuffer emailToStringBuffer = new StringBuffer();
                    logger.debug("lenght of emailToArray.length is: " + emailToArray.length);
                    if (emailToArray.length > 0)
                    {
                        for (int i = 0; i < emailToArray.length; i++)
                        {
                            emailToStringBuffer.append(StringPool.COMMA);
                            emailToStringBuffer.append(emailToArray[i]);
                        }
                    }
                    emailToString = emailToStringBuffer.deleteCharAt(0).toString();
                    logger.debug("final value of smsToString is: " + emailToString);
                    DataItem dataItem = new DataItem("EMAIL_TO", emailToString);
                    DataItem dataItem1 = new DataItem("ATTACHMENT", String.valueOf(attachment));
                    DataItem dataItem2 = new DataItem("subscriberId", subscriber.getSubscriberId());
                    DataItem dataItem3 = new DataItem("BILLINDEX", String.valueOf(bills.getBillIndex()));
                    DataItem dataItem4 = new DataItem("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
                    DataItem dataItem5 = new DataItem("BILLSAMOUNT", String.valueOf(bills.getTotal()));
                    DataItem dataItem6 = new DataItem("BILLSDUEDATE", bills.getDueDate() != null ? String.valueOf(bills.getDueDate()) : "");
                    DataItem dataItem7 = new DataItem("BILLSCREATEDATE", String.valueOf(bills.getCreateDate()));
                    DataItem[] dataItems = new DataItem[]{dataItem, dataItem1, dataItem2, dataItem3, dataItem4, dataItem5, dataItem6, dataItem7};
                    notif.setDataItems(dataItems);
                    request[0] = notif;
                    respArray = NotificationServiceUtil.trigger(request);
                    if (respArray != null)
                    {
                        logger.debug("Response array lenght is: " + respArray.length);
                        if (respArray.length > 0)
                        {
                            logger.debug("Response code from notification is: " + respArray[0].getStatusCode());
                            // obj.put("statusCode", respArray[0].getStatusCode());
                            if (respArray[0].getStatusCode() == 102)
                            {
                                mailSent = true;
                                bills.setEmailed(true);
                                logger.info("sendMail method called successfully, subscriberId:" + subscriber.getSubscriberId());
                            }
                            else
                            {
                                mailSent = false;
                                bills.setEmailed(false);
                            }
                        }
                    }
                    // return response;
                    BillsLocalServiceUtil.updateBills(bills);
                }
                catch (Exception e)
                {
                    logger.error("Initiating Event [" + eventName + "] Failed", e);
                    mailSent = false;
                    bills.setEmailed(false);
                    BillsLocalServiceUtil.updateBills(bills);
                }
            }
        }
        catch (Exception e)
        {
            logger.error(e.getCause(), e);
            mailSent = false;
            bills.setEmailed(false);
            BillsLocalServiceUtil.updateBills(bills);
        }
        return mailSent;
    }
}
