/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.AjaxHelper;

import java.util.Date;

import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class DateCheckProcessor extends a request processor abstract class to check the date of an operation.
 */
@Component(service = RequestProcessorAbstract.class)
public class DateCheckProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new date check processor.
     * 
     * @param configurationParam the configuration param
     * @throws Exception the exception
     */
    public DateCheckProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /*
     * Processes the request.
     * 
     * @see
     * com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        String value = getConfigurationParamName();
        String[] param = value.split(",");
        DelegateResponse response = getNewResponseObject();
        for (String key : param)
        {
            try
            {
                if (ctx.getValue(key) != null && ctx.containsKey(key))
                {
                    Date date = AjaxHelper.convertStringToDate(String.valueOf(ctx.getValue(key)));
                    logger_.debug("Date is:" + date);
                }
                response.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
            }
            catch (Exception e)
            {
                logger_.error(e);
                response.setStatusKey(operation, AdminErrorCodes.KEY_INVALID_PARAMETER_VALUE, ctx.getValue(key).toString(), key);
                return response;
            }
        }
        return response;
    }
}