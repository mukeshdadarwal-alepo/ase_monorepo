package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.impl.SubscriberDetailImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriberImpl;
import com.alepo.se.crm.subscriber.service.CustomQueryLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * Represents a processor specialized in fetching subscriber details. This class extends
 * the RequestProcessor and provides functionality to process requests related to
 * subscribers' information retrieval. It handles the logic for fetching and processing
 * subscriber data from various sources.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class FetchSubscriberAndSubscriberDetailsProcessor extends RequestProcessor
{

    private static final Log logger_ = LogFactoryUtil.getLog(FetchSubscriberAndSubscriberDetailsProcessor.class.getName());


    /**
     * Constructs a new FetchSubscriberAndSubscriberDetailsProcessor. This constructor
     * initializes the processor, potentially throwing an exception if the initialization
     * fails. It is responsible for setting up the necessary state and configurations
     * required for the processor to function.
     *
     * @throws Exception if there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public FetchSubscriberAndSubscriberDetailsProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the delegate request using the provided context. This method acts as the
     * main entry point for processing requests in the
     * FetchSubscriberAndSubscriberDetailsProcessor. It uses context information to
     * delegate the request to the appropriate handler and returns the response.
     *
     * @param ctx The DelegateContext containing information required for processing the
     *            request.
     * @return The response object after processing the request.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        Subscriber subscriber = null;
        SubscriberDetail subscriberDetail = null;
        if (ctx.containsKey("subscriberId"))
        {
            try
            {
                String query = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.USERS.SELECT_BY_USER_ID");
                query = query.replace("${USER_ID}", "'" + ctx.getValue("subscriberId").toString() + "'");
                Map<String, Class<?>> classMap = new HashMap<String, Class<?>>();
                classMap.put("subscriber", SubscriberImpl.class);
                List<Subscriber> subscriberObject = (List) CustomQueryLocalServiceUtil.queryResultSet(query, null, classMap, null, 0, 1);
                if (subscriberObject.size() > 0)
                {
                    subscriber = subscriberObject.get(0);
                }
                ctx.setValue("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
                String subscriberDetailsQuery = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.USER_DETAILS.SELECT_BY_USER_INDEX");
                subscriberDetailsQuery = subscriberDetailsQuery.replace("${USER_INDEX}", String.valueOf(subscriber.getSubscriberIndex()));
                classMap.put("subscriberDetail", SubscriberDetailImpl.class);
                classMap.remove("subscriber");
                List<SubscriberDetail> subscriberDetailsObject = (List) CustomQueryLocalServiceUtil.queryResultSet(subscriberDetailsQuery, null,
                        classMap, null, 0, 1);
                if (!subscriberDetailsObject.isEmpty())
                {
                    subscriberDetail = subscriberDetailsObject.get(0);
                }
                ctx.setValue(Subscriber.class.getName(), subscriber);
                ctx.setValue(SubscriberDetail.class.getName(), subscriberDetail);
            }
            catch (Exception e)
            {
                logger_.error(e);
            }
        }
        if ((subscriber == null) || (subscriberDetail == null))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        return response;
    }
}
