/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.history;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Arrays;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

import org.osgi.service.component.annotations.Component;


/**
 * The class HistoryLogProcessor is used to log subscriber history at the time of batch
 * operation.
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class HistoryLogProcessor extends RequestProcessorAbstract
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
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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
            String[] systemConfigurationValues = SystemConfigurationsLocalServiceUtil.get("operationCommands", "refill,RefillByOffer,RefillByVoucher")
                    .split(",");
            List<String> operationCommands = Arrays.asList(systemConfigurationValues);
            if (operationCommand != null)
            {
                operationsEvent = OperationsEventLocalServiceUtil.getOperationsEvent(operationCommand);
            }
            if (operationCommand != null && operationCommands.contains(operationCommand))
            {
                Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
                if (ctx.containsKey("oldMainWalletBalance") && ctx.getValue("oldMainWalletBalance") != null)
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
