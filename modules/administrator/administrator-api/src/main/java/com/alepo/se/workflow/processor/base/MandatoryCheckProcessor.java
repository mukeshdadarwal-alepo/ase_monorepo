package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The MandatoryCheckProcessor class extends the RequestProcessorAbstract to provide
 * specialized processing of requests that require mandatory checks.
 *
 * This class is designed to enforce certain preconditions before a request can be
 * processed. It ensures that all mandatory configurations and conditions are met before
 * delegating the request to the appropriate handler. It is a critical component in a
 * system that requires stringent validation of requests to maintain integrity and
 * consistency of operations.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class MandatoryCheckProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new MandatoryCheckProcessor with the specified configuration
     * parameter. This constructor initializes the processor with necessary configuration
     * settings that dictate how mandatory checks are to be performed during request
     * processing. It may throw an exception if the configuration parameter is invalid or
     * if there is an issue with the initialization process.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws Exception If the initialization fails due to an invalid configuration
     *             parameter or other issues.
     *
     * @AIGeneratedComment.
     */
    public MandatoryCheckProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /**
     * Processes a delegate request within a given context and returns the response. This
     * method is responsible for executing the core business logic associated with the
     * request processing. It takes into account the current state of the context, applies
     * the necessary rules and manipulations, and constructs a DelegateResponse object
     * that encapsulates the outcome of the request processing.
     *
     * @param ctx The context of the delegate request containing necessary data for
     *            processing.
     * @return The processed response encapsulating the result of the request processing.
     * @throws ProcessingException If an error occurs during the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = getNewResponseObject();
        try
        {
            String mandatoryParameters = getConfigurationParamName();
            ContextHelperUtil.checkMandatoryParam(ctx, mandatoryParameters);
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae.getErrorMessage());
            delegateResponse.setStatus(ae);
        }
        catch (Exception e)
        {
            logger_.error(e);
            delegateResponse.setStatusKey(operation, BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        return delegateResponse;
    }
}
