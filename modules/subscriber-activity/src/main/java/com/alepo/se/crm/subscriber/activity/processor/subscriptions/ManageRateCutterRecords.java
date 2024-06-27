package com.alepo.se.crm.subscriber.activity.processor.subscriptions;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * The ManageRateCutterRecords class extends the functionality of RequestProcessorAbstract
 * to provide specific implementations for managing rate cutter records. It contains
 * methods to process requests, handle business logic, and interact with other components
 * related to rate cutter management.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ManageRateCutterRecords extends RequestProcessorAbstract
{

    ManageRateCutterRecordsUtil rateCutterUtil;


    /**
     * Constructor for ManageRateCutterRecords. It initializes the instance and might
     * throw an AlepoCustomException if an error occurs during the initialization process.
     *
     * @throws AlepoCustomException if initialization fails due to custom business logic
     *             conditions.
     *
     * @AIGeneratedComment.
     */
    public ManageRateCutterRecords() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request based on the provided DelegateContext. It
     * encapsulates the business logic specific to the request handling and is intended to
     * be overridden by subclasses that implement the actual processing logic.
     *
     * @param ctx The context of the delegate request containing necessary data for
     *            processing.
     * @return The response resulting from the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        rateCutterUtil = ManageRateCutterRecordsUtil.getInstance(ctx);
        logger_.info("Processing rateCutters from context...");
        try
        {
            if (rateCutterUtil.isRateCutterRequest())
            {
                // On purchase of rate cutter service, associated rating details will
                // be inserted in Ratecutter table
                logger_.info("it is a ratecutter request...");
                return rateCutterUtil.processRateCutterRecords();
            }
        }
        catch (PortalException | SystemException e)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        return response;
    }
}
