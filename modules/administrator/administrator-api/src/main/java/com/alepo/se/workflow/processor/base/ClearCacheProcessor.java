/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.cache.CacheRegistryUtil;
import com.liferay.portal.kernel.dao.orm.EntityCacheUtil;
import com.liferay.portal.kernel.dao.orm.FinderCacheUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.webcache.WebCachePoolUtil;
import org.osgi.service.component.annotations.Component;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;


/**
 * The class GenericEntityRequest extends a request processor abstract class to process,
 * add, update and delete the generic entity data.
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
        // MultiVMPoolUtil.clear();
        CacheRegistryUtil.clear();
        WebCachePoolUtil.clear();
        //
        EntityCacheUtil.clearCache();
        FinderCacheUtil.clearCache();
        //
        String[] customCacheEntities = PropsUtil.getArray("alepo.custom.cache.impl");
        for (String entityName : customCacheEntities)
        {
            clearCustomMapCache(entityName);
        }
        return response;
    }


    private void clearCustomMapCache(String entityName)
    {
        try
        {
            //
            Class entityClass = Class.forName(entityName);
            EntityCacheUtil.clearCache(entityClass);
            FinderCacheUtil.clearCache(entityClass);
            // FinderCacheUtil.clearCache(FINDER_CLASS_NAME_LIST);
            logger_.debug(" Processing request for entity..." + entityName);
            Class entityLocalServiceUtil = UIHelper.returnEntityUTIL(entityClass);
            Method method = entityLocalServiceUtil.getMethod("clearCache");
            method.invoke(null);
            logger_.debug(" Processed request to clear cache " + entityName);
        }
        catch (ClassNotFoundException | NoSuchMethodException | IllegalAccessException | InvocationTargetException e)
        {
            logger_.error("EntityLocalServiceUtil not found with name, " + entityName + "LocalServiceImpl");
        }
    }
}
