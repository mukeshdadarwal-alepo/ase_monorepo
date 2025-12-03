package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Processor class for handling subscriber account operations including linking,
 * unlinking, and managing selfcare status for parent and child subscribers.
 */
@Component(service = RequestProcessorAbstract.class)
public class UpdateAccountProcessor extends RequestProcessorAbstract
{

    private static final Log LOGGER = LogFactoryUtil.getLog(UpdateAccountProcessor.class);
    // Constants for commonly used context keys
    private static final String SUBSCRIBER_ID = "subscriberId";
    private static final String CHILD_ACCOUNT_ID = "childAccountId";
    private static final String ENABLE_SELFCARE = "enableSelfcare";
    private static final String PAYMENT_RESPONSIBLE = "paymentResponsible";


    /**
     * Constructor for UpdateAccountProcessor
     * 
     * @throws AlepoCustomException if initialization fails
     */
    public UpdateAccountProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Main request processor method that handles different types of subscriber operations
     * based on the operation code.
     * 
     * @param ctx The delegate context containing request parameters
     * @return DelegateResponse containing the operation result
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        String operationCode = ctx.getOperationCode();
        response.setStatusKey(operationCode, BasicErrorCodes.KEY_SUCCESS);
        switch (operationCode)
        {
            case PipelineOperationsConstants.LINKSUBSCRIBER :
                return linkSubscriber(ctx, response);
            case PipelineOperationsConstants.DELINKSUBSCRIBER :
                return unLinkSubscriber(ctx, response);
            case PipelineOperationsConstants.UPDATESELFCARESTATUS :
                return toggleSubscriberSelfcareStatus(ctx, response);
        }
        return response;
    }


    /**
     * Handles the enabling/disabling of selfcare status for subscribers Can process both
     * parent and child subscribers based on context
     */
    private DelegateResponse toggleSubscriberSelfcareStatus(DelegateContext ctx, DelegateResponse response)
    {
        if (!isValidSelfcareRequest(ctx))
        {
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_CHILD_SUBSCRIBER);
            return response;
        }
        String parentSubscriberId = ctx.getStringValue(SUBSCRIBER_ID);
        SubscriberDetail parentSubscriberDetail = getChildSubscriberDetails(parentSubscriberId);
        if (shouldProcessChildAccount(ctx))
        {
            return processChildAccountSelfcare(ctx, response, parentSubscriberDetail);
        }
        return processParentAccountSelfcare(ctx, response, parentSubscriberDetail);
    }


    /**
     * Validates if the selfcare request contains required parameters
     */
    private boolean isValidSelfcareRequest(DelegateContext ctx)
    {
        return ctx.containsKey(ENABLE_SELFCARE) && StringUtils.isNotBlank(ctx.getStringValue(ENABLE_SELFCARE));
    }


    /**
     * Checks if a child account needs to be processed based on context parameters
     */
    private boolean shouldProcessChildAccount(DelegateContext ctx)
    {
        return ctx.containsKey(CHILD_ACCOUNT_ID) && StringUtils.isNotBlank(ctx.getStringValue(CHILD_ACCOUNT_ID));
    }


    /**
     * Processes selfcare status update for child subscriber accounts
     */
    private DelegateResponse processChildAccountSelfcare(DelegateContext ctx, DelegateResponse response, SubscriberDetail parentSubscriberDetail)
    {
        String childSubscriberId = ctx.getStringValue(CHILD_ACCOUNT_ID);
        SubscriberDetail childSubscriberDetails = getChildSubscriberDetails(childSubscriberId);
        if (childSubscriberDetails != null && isValidChildAccount(childSubscriberDetails, parentSubscriberDetail.getUserIndex()))
        {
            updateSubscriberSelfcareStatus(ctx, response, childSubscriberDetails.getUserIndex());
        }
        return response;
    }


    /**
     * Processes selfcare status update for parent subscriber accounts
     */
    private DelegateResponse processParentAccountSelfcare(DelegateContext ctx, DelegateResponse response, SubscriberDetail parentSubscriberDetail)
    {
        updateSubscriberSelfcareStatus(ctx, response, parentSubscriberDetail.getUserIndex());
        return response;
    }


    /**
     * Updates the selfcare status for a subscriber
     * 
     * @param userIndex The unique identifier for the subscriber
     */
    private void updateSubscriberSelfcareStatus(DelegateContext ctx, DelegateResponse response, long userIndex)
    {
        try
        {
            Subscriber subscriber = getSubscriber(userIndex);
            subscriber.setEnableSelfCare(GetterUtil.getBoolean(ctx.getStringValue(ENABLE_SELFCARE)));
            SubscriberLocalServiceUtil.updateSubscriber(subscriber);
        }
        catch (PortalException e)
        {
            LOGGER.error("Failed to update subscriber selfcare status", e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAIL_TO_UPADTE);
        }
    }


    /**
     * Handles the unlinking of a child subscriber from its parent
     */
    private DelegateResponse unLinkSubscriber(DelegateContext ctx, DelegateResponse response)
    {
        SubscriberDetail parentSubscriberDetail = getChildSubscriberDetails(ctx.getStringValue(SUBSCRIBER_ID));
        SubscriberDetail childSubscriberDetails = getChildSubscriberDetails(ctx.getStringValue(CHILD_ACCOUNT_ID));
        if (childSubscriberDetails != null && isValidChildAccount(childSubscriberDetails, parentSubscriberDetail.getUserIndex()))
        {
            processUnlinking(ctx, childSubscriberDetails);
        }
        else
        {
            LOGGER.error("Cannot unlink subscriber: child subscriber has its own hierarchy");
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_DELINK_SUBSCRIBER);
        }
        return response;
    }


    /**
     * Processes the actual unlinking operation for a child subscriber
     */
    private void processUnlinking(DelegateContext ctx, SubscriberDetail childSubscriberDetails)
    {
        childSubscriberDetails.setMbrUserIndex(0);
        SubscriberDetailLocalServiceUtil.updateSubscriberDetail(childSubscriberDetails);
        updateContextForUnlinking(ctx, childSubscriberDetails);
    }


    /**
     * Updates the context with unlinking operation details
     */
    private void updateContextForUnlinking(DelegateContext ctx, SubscriberDetail childSubscriberDetails)
    {
        ctx.setValue("eventType", "CHILDUNLINK");
        ctx.setValue("oldMbrIndex", childSubscriberDetails.getMbrUserIndex());
        ctx.setValue(SUBSCRIBER_ID, ctx.getStringValue(CHILD_ACCOUNT_ID));
        ctx.setValue("subscriberIndex", childSubscriberDetails.getUserIndex());
    }


    /**
     * Handles the linking of a child subscriber to a parent subscriber
     */
    private DelegateResponse linkSubscriber(DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            SubscriberDetail parentSubscriberDetail = processParentSubscriber(ctx);
            Integer childSubscriberIndex = GetterUtil.getInteger(ctx.getStringValue("childAccountIndex"));
            if (!updateChildAccount(ctx, childSubscriberIndex, parentSubscriberDetail))
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_LINK_SUBSCRIBER);
                return response;
            }
            updateContextForLinking(ctx, childSubscriberIndex);
            SubscriberDetailLocalServiceUtil.updateSubscriberDetail(parentSubscriberDetail);
        }
        catch (Exception e)
        {
            LOGGER.error("Failed to link subscriber", e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_LINK_SUBSCRIBER);
        }
        return response;
    }


    /**
     * Processes and validates the parent subscriber for linking operation
     */
    private SubscriberDetail processParentSubscriber(DelegateContext ctx)
    {
        SubscriberDetail parentSubscriberDetail = getChildSubscriberDetails(ctx.getStringValue(SUBSCRIBER_ID));
        if (!parentSubscriberDetail.isIsMbr() && (parentSubscriberDetail.getMbrUserIndex() == 0))
        {
            parentSubscriberDetail.setIsMbr(true);
        }
        SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(parentSubscriberDetail.getUserIndex());
        if (subscriberHierarchy == null)
        {
            LOGGER.info("No record found for parent user in subscriber hierarchy, creating new record for parent");
            createSubscriberHierarchyForParent(parentSubscriberDetail, ctx.getStringValue(SUBSCRIBER_ID));
        }
        return parentSubscriberDetail;
    }


    private void createSubscriberHierarchyForParent(SubscriberDetail parentSubscriberDetail, String subscriberId)
    {
        SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil
                .createSubscriberHierarchy(parentSubscriberDetail.getUserIndex());
        subscriberHierarchy.setSubscriberId(subscriberId);
        subscriberHierarchy.setSubscriberName(parentSubscriberDetail.getFirstName() + " " + parentSubscriberDetail.getLastName());
        subscriberHierarchy.setParentSubscriberIndex(parentSubscriberDetail.getMbrUserIndex());
        subscriberHierarchy.setIsRoot(parentSubscriberDetail.getIsMbr() ? 1 : 0);
        subscriberHierarchy.setIsParent(0);
        subscriberHierarchy.setRootUserIndex(0);
        subscriberHierarchy.setLevel(0);
        SubscriberHierarchyLocalServiceUtil.addSubscriberHierarchy(subscriberHierarchy);
    }


    /**
     * Updates the child account details during linking operation
     */
    private boolean updateChildAccount(DelegateContext ctx, long childSubscriberIndex, SubscriberDetail parentSubscriberDetail)
    {
        try
        {
            SubscriberDetail childSubscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(childSubscriberIndex);
            updateChildSubscriberDetails(ctx, childSubscriberDetail, parentSubscriberDetail);
            SubscriberDetailLocalServiceUtil.updateSubscriberDetail(childSubscriberDetail);
            return true;
        }
        catch (Exception e)
        {
            LOGGER.error("Failed to update child account", e);
            return false;
        }
    }


    /**
     * Updates the child subscriber details with parent subscriber information
     */
    private void updateChildSubscriberDetails(DelegateContext ctx, SubscriberDetail childSubscriberDetail, SubscriberDetail parentSubscriberDetail)
    {
        childSubscriberDetail.setIsMbr(false);
        childSubscriberDetail.setMbrUserIndex(GetterUtil.getInteger(parentSubscriberDetail.getUserIndex()));
        if (ctx.containsKey(PAYMENT_RESPONSIBLE) && StringUtils.isNotBlank(ctx.getStringValue(PAYMENT_RESPONSIBLE)))
        {
            childSubscriberDetail.setPaymentResponsible(GetterUtil.getBoolean(ctx.getStringValue(PAYMENT_RESPONSIBLE)));
        }
    }


    /**
     * Updates the context with linking operation details
     */
    private void updateContextForLinking(DelegateContext ctx, Integer childSubscriberIndex) throws PortalException
    {
        ctx.setValue("eventType", "NEWCHILDLINK");
        ctx.setValue(SUBSCRIBER_ID, getSubscriber(childSubscriberIndex).getSubscriberId());
        ctx.setValue("subscriberIndex", childSubscriberIndex);
    }


    /**
     * Retrieves a subscriber by their index
     */
    private Subscriber getSubscriber(long subscriberIndex) throws PortalException
    {
        return SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
    }


    /**
     * Retrieves subscriber details for a given subscriber ID
     */
    private SubscriberDetail getChildSubscriberDetails(String childSubscriberId)
    {
        try
        {
            Subscriber childSubscriber = SubscriberLocalServiceUtil.getSubscriber(childSubscriberId);
            return SubscriberDetailLocalServiceUtil.getSubscriberDetail(childSubscriber.getSubscriberIndex());
        }
        catch (Exception e)
        {
            LOGGER.error("Unable to fetch child subscriber detail: " + e.getMessage(), e);
            return null;
        }
    }


    /**
     * Validates if a subscriber can be a child account
     * 
     * @return true if the account can be a child account, false otherwise
     */
    private boolean isValidChildAccount(SubscriberDetail childSubscriberDetails, long parentSubscriberIndex)
    {
        return !childSubscriberDetails.isIsMbr() && childSubscriberDetails.getMbrUserIndex() == parentSubscriberIndex;
    }
}