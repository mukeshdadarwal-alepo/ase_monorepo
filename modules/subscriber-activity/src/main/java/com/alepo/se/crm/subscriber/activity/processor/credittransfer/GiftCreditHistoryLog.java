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


/**
 * Represents the log for gift credit history operations and extends functionality from
 * RequestProcessorAbstract. This class is responsible for handling operations related to
 * logging the credit history of gift transactions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GiftCreditHistoryLog extends RequestProcessorAbstract
{

    /**
     * Constructs a new GiftCreditHistoryLog instance with the specified configuration
     * parameter. This constructor initializes the object and might perform operations
     * like parsing the configuration parameter to set up the object state.
     *
     * @param configurationParam The configuration parameter used to initialize the
     *            object.
     * @throws AlepoCustomException If there is an error during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public GiftCreditHistoryLog(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request based on the provided DelegateContext. It handles
     * the business logic associated with the delegate request and returns an appropriate
     * response.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return The response object encapsulating the result of request processing.
     *
     * @AIGeneratedComment.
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
