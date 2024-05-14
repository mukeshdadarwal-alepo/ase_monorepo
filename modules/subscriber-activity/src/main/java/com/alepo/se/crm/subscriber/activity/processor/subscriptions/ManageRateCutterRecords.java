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
 * @author hussain.rana
 *
 *         This processor is responsible to add/delete rateCutter records if
 *         addsubscription/deletesubscription/cancelservice is invoked
 */
@Component(service = RequestProcessorAbstract.class)
public class ManageRateCutterRecords extends RequestProcessorAbstract
{

    ManageRateCutterRecordsUtil rateCutterUtil;


    public ManageRateCutterRecords() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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
