/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.porcessor.channel;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONException;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.porcessor.channel.ListChannelFacade;
import com.liferay.portal.SystemException;


/**
 * @author PratikUpare
 *
 */
public class ListPCChannelListProcessor extends RequestProcessor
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
            JSONArray jsonArray = new JSONArray();
            List<Map<String, String>> mapObj = null;
            if(ctx.containsKey("offerName")) 
            {
                jsonArray = facade.listChannelByOffer(ctx);
                mapObj  = facade.convertJSONOfferInChannelData(jsonArray);
            }
            else
            {
                jsonArray = facade.listChannel();
                mapObj  = facade.convertJSONArrayInRowMap(jsonArray);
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
            e.printStackTrace();
        }
        return response;
    }
}
