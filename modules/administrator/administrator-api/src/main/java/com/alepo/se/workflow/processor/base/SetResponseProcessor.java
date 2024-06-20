package com.alepo.se.workflow.processor.base;

import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.osgi.service.component.annotations.Component;


/**
 * The SetResponseProcessor class is responsible for processing sets of responses based on
 * predefined keys.
 *
 * This class extends RequestProcessorAbstract and provides a specialized implementation
 * for handling sets of responses. It is used to process and manipulate the
 * DelegateResponse based on the DelegateContext provided during the request handling
 * phase.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SetResponseProcessor extends RequestProcessorAbstract
{

    String[] keys_ = new String[]{};
    boolean checkContains_ = false;


    /**
     * Constructor for SetResponseProcessor, initializing the processor with the specified
     * response keys. The response keys are used to identify which entities in the
     * DelegateContext should be processed.
     *
     * @param responseKeys A string containing keys that determine the scope of processing
     *            within the DelegateContext.
     * @throws Exception if there is an issue with initializing the processor, such as
     *             invalid response keys.
     *
     * @AIGeneratedComment.
     */
    public SetResponseProcessor(String responseKeys) throws Exception
    {
        super(null, false);
        keys_ = responseKeys.split("\\|", -1);
        if (keys_.length > 0 && keys_[0].equals("_CHECK_CONTAINS_"))
        {
            logger_.debug("_CHECK_CONTAINS_ : " + true);
            checkContains_ = true;
        }
    }


    /**
     * Processes a request using the provided DelegateContext and returns a
     * DelegateResponse. This method serves as the entry point for handling a delegation
     * request and is responsible for orchestrating the overall request processing flow,
     * including invoking processEntityKey.
     *
     * @param ctx The context containing request details and relevant data required for
     *            processing.
     * @return The processed DelegateResponse containing the outcome of the request
     *         handling.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        if (!checkContains_)
        {
            for (String key : keys_)
            {
                // check if key is entity then set entity value
                if (key.startsWith("["))
                {
                    processEntityKey(key, ctx, response);
                }
                Object value = ctx.getValue(key.trim());
                if (value != null)
                {
                    response.setValue(key.trim(), value);
                }
                else
                {
                    logger_.warn("Key: " + key.trim() + " not found in Delegate context.. skipping");
                }
            }
        }
        else
        {
            Map<String, Object> map = ctx.getKeyparamMap();
            Set<String> keys = new HashSet<>(Arrays.asList(keys_));
            for (String key : keys)
            {
                if (map.containsKey(key))
                {
                    response.setValue(key, map.get(key));
                }
            }
        }
        return response;
    }


    /**
     * Processes the entity key by executing corresponding business logic defined in the
     * DelegateContext. This method is typically used to modify the DelegateResponse based
     * on the key and context provided.
     *
     * @param keyPassed The specific key associated with the entity to be processed.
     * @param ctx The context containing information and state for the current delegation
     *            process.
     * @param response The response object where the results of the processing are to be
     *            stored.
     *
     * @AIGeneratedComment.
     */
    private void processEntityKey(String keyPassed, DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            String key = keyPassed;
            key = key.replace(StringPool.OPEN_BRACKET, StringPool.BLANK);
            String entityName = key.substring(0, key.indexOf(StringPool.CLOSE_BRACKET));
            key = key.replace(entityName + StringPool.CLOSE_BRACKET, StringPool.BLANK);
            String column = key.substring(key.indexOf(".") + 1);
            if (ctx.containsKey(entityName))
            {
                response.setValue(column, UIHelper.getValue(ctx.getValue(entityName), column));
            }
        }
        catch (RuntimeException ex)
        {
            logger_.trace(ex);
        }
        catch (Exception ex)
        {
            logger_.trace(ex);
        }
    }
}
