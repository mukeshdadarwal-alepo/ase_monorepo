package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.utils.DecimalFormatSerializer;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.beanutils.BeanUtils;


/**
 * Handles the processing of subscriber invoice detail requests.
 *
 * This class extends RequestProcessorAbstract and is responsible for implementing the
 * logic to retrieve and process invoice details for subscribers. It includes methods to
 * handle the request, process it, and retrieve the necessary details.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GetSubscriberInvoiceDetailsProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for GetSubscriberInvoiceDetailsProcessor. Initializes a new instance of
     * the processor which is responsible for handling requests related to subscriber
     * invoice details. It may throw an exception if initialization fails due to
     * configuration errors or other issues.
     *
     * @throws Exception if there is an error during the processor initialization.
     *
     * @AIGeneratedComment.
     */
    public GetSubscriberInvoiceDetailsProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for subscriber invoice details. The method is
     * protected, which allows it to be called within subclasses and within the same
     * package. It uses the delegate context to perform the necessary processing and
     * returns a response.
     *
     * @param ctx The delegate context containing information about the current request.
     * @return A DelegateResponse that contains the result of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return getSubscriberDetails(ctx);
    }


    /**
     * Retrieves subscriber details based on the provided delegate context. This private
     * method is typically used internally by other methods of the class to fetch specific
     * subscriber information required for processing.
     *
     * @param ctx The delegate context containing information needed to retrieve
     *            subscriber details.
     * @return A DelegateResponse containing the subscriber details.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse getSubscriberDetails(DelegateContext ctx)
    {
        final DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        if ((!ctx.containsKey("subscriberId")) && (!ctx.containsKey("mobile")))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "subscriberIndex/mobile");
            return response;
        }
        Subscriber subscriber = null;
        SubscriberDetail subscriberDetail = null;
        try
        {
            if (ctx.containsKey("subscriberId") && !ctx.getValue("subscriberId").toString().isEmpty())
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getValue("subscriberId").toString());
                subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
                if (subscriberDetail.getMbrUserIndex() != 0)
                {
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_MBR_CHILD_USER_POST_PAYMENT_FAILED);
                    return response;
                }
            }
            else if (ctx.containsKey("identifier") && !ctx.getValue("identifier").toString().isEmpty())
            {
                long subscriberIndex = 0l;
                String identifierValue = ctx.getValue("identifier").toString();
                String identifierKey = "msisdn";
                SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                        .getSubscriptionIdentifierByIdentifierKeyAndValue(identifierKey, identifierValue);
                if (subscriptionIdentifier != null)
                {
                    subscriberIndex = subscriptionIdentifier.getSubscriberIndex();
                    subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
                    subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
                    if (subscriberDetail.getMbrUserIndex() != 0)
                    {
                        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_MBR_CHILD_USER_POST_PAYMENT_FAILED);
                        return response;
                    }
                }
                else
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
                    return response;
                }
            }
            else if (ctx.containsKey("mobile") && !ctx.getValue("mobile").toString().isEmpty())
            {
                subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetailsByMobile((ctx.getValue("mobile") + ""));
                subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberDetail.getUserIndex());
                ctx.setValue("subscriberId", subscriber.getSubscriberId());
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
                return response;
            }
            // code to chekc if user is affilaite
            Affiliates affUser = AffiliatesLocalServiceUtil.getAffiliates(subscriber.getSubscriberId());
            if (affUser != null)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
                return response;
            }
            // code to get subscription identifiers of users
            Map<String, String> serviceIdentifiers = ServicesTransactionsLocalServiceUtil.getServiceIdentifiers(subscriber);
            String result = "";
            for (Entry<String, String> entrySet : serviceIdentifiers.entrySet())
            {
                if (entrySet.getKey().equalsIgnoreCase("msisdn"))
                {
                    logger_.debug("key  value is msisdn " + entrySet.getValue());
                    result = entrySet.getValue();
                }
            }
            // code to get invocie list
            List<Bills> billsList = BillsLocalServiceUtil.getUnPaidBills(subscriber.getSubscriberIndex());
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(DecimalFormat.class, new DecimalFormatSerializer());
            Gson gson = gsonBuilder.create();
            String jsonBillstList = gson.toJson(billsList);
            ctx.setValue(Subscriber.class.getName(), subscriber);
            ctx.setValue(SubscriberDetail.class.getName(), subscriberDetail);
            if (!ctx.containsKey("oldObject"))
            {
                Subscriber oldSubscriber = (Subscriber) BeanUtils.cloneBean(subscriber);
                ctx.setValue("oldObject", oldSubscriber);
            }
            JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
            jsonObject.put("name", subscriberDetail.getFirstName() + " " + subscriberDetail.getLastName());
            jsonObject.put("userId", subscriber.getSubscriberId());
            jsonObject.put("userIndex", subscriber.getSubscriberIndex());
            jsonObject.put("mobile", subscriberDetail.getMobile());
            jsonObject.put("language", subscriberDetail.getLanguage());
            jsonObject.put("balance", String.format("%.2f", subscriber.getUserPaymentBalance()));
            jsonObject.put("subscriptionIdentifiers", result);
            jsonObject.put("jsonBillstList", jsonBillstList);
            response.setValue("additionalAttributes", jsonObject);
        }
        catch (NoSuchSubscriberException e)
        {
            logger_.debug("error in fetch::" + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_DETAIL);
        }
        catch (Throwable e)
        {
            logger_.debug("error in fetch::" + e.getMessage());
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED);
        }
        if ((subscriber == null) || (subscriberDetail == null))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        return response;
    }
}
