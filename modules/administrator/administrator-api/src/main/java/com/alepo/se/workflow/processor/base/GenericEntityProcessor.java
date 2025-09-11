package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The GenericEntityProcessor class, responsible for processing entity-related requests.
 *
 * This class serves as a base processor for handling generic entity operations. It
 * extends the GenericEntityRequest class to utilize shared request handling mechanisms
 * and provides specialized business logic for entity processing. The class is designed to
 * be extended by more specific entity processors.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GenericEntityProcessor extends GenericEntityRequest
{

    /**
     * Constructs a new GenericEntityProcessor with the specified configuration parameter.
     * This constructor initializes the processor with necessary configurations that are
     * required to process the entities. It may throw an exception if the configuration
     * parameter is invalid or if there is an issue with the processor initialization.
     *
     * @param configurationParam The configuration parameter required for processor
     *            initialization.
     * @throws AlepoCustomException If there is an error during the processor
     *             initialization.
     *
     * @AIGeneratedComment.
     */
    public GenericEntityProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Retrieves the operation command string from the DelegateContext. This method is
     * used to extract the specific command that needs to be executed as part of the
     * request processing. The command is determined based on the context of the request.
     *
     * @param ctx The DelegateContext from which to extract the operation command.
     * @return A string representing the operation command to be executed.
     *
     * @AIGeneratedComment.
     */
    protected String getOperationCommand(DelegateContext ctx)
    {
        String operationCommand = super.getOperationCommand();
        if (ctx.getValue(COMMAND) != null && StringUtils.isNotEmpty(ctx.getStringValue(COMMAND)))
        {
            operationCommand = String.valueOf(ctx.getValue(COMMAND));
        }
        return operationCommand;
    }


    /**
     * Processes a delegate request based on the provided DelegateContext. This method
     * handles the request workflow, including validation, execution of business logic,
     * and preparation of the response. It serves as an entry point for the request
     * processing.
     *
     * @param ctx The DelegateContext containing all necessary information for request
     *            processing.
     * @return A DelegateResponse object encapsulating the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String operationCommand = getOperationCommand(ctx);
        logger_.trace("Operation command : " + operationCommand);
        try
        {
            Class<?> entityClass = getEntityClass();
            if (operationCommand.equalsIgnoreCase("add"))
            {
                processUniqueCheck(ctx, entityClass);
                response = processCreate(ctx, entityClass);
            }
            else if (operationCommand.equalsIgnoreCase("update"))
            {
                processUniqueCheck(ctx, entityClass);
                response = processUpdate(ctx, entityClass);
            }
            else if (operationCommand.equalsIgnoreCase("setNewHistory"))
            {
                response = setHistoryForEntity(ctx, entityClass, true, "");
            }
            else if (operationCommand.equalsIgnoreCase("setOldValue"))
            {
                response = setHistoryForEntity(ctx, entityClass, false, "oldObject");
            }
            else if (operationCommand.equalsIgnoreCase("setNewValue"))
            {
                response = setHistoryForEntity(ctx, entityClass, false, "newObject");
            }
            else if (operationCommand.equalsIgnoreCase("delete"))
            {
                response = processDelete(ctx, entityClass);
            }
            else
            {
                response.setStatusKey(operation, "invalidOperation", "");
                return response;
            }
        }
        catch (AlepoCustomException ae)
        {
            // Log the actual error message instead of the entire exception
            logger_.error(ae.getErrorMessage() != null ? ae.getErrorMessage() : ae.getMessage());
            response.setStatus(ae);
        }
        catch (Exception e)
        {
            // Log the exception message for generic exceptions
            logger_.error("Exception occurred: " + e.getMessage(), e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        return response;
    }
}
