package com.alepo.se.crm.subscriber.activity.processor.bank;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.vo.CreditLine;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.vo.helper.PostCreditLineUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


/**
 * The class PostCreditLineProcessor posts credit line for the given subscriber.
 *   
 */
public class PostCreditLineProcessor extends RequestProcessor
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
