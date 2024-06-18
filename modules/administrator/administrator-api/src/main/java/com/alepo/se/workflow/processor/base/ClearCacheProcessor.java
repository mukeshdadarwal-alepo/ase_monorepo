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
 * The ClearCacheProcessor class, extends the RequestProcessorAbstract to provide
 * functionality for clearing cache related to various entities in the system. It is
 * designed to handle cache clearing requests efficiently and ensure data consistency
 * across the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ClearCacheProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for ClearCacheProcessor. Initializes the processor and sets up any
     * necessary configurations or dependencies required for cache clearing operations.
     *
     * @throws AlepoCustomException If an error occurs during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public ClearCacheProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and performs cache clearing operations based on the
     * context provided. This method acts as the main entry point for handling cache clear
     * requests and delegates further processing to other methods based on the context's
     * specifics.
     *
     * @param ctx The context of the delegate request containing necessary information to
     *            process the request.
     * @return DelegateResponse The response object representing the outcome of the
     *         request processing.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Clears the custom map cache for a specific entity. This method is used to ensure
     * that any cached data related to the entity is removed, allowing for fresh data to
     * be loaded upon next access.
     *
     * @param entityName The name of the entity for which the cache needs to be cleared.
     *
     * @AIGeneratedComment.
     */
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
