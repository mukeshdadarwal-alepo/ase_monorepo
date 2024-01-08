/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.porcessor.managesharing;

import java.util.List;

import org.json.JSONException;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.AdminErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


/**
 * @author alepo
 *
 */
public class ManageSharingProcessor extends RequestProcessor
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
