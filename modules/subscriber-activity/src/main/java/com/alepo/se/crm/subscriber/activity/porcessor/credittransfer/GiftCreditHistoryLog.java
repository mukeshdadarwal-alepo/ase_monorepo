package com.alepo.se.crm.subscriber.activity.porcessor.credittransfer;

import org.json.JSONException;
import org.json.simple.parser.ParseException;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.NoSuchOperationsEventException;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.AlepoException;
import com.liferay.portal.SystemException;

public class GiftCreditHistoryLog extends RequestProcessor
{
  
    public GiftCreditHistoryLog(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = null;
        try
        {
            String requestType = getConfigurationParamName();
            GiftCreditHistoryFacade facade = new GiftCreditHistoryFacade();
            if ("gifter".equalsIgnoreCase(requestType))
            {
                facade.logCreditTransferHistory(ctx);
                response = facade.gifterOperationHistory(ctx);
            }
            else
            {
                response = facade.gifteeOperationHistory(ctx);
            }
        }
        catch (NoSuchOperationsEventException | SystemException | ParseException | JSONException e)
        {
            logger_.error("Error while refilling with offers " + e);
        }
        return response;
    }
}
