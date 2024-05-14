/**
 * 
 */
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
 * The class ExternalRestCallProcessor calls out to external systems.
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class FFMRestCallProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new external system call processor.
     *
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    private String configurationString = StringPool.BLANK;


    public FFMRestCallProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        configurationString = configurationParam;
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
