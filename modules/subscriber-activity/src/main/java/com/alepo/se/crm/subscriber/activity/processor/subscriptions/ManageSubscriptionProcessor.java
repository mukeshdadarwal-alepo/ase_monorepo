package com.alepo.se.crm.subscriber.activity.processor.subscriptions;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.model.Subscriptions;
import com.alepo.se.crm.rc.service.SubscriptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;

@Component(service = RequestProcessorAbstract.class)
public class ManageSubscriptionProcessor extends RequestProcessorAbstract
{

	public ManageSubscriptionProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * The class ManageSubscriptionProcessor allows to manage the subscriptions for a
     * user's account.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return manageSubscription(ctx);
    }


    private void processMandatoryCheck(DelegateContext ctx) throws AlepoCustomException
    {
        if (!ctx.containsKey("subscriberId") || GetterUtil.getString(String.valueOf(ctx.getValue("subscriberId"))).isEmpty())
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "subscriberId");
        }
        if (!ctx.containsKey("msisdn") && !ctx.containsKey("imsi") && !ctx.containsKey("sip_uri") && !ctx.containsKey("user_nai"))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "msisdn/imsi/sip_uri/user_nai");
        }
    }


    private DelegateResponse manageSubscription(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        try
        {
            processMandatoryCheck(ctx);          
            ManageRateCutterRecordsUtil rateCutterUtil = ManageRateCutterRecordsUtil.getInstance(ctx);
            if (rateCutterUtil.isRateCutterRequest())
            {
                DelegateResponse rateCutterResponse = rateCutterUtil.processRateCutterRecords();
                if (rateCutterResponse.getStatusCode() != 0)
                {
                    response = rateCutterResponse;
                }
            }
            Subscriptions subscriptions = checkIfSubscriptionExistAndUpdateElseAdd(ctx);
            response.setValue("subscriptionIndex", String.valueOf(subscriptions.getSubscriptionIndex()));
            ctx.setValue("subscriptionIndex", String.valueOf(subscriptions.getSubscriptionIndex()));
            response.setValue("newSubscription", ctx.getStringValue("newSubscription"));
            ctx.setValue(Subscriptions.class.getName(), subscriptions);
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae);
            response.setStatus(ae);
        }
        catch (Exception e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        return response;
    }


    private Subscriptions checkIfSubscriptionExistAndUpdateElseAdd(DelegateContext ctx) throws NumberFormatException, IllegalArgumentException,
            IllegalAccessException, InvocationTargetException, ClassNotFoundException, AlepoCustomException, SystemException, AlepoRollBackException
    {
        Subscriptions subscriptionFromRequest = (Subscriptions) UIHelper.getObjectByType(ctx.getKeyparamMap(),
                UIHelper.returnEntityIMPL(Subscriptions.class));
        Subscriptions updateSubscriptions = updateSubscriptionWithSubscriptionIndex(subscriptionFromRequest, ctx);
        if (updateSubscriptions == null)
        {
            updateSubscriptions = updateSubscriptionWithIdentifiers(subscriptionFromRequest, ctx);
            if (updateSubscriptions == null)
            {
                logger_.info("No subscription identifiers present, trying to add subscription record");
                updateSubscriptions = addNewSubscription(subscriptionFromRequest, ctx);
                ctx.setValue("newSubscription", String.valueOf(true));
            }
        }
        return updateSubscriptions;
    }


    private Subscriptions addNewSubscription(Subscriptions subscriptionFromRequest, DelegateContext ctx)
            throws SystemException, AlepoRollBackException
    {
        subscriptionFromRequest.setSubscriptionIndex(CounterLocalServiceUtil.increment(Subscriptions.class.getName()));        
        return SubscriptionsLocalServiceUtil.addSubscriptions(subscriptionFromRequest);
    }


    private Subscriptions updateSubscriptionWithIdentifiers(Subscriptions subscriptionFromRequest, DelegateContext ctx)
    {
        try
        {
            Subscriptions existingDBObj = SubscriptionsLocalServiceUtil.fetchFromDatabase(subscriptionFromRequest);
            if (subscriptionFromRequest != null && existingDBObj != null)
            {
                logger_.debug("requested subscription Index" + subscriptionFromRequest.getSubscriptionIndex() + " , subscription index in db:"
                        + existingDBObj.getSubscriptionIndex());
                subscriptionFromRequest.setSubscriptionIndex(existingDBObj.getSubscriptionIndex());
                setDBPriorirtyTokens(existingDBObj, ctx);
            }
            UIHelper.copyBean(existingDBObj, subscriptionFromRequest, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
            return existingDBObj;
        }
        catch (SystemException e)
        {
            logger_.warn(" No Subscription found with given identifier : " + subscriptionFromRequest);
        }
        return null;
    }


    private Subscriptions updateSubscriptionWithSubscriptionIndex(Subscriptions subscriptionFromRequest, DelegateContext ctx)
    {
        if ((Long)subscriptionFromRequest.getSubscriptionIndex() != null && subscriptionFromRequest.getSubscriptionIndex() > 0)
        {
            try
            {
                Subscriptions existingDBObj = SubscriptionsLocalServiceUtil.getSubscriptions(subscriptionFromRequest.getSubscriptionIndex());
                setDBPriorirtyTokens(existingDBObj, ctx);
                UIHelper.copyBean(existingDBObj, subscriptionFromRequest, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
                return existingDBObj;
            }
            catch (PortalException e)
            {
                logger_.error(e);
            }
            catch (SystemException e)
            {
                logger_.error(e);
            }
        }
        return null;
    }


    private void setDBPriorirtyTokens(Subscriptions existingDBObj, DelegateContext ctx)
    {
        if (StringUtils.isNotBlank(existingDBObj.getPriorityTokens()))
        {
            ctx.setValue("DBPRIORITYTOKENS", existingDBObj.getPriorityTokens());
        }
    }
}
