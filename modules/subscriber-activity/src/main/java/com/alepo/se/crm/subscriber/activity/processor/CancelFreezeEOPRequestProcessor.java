/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.SubscriberDetail;
import com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * This class is used to update OnExpireAction action flag for cancel freeze eop request.
 */
public class CancelFreezeEOPRequestProcessor extends RequestProcessor
{

    private static final int NONE = 0;
    protected static final Log logger = LogFactoryUtil.getLog(CancelFreezeEOPRequestProcessor.class);


    public CancelFreezeEOPRequestProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * This method is used to update OnExpireAction action flag for cancel freeze request
     * operation.
     * 
     * @param context
     * @return
     * @throws SystemException
     */
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        Subscriber subscriber = null;
        SubscriberDetail subscriberDetail = null;
        long subscriberIndex = 0L;
        try
        {
            subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
            if (!subscriber.isPrepaid())
            {
                subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
                subscriberDetail.setOnExpireAction(NONE);
                SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
                logger.info("OnExpireAction flag is Updated for postpaid subscriber : " + subscriber.getSubscriberId() + " for operation :"
                        + ctx.getOperationCode());
            }
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FREEZE_REQUEST_CANCELED_SUCCESSFULLY);
        }
        catch (PortalException | SystemException e)
        {
            logger.debug(e.getCause());
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_CANCEL_FREEZE_EOP_REQUEST, e.getMessage());
        }
        return response;
    }
}
