package com.alepo.se.crm.subscriber.activity.processor.managesharing;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import org.json.JSONException;


/**
 * The ManageSharingProcessor class is responsible for processing requests related to the
 * management of sharing functionalities.
 *
 * This class extends RequestProcessorAbstract and is designed to handle specific business
 * logic associated with shareable resources within an application. It may include methods
 * for sharing initiation, modification, and revocation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ManageSharingProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(ManageSharingProcessor.class);
    DataSharedLimitsFacade facade;


    /**
     * Constructs a new ManageSharingProcessor. Initialization of this processor includes
     * setting up any necessary state or resources required for request processing. It may
     * throw an exception if the initialization fails.
     *
     * @throws Exception if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public ManageSharingProcessor() throws Exception
    {
        super(null, false);
        facade = new DataSharedLimitsFacade(operation);
    }


    /**
     * Processes the request based on the provided DelegateContext. This method is
     * responsible for handling the specifics of the request processing workflow,
     * including validation, execution of business logic, and preparation of the response.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        if ((!ctx.containsKey("subscriberId")) && (!ctx.containsKey("subscriberIndex")))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "subscriberIndex/subscriberId");
            return response;
        }
        response.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
        try
        {
            Subscriber subscriber = null;
            if (ctx.containsKey("subscriberId") && ctx.getValue("subscriberId") != null)
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber((String) ctx.getValue("subscriberId"));
            }
            if (ctx.containsKey("subscriberIndex") && ctx.getValue("subscriberIndex") != null)
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(ctx.getValue("subscriberIndex") + ""));
            }
            List<Object> childList = facade.getChildList(subscriber);
            if (childList.isEmpty())
            {
                response.setValue("childListJSON", "");
            }
            else
            {
                org.json.JSONObject dataJSONObj = facade.getChildJSON(childList);
                if (dataJSONObj.has("data") && !dataJSONObj.isNull("data"))
                {
                    JSONObject jsonDataObject = JSONFactoryUtil.createJSONObject(dataJSONObj.toString());
                    response.setValue("childListJSON", jsonDataObject);
                }
                else
                {
                    response.setValue("childListJSON", StringPool.BLANK);
                }
            }
        }
        catch (PortalException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (SystemException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (NumberFormatException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (JSONException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (AlepoCustomException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        return response;
    }
}
