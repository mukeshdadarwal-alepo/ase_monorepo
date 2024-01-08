package com.alepo.se.crm.subscriber.activity.processor.voucher;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONException;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.NoSuchSubscriberException;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class ListPCOfferProcessor lists the PC offers of a subscriber.
 */
public class ListPCOfferProcessor extends RequestProcessor
{

    /**
     * Instantiates a new list of PC offer processor.
     * 
     * @param tagsKey the tags key
     * @throws AlepoCustomException the alepo custom exception
     */
    public ListPCOfferProcessor(String tagsKey) throws AlepoCustomException
    {
        super(tagsKey, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            Subscriber subscriber = getSubscriberObject(ctx);
            ListOfferFacade facade = new ListOfferFacade(ctx.getOperationCode());
            String tagsKey = getConfigurationParamName();
            JSONArray jsonArray = facade.listDataPassOffer(tagsKey);
            List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
            if (subscriber != null)
            {
                mapObj = facade.convertJSONArrayInRowMap(jsonArray, subscriber.getProductIndex(), tagsKey);
            }
            else
            {
                mapObj = facade.convertJSONArrayInRowMap(jsonArray);
            }
            response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            return response;
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error occurred in listing offers " + e);
            response.setStatus(e);
        }
        catch (JSONException | SystemException e)
        {
            logger_.error("Error occurred in listing offers " + e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_OFFER_LIST);
        }
        return response;
    }


    private Subscriber getSubscriberObject(DelegateContext ctx) throws AlepoCustomException
    {
        Subscriber subscriber = null;
        if (ctx.containsKey("subscriberId"))
        {
            try
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getValue("SubscriberId").toString());
            }
            catch (NoSuchSubscriberException | SystemException e)
            {
                logger_.error("Error occurred in listing offers " + e);
                throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_OFFER_LIST);
            }
        }
        return subscriber;
    }
}
