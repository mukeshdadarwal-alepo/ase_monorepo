/*
 * Alepo Copyright
 */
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
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;
import java.util.StringTokenizer;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class FetchSubscriberProcessor extends a request processor class to fetch the
 * subscriber details.
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchSubscriberByAttributeProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates and fetches a new subscriber processor.
     *
     * @throws Exception the exception
     */
    public FetchSubscriberByAttributeProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return fetchSubscriberByAttribute(ctx);
    }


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


    private DelegateResponse checkIfSubscriberExist(DelegateContext ctx, String attribute) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(Subscriber.class)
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


    private DelegateResponse checkIfSubscriberDetailExist(DelegateContext ctx, String attribute) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(SubscriberDetail.class)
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
