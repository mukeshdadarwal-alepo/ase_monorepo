package com.alepo.se.crm.subscriber.activity.porcessor.packageitem;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.liferay.portal.kernel.json.JSONObject;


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
