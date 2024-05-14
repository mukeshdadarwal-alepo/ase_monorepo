package com.alepo.se.crm.subscriber.activity.processor.userhierarchy;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.SystemConfigurations;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.persistence.SystemConfigurationsPK;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


@Component(service = RequestProcessorAbstract.class)
public class InitializeSubscriberHierarchyProcessor extends RequestProcessorAbstract
{

    private final String USERDETAILS_MBRDATA = "MBRDATA.QUERY";
    private final Integer THREAD_COUNT = 100;
    private static Log logger = LogFactoryUtil.getLog(InitializeSubscriberHierarchyProcessor.class);


    public InitializeSubscriberHierarchyProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        try
        {
            String customerHierarchyInitialized = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "CustomerHierarchyInitialized");
            boolean initialized = GetterUtil.getBoolean(customerHierarchyInitialized, false);
            logger.info("CustomerHierarchyInitialized : " + customerHierarchyInitialized + " : " + initialized);
            if (!initialized)
            {
                initializeSubscriberHierarchy();
            }
            else
            {
                logger.error(
                        "Customer Hierarchy already initialized, if you need to reinitialize it please set the flag CustomerHierarchyInitialized to 0 in System Configurations.");
                delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUBSCRIBER_HIERARCHY_ALREADY_INIT);
            }
        }
        catch (SystemException e)
        {
            logger.error("Error while init", e);
        }
        return delegateResponse;
    }


    private void initializeSubscriberHierarchy() throws SystemException
    {
        String query = SqlQueriesUtil.getInstance().getQuery(USERDETAILS_MBRDATA);
        query = query.replace("SELECT_CLAUSE", "COUNT(*)");
        query = query.replace("WHERE_CLAUSE", "(ISMBR=1 OR MBRUSERINDEX <> 0)");
        logger.info("Executing query:" + query);
        List<Object> count = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
        String countString = String.valueOf(count.get(0));
        logger.debug("Count :" + countString);
        Integer maxCount = Integer.valueOf(countString);
        ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);
        if (maxCount > 0)
        {
            for (int i = 0; i < maxCount; i += THREAD_COUNT)
            {
                executor.execute(new InitializeSubscriberHierarchyExecutor(i, THREAD_COUNT));
            }
        }
        executor.shutdown();
        try
        {
            SystemConfigurations data = SystemConfigurationsLocalServiceUtil
                    .getSystemConfigurations(new SystemConfigurationsPK(1l, "Misc", "CustomerHierarchyInitialized"));
            data.setConfigValue("1");
            SystemConfigurationsLocalServiceUtil.updateSystemConfigurations(data);
        }
        catch (PortalException e)
        {
            logger.error("Failed to update CustomerHierarchyInitialized flag");
        }
    }
}
