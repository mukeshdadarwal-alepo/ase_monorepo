package com.alepo.se.crm.subscriber.activity.processor.esim;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class EsimProfileStatusCheckProcessor extends RequestProcessorAbstract
{

    public EsimProfileStatusCheckProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            List<ServicesTransactions> servicesTransactionsList = ServicesTransactionsLocalServiceUtil
                    .getSubscriberNonCancelServices(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
            ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
            for (ServicesTransactions servicesTransactions : servicesTransactionsList)
            {
                boolean isEsimService = servicesTransactions.isEsimService();
                if (isEsimService)
                {
                    serviceFacade.validateEsimServiceCancellation(ctx, servicesTransactions);
                }
            }
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoRollBackException ae)
        {
            logger_.error(ae);
            response.setStatus(operation, ae);
        }
        catch (SystemException | PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_VALIDATE_ESIM_STATUS);
        }
        return response;
    }
}
