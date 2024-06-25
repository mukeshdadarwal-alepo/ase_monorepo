/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.managesharing;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.provisioning.facade.ExternalAPIMethodCallFacade;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Iterator;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * @author alepo
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class SubscriberDataLimitProcessor extends RequestProcessorAbstract
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(SubscriberDataLimitProcessor.class);
    DataSharedLimitsFacade facade;
    private static final String SUBSCRIBER_ID_KEY = "subscriberId";
    private static final String SUBSCRIBER_INDEX_KEY = "subscriberIndex";
    private static final String CHILD_SUBSCRIBERS_KEY = "childSubscribers";


    /**
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public SubscriberDataLimitProcessor() throws AlepoCustomException
    {
        super(null, false);
        facade = new DataSharedLimitsFacade(operation);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        if (!ctx.containsKey(SUBSCRIBER_ID_KEY) && !ctx.containsKey(SUBSCRIBER_INDEX_KEY))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "subscriberIndex/subscriberId");
            return response;
        }
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED);
        JSONObject sharedLimitJSONObj = null;
        try
        {
            Subscriber subscriber = null;
            if (ctx.containsKey(SUBSCRIBER_ID_KEY) && ctx.getValue(SUBSCRIBER_ID_KEY) != null)
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue(SUBSCRIBER_ID_KEY));
            }
            else if (ctx.containsKey(SUBSCRIBER_INDEX_KEY) && ctx.getValue(SUBSCRIBER_INDEX_KEY) != null)
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(ctx.getValue(SUBSCRIBER_INDEX_KEY)));
            }
            logger.info("Retrieved parent subscriber with subscriber ID: " + subscriber.getSubscriberId());
            if (ctx.containsKey(CHILD_SUBSCRIBERS_KEY) && ctx.getValue(CHILD_SUBSCRIBERS_KEY) != null)
            {
                sharedLimitJSONObj = JSONFactoryUtil.createJSONObject(ctx.getStringValue(CHILD_SUBSCRIBERS_KEY));
            }
            ctx.setValue("oldObject", "");
            ctx.setValue("newObject", subscriber);
            ctx.setValue(SUBSCRIBER_INDEX_KEY, String.valueOf(subscriber.getSubscriberIndex()));
            if (sharedLimitJSONObj != null)
            {
                logger.debug("sharedLimitJSONObj is not null, proceeding with processing");
                if (isExternalSystemIsDeployed())
                {
                    OperationsEvent operationsEvent = OperationsEventLocalServiceUtil.getOperationsEvent(operation);
                    Iterator<String> iterator = sharedLimitJSONObj.keys();
                    while (iterator.hasNext())
                    {
                        String subscriberId = iterator.next();
                        logger.debug("Processing child subscriber with subscriber ID: " + subscriberId);
                        Subscriber childSubscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
                        JSONObject childJson = JSONFactoryUtil.createJSONObject(sharedLimitJSONObj.getString(subscriberId));
                        String limit = childJson.getString("limit");
                        String comments = childJson.getString("comments");
                        // TODO: compilation issue resolve
                        ExternalAPIMethodCallFacade externalAPIMethodCallFacade = null;
                        // new ExternalAPIMethodCallFacade("PCRF");
                        DelegateContext context = new DelegateContext();
                        context.setValue(SUBSCRIBER_ID_KEY, subscriberId);
                        context.setValue(SUBSCRIBER_INDEX_KEY, String.valueOf(childSubscriber.getSubscriberIndex()));
                        context.setValue("datalimit", limit);
                        context.setValue("comments", comments);
                        context.setValue("callMethod", "setSubscriberDataLimit");
                        JSONObject subscriberJSON = externalAPIMethodCallFacade.setSubscriberDataLimit(context);
                        context.setValue(SUBSCRIBER_ID_KEY, subscriber.getSubscriberId());
                        String responseString = subscriberJSON.getString("response");
                        if (StringUtils.isBlank(responseString))
                        {
                            logger.error("Response string is blank, throwing exception");
                            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_SUBSCRIBER_SHARED_LIMIT_SET_FAILED, subscriberId);
                        }
                        SubscriberOperationsHistoryUtil.writeOperationsHistory(operationsEvent.getCommandName(), operationsEvent, context);
                    }
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                    logger.info("Set success status in response");
                }
                else
                {
                    logger.info("Alepo PCRF system is not deployed. If it is deployed then please check the configuration.");
                    throw new AlepoRollBackException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING);
                }
            }
            else
            {
                logger.error("sharedLimitJSONObj is null. Throwing exception.");
                throw new AlepoRollBackException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, CHILD_SUBSCRIBERS_KEY);
            }
        }
        catch (PortalException | SystemException | NumberFormatException e)
        {
            logger.error("Error occurred: " + e.getMessage(), e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (AlepoRollBackException arException)
        {
            logger.error("Erro occurred: " + arException.getMessage(), arException);
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), arException));
        }
        catch (AlepoCustomException aeException)
        {
            logger.error("Error occurred: " + aeException.getMessage(), aeException);
            response.setStatus(aeException);
        }
        return response;
    }


    private boolean isExternalSystemIsDeployed()
    {
        boolean isAlepoPCRFDeployed = false;
        Map<String, String> alepoDeployedSystems = null;
        try
        {
            alepoDeployedSystems = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "AlepoDeployedSystems");
            if (!alepoDeployedSystems.isEmpty())
            {
                isAlepoPCRFDeployed = GetterUtil.get(alepoDeployedSystems.get("PCRF"), false);
            }
        }
        catch (SystemException e)
        {
            logger.debug("Failed to get configuration for Alepo Deployed System.");
        }
        return isAlepoPCRFDeployed;
    }
}
