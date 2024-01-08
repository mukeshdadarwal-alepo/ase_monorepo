/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service.post;

import java.util.Arrays;
import java.util.Map;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.product.ase.NoSuchSubscriberException;


// TODO: Auto-generated Javadoc
/**
 * The class GetCustomerInfo extends an request processor to process the gets state of
 * subscriber in string format.
 * 
 */
public class GetCustomerInfo extends RequestProcessor
{

    /**
     * Instantiates a new service configuration post processor.
     * 
     * @throws Exception the exception
     */
    public GetCustomerInfo() throws Exception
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
    @SuppressWarnings("unchecked")
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue("rowMap");
        for (int i = 0; i < maps.length; i++)
        {
            Map<String, String> tempMap = maps[i];
            try
            {
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(tempMap.get("subscriberId"));
                tempMap.put("state", subscriber.getState().toString());
            }
            catch (Exception e)
            {
                logger_.debug("error in fetch::" + e.getMessage());
            }
            logger_.trace("map :" + Arrays.toString(maps));
        }
        response.setValue("rowMap", maps);
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}