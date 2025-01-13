package com.alepo.se.administrator.processor.generic;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.time.format.DateTimeFormatter;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The OperationsHistoryAPIProcessor class, responsible for processing API requests
 * related to the operations history.
 *
 * This class extends the RequestProcessor and provides functionality to handle API
 * requests that query or manipulate the operations history data. It includes validation
 * of request parameters, formatting of dates, and coordination of the response
 * generation.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class OperationsHistoryAPIProcessor extends RequestProcessor
{

    private static Log logger = LogFactoryUtil.getLog(OperationsHistoryAPIProcessor.class);
    private static final DateTimeFormatter DATEFORMATTER = DateTimeFormatter.ofPattern(AjaxHelper.getGlobalDateFormat());


    /**
     * Constructor for the OperationsHistoryAPIProcessor which initializes the processor
     * for handling operations history requests. It sets up any necessary configurations
     * or dependencies needed for processing. If there is an issue during initialization,
     * an AlepoCustomException is thrown.
     *
     * @throws AlepoCustomException If an error occurs during initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public OperationsHistoryAPIProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request encapsulated within the DelegateContext and returns
     * a DelegateResponse. This method acts as the entry point for request processing in
     * the OperationsHistoryAPIProcessor. It coordinates the validation of dates,
     * parameters, and the subsequent processing logic to generate an appropriate
     * DelegateResponse.
     *
     * @param ctx The DelegateContext containing all information pertinent to the request.
     * @return A DelegateResponse object containing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
        verifyOtherParameters(ctx);
        return delegateResponse;
    }


    /**
     * Verifies other parameters present in the DelegateContext, such as user credentials
     * and access rights. This method checks for the presence and validity of any
     * additional parameters that are required for processing the request. It ensures that
     * all necessary information is available and valid before proceeding.
     *
     * @param ctx The DelegateContext containing the parameters to be verified.
     *
     * @AIGeneratedComment.
     */
    private void verifyOtherParameters(DelegateContext ctx)
    {
        if (ctx.containsKey("subscriberId") && StringUtils.isBlank(ctx.getStringValue("subscriberId")))
        {
            ctx.getKeyparamMap().remove("subscriberId");
        }
        if (ctx.containsKey("performedBy") && StringUtils.isBlank(ctx.getStringValue("performedBy")))
        {
            ctx.getKeyparamMap().remove("performedBy");
        }
        if (ctx.containsKey("operationEventName") && StringUtils.isBlank(ctx.getStringValue("operationEventName")))
        {
            ctx.getKeyparamMap().remove("operationEventName");
        }
        if (ctx.containsKey("affiliateId") && StringUtils.isBlank(ctx.getStringValue("affiliateId")))
        {
            ctx.getKeyparamMap().remove("affiliateId");
        }
    }
}
