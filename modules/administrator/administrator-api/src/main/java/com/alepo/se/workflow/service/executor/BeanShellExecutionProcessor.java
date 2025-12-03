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
 * The BeanShellExecutionProcessor class extends the functionality of
 * RequestProcessorAbstract to execute custom scripts written in the BeanShell scripting
 * language.
 *
 * This class provides a flexible mechanism to add custom business logic without modifying
 * the existing codebase. It interprets and runs scripts that can interact with the rest
 * of the application, allowing for dynamic changes in behavior based on the scripts
 * provided.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class BeanShellExecutionProcessor extends RequestProcessorAbstract
{

    private final Script script;


    /**
     * Constructs a new BeanShellExecutionProcessor with the provided BeanShell script.
     * This constructor initializes the processor with a script that can be executed to
     * perform custom logic in a flexible manner. If the script is invalid or cannot be
     * loaded, an AlepoCustomException is thrown.
     *
     * @param beanShellScript The BeanShell script as a String to be used for processing.
     * @throws AlepoCustomException If the script is invalid or cannot be loaded.
     *
     * @AIGeneratedComment.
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


    /**
     * Processes the incoming request and returns a response based on the execution
     * context. This method uses the DelegateContext to determine the necessary actions
     * and constructs a DelegateResponse object encapsulating the result of the request
     * processing. It is responsible for the execution flow control within the delegate
     * system.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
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
