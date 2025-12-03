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


/**
 * Utility class providing methods to manipulate and validate subscriber data.
 *
 * The SubscriberUtil class contains static methods that are used to perform operations
 * related to subscribers, such as adding a subscriber to a context, validating subscriber
 * state, and other subscriber-related utilities. It serves as a helper class for
 * subscriber management tasks.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberUtil
{

    private static final Log logger_ = LogFactoryUtil.getLog(SubscriberUtil.class.getName());


    /**
     * Adds a subscriber to the provided DelegateContext.
     *
     * This method is responsible for adding a subscriber instance to the context object,
     * which might be used by other methods that require subscriber information to be
     * present in the context. It returns a DelegateResponse indicating the success or
     * failure of the operation.
     *
     * @param ctx The DelegateContext to which the subscriber will be added.
     * @return A DelegateResponse indicating the outcome of the add operation.
     *
     * @AIGeneratedComment.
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
        // The following condition is added to avoid multiple read from database for
        // subscriber and subscriberDetail object in case,
        // 1. The operation support rollback (CloneUserStateListener) ,
        // 2. The operation support subscriber database update lock
        // (SubscriberLockStateListener)
        // In above cases the context will already contain the subscriber &
        // subscriberDetail as this
        // method is called from CloneUserStateListener & SubscriberLockStateListener
        if (ctx.getValue(Subscriber.class.getName()) != null && ctx.getValue(SubscriberDetail.class.getName()) != null
                && ctx.getValue(Subscriber.class.getName()) instanceof Subscriber
                && ctx.getValue(SubscriberDetail.class.getName()) instanceof SubscriberDetail)
        {
            logger_.info("subscriber and subscriberDetails object already present in the ctx");
            return response;
        }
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


    /**
     * Validates the state of a subscriber for self-care operations.
     *
     * This method checks if the subscriber's state allows for self-care activities by
     * evaluating the business rules associated with the subscriber's current state. If
     * the state is valid for self-care, it returns a successful DelegateResponse;
     * otherwise, it returns a DelegateResponse with an error.
     *
     * @param ctx The DelegateContext containing contextual information for the operation.
     * @param subscriber The Subscriber object whose state needs to be validated.
     * @return A DelegateResponse indicating the result of the validation, successful or
     *         containing an error.
     *
     * @AIGeneratedComment.
     */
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