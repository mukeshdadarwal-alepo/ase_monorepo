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


/**
 * The SubscriberLockListener class listens for post-operation events and handles
 * subscriber lock logic accordingly.
 *
 * It implements the DelegatePostOperationListener interface to ensure that all
 * subscriber-related operations trigger the necessary lock checks and actions upon
 * operation completion.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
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
    /**
     * Activates the component within a given bundle context. This method is called when
     * the OSGi framework starts the component, allowing it to perform any necessary
     * initializations within the provided bundle context.
     *
     * @param bundleContext The context of the bundle containing this component.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Initializes the listener for subscriber lock events. This method sets up the
     * necessary infrastructure to monitor and react to subscriber lock events, ensuring
     * that the system responds appropriately when such events occur.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Processes the response from a delegate operation within a given context. This
     * method handles the logic of interpreting the delegate response and taking
     * appropriate actions based on the outcome of the delegate operation.
     *
     * @param ctx The context in which the delegate operation was executed.
     * @param response The response returned from the delegate operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        if (!StringPoolExt.SOURCE_ADMIN.equalsIgnoreCase(ctx.getSource()))
        {
            logger.debug("SubscriberLockListener called");
            Subscriber subscriber;
            if (response.isSucceeded())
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


    /**
     * Performs post-operation tasks for a given subscriber. This method is invoked after
     * the main operation on a subscriber has been completed, to perform clean-up,
     * notifications, or other follow-up actions.
     *
     * @param subscriber The subscriber for whom the post-operation tasks are to be
     *            performed.
     *
     * @AIGeneratedComment.
     */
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
     * Executes provisioning logic when a failed attempt occurs. This method is called
     * after a predefined number of unsuccessful operations to perform necessary
     * provisioning tasks, such as lockout or alerting mechanisms.
     *
     * @AIGeneratedComment.
     */
    private void executeProvisioningOnFailedAttempt()
    {
        ProvisioningCommandThreadObject threadObject = ProvisioningCommandLocalThreadObject.getThreadObject();
        new ProvisioningCommandExecutor().executeProvisioning(threadObject);
        ProvisioningCommandLocalThreadObject.setObject(null);
    }


    /**
     * Retrieves the Subscriber object from the given DelegateContext. This method is
     * responsible for extracting subscriber information from the context, which is often
     * used in subsequent operations.
     *
     * @param ctx The context containing subscriber information.
     * @return The retrieved Subscriber object.
     * @throws NoSuchSubscriberException If the subscriber cannot be found in the context.
     * @throws SystemException If there is a system-level failure while retrieving the
     *             subscriber.
     *
     * @AIGeneratedComment.
     */
    private Subscriber getSubscriber(DelegateContext ctx) throws NoSuchSubscriberException, SystemException
    {
        String subscriberId = String.valueOf(ctx.getValue("subscriberId"));
        return SubscriberLocalServiceUtil.getSubscriber(subscriberId);
    }


    /**
     * Retrieves the duration for which a subscriber is locked out of the system. The
     * lockout duration is typically configured in system settings and this method
     * provides access to that configuration.
     *
     * @return The lockout duration in minutes.
     *
     * @AIGeneratedComment.
     */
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
     * Registers event listeners related to subscriber lock handling. This method is
     * typically called during system initialization to ensure that subscriber lock events
     * are properly managed throughout the application lifecycle.
     *
     * @AIGeneratedComment.
     */
    public void registerListeners()
    {
        logger.debug("SubscriberLockListener called");
        DelegateHandler.getInstance().registerPostListener(this);
    }
}
