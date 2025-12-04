package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.List;
import java.util.Map;


/**
 * The ForceProfileFieldUpdate class handles requests for updating specific profile
 * fields.
 *
 * It extends the RequestProcessorAbstract to inherit common request processing
 * functionality, and provides additional logic to handle profile field updates.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ForceProfileFieldUpdate extends RequestProcessorAbstract
{

    /**
     * Constructor for ForceProfileFieldUpdate which initializes the necessary components.
     *
     * @throws Exception if there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public ForceProfileFieldUpdate() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request to update profile fields and constructs an
     * appropriate response.
     *
     * @param ctx The context of the delegate containing information about the current
     *            request.
     * @return A DelegateResponse representing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return getProfileFieldsToUpdate(ctx);
    }


    /**
     * Retrieves the fields that need to be updated in the user's profile based on the
     * given context.
     *
     * @param ctx The context of the delegate containing information about the current
     *            operation.
     * @return A DelegateResponse containing the fields to update and any additional
     *         response data.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse getProfileFieldsToUpdate(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
            // get system field
            Map<String, String> fieldInfoList = ConfUtil.getConfiguration("admin", "", "ProfileFieldUpdateConf");
            logger_.debug("Field Info List from sytem configuration == " + fieldInfoList);
            List<String> forceCheckFields = Arrays.asList(GetterUtil.getString(subscriberDetail.getUserFieldsUpdateFor()).split(","));
            logger_.debug("User force check fields == " + GetterUtil.getString(subscriberDetail.getUserFieldsUpdateFor()));
            for (String fieldKey : forceCheckFields)
            {
                if (fieldInfoList.containsKey(fieldKey))
                {
                    response.setValue(fieldKey, fieldInfoList.get(fieldKey));
                }
            }
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (RuntimeException e)
        {
            logger_.error("Error occurred while checking fields to update" + e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        return response;
    }
}
