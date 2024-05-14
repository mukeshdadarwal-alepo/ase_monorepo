package com.alepo.se.crm.subscriber.activity.processor.billing;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.apache.commons.lang.StringUtils;


@Component(service = RequestProcessorAbstract.class)
public class FetchSubscriberBySubscriptionIdentifierProcessor extends RequestProcessorAbstract
{

    protected final static Log logger = LogFactoryUtil.getLog(FetchSubscriberBySubscriptionIdentifierProcessor.class.getName());


    public FetchSubscriberBySubscriptionIdentifierProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            response = FetchSubscriberBySubscriptionIdentifier(ctx);
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Portal or system Exception occurred while fetching subscriber");
            response.setStatusKey(ctx.getOperationCode(), e.getMessage());
        }
        return response;
    }


    private DelegateResponse FetchSubscriberBySubscriptionIdentifier(DelegateContext ctx)
            throws PortalException, SystemException, AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        Subscriber source, destination;
        String gifterSubscriptionIdentifier = ctx.getStringValue("gifterSubscriptionIdentifier");
        if (ctx.containsKey("gifteeSubscriptionIdentifier"))
        {
            String gifteeSubscriptionIdentifier = ctx.getStringValue("gifteeSubscriptionIdentifier");
            destination = getSubscriberByidentifierValue(gifteeSubscriptionIdentifier, "gifteeServiceIdentifierKey", "gifteeServiceIdentifierValue",
                    ctx);
            ctx.setValue("gifteeSubscriberId", destination.getSubscriberId());
            response.setValue("destSubscriberId", destination.getSubscriberId());
            checkActiveState(destination, "Giftee", ctx);
        }
        if (StringUtils.isNotEmpty(gifterSubscriptionIdentifier))
        {
            source = getSubscriberByidentifierValue(gifterSubscriptionIdentifier, "gifterServiceIdentifierKey", "gifterServiceIdentifierValue", ctx);
            ctx.setValue("subscriberId", source.getSubscriberId());
            response.setValue("subscriberId", source.getSubscriberId());
            checkActiveState(source, "Gifter", ctx);
        }
        else
        {
            Subscriber gifterSubscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("subscriberId"));
            List<SubscriptionIdentifier> gifterIdentifierList = SubscriptionIdentifierLocalServiceUtil
                    .getBySubscriberIndex(gifterSubscriber.getSubscriberIndex());
            if (!gifterIdentifierList.isEmpty())
            {
                ctx.setValue("gifterServiceIdentifierKey", gifterIdentifierList.get(0).getIdentifierKey());
                ctx.setValue("gifterServiceIdentifierValue", gifterIdentifierList.get(0).getIdentifierValue());
                ctx.setValue("gifterSubscriptionIdentifier", gifterIdentifierList.get(0).getIdentifierValue());
            }
            else
            {
                logger.info("gifterServiceIdentifierKey and gifterServiceIdentifierValue not available");
            }
            logger.info("gifterServiceIdentifierKey and gifterServiceIdentifierValue not provided");
        }
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        return response;
    }


    private Subscriber getSubscriberByidentifierValue(String gifteeSubscriptionIdentifier, String key, String value, DelegateContext ctx)
            throws PortalException, SystemException, AlepoCustomException
    {
        SubscriptionIdentifier identifier = SubscriptionIdentifierLocalServiceUtil
                .getSubscriptionIdentifierByIdentifierValue(gifteeSubscriptionIdentifier);
        if (identifier != null)
        {
            ctx.setValue(key, identifier.getIdentifierKey());
            ctx.setValue(value, identifier.getIdentifierValue());
            return SubscriberLocalServiceUtil.getSubscriber(identifier.getSubscriberIndex());
        }
        else
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_SERVICEIDENTIFIER);
        }
    }


    /**
     * throws exception if giftee/gifter are in any state except ACTIVE state.
     * 
     * @param subscriber
     * @param userTypeKey
     * @param ctx
     * @throws AlepoCustomException
     */
    private static void checkActiveState(Subscriber subscriber, String userTypeKey, DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            if (!subscriber.getState().equals(SubscriberState.ACTIVE))
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_OPERATION_ONLY_ALLOWED_IN_ACTIVE_STATE, userTypeKey,
                        subscriber.getState().name());
            }
        }
        catch (AlepoRollBackException ae)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ae);
        }
    }
}
