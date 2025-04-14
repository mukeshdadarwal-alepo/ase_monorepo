package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import java.util.Calendar;

import org.osgi.service.component.annotations.Component;


/**
 * The PlanWeekDayFilterProcessor class extends the functionality of
 * RequestProcessorAbstract. It provides specific implementations for filtering requests
 * based on the plan and the day of the week.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PlanWeekDayFilterProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for PlanWeekDayFilterProcessor. Initializes a new instance of the
     * processor and may throw an exception if initialization fails.
     *
     * @throws AlepoCustomException If there is an error during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public PlanWeekDayFilterProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method orchestrates the
     * handling of a request within the delegate context.
     *
     * @param ctx The delegate context containing request data.
     * @return A DelegateResponse object encapsulating the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        int weekNumber = getWeek();
        ctx.setValue("WEEKNUMBER", (int) Math.pow(2, weekNumber));
        ctx.setValue("AVAILABLEONDAYS", 0);
        if (ctx.containsKey("isMposRequest") && Boolean.TRUE.equals(ctx.getValue("isMposRequest")))
        {
            Object affiliateIndexValue = ctx.getValue("affiliateIndex");
            String affiliateIndex = affiliateIndexValue + ",0";
            ctx.setValue("affiliateIndex", affiliateIndex);
            logger_.debug("New affiliate Index:" + ctx.getValue("affiliateIndex"));
        }
        response.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * Retrieves the current week of the year.
     *
     * @return The week number within the current year.
     *
     * @AIGeneratedComment.
     */
    private int getWeek()
    {
        return Calendar.getInstance().get(Calendar.DAY_OF_WEEK);
    }
}
