package com.alepo.se.crm.subscriber.activity.processor.refill;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.RefillFacade;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.alepo.se.crm.subscriber.helper.RefillSubscriberMultipleBankUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.pojo.RefillBank;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;


@Component(service = RequestProcessorAbstract.class)
public class RefillSubscriberMultipleBankProcessor extends RequestProcessorAbstract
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
                ServiceBankFacade.getInstance().refillSubsciberBank(refillBank, ctx);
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
