package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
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

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


/**
 * This class used to extract subscribers for DMS.
 * 
 * @author aditya.malpani
 *
 */
public final class GenerateDunningRecords
{

    /** The _log. */
    private Log logger = LogFactoryUtil.getLog(this.getClass());
    static String ASE_HOME = System.getProperty("catalina.base");
    public Set<String> subscribersSet = new HashSet<String>();


    private GenerateDunningRecords()
    {
    }


    /**
     * provide instance of the this class.
     * 
     * @return
     */
    public static GenerateDunningRecords getInstance()
    {
        return new GenerateDunningRecords();
    }


    public void perFormExtraction(String templateHeader)
    {
        String queryId = "DUNNING_EXTRACTION.LIST";
        String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
        PrintWriter thePrintWritter = null;
        String fileName = ASE_HOME + File.separator + "DunningImportFolder" + File.separator + "SubscriberImport.txt";
        File subscriberData = new File(fileName);
        logger.fatal("fileName" + fileName);
        try
        {
            if (subscriberData.getParentFile().mkdir() || !subscriberData.exists())
            {
                subscriberData.createNewFile();
            }
            thePrintWritter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(subscriberData), "UTF-8"));
            logger.fatal("Executing Querys from secondary DB : " + queryStr);
            @SuppressWarnings("unchecked")
            List<Object[]> extractedList = (List) CustomQueryLocalServiceUtil.queryResultSetFromSecondaryDB(queryStr, null, null, null, 0, 1000000);
            logger.debug("results" + extractedList.size());
            thePrintWritter.println(templateHeader);
            for (Object[] string : extractedList)
            {
                StringBuffer myData = new StringBuffer();
                logger.debug("data" + string.length);
                for (Object object : string)
                {
                    myData.append(String.valueOf(object));
                }
                logger.debug("data" + String.valueOf(string[0]));
                myData.append(fetchSubscriptionTag(String.valueOf(string[0])));
                thePrintWritter.println(myData.toString());
            }
            thePrintWritter.flush();
            if (extractedList.size() > 0)
            {
                DelegateContext uploadSubscribers = new DelegateContext();
                uploadSubscribers.setOperationCode("uploadSubscribers");
                uploadSubscribers.setValue("file", fileName);
                DelegateResponse delegateResponse = DelegateHandler.getInstance().process(uploadSubscribers);
                if (delegateResponse.getStatusCode() != 0)
                {
                    try
                    {
                        throw new AlepoRollBackException(delegateResponse);
                    }
                    catch (AlepoRollBackException e)
                    {
                        logger.error(e.getMessage());
                    }
                }
            }
        }
        catch (IOException e)
        {
            logger.error(e.getMessage());
        }
        catch (SystemException e)
        {
            logger.error(e.getMessage());
        }
    }


    /**
     * update Account status to Dunning.
     */
    public void setDunningStatus()
    {
        for (String subscriberId : subscribersSet)
        {
            try
            {
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
                if (subscriber.getAccountStatus() != SubscriberState.DUNNING.getIntValue())
                {
                    logger.debug("setting account status to dunning for subscriber:" + subscriberId);
                    DelegateContext setDunningStatus = new DelegateContext();
                    setDunningStatus.setOperationCode("setDunningStatus");
                    setDunningStatus.setValue("subscriberId", subscriberId);
                    setDunningStatus.setValue("operationComment", "CM_Import operation called.");
                    DelegateHandler.getInstance().process(setDunningStatus);
                }
            }
            catch (Exception ex)
            {
                logger.error(ex.getMessage());
            }
        }
    }


    /**
     * fetch All the subscriptions for the given subscriber.
     * 
     * @param subscriberId
     * @return
     */
    private String fetchSubscriptionTag(String subscriberId)
    {
        String subscriptionValues = StringPool.BLANK;
        Set<String> subscriptionTokens = new HashSet<String>();
        try
        {
            logger.debug("subscriberId:" + subscriberId);
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId.replace('|', ' '));
            subscribersSet.add(subscriber.getSubscriberId());
            subscriptionTokens.addAll(ServicesTransactionsLocalServiceUtil.getSubscriptionToken(subscriber));
            List<Subscriber> childSubscriberList = subscriber.fetchChlidSubscribers();
            // ALL Children with non blocked and non freeze state.
            List<Subscriber> filteredChildList = childSubscriberList.stream()
                    .filter(childSubscriber -> childSubscriber.getAccountStatus() != SubscriberState.BLOCKED.getIntValue()
                            && childSubscriber.getAccountStatus() != SubscriberState.FREEZE.getIntValue())
                    .collect(Collectors.toList());
            if (filteredChildList != null && filteredChildList.size() > 0)
            {
                logger.debug("Parent Subscriber in " + subscriber.getState() + " State. & Current Parent Subscriber has child subscriber.");
                for (Subscriber childObj : filteredChildList)
                {
                    SubscriberDetail childSubscriber = childObj.fetchSubscriberDetail();
                    if (!childSubscriber.isPaymentResponsible())
                    {
                        subscriptionTokens.addAll(ServicesTransactionsLocalServiceUtil.getSubscriptionToken(childObj));
                    }
                }
            }
        }
        catch (NoSuchSubscriberException | SystemException e)
        {
            logger.error(e.getMessage());
        }
        catch (PortalException e)
        {
            logger.error(e.getMessage());
        }
        subscriptionValues = GetterUtil.getString(subscriptionTokens.toString().replaceAll("\\[", "").replaceAll("\\]", "").trim().replace(" ", ""),
                "");
        logger.debug("subscriptionToken:" + subscriptionValues);
        return subscriptionValues;
    }
}
