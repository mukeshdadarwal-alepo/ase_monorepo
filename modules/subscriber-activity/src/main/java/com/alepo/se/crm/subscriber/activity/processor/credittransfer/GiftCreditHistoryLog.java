package com.alepo.se.crm.subscriber.activity.processor.credittransfer;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;

import org.json.JSONException;
import org.json.simple.parser.ParseException;

@Component(service = RequestProcessorAbstract.class)
public class GiftCreditHistoryLog extends RequestProcessorAbstract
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
