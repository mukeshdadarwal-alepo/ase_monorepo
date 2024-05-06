/*
 * Alepo Copyright
 */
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
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class FetchSubscriberAndSubscriberDetailsProcessor extends RequestProcessor
{

    private static final Log logger_ = LogFactoryUtil.getLog(FetchSubscriberAndSubscriberDetailsProcessor.class.getName());


    public FetchSubscriberAndSubscriberDetailsProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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
                String query = "select * from users where userid='" + ctx.getValue("subscriberId").toString() + "'";
                Map<String, Class<?>> classMap = new HashMap<String, Class<?>>();
                classMap.put("subscriber", SubscriberImpl.class);
                List<Subscriber> subscriberObject = (List) CustomQueryLocalServiceUtil.queryResultSet(query, null, classMap, null, 0, 1);
                if (subscriberObject.size() > 0)
                {
                    subscriber = subscriberObject.get(0);
                }
                ctx.setValue("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
                String subscriberDetailsQuery = "select * from userdetails where userindex=" + subscriber.getSubscriberIndex();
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
