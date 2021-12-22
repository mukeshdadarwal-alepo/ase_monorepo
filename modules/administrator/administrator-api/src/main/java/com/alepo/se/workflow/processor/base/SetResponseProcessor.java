/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;

import java.util.Map;
import java.util.Map.Entry;

import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class SetResponseProcessor is used to set response for the input entity.
 */
@Component(service = RequestProcessorAbstract.class)
public class SetResponseProcessor extends RequestProcessorAbstract
{

    /** The keys_. */
    String[] keys_ = new String[]{};
    /** The check contains_. */
    boolean checkContains_ = false;


    /**
     * Instantiates and sets a new response processor.
     * 
     * @param responseKeys the response keys
     * @throws Exception the exception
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


    /*
     * Processes the request.
     * 
     * @see
     * com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com
     * .alepo .delegate.handler.DelegateContext)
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
            for (Entry<String, Object> entry : map.entrySet())
            {
                for (String key : keys_)
                {
                    if (entry.getKey().contains(key))
                    {
                        response.setValue(entry.getKey().replace(key, ""), entry.getValue());
                    }
                }
            }
        }
        return response;
    }


    /**
     * Processes the entity key.
     *
     * @param keyPassed the key passed
     * @param ctx the ctx
     * @param response the response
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
