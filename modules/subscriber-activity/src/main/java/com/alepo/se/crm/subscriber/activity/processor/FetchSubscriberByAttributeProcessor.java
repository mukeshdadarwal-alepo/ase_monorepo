package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;

import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;
import java.util.StringTokenizer;

import org.apache.commons.lang.StringUtils;


/**
 * The FetchSubscriberByAttributeProcessor class is responsible for processing requests to
 * fetch subscriber information based on an attribute. It extends the
 * RequestProcessorAbstract class, inheriting its request processing capabilities. This
 * class is designed to handle the logic specific to fetching subscribers by attributes.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchSubscriberByAttributeProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for FetchSubscriberByAttributeProcessor with a configuration parameter.
     * Initializes the processor with the given configuration parameter which may dictate
     * its behavior. It may throw an exception if the initialization fails due to invalid
     * configuration.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws Exception if there is a problem initializing the processor with the given
     *             configuration.
     *
     * @AIGeneratedComment.
     */
    public FetchSubscriberByAttributeProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request with the provided delegate context. This method
     * serves as the entry point for processing the request and orchestrates various
     * checks and operations to retrieve subscriber information.
     *
     * @param ctx The delegate context containing all necessary data to process the
     *            request.
     * @return A DelegateResponse with the outcome of the processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return fetchSubscriberByAttribute(ctx);
    }


    /**
     * Retrieves subscriber information based on an attribute from the provided context.
     * This method fetches the subscriber's details from the system using an attribute
     * specified in the context. The result is encapsulated in a DelegateResponse object.
     *
     * @param ctx The delegate context that includes the attribute for fetching subscriber
     *            information.
     * @return A DelegateResponse containing the subscriber information, if found.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse fetchSubscriberByAttribute(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            // SER-4962:supporting both subscriberId and mobile number to fetch subscriber
            // record.
            StringTokenizer tokenizer = new StringTokenizer(getConfigurationParamName(), "|");
            String token = "";
            String entityName = "";
            String attributeName = "";
            StringBuilder attributeBuilder = new StringBuilder();
            boolean isValidRequest = false;
            while (tokenizer.hasMoreTokens())
            {
                token = tokenizer.nextToken();
                entityName = token.split(":")[0];
                attributeName = token.split(":")[1];
                attributeBuilder.append(attributeName + " | ");
                if (ctx.containsKey(attributeName) && StringUtils.isNotEmpty(ctx.getStringValue(attributeName)))
                {
                    isValidRequest = true;
                    break;
                }
            }
            logger_.trace("[entity]" + entityName + "[attribute]:" + attributeName);
            if (!isValidRequest)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING,
                        attributeBuilder.deleteCharAt(attributeBuilder.lastIndexOf("|")).toString());
                return response;
            }
            if (((Subscriber) ctx.getValue(Subscriber.class.getName()) != null))
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
            else if ("Subscriber".equalsIgnoreCase(entityName))
            {
                response = checkIfSubscriberExist(ctx, attributeName);
            }
            if (((SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName()) != null))
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
            else if ("SubscriberDetail".equalsIgnoreCase(entityName))
            {
                response = checkIfSubscriberDetailExist(ctx, attributeName);
            }
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    /**
     * Verifies whether a subscriber exists based on the provided attribute in the
     * context. This method performs a check against the system's subscriber records using
     * the given attribute. If an issue is encountered during the check, an exception is
     * thrown.
     *
     * @param ctx The delegate context with necessary information for processing.
     * @param attribute The attribute used to identify the subscriber.
     * @return A DelegateResponse object representing the outcome of the existence check.
     * @throws AlepoCustomException if an error occurs while verifying the subscriber's
     *             existence.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse checkIfSubscriberExist(DelegateContext ctx, String attribute) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            DynamicQuery dynamicQuery = SubscriberLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName(attribute).eq(String.valueOf(ctx.getValue(attribute))));
            List<Object> subscriberObjectList = SubscriberLocalServiceUtil.dynamicQuery(dynamicQuery);
            if (subscriberObjectList.size() == 0)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
                return response;
            }
            Subscriber subscriber = (Subscriber) subscriberObjectList.get(0);
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
            ctx.setValue(Subscriber.class.getName(), subscriber);
            ctx.setValue(SubscriberDetail.class.getName(), subscriberDetail);
            ctx.setValue("subscriberIndex", subscriber.getSubscriberIndex());
            ctx.setValue("subscriberId", subscriber.getSubscriberId());
        }
        catch (SystemException e)
        {
            logger_.debug("SystemException error in fetching subscriber::" + e.getMessage());
            if (e.getCause() instanceof org.hibernate.QueryException)
            {
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED, attribute);
            }
        }
        catch (PortalException e)
        {
            logger_.debug("PortalException error in fetching subscriber::" + e.getMessage());
        }
        return response;
    }


    /**
     * Checks if the subscriber details exist for the given attribute in the provided
     * context. This method queries the system to verify the existence of subscriber
     * details based on the attribute. It throws an exception if an error occurs during
     * the verification process.
     *
     * @param ctx The delegate context containing environmental data.
     * @param attribute The attribute to check for subscriber details.
     * @return A DelegateResponse indicating the result of the check.
     * @throws AlepoCustomException if there is an error in checking the subscriber
     *             details.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse checkIfSubscriberDetailExist(DelegateContext ctx, String attribute) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            DynamicQuery dynamicQuery = SubscriberDetailLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName(attribute).eq(String.valueOf(ctx.getValue(attribute))));
            List<Object> subscriberDetailObjectList = SubscriberDetailLocalServiceUtil.dynamicQuery(dynamicQuery);
            if (subscriberDetailObjectList.size() == 0)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
                return response;
            }
            SubscriberDetail subscriberDetail = (SubscriberDetail) subscriberDetailObjectList.get(0);
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberDetail.getUserIndex());
            ctx.setValue(Subscriber.class.getName(), subscriber);
            ctx.setValue(SubscriberDetail.class.getName(), subscriberDetail);
            ctx.setValue("subscriberIndex", subscriber.getSubscriberIndex());
            ctx.setValue("subscriberId", subscriber.getSubscriberId());
        }
        catch (SystemException e)
        {
            logger_.debug("SystemException error in fetching subscriber::" + e.getMessage());
            if (e.getCause() instanceof org.hibernate.QueryException)
            {
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED, attribute);
            }
        }
        catch (PortalException e)
        {
            logger_.debug("PortalException error in fetching subscriber::" + e.getMessage());
        }
        return response;
    }
}
