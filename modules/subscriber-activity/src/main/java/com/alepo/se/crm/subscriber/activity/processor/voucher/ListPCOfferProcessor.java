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


/**
 * The ListPCOfferProcessor class extends RequestProcessorAbstract to provide specific
 * functionality for processing offers related to PC (Personal Computer) products.
 *
 * This class handles the business logic associated with listing, validating, and managing
 * PC offers within the system. It is designed to integrate with other system components
 * for offer management.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ListPCOfferProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new ListPCOfferProcessor with the specified tags key. The constructor
     * initializes the processor with the necessary configuration, using the tags key to
     * retrieve relevant settings.
     *
     * @param tagsKey The key used to identify and retrieve processing tags from
     *            configuration.
     * @throws AlepoCustomException if there is an error initializing the processor with
     *             the provided tags key.
     *
     * @AIGeneratedComment.
     */
    public ListPCOfferProcessor(String tagsKey) throws AlepoCustomException
    {
        super(tagsKey, false);
    }


    /**
     * Processes the incoming request and generates a response. This method is the core of
     * the ListPCOfferProcessor and is responsible for handling the request logic,
     * including validation, processing, and response creation.
     *
     * @param ctx The DelegateContext containing all the necessary information to process
     *            the request.
     * @return The DelegateResponse resulting from processing the request.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves a Subscriber object based on the provided DelegateContext. This method
     * encapsulates the logic to extract subscriber details from the context. It is used
     * internally within the ListPCOfferProcessor class.
     *
     * @param ctx The DelegateContext containing necessary information to retrieve the
     *            subscriber.
     * @return The Subscriber object retrieved from the context.
     * @throws AlepoCustomException if the subscriber cannot be retrieved due to a custom
     *             exception condition.
     *
     * @AIGeneratedComment.
     */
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
