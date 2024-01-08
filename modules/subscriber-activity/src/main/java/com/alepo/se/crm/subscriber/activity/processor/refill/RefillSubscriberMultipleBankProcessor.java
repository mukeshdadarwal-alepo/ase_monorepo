package com.alepo.se.crm.subscriber.activity.processor.refill;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.vo.RefillBank;
import com.alepo.product.ase.NoSuchBankTypesException;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.vo.helper.RefillSubscriberMultipleBankUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.RefillFacade;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


public class RefillSubscriberMultipleBankProcessor extends RequestProcessor
{

    public RefillSubscriberMultipleBankProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            List<RefillBank> refillBanks = RefillSubscriberMultipleBankUtil.processContext(ctx);
            RefillFacade refillFacade = new RefillFacade();
            for (RefillBank refillBank : refillBanks)
            {
                refillFacade.setMaxValidity(ctx, refillBank);
                refillFacade.setAndValidateServiceIdentifier(ctx.getKeyparamMap(), refillBank);
                refillFacade.validatedRefillBank(refillBank, (Subscriber) ctx.getValue(Subscriber.class.getName()));
                ServiceBankFacade.getInstance().refillSubsciberBank(refillBank,ctx);
            }
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (NoSuchBankTypesException nex)
        {
            logger_.error(nex);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_REFILL_SUBSCRIBER_BANK_NO_BANK_TYPE_EXIST, nex.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_REFILL_SUBSCRIBER_BANK);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_REFILL_SUBSCRIBER_BANK);
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e);
            response.setStatus(e);
        }
        return response;
    }
}
