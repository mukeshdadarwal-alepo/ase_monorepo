/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.porcessor.history;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.context.ContextHelperUtil;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.BankInstances;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.SubscriberRewardPointHistory;
import com.alepo.product.ase.model.impl.SubscriberRewardPointHistoryImpl;
import com.alepo.product.ase.NoSuchOperationsEventException;
import com.alepo.product.ase.model.OperationsEvent;
import com.alepo.product.ase.service.OperationsEventLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberRewardPointHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


/**
 * The class HistoryLogProcessor is used to log subscriber history at the time of batch operation.
 * 
 */
public class HistoryLogProcessor extends RequestProcessor
{

    /**
	 * Instantiates a new history log processor.
	 *
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public HistoryLogProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
	 * Instantiates a history log processor based on event id.
	 *
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public HistoryLogProcessor(String eventId) throws AlepoCustomException
    {
        super(eventId, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
    	DelegateResponse response = getNewResponseObject();
        OperationsEvent operationsEvent = ctx.getOperationEvent();
        
        if (ctx.containsKey("skipHistoryLog"))
        {
            logger_.info("Skip log Subscriber history for [ " + operationsEvent.getCommandName() + " ] operation.");
            return response;
        }
        try
        {
            String operationCommand = getConfigurationParamName();
            if (operationCommand != null)
            {
                operationsEvent = OperationsEventLocalServiceUtil.getOperationsEvent(operationCommand);
            }
            if(operationCommand != null && operationCommand.equalsIgnoreCase("refill"))
            {
            	Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            	if(ctx.containsKey("oldMainWalletBalance") && ctx.getValue("oldMainWalletBalance") != null)
        		{
    				List<BankInstances> walletBanks = subscriber.fetchWalletBanks();
            		logger_.info("walletBanks in logrefill " + walletBanks);
                    if (!walletBanks.isEmpty()) 
                    {
                   	 	BankInstances bankInstances = walletBanks.get(0);
                   	 	double subscriberBalance = bankInstances.getBalance();
                   	 	SortedMap<String, Object> originalAttributes = new TreeMap<String, Object>();
                   	 	originalAttributes.put("MAINWALLETBALANCE", ctx.getValue("oldMainWalletBalance"));
                   	 	ctx.setValue("originalAttributes", originalAttributes);
                   	 	ctx.setValue("MAINWALLETBALANCE", subscriberBalance);
                    }
    			}
            }
            if (operationsEvent != null && operationsEvent.isOperationHistorySupported())
            {
                SubscriberOperationsHistoryUtil.writeOperationsHistory(operationsEvent.getCommandName(), operationsEvent, ctx);
            }
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (NoSuchOperationsEventException e)
        {
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, e, e.getMessage()));
        }
        catch (SystemException e)
        {
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, e, e.getMessage()));
        }
        catch (PortalException e)
        {
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, e, e.getMessage()));
        }
        catch (RuntimeException runExp)
        {
            logger_.info("Not able to log Subscriber operation history for [ " + operation + " ] operation.");
            logger_.error(runExp.getMessage());
            logger_.error(runExp);
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, runExp, runExp.getMessage()));
        }
        return response;
    }
}
