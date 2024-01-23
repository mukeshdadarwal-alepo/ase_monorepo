package com.alepo.se.crm.subscriber.activity.processor.bank;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.alepo.se.crm.subscriber.helper.PostCreditLineUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.pojo.CreditLine;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;


/**
 * The class PostCreditLineProcessor posts credit line for the given subscriber.
 *   
 */
@Component(service = RequestProcessorAbstract.class)
public class PostCreditLineProcessor extends RequestProcessorAbstract
{

    public PostCreditLineProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            validateAndPostCreditLine(ctx);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_POST_CREDITLINE, e.getMessage());
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_POST_CREDITLINE, e.getMessage());
        }
        return response;
    }


    /**
     * Validates and post the credit line.
     * 
     * @param ctx
     * @throws AlepoRollBackException
     * @throws SystemException
     * @throws PortalException
     */
    protected void validateAndPostCreditLine(DelegateContext ctx) throws AlepoRollBackException, SystemException, PortalException
    {
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        List<CreditLine> creditlines = PostCreditLineUtil.processContextAndValidate(ctx);
        for (CreditLine creditLine : creditlines)
        {
            logger_.debug("creditline object " + creditLine);
            ServiceBankFacade.getInstance().postCreditLine(subscriber.getSubscriberIndex(), creditLine);
        }
        ctx.setValue("charge", ctx.getValue("fee"));
    }
}
