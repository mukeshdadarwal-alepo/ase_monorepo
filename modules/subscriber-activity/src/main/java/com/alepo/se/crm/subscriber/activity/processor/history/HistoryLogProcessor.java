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
 * The HistoryLogProcessor class handles the processing of requests and logs the history.
 *
 * This class extends RequestProcessorAbstract and is responsible for processing incoming
 * requests and maintaining a log of actions taken during processing. It may be used in
 * scenarios where tracking the history of requests is critical.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class HistoryLogProcessor extends RequestProcessorAbstract
{

    /**
     * Default constructor for HistoryLogProcessor. Initializes the processor without an
     * event ID. An event ID should be set later if required for logging.
     *
     * @throws AlepoCustomException If an error occurs during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public HistoryLogProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Constructs a HistoryLogProcessor with the specified event ID. Initializes the
     * processor with an event ID that will be used to tag history logs.
     *
     * @param eventId The event ID to associate with this processor for logging purposes.
     * @throws AlepoCustomException If an error occurs during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public HistoryLogProcessor(String eventId) throws AlepoCustomException
    {
        super(eventId, false);
    }


    /**
     * Processes the incoming request and returns a response. The method uses the provided
     * DelegateContext to access request data and to perform the necessary business logic
     * to generate the DelegateResponse.
     *
     * @param ctx The context of the delegate request containing all necessary
     *            information.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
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
