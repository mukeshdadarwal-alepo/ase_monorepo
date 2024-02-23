/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.listener.subscriberlock;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandLocalThreadObject;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandThreadObject;
import com.alepo.se.crm.provisioning.executor.ProvisioningCommandExecutor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, service = DelegatePostOperationListener.class)
public class SubscriberLockListener implements DelegatePostOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(SubscriberLockListener.class);
    Map<String, List<String>> lockoutOperationMap;
    int operationRetryCount = 0;
    String postLockOutOperation;
    private Map<String, String> objMap;
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    @Activate
    @Modified
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("SubscriberLockListener.activate()");
        try
        {
            _delegateHandlerService.registerPostListener(this);
        }
        catch (Exception ex)
        {
            logger.error("Error in executing post response: " + ex.getMessage());
        }
    }


    private void initializeSubscriberLockListener()
    {
        logger.debug("SubscriberLockListener initializeSubscriberLockListener...");
        try
        {
            objMap = ConfUtil.getInstance().getKeyValues("[PasswordSecurity]", "rbs.conf");
            postLockOutOperation = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "SystemSecurity",
                    "postLockOutOperation");
            operationRetryCount = GetterUtil.getInteger(
                    SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "SystemSecurity", "operationRetryCount"), 0);
            lockoutOperationMap = new HashMap<String, List<String>>();
            String[] lockoutOperationArray = SystemConfigurationsLocalServiceUtil
                    .getSystemConfigurationValue("admin", "SystemSecurity", "operationLockOut").split(";");
            for (String lockoutOperation : lockoutOperationArray)
            {
                List<String> errorCodeList = new ArrayList<String>();
                String operationName = lockoutOperation.split("=")[0];
                String[] operationErrodCodes = lockoutOperation.split("=")[1].split(",");
                for (String operationErrodCode : operationErrodCodes)
                {
                    errorCodeList.add(operationErrodCode);
                }
                lockoutOperationMap.put(operationName, errorCodeList);
            }
        }
        catch (SystemException e)
        {
            logger.error("Error occurred " + e.getMessage());
        }
    }


    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        if (!StringPoolExt.SOURCE_ADMIN.equalsIgnoreCase(ctx.getSource()))
        {
            logger.debug("SubscriberLockListener called");
            Subscriber subscriber;
            if (response != null && response.getStatusCode() != null && response.getStatusCode() != 0)
            {
                logger.debug("Response : " + response.getStatusMessage() + " StatusCode " + response.getStatusCode());
                initializeSubscriberLockListener();
                if (lockoutOperationMap.keySet().contains(ctx.getOperationCode()))
                {
                    try
                    {
                        OperationsEvent operationsEvent = ctx.getOperationEvent();
                        if (operationsEvent != null && lockoutOperationMap.keySet().contains(operationsEvent.getCommandName()))
                        {
                            subscriber = getSubscriber(ctx);
                            List<String> operationErrorCodeList = lockoutOperationMap.get(operationsEvent.getCommandName());
                            if (operationErrorCodeList.contains(String.valueOf(response.getStatusCode())))
                            {
                                String operationLockQuery = SqlQueriesUtil.getInstance().getQuery("OPERATIONLOCK.QUERY");
                                operationLockQuery = operationLockQuery.replace("[SUBSCRIBERID]", subscriber.getSubscriberId());
                                operationLockQuery = operationLockQuery.replace("[OPERATIONSEVENTINDEX]",
                                        String.valueOf(operationsEvent.getOperationsEventIndex()));
                                operationLockQuery = operationLockQuery.replace("[SOURCE]", ctx.getSource());
                                operationLockQuery = operationLockQuery.replace("[OPERATIONRETRYCOUNT]", String.valueOf(operationRetryCount));
                                List<Object> queryResultSet = CustomQueryLocalServiceUtil.queryResultSet(operationLockQuery, 1);
                                if (!queryResultSet.isEmpty())
                                {
                                    Object[] resultSetObj = (Object[]) queryResultSet.get(0);
                                    logger.debug(" MaxDate : " + resultSetObj[0] + " MinDate : " + resultSetObj[1]);
                                    String maxDate = String.valueOf(resultSetObj[0]);
                                    String minDate = String.valueOf(resultSetObj[1]);
                                    BigInteger lastFailedCount = (BigInteger) resultSetObj[2];
                                    if (lastFailedCount.intValue() >= operationRetryCount)
                                    {
                                        String operationSuccessQuery = SqlQueriesUtil.getInstance().getQuery("OPERATIONSUCCESS.QUERY");
                                        operationSuccessQuery = operationSuccessQuery.replace("[SUBSCRIBERIDEX]",
                                                String.valueOf(subscriber.getSubscriberIndex()));
                                        operationSuccessQuery = operationSuccessQuery.replace("[MAXDATE]", maxDate);
                                        operationSuccessQuery = operationSuccessQuery.replace("[MINDATE]", minDate);
                                        operationSuccessQuery = operationSuccessQuery.replace("[OPERATIONSEVENTINDEX]",
                                                String.valueOf(operationsEvent.getOperationsEventIndex()));
                                        operationSuccessQuery = operationSuccessQuery.replace("[SOURCE]", ctx.getSource());
                                        List<Object> successResultSet = CustomQueryLocalServiceUtil.queryResultSet(operationSuccessQuery, 1);
                                        if (!successResultSet.isEmpty())
                                        {
                                            Object[] successResultSetObj = (Object[]) successResultSet.get(0);
                                            BigInteger inBetweenSuccess = (BigInteger) successResultSetObj[0];
                                            if (inBetweenSuccess.intValue() <= 0)
                                            {
                                                int lockoutDurationMin = getLockOutDuration();
                                                Calendar currentTime = Calendar.getInstance();
                                                currentTime.add(Calendar.MINUTE, lockoutDurationMin);
                                                subscriber.setLockout(true);
                                                subscriber.setLockoutTime(currentTime.getTime());
                                                subscriber.setLockOutReason(operationsEvent.getCommandName() + ":" + response.getStatusCode());
                                                SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                                                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUBSCRIBER_LOCKOUT,
                                                        Integer.toString(operationRetryCount), "'" + operationsEvent.getDisplayEventName() + "'");
                                                executeProvisioningOnFailedAttempt();
                                                executePostOperation(subscriber);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    catch (Exception ex)
                    {
                        logger.error("Failed to rollback user ::" + ex.getMessage());
                        logger.error(ex);
                    }
                }
            }
        }
    }


    private void executePostOperation(Subscriber subscriber)
    {
        if (StringUtils.isNotEmpty(postLockOutOperation))
        {
            DelegateContext ctx = new DelegateContext();
            ctx.setOperationCode(postLockOutOperation);
            ctx.setValue("subscriberId", subscriber.getSubscriberId());
            ctx.setValue("subscriberIndex", subscriber.getSubscriberIndex());
            DelegateResponse response = DelegateHandler.getInstance().process(ctx);
            logger.debug(
                    "Lockout post operation result , StatusCode: " + response.getStatusCode() + " StatusMessage : " + response.getStatusMessage());
        }
        else
        {
            logger.debug("No operation configured to be called after lockout event.");
        }
    }


    /**
     * TODO: Not sure why this is called , need to check
     */
    private void executeProvisioningOnFailedAttempt()
    {
        ProvisioningCommandThreadObject threadObject = ProvisioningCommandLocalThreadObject.getThreadObject();
        new ProvisioningCommandExecutor().executeProvisioning(threadObject);
        ProvisioningCommandLocalThreadObject.setObject(null);
    }


    private Subscriber getSubscriber(DelegateContext ctx) throws NoSuchSubscriberException, SystemException
    {
        String subscriberId = String.valueOf(ctx.getValue("subscriberId"));
        return SubscriberLocalServiceUtil.getSubscriber(subscriberId);
    }


    public int getLockOutDuration()
    {
        int lockoutDurationMin = 0;
        if (objMap.get("LockoutDurationMin") != null)
        {
            String lockoutDurationString = objMap.get("LockoutDurationMin");
            lockoutDurationMin = Integer.parseInt(lockoutDurationString);
        }
        return lockoutDurationMin;
    }


    /**
     * Registers the listeners.
     */
    public void registerListeners()
    {
        logger.debug("SubscriberLockListener called");
        DelegateHandler.getInstance().registerPostListener(this);
    }
}
