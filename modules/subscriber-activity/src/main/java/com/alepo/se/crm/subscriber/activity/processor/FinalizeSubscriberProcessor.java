/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.ase.utils.PipelineOperationsConstants;
import com.alepo.constants.SubscriberState;
import com.alepo.constants.SubscriberType;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.SubscriberDetail;
import com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;


// TODO: Auto-generated Javadoc
/**
 * The class FinalizeSubscriberProcessor is used to finalize the subscriber's account.
 */
public class FinalizeSubscriberProcessor extends RequestProcessor
{

    /**
     * Instantiates and finalizes the subscriber.
     * 
     * @throws Exception the exception
     */
    public FinalizeSubscriberProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        String userIndex = (String) ctx.getValue("subscriberIndex");
        logger_.debug("subscriber Index for Finalize operation ::" + userIndex);
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            if (subscriber.getType() == SubscriberType.CYCLIC)
            {
                SubscriberDetail subscriberDetails = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
                varifySubscriberChildState(subscriberDetails);
                ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
                serviceFacade.finalizeSubscriberServices(ctx, subscriber);
                SubscriberLocalServiceUtil.finalizedSubscriber(subscriber);
                if (PipelineOperationsConstants.FINALIZESUBSCRIBER.equalsIgnoreCase(ctx.getOperationCode()))
                {
                	subscriber.validateAndDecreaseReferralCount();
                }
                SubscriberDetailLocalServiceUtil.resetOnExpirationAction(subscriber.getSubscriberIndex());
            }
            else
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FINALIZED_OPERATION_NOT_ALLOWED_NON_CYCLIC_SUBSCRIBER);
            }
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            response.setStatus(operation, e);
            logger_.trace(e);
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
            logger_.error(e);
        }
        return response;
    }


    public void varifySubscriberChildState(SubscriberDetail subscriberDetail) throws SystemException, PortalException, AlepoCustomException
    {
        if (subscriberDetail.isIsMbr())
        {
            DynamicQuery queryTogetTheChildUSers = DynamicQueryFactoryUtil.forClass(SubscriberDetail.class)
                    .add(PropertyFactoryUtil.forName("mbrUserIndex").eq(Integer.parseInt(subscriberDetail.getUserIndex().toString())));
            List<Object> listOfchildUser = SubscriberDetailLocalServiceUtil.dynamicQuery(queryTogetTheChildUSers);
            logger_.debug("Child user::" + listOfchildUser.size());
            if (listOfchildUser.size() > 0)
            {
                for (Object obj : listOfchildUser)
                {
                    SubscriberDetail uDetails = (SubscriberDetail) obj;
                    Subscriber childUser = SubscriberLocalServiceUtil.getSubscriber(uDetails.getUserIndex());
                    SubscriberState currentState = childUser.getState();
                    if (currentState != SubscriberState.FINALIZED)
                    {
                        logger_.debug("Child user " + childUser.getSubscriberId() + " is not finalized.");
                        throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_HAS_CHILD_ACCOUNTS);
                    }
                }
            }
        }
    }
}
