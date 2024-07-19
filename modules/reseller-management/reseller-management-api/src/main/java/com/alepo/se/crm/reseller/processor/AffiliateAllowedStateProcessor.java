package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;

import org.apache.commons.lang.StringUtils;


/**
 * The AffiliateAllowedStateProcessor class extends the RequestProcessorAbstract to
 * provide specific implementation for processing affiliate allowed state requests.
 *
 * This class is responsible for handling the business logic associated with affiliate
 * state validations and processing, ensuring that the affiliate is in a permissible state
 * to proceed with the request.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AffiliateAllowedStateProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs an AffiliateAllowedStateProcessor with the given configuration
     * parameter. This constructor initializes the processor with configuration settings
     * necessary for its operation. It may throw an AlepoCustomException if the
     * configuration parameter is invalid or the initialization fails.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws AlepoCustomException If there is an error in processor initialization.
     *
     * @AIGeneratedComment.
     */
    public AffiliateAllowedStateProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
    }


    /**
     * Processes a request using the provided delegate context and returns a response.
     * This method is the core business logic executor for handling requests in the
     * delegate workflow. Implementations should provide the specific logic for processing
     * the request based on the context.
     *
     * @param ctx The delegate context containing request data and environment.
     * @return The processed response encapsulating the result of the request handling.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return AffiliateAllowedStateUtil.validateAffiliateState(ctx, getConfigurationParamName());
    }
}
