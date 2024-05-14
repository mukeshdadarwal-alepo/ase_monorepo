/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.channel;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;

import java.util.List;
import java.util.Map;


/**
 * @author PratikUpare
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class ListPCChannelListProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new list of PC channel list processor.
     * 
     * @param tagsKey the tags key
     * @throws AlepoCustomException the alepo custom exception
     */
    public ListPCChannelListProcessor() throws AlepoCustomException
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
        DelegateResponse response = new DelegateResponse();
        try
        {
            ListChannelFacade facade = new ListChannelFacade(ctx.getOperationCode());
            JSONArray jsonArray = JSONFactoryUtil.createJSONArray();
            List<Map<String, String>> mapObj = null;
            if (ctx.containsKey("offerName"))
            {
                jsonArray = facade.listChannelByOffer(ctx);
                mapObj = facade.convertJSONOfferInChannelData(jsonArray);
            }
            else
            {
                jsonArray = facade.listChannel();
                mapObj = facade.convertJSONArrayInRowMap(jsonArray);
            }
            response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            return response;
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error occurred in listing channels " + e);
            response.setStatus(e);
        }
        catch (JSONException e)
        {
            logger_.error("Error occurred in listing channels " + e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_CHANNEL_LIST);
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred: " + e.getMessage());
        }
        return response;
    }
}
