/*
 * Alepo Copyright
 */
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
 * The class OperationRestrictionListener receives operation restriction events. The class
 * that is interested in processing a operation restriction event implements this
 * interface and the object created with that class is registered with a component using
 * the component's <code>addOperationRestrictionListener<code> method. When the operation
 * restriction event occurs, that object's appropriate method is invoked.
 *
 * @see OperationRestrictionEvent
 */
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class AuditTrailPostListener implements DelegatePostOperationListener
{

    private static Log _logger = LogFactoryUtil.getLog(AuditTrailPostListener.class);
    private static List<String> defaultSkipOperationName = new ArrayList<>();
    private static List<String> defaultSkipTableNames = new ArrayList<>();
    private static List<String> skipTableList = new ArrayList<>();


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
                    "SALESORDER", "SALESORDERDETAILS", "CASHREGISTERLEDGER", "USERBANKLOG", "USER_", "PIPELINEPROCESSORS", "PIPELINEBEANSHELLS");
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
                        defaultSkipOperationName);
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

    private static class AsyncThreadFactory implements ThreadFactory
    {

        /** The integer. */
        private final AtomicInteger integer = new AtomicInteger(1);


        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "-AuditTrail-Thread-" + integer.getAndIncrement());
        }
    }


    public static void genericActionAudit(String operation, Map<String, String[]> requestKeyparamMap, ActionResponseClass actionResponseClass)
    {
        AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
        if (actionResponseClass.isSucceeded() && threadObect.getList().size() > 0)
        {
            Map<String, String> keyparamMap = CommonUtils.convertStringArrayTOString(requestKeyparamMap);
            LinkedList<Map<Integer, Object>> auditObjectList = threadObect.getList();
            Runnable thread = new AuditTrailAsyncDBWriterThread(new LinkedList<Map<Integer, Object>>(auditObjectList), operation,
                    MDCHelper.get("RequestId"), keyparamMap, UserObjectThreadLocal.getObject(), defaultSkipTableNames, skipTableList,
                    defaultSkipOperationName);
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
