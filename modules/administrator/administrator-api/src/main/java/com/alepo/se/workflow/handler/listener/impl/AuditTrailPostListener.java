package com.alepo.se.workflow.handler.listener.impl;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailAsyncDBWriterThread;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadObject;
import com.alepo.se.workflow.helper.MDCHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;


/**
 * The AuditTrailPostListener class is responsible for listening to post-operation events
 * in the system and recording audit trail information for these events. It implements the
 * DelegatePostOperationListener interface to capture the necessary details after certain
 * operations are performed, ensuring a comprehensive audit trail.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class AuditTrailPostListener implements DelegatePostOperationListener
{

    private static Log _logger = LogFactoryUtil.getLog(AuditTrailPostListener.class);
    /**
     * The defaultSkipOperationName is a static list containing the names of operations
     * that are to be omitted from certain processes such as logging or monitoring. This
     * list serves as a filter to prevent unnecessary processing of known operations.
     *
     * @AIGeneratedComment.
     */
    private static List<String> defaultSkipOperationName = new ArrayList<>();
    /**
     * The defaultSkipTableNames is a static list containing the default set of table
     * names that are to be excluded from various processing tasks by default. These might
     * include tables that are not relevant to the tasks or that should be handled
     * differently.
     *
     * @AIGeneratedComment.
     */
    private static List<String> defaultSkipTableNames = new ArrayList<>();
    /**
     * The skipTableList is a static list that holds the names of database tables which
     * should be skipped during certain operations, such as auditing or synchronization.
     * This list can be dynamically modified based on runtime configurations or business
     * rules.
     *
     * @AIGeneratedComment.
     */
    private static List<String> skipTableList = new ArrayList<>();


    /**
     * The activate method is called when the OSGi bundle containing this class is
     * activated. It initializes necessary components and services using the provided
     * bundle context. This is typically used to configure the service or to register it
     * with the OSGi service registry.
     *
     * @param bundleContext The execution context of the bundle being activated.
     *
     * @AIGeneratedComment.
     */
    @Activate
    @Modified
    protected void activate(BundleContext bundleContext)
    {
        _logger.debug("AuditTrailPostListener.activate()");
        try
        {
            _delegateHandlerService.registerPostListener(this);
            //
            defaultSkipTableNames = Arrays.asList("ACTIONLOG", "OPERATIONSHISTORY", "OPERATIONSERRORHISTORY", "CONFIGURATIONS",
                    "BATCHIMPORTEDRECORDS", "BATCHIMPORTFILES", "STOCKTRANSFERNOTES", "STOCKTRANSFERITEMS", "NOTIFICATIONS", "WEBPAYMENTLOGS",
                    "WEBPAYMENTRETRYRESPONSE", "PACKAGEADVISORLOG", "PACKAGEADVISORACTIVITYLOG", "PROVISIONINGRETRYLOGS", "PROVISIONINGLOGS",
                    "LOGINTRACKER", "DATATABLEVIEWPREFERENCES", "CORRELATIONIDS", "CREDITTRANSFERHISTORY", "TROUBLETICKETSHISTORY", "ENTITYLOCKS",
                    "SALESORDER", "SALESORDERDETAILS", "CASHREGISTERLEDGER", "USERBANKLOG", "USER_", "PIPELINEPROCESSORS", "PIPELINEBEANSHELLS",
                    "TICKETATTACHMENTS");
            //
            skipTableList = Arrays.asList(GetterUtil.getString(
                    SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "AuditTrailURLConfigurations", "SkipAuditTrail"))
                    .split(","));
            //
            defaultSkipOperationName = Arrays.asList("addSubscriberMigration");
        }
        catch (Exception ex)
        {
            _logger.error("Error in executing post response: " + ex.getMessage());
        }
    }

    @Reference
    private DelegateHandlerService _delegateHandlerService;
    private static ExecutorService executor = Executors.newFixedThreadPool(5, new AsyncThreadFactory());


    /**
     * The method processResponse processes the response from a delegate operation. It
     * takes the context of the delegate and the response object, and performs necessary
     * actions such as logging, applying business logic, or triggering further workflows.
     *
     * @param ctx The context of the delegate operation.
     * @param response The response object from the delegate operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        String operation = ctx.getOperationCode();
        AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
        LinkedList<Map<Integer, Object>> auditObjectList = null;
        try
        {
            if (response.isSucceeded() && threadObect.getList().size() > 0)
            {
                auditObjectList = AuditTrailThreadLocal.getThreadObect().getList();
                Map<String, String> keyparamMap = CommonUtils.convertObjectMapTOStringMap(ctx.getKeyparamMap());
                Runnable thread = new AuditTrailAsyncDBWriterThread(new LinkedList<Map<Integer, Object>>(auditObjectList), operation,
                        MDCHelper.get("RequestId"), keyparamMap, UserObjectThreadLocal.getObject(), defaultSkipTableNames, skipTableList,
                        defaultSkipOperationName, CompanyThreadLocal.getCompanyId());
                executor.execute(thread);
            }
            else
            {
                _logger.warn("Skipping audit log writing :" + response.getStatusMessage());
            }
        }
        finally
        {
            threadObect.clearList();
            threadObect = null;
            auditObjectList = null;
        }
    }

    /**
     * The AsyncThreadFactory class is a custom implementation of the ThreadFactory
     * interface. It is used to create new threads with a specific naming pattern and
     * other properties, ensuring that all threads created through this factory are
     * uniform and easily identifiable.
     *
     * @AIGeneratedComment.
     */
    private static class AsyncThreadFactory implements ThreadFactory
    {

        /**
         * The AtomicInteger integer is a thread-safe integer that is used to generate
         * unique IDs for new threads created by the AsyncThreadFactory. It is initialized
         * with a value of 1 and is incremented for each new thread.
         *
         * @AIGeneratedComment.
         */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * The method newThread creates a new thread to execute the given Runnable task.
         * This method is part of a custom thread factory that may set additional thread
         * parameters such as naming, priority, or daemon status before returning the new
         * thread.
         *
         * @param runnable The Runnable task to be executed by the new thread.
         * @return The newly created thread.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "-AuditTrail-Thread-" + integer.getAndIncrement());
        }
    }


    /**
     * The method genericActionAudit logs the details of a generic action performed within
     * the system. It captures the operation name, the parameters involved in the request,
     * and the response details. This is useful for auditing and tracking user actions for
     * security and compliance purposes.
     *
     * @param operation The name of the operation performed.
     * @param requestKeyparamMap A map containing the request parameters and their values.
     * @param actionResponseClass The response object containing the outcome of the
     *            operation.
     *
     * @AIGeneratedComment.
     */
    public static void genericActionAudit(String operation, Map<String, String[]> requestKeyparamMap, ActionResponseClass actionResponseClass)
    {
        AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
        if (actionResponseClass.isSucceeded() && threadObect.getList().size() > 0)
        {
            Map<String, String> keyparamMap = CommonUtils.convertStringArrayTOString(requestKeyparamMap);
            LinkedList<Map<Integer, Object>> auditObjectList = threadObect.getList();
            Runnable thread = new AuditTrailAsyncDBWriterThread(new LinkedList<Map<Integer, Object>>(auditObjectList), operation,
                    MDCHelper.get("RequestId"), keyparamMap, UserObjectThreadLocal.getObject(), defaultSkipTableNames, skipTableList,
                    defaultSkipOperationName, CompanyThreadLocal.getCompanyId());
            executor.execute(thread);
            threadObect.clearList();
        }
        else
        {
            _logger.warn("Skipping audit log writing :" + actionResponseClass.getStatusText());
            threadObect.clearList();
        }
    }
}
