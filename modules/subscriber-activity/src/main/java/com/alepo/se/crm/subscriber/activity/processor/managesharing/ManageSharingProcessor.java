/**
 * 
 */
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
 * @author alepo
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class ManageSharingProcessor extends RequestProcessorAbstract
{

    /** The logger_. */
    private static Log logger = LogFactoryUtil.getLog(ManageSharingProcessor.class);
    DataSharedLimitsFacade facade;


    /**
     * 
     */
    public ManageSharingProcessor() throws Exception
    {
        super(null, false);
        facade = new DataSharedLimitsFacade(operation);
    }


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
