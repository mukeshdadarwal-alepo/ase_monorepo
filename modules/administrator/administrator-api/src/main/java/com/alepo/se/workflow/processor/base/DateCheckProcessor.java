package com.alepo.se.workflow.processor.base;

import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.AjaxHelper;

import java.util.Date;

import org.osgi.service.component.annotations.Component;


/**
 * The DateCheckProcessor class, a specialized request processor for handling date-related
 * operations.
 *
 * This class extends the base RequestProcessorAbstract and is tailored to perform
 * operations such as validating date formats, checking for date-based conditions, and
 * processing date-centric business logic. It utilizes configuration parameters to adapt
 * its behavior for specific business requirements.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DateCheckProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new DateCheckProcessor with the specified configuration parameters.
     * This constructor initializes the processor with parameters that dictate its
     * behavior when processing date-related requests. It may throw an exception if the
     * configuration parameters are invalid or if initialization fails due to system-level
     * errors.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws Exception If there is an issue with the provided configuration parameter or
     *             system initialization.
     *
     * @AIGeneratedComment.
     */
    public DateCheckProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /**
     * Processes a delegate request within a given context and returns the response. The
     * method encapsulates the business logic for handling various types of delegate
     * requests and formulating an appropriate response based on the context provided. It
     * may involve validation, data processing, and interaction with other services.
     *
     * @param ctx The context of the delegate request, containing necessary information.
     * @return The processed response encapsulating the result of the delegate request.
     *
     * @AIGeneratedComment.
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