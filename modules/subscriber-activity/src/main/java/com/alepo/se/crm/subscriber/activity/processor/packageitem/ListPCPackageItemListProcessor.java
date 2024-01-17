package com.alepo.se.crm.subscriber.activity.processor.packageitem;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.json.JSONObject;


@Component(service = RequestProcessorAbstract.class)
public class ListPCPackageItemListProcessor extends RequestProcessorAbstract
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
