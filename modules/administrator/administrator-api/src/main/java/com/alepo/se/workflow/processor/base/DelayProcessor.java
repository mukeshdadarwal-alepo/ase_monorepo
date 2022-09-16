/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;

import org.osgi.service.component.annotations.Component;


/**
 * The class DelayProcessor extends a request processor abstract class to delay the
 * response.
 */
@Component(service = RequestProcessorAbstract.class)
public class DelayProcessor extends RequestProcessorAbstract
{

    /** The delay. */
    long delay;


    /**
     * Instantiates a new delay processor.
     * 
     * @param configurationParam the configuration param
     * @throws Exception the exception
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


    /*
     * Processes the request.
     * 
     * @see com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(
     * com.alepo .delegate.handler.DelegateContext)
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
