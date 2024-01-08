package com.alepo.se.crm.subscriber.activity.porcessor.packageitem;

import org.json.JSONObject;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;


public class ListPCPackageItemListProcessor extends RequestProcessor
{

    public ListPCPackageItemListProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            ListPCPackageItemFacade facade = new ListPCPackageItemFacade(ctx.getOperationCode());
            String packagename = ctx.getStringValue("packagename");
            JSONObject jsonResponse = facade.convertJSONOfferInChannelData(facade.listChannelByOffer(packagename));
            response.setValue("items", jsonResponse.toString());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error occurred in listing channels " + e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_CHANNEL_LIST);
        }
        return response;
    }
}
