package com.alepo.delegate.processor.subscriber.bank;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.delegate.processor.base.SubscriberActivityErrorKeys;
import com.alepo.delegate.service.facade.ServiceBankFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


public class ResetCreditLineProcessor extends RequestProcessor
{

    public ResetCreditLineProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String statement = (String) ctx.getValue("primaryKey");
        String resetBy = GetterUtil.getString(ctx.getStringValue("resetBy"), "");
        logger_.info("request to statement to reset " + statement);
        try
        {
            if (ctx.containsKey("pcrfCreditLine"))
            {
                ServiceBankFacade.getInstance().resetSubscriberPCRFBankCreditLine(Long.parseLong(statement), resetBy);
            }
            else
            {
            	boolean skipResetCreditLine = GetterUtil.getBoolean((String) ctx.getValue("skipResetCreditLine"), false);
            	logger_.info("request  skipResetCreditLine " + skipResetCreditLine);
                ServiceBankFacade.getInstance().resetSubscriberBankCreditLine(Long.parseLong(statement), resetBy,skipResetCreditLine);
            }
 
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (PortalException e)
        {
            logger_.error("Error occurred : " + e.getMessage());
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_RESET_CREDIT_LINE, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred : " + e.getMessage());
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_RESET_CREDIT_LINE, e.getMessage());
        }
        catch (NumberFormatException e)
        {
            logger_.error("Error occurred : " + e.getMessage());
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_RESET_CREDIT_LINE, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error("Error occurred : " + e.getMessage());
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_RESET_CREDIT_LINE, e.getMessage());
        }
        return response;
    }
}
