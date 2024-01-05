/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.wsrc.processor.GetSubscriberInfoProcessor;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class SubscriberUtil contains the utility method which allows to add a subscriber.
 */
public class SubscriberUtil
{

    /** The Constant logger_. */
    private static final Log logger_ = LogFactoryUtil.getLog(SubscriberUtil.class.getName());


    /**
     * Adds the subscriber.
     *
     * @param ctx the ctx
     * @return the delegate response
     */
    public static DelegateResponse addSubscriberInContext(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        if ((!ctx.containsKey("subscriberId")) && (!ctx.containsKey("subscriberIndex")))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "subscriberIndex/subscriberId");
            return response;
        }
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        Subscriber subscriber = null;
        SubscriberDetail subscriberDetail = null;
        try
        {
            if (ctx.containsKey("subscriberIndex"))
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(ctx.getValue("subscriberIndex") + ""));
                subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(GetterUtil.getLong(ctx.getValue("subscriberIndex") + ""));
                ctx.setValue("subscriberId", subscriber.getSubscriberId());
            }
            else if (ctx.containsKey("subscriberId"))
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getValue("subscriberId").toString());
                ctx.setValue("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
                subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
            }
            ctx.setValue(Subscriber.class.getName(), subscriber);
            ctx.setValue(SubscriberDetail.class.getName(), subscriberDetail);
            if (PipelineOperationsConstants.UPDATEACCOUNTTYPE.equals(ctx.getOperationCode()))
            {
                String inputMbrUserIndex = ctx.getStringValue("mbrUserindex");
                if (StringUtils.isNotBlank(inputMbrUserIndex))
                {
                    ctx.setValue("eventType", "NEWCHILDLINK");
                }
                else
                {
                    Integer existingIndex = subscriberDetail.getMbrUserIndex();
                    if (existingIndex != null && existingIndex != 0)
                    {
                        ctx.setValue("eventType", "CHILDUNLINK");
                        ctx.setValue("oldMbrIndex", existingIndex.toString());
                    }
                }
            }
            response = validateSubcriberStateForSelfcare(ctx, subscriber);
            if (!ctx.containsKey("oldObject"))
            {
                Subscriber oldSubscriber = (Subscriber) BeanUtils.cloneBean(subscriber);
                ctx.setValue("oldObject", oldSubscriber);
            }
            ctx.setValue("newObject", "");
        }
        catch (NoSuchSubscriberException e)
        {
            logger_.debug("error in fetch::" + e.getMessage());
        }
        catch (Throwable e)
        {
            logger_.debug("error in fetch::" + e.getMessage());
            logger_.fatal(e);
        }
        if ((subscriber == null) || (subscriberDetail == null))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        return response;
    }


    public static DelegateResponse validateSubcriberStateForSelfcare(DelegateContext ctx, Subscriber subscriber)
            throws SystemException, AlepoCustomException, AlepoRollBackException
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        // SER-6992 and SER-7020
        if (StringPoolExt.SOURCE_WSRC.equalsIgnoreCase(ctx.getUser().getScreenName())
                || StringPoolExt.WSRC_SUBSYSTEM.equalsIgnoreCase(ctx.getUser().getScreenName()))
        {
            String configurationValue = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("wsrc", "CustomConfiguration",
                    "DisallowOperationForState");
            List allowedStaeList = Arrays.asList(configurationValue.split(","));
            if (allowedStaeList.contains(subscriber.getState().toString()))
            {
                GetSubscriberInfoProcessor proc = new GetSubscriberInfoProcessor();
                response = proc.processResponse(ctx);
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_OPERATION_NOT_ALLOWED_ACCOUNT_IS_DEACTIVATED,
                        subscriber.getState().toString());
            }
        }
        return response;
    }
}