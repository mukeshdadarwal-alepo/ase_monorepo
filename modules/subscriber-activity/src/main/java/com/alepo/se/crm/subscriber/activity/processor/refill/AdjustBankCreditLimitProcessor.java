package com.alepo.se.crm.subscriber.activity.processor.refill;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.vo.RefillBank;
import com.alepo.product.ase.NoSuchBankTypesException;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.RefillFacade;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


public class AdjustBankCreditLimitProcessor extends RequestProcessor
{

    public AdjustBankCreditLimitProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            RefillFacade refillFacade = new RefillFacade();
            RefillBank refillBank = new RefillBank();
            refillBank = refillFacade.validateBankRefill(ctx, refillBank);
            long bankInstanceIndex = ServiceBankFacade.getInstance().refillSubsciberBank(refillBank,ctx);
            response.setValue("BankInstanceIndex", bankInstanceIndex);
        }
        catch (NoSuchBankTypesException nex)
        {
            logger_.error(nex);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_REFILL_SUBSCRIBER_BANK_NO_BANK_TYPE_EXIST,
                    GetterUtil.getString(String.valueOf(ctx.getValue("bankName")), ""));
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
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e);
            response.setStatus(e);
        }       
        return response;
    }
}
