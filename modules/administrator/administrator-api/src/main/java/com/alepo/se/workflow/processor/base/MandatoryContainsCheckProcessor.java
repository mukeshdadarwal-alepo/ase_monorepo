package com.alepo.se.workflow.processor.base;

import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The MandatoryContainsCheckProcessor class, an extension of RequestProcessorAbstract, is
 * designed to enforce mandatory checks.
 *
 * This class is responsible for ensuring that certain mandatory conditions are met before
 * processing requests. It typically checks for the presence of required parameters or
 * values within the request context and validates them against a predefined set of rules
 * or configurations. The class acts as a gatekeeper, preventing the progression of
 * invalid or incomplete requests further into the system.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class MandatoryContainsCheckProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new MandatoryContainsCheckProcessor with the provided configuration
     * parameter. This constructor initializes the processor with specific configuration
     * settings required for its operation. It throws an exception if the configuration
     * parameter is invalid or if any initialization error occurs.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws Exception If an initialization error occurs or the configuration parameter
     *             is invalid.
     *
     * @AIGeneratedComment.
     */
    public MandatoryContainsCheckProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /**
     * Processes a delegate request within a given context and returns a response. This
     * method handles the execution of a delegate action by taking in the context of the
     * request, performing the necessary business logic, and returning the resulting
     * DelegateResponse object.
     *
     * @param ctx The DelegateContext containing information about the request being
     *            processed.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = getNewResponseObject();
        try
        {
            String mandatoryParams = getConfigurationParamName();
            ContextHelperUtil.checkContains(ctx, mandatoryParams);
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
