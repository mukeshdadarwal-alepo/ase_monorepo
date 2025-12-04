package com.alepo.se.crm.subscriber.activity.processor.packageitem;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.json.JSONObject;


/**
 * The ListPCPackageItemListProcessor class is responsible for processing requests related
 * to the list of PC package items.
 *
 * This class extends RequestProcessorAbstract to inherit the common request processing
 * functionalities and provides the implementation for PC package item list specific
 * logic.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ListPCPackageItemListProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new ListPCPackageItemListProcessor.
     *
     * This constructor initializes the processor with the necessary configurations. It
     * may throw an AlepoCustomException if an error occurs during initialization.
     *
     * @throws AlepoCustomException If initialization fails due to configuration issues or
     *             other reasons.
     *
     * @AIGeneratedComment.
     */
    public ListPCPackageItemListProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the delegate request using the provided context.
     *
     * This method handles the request logic specific to the delegate's operation. It
     * utilizes the context information to perform the necessary actions and returns a
     * response that encapsulates the result of the request processing.
     *
     * @param ctx The delegate context containing information required for processing the
     *            request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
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
