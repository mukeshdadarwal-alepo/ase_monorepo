package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The CancelFreezeEOPRequestProcessor class handles the processing of cancel freeze
 * requests.
 *
 * This class extends RequestProcessorAbstract and is responsible for implementing the
 * logic to process end of period (EOP) cancel freeze requests specifically.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CancelFreezeEOPRequestProcessor extends RequestProcessorAbstract
{

    private static final int NONE = 0;
    protected static final Log logger = LogFactoryUtil.getLog(CancelFreezeEOPRequestProcessor.class);


    /**
     * Constructor for CancelFreezeEOPRequestProcessor which initializes the processor for
     * handling cancel freeze requests. It may throw an exception if initialization fails.
     *
     * @throws Exception if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public CancelFreezeEOPRequestProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes a request in the context of a delegate operation.
     *
     * @param ctx The delegate context containing necessary information for request
     *            processing.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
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
