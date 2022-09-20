/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.cache.CacheRegistryUtil;
import com.liferay.portal.kernel.webcache.WebCachePoolUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The class GenericEntityRequest extends a request processor abstract class to process,
 * add, update and delete the generic entity data.
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class ClearCacheProcessor extends RequestProcessorAbstract
{

    public ClearCacheProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        clearCustomMapCache("", "");
        return response;
    }


    private void clearCustomMapCache(String entityName, String requestId)
    {
        try
        {
            // MultiVMPoolUtil.clear();
            CacheRegistryUtil.clear();
            WebCachePoolUtil.clear();
            logger_.debug("RequestId : " + requestId + " Processing request for entity..." + entityName);
            SystemConfigurationsLocalServiceUtil.clearCache();
            logger_.debug("RequestId : " + requestId + " Processed request to clear cache " + entityName);
        }
        catch (Exception e)
        {
            logger_.error("Error occurred while clearing cache" + e.getMessage());
        }
    }
}
