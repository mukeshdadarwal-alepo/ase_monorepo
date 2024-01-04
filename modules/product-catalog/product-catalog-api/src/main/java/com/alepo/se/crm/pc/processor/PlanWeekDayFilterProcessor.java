/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import java.util.Calendar;

import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class PlanWeekDayFilterProcessor extends a request processor to filter the plans
 * based on weekdays.
 */
@Component(service = RequestProcessorAbstract.class)
public class PlanWeekDayFilterProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new plan week day filter processor.
     *
     * @throws AlepoCustomException the alepo custom exception
     */
    public PlanWeekDayFilterProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * Processes the request.
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        int weekNumber = getWeek();
        ctx.setValue("WEEKNUMBER", (int) Math.pow(2, weekNumber));
        ctx.setValue("AVAILABLEONDAYS", 0);
        response.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * Returns the week.
     *
     * @return the week
     */
    private int getWeek()
    {
        return Calendar.getInstance().get(Calendar.DAY_OF_WEEK);
    }
}
