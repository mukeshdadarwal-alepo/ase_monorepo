package com.alepo.se.workflow.processor.base;

import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The InvalidParameterValueCheckProcessor class extends the functionality of
 * RequestProcessorAbstract. It is designed to perform validation checks on parameter
 * values passed in requests. This class specializes in identifying invalid or
 * unacceptable parameter values and handling them according to the configured business
 * rules.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class InvalidParamaterValueCheckProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new InvalidParameterValueCheckProcessor with the specified
     * configuration parameter. This constructor initializes the processor with a
     * configuration parameter that will be used throughout its operation, typically to
     * customize its behavior or validate parameter values.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws Exception If the initialization with the given configuration parameter
     *             fails.
     *
     * @AIGeneratedComment.
     */
    public InvalidParamaterValueCheckProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /**
     * Processes a delegate request based on the provided context. This method is the core
     * logic handler for delegate requests, ensuring that the appropriate actions are
     * taken based on the context's state and data. It is responsible for the
     * orchestration of various tasks such as validation, data processing, and response
     * generation.
     *
     * @param ctx The delegate context containing all necessary information for processing
     *            the request.
     * @return A DelegateResponse object encapsulating the outcome of the processing,
     *         including any data to be returned.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = getNewResponseObject();
        try
        {
            String configuration = getConfigurationParamName();
            ContextHelperUtil.checkInvalidValue(ctx, configuration);
            delegateResponse.setStatusKey(operation, KEY_SUCCESS);
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae);
            logger_.error(ae.getMessage());
            delegateResponse.setStatus(ae);
        }
        catch (Exception e)
        {
            logger_.error(e);
            logger_.error(e.getMessage());
        }
        return delegateResponse;
    }
}
