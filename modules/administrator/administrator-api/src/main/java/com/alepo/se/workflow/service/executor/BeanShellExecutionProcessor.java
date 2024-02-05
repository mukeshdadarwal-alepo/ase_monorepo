/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.service.executor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.GroovyConverter;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import org.osgi.service.component.annotations.Component;

import groovy.lang.GroovyShell;
import groovy.lang.Script;


/**
 * The class BeanShellExecutionProcessor extends a request processor abstract class to
 * initialize and execute the bean shell operation.
 */
@Component(service = RequestProcessorAbstract.class)
public class BeanShellExecutionProcessor extends RequestProcessorAbstract
{

    /** The bean shell script. */
    private final Script script;


    /**
     * Instantiates a new bean shell execution processor.
     * 
     * @param beanShellScript the bean shell script
     * @throws Exception the exception
     */
    public BeanShellExecutionProcessor(String beanShellScript) throws AlepoCustomException
    {
        super(null, false);
        try
        {
            String methodDefinition = " def execute(com.alepo.se.workflow.handler.DelegateContext ctx, com.alepo.se.workflow.handler.DelegateResponse response)";
            String returnStatement = " return response;";
            String convertContents = GroovyConverter.convertContents(beanShellScript, methodDefinition, returnStatement);
            logger_.debug("Converted Contents" + convertContents);
            script = new GroovyShell().parse(convertContents);
            script.setProperty("logger", logger_);
            script.setProperty("processor", this);
        }
        catch (Exception ex)
        {
            throw new AlepoCustomException("InitilizeOperation", BasicErrorCodes.KEY_PRINTMESSAGE, ex, ex.getMessage());
        }
    }


    /*
     * Processes the request.
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com
     * .alepo .delegate.handler.DelegateContext)
     */
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            response.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
            response = (DelegateResponse) script.invokeMethod("execute", new Object[]{ctx, response});
            return response;
        }
        catch (Exception e)
        {
            logger_.error(e.getCause(), e);
            response.setStatusKey(operation, AdminErrorCodes.KEY_UNKNOWN_ERROR, e.getMessage());
        }
        return response;
    }
}
