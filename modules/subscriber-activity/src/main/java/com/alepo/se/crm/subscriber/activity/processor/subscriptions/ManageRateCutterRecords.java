package com.alepo.se.crm.subscriber.activity.processor.subscriptions;

import org.json.JSONException;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


/**
 * @author hussain.rana
 *
 *         This processor is responsible to add/delete rateCutter records if addsubscription/deletesubscription/cancelservice is invoked
 */
public class ManageRateCutterRecords extends RequestProcessor
{

    ManageRateCutterRecordsUtil rateCutterUtil;


    public ManageRateCutterRecords() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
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
