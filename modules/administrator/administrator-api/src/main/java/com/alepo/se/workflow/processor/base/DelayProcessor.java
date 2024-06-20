package com.alepo.se.workflow.processor.base;

import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;

import org.osgi.service.component.annotations.Component;


/**
 * The DelayProcessor class, extends the functionality of RequestProcessorAbstract to
 * handle requests with a delay configuration. It is designed to process requests that
 * require a certain delay based on configuration parameters. This class may be used in
 * scenarios where simulated processing delays are necessary, such as in testing
 * environments or for rate limiting.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DelayProcessor extends RequestProcessorAbstract
{

    long delay;


    /**
     * Constructs a new DelayProcessor with the specified configuration parameter. This
     * constructor initializes the processor with the necessary settings that are derived
     * from the provided configurationParam. It may throw an exception if the
     * configuration parameter is invalid or if any issues arise during initialization.
     * 
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws Exception If the configuration parameter is invalid or if an error occurs
     *             during initialization.
     *
     * @AIGeneratedComment.
     */
    public DelayProcessor(String configurationParam) throws Exception
    {
        super(null, false);
        try
        {
            delay = Long.parseLong(configurationParam);
        }
        catch (Throwable t)
        {
            logger_.error("Error occured " + t);
        }
    }


    /**
     * Processes the incoming request and delegates the response. This method utilizes the
     * DelegateContext to access necessary information and perform operations specific to
     * the request. It then generates a DelegateResponse based on the processed data.
     * 
     * @param ctx The context of the delegate request containing relevant data and state.
     * @return A DelegateResponse object containing the outcome of the processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        if (delay > 0)
        {
            try
            {
                logger_.debug("Waiting for [" + delay + "]. Before returning..");
                Thread.sleep(delay);
            }
            catch (Throwable e)
            {
                logger_.error("Error occured " + e);
            }
        }
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}
