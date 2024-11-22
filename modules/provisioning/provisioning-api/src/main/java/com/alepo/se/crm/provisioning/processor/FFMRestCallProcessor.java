package com.alepo.se.crm.provisioning.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.facade.FFMRestCallFacade;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;

import org.osgi.service.component.annotations.Component;


/**
 * The FFMRestCallProcessor class, an extension of the RequestProcessorAbstract, is
 * designed to handle REST API calls. It provides the functionality to process requests
 * and generate responses suitable for REST-based communication. This class encapsulates
 * the business logic required to process various types of requests received over HTTP,
 * making it a crucial component in the server's request handling pipeline.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FFMRestCallProcessor extends RequestProcessorAbstract
{

    private String configurationString = StringPool.BLANK;


    /**
     * Constructs a new FFMRestCallProcessor with the specified configuration parameter.
     * This constructor initializes the processor with necessary configuration details
     * which are essential for handling REST calls. It throws an AlepoCustomException if
     * the configuration is invalid or if an error occurs during initialization.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws AlepoCustomException If the initialization fails due to invalid
     *             configuration or other issues.
     *
     * @AIGeneratedComment.
     */
    public FFMRestCallProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        configurationString = configurationParam;
    }


    /**
     * Processes an incoming request and generates a response based on the context
     * provided. This method is a core part of the request handling lifecycle in the FFM
     * REST call processor. It takes the context of the request, performs business logic,
     * accesses necessary resources, and finally constructs a DelegateResponse object
     * encapsulating the outcome.
     *
     * @param ctx The DelegateContext containing request data and environment information.
     * @return The processed DelegateResponse object representing the result of the
     *         request handling.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        if (ctx.containsKey("isFFMCall") && String.valueOf(ctx.getValue("isFFMCall")).equalsIgnoreCase("false"))
        {
            logger_.info("Skipping FFM call ");
            return response;
        }
        try
        {
            FFMRestCallFacade ffmRestCallFacade = new FFMRestCallFacade(configurationString);
            return ffmRestCallFacade.processRequest(ctx);
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e);
            e.setOperation(operation);
            response.setStatus(e);
            return response;
        }
    }
}
