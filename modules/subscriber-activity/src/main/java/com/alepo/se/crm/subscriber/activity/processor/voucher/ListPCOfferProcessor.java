package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;


// TODO: Auto-generated Javadoc
/**
 * The class ListPCOfferProcessor lists the PC offers of a subscriber.
 */
@Component(service = RequestProcessorAbstract.class)
public class ListPCOfferProcessor extends RequestProcessorAbstract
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
