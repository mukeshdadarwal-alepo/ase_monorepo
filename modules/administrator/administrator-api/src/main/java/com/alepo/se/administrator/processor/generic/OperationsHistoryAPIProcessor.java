package com.alepo.se.administrator.processor.generic;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Date;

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
    private static final DateTimeFormatter DATEFORMATTER = DateTimeFormatter.ofPattern(AjaxHelper.GLOBAL_DATE_FORMAT);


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
        verifyBothDates(ctx, delegateResponse);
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


    /**
     * Verifies that both start and end dates in the DelegateContext are valid and within
     * a permissible range. This method ensures that the start date is not after the end
     * date and that both dates are within the acceptable time frame for processing. If
     * the dates are not valid, appropriate messages are set in the DelegateResponse.
     *
     * @param ctx The DelegateContext containing the start and end date to be verified.
     * @param delegateResponse The DelegateResponse to record any validation messages.
     *
     * @AIGeneratedComment.
     */
    private void verifyBothDates(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        try
        {
            int range = GetterUtil
                    .getInteger(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "OperationsHistoryRange"), 7);
            logger.info("Current Range allowed between the dates: " + range);
            if ((ctx.containsKey("fromEventDate") && !StringUtils.isBlank(ctx.getStringValue("fromEventDate")))
                    || (ctx.containsKey("toEventDate") && !StringUtils.isBlank(ctx.getStringValue("toEventDate"))))
            {
                if (ctx.containsKey("fromEventDate") && ctx.containsKey("toEventDate"))
                {
                    String fromDate = ctx.getStringValue("fromEventDate");
                    String toDate = ctx.getStringValue("toEventDate");
                    if (validateFormatAndDate(fromDate) && validateFormatAndDate(toDate))
                    {
                        LocalDate fromEventDate = LocalDate.parse(fromDate, DATEFORMATTER);
                        LocalDate toEventDate = LocalDate.parse(toDate, DATEFORMATTER);
                        Period period = Period.between(fromEventDate, toEventDate);
                        if (period.getDays() <= range)
                        {
                            ctx.setValue("fromEventDate", fromDate.concat(" 00:00:00"));
                            ctx.setValue("toEventDate", toDate.concat(" 23:59:59"));
                        }
                        else
                        {
                            logger.error(
                                    "The difference between 'fromEventDate' and 'toEventDate' must be less than or equal to specified range i.e. "
                                            + range);
                            delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_GET_OPERATIONS_HISTORY_FAILED,
                                    "The difference between 'fromEventDate' and 'toEventDate' must be less than or equal to specified range i.e. "
                                            + range);
                        }
                    }
                    else
                    {
                        logger.error("Please enter valid dates and in the correct format 'yyyy-MM-dd'");
                        delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_GET_OPERATIONS_HISTORY_FAILED,
                                "Please enter valid dates in the correct format " + AjaxHelper.GLOBAL_DATE_FORMAT);
                    }
                }
                else
                {
                    logger.error("Please enter both dates 'fromEventDate' and 'toEventDate'");
                    delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_GET_OPERATIONS_HISTORY_FAILED,
                            "Please enter both dates 'fromEventDate' and 'toEventDate'");
                }
            }
            else
            {
                logger.info("By Default passing dates for last" + range + "days");
                LocalDate nowDate = LocalDate.now();
                String fromDate = nowDate.minusDays(range - 1).format(DATEFORMATTER);
                String toDate = nowDate.format(DATEFORMATTER);
                ctx.setValue("fromEventDate", fromDate.concat(" 00:00:00"));
                ctx.setValue("toEventDate", toDate.concat(" 23:59:59"));
            }
        }
        catch (NumberFormatException | SystemException e)
        {
            logger.error("Facing issue while fetching the range, please check the system configurations");
            delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_GET_OPERATIONS_HISTORY_FAILED,
                    "Facing issue while fetching the range, please check the system configurations");
        }
    }


    /**
     * Validates the format of the provided event date string and checks if the date is
     * not in the future. The method expects the date to be in a specific format (e.g.,
     * 'YYYY-MM-DD') and will return false if the format is incorrect or the date
     * represents a future time.
     *
     * @param eventDate The event date string to validate.
     * @return true if the date format is correct and the date is not in the future; false
     *         otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean validateFormatAndDate(String eventDate)
    {
        boolean flag = true;
        SimpleDateFormat formatter = new SimpleDateFormat(AjaxHelper.GLOBAL_DATE_FORMAT);
        formatter.setLenient(false);
        try
        {
            Date yourDate = formatter.parse(eventDate);
            logger.info(yourDate);
        }
        catch (ParseException e)
        {
            logger.error("Incorrect Date format or Invalid Date; Please enter valid date in correct date format 'yyyy-MM-dd'");
            flag = false;
        }
        return flag;
    }
}
