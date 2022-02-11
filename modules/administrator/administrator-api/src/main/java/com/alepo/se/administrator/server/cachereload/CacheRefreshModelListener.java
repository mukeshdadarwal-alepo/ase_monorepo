/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.server.cachereload;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.ModelListener;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class CacheRefreshModelListener interface receives cache refresh model events. The
 * class that is interested in processing a cache refresh model event implements this
 * interface and the object created with that class is registered with a component using
 * the component's <code>addCacheRefreshModelListener <code> method. When the cache
 * refresh model event occurs, that object's appropriate method is invoked.
 *
 * @see CacheRefreshModelEvent
 */
@Component(immediate = true, service = ModelListener.class)
public class CacheRefreshModelListener extends BaseModelListener
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(CacheRefreshModelListener.class);
    /** The configuration obj. */
    private CacheObjectProperties configurationObj = CacheObjectProperties.getInstance();
    /** The thread count. */
    private static int threadCount = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Misc", "CacheRefreshThreads", "admin.conf"), 10);
    /** The executor. */
    private static ExecutorService executor = Executors.newFixedThreadPool(threadCount, new CacheRefreshThreadFactory());


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.liferay.portal.model.BaseModelListener#onAfterRemove(com.liferay.portal.model.
     * BaseModel)
     */
    public void onAfterRemove(BaseModel model)
    {
        String className = formatObjectTypeName(model.getClass().getName());
        // get ColumnNames
        String columnNames = configurationObj.getConfig(className.toUpperCase() + "." + "DeleteColumns");
        // get Command
        logger.debug("Entity :" + model.toString());
        String command = configurationObj.getConfig(className.toUpperCase() + "." + "DeleteCommand");
        if (command == null || command.equals(""))
        {
            command = "Delete" + className;
        }
        if (columnNames == null || columnNames.equals(""))
        {
            columnNames = "primaryKey";
        }
        String params = getParams(model, columnNames);
        logger.debug("Send Params :" + params);
        sendDelayedRequest(command, params);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.liferay.portal.model.BaseModelListener#onAfterUpdate(com.liferay.portal.model.
     * BaseModel)
     */
    public void onAfterUpdate(BaseModel model)
    {
        String className = formatObjectTypeName(model.getClass().getName());
        logger.debug("Entity :" + model.toString());
        String columnNames = configurationObj.getConfig(className.toUpperCase() + "." + "UpdateColumns");
        // get Command
        String command = configurationObj.getConfig(className.toUpperCase() + "." + "UpdateCommand");
        if (command == null || command.equals(""))
        {
            command = "Update" + className;
        }
        if (columnNames == null || columnNames.equals(""))
        {
            columnNames = "primaryKey";
        }
        String params = getParams(model, columnNames);
        logger.debug("Send Params :" + params);
        sendDelayedRequest(command, params);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.liferay.portal.model.BaseModelListener#onAfterCreate(com.liferay.portal.model.
     * BaseModel)
     */
    @Override
    public void onAfterCreate(BaseModel model)
    {
        Object objModel = model;
        String className = formatObjectTypeName(model.getClass().getName());
        logger.debug("Entity :" + model.toString());
        String columnNames = configurationObj.getConfig(className.toUpperCase() + "." + "AddColumns");
        // get Command
        String command = configurationObj.getConfig(className.toUpperCase() + "." + "AddCommand");
        if (command == null || command.equals(""))
        {
            command = "Add" + className;
        }
        if (columnNames == null || columnNames.equals(""))
        {
            columnNames = "primaryKey";
        }
        try
        {
            // get model primary key type ...
            // fetch updated object here...
            String modelClassName = model.getClass().getName().replace("Impl", "");
            modelClassName = modelClassName.replace(".impl", "");
            Map<String, Method> methods = AjaxHelper.getGetterMethods(Class.forName(modelClassName));
            Method pkMethod = methods.get("primaryKey");
            Class parameterType = pkMethod.getReturnType();
            String type = parameterType.getName();
            if (type.equals("int") || type.equals(Integer.class.getName()) || type.equals("long") || type.equals(Long.class.getName())
                    || type.equals("float") || type.equals(Float.class.getName()) || type.equals("double") || type.equals(Double.class.getName()))
            {
                Set<String> primaryKeyValues = new HashSet<String>();
                DynamicQuery query = DynamicQueryFactoryUtil.forClass(model.getClass());
                String primaryValue = String.valueOf(model.getPrimaryKeyObj());
                if (primaryValue.contains("{"))
                {
                    primaryValue = primaryValue.replace("{", "");
                    primaryValue = primaryValue.replace("}", "");
                    String[] primaryKeys = primaryValue.split(",", -1);
                    Collections.addAll(primaryKeyValues, primaryKeys);
                }
                else
                {
                    primaryKeyValues.add(primaryValue);
                }
                primaryKeyValues.add(primaryValue);
                Field obj[] = Class.forName(model.getClass().getName().replace("Impl", "ModelImpl")).getDeclaredFields();
                for (int i = 0; i < obj.length; i++)
                {
                    Field tmpField = obj[i];
                    if (java.lang.reflect.Modifier.isPrivate(tmpField.getModifiers())
                            && !java.lang.reflect.Modifier.isTransient(tmpField.getModifiers()))
                    {
                        logger.debug("Column Name: " + tmpField.getName().replace("_", ""));
                        String field = String.valueOf(tmpField.getName().replace("_", ""));
                        String fieldValue = String.valueOf(UIHelper.getValue(model, field)) + "";
                        if (!fieldValue.equalsIgnoreCase("null") && primaryKeyValues.contains(fieldValue))
                        {
                            // skip check
                        }
                        else if (!fieldValue.equalsIgnoreCase("null"))
                        {
                            query.add(RestrictionsFactoryUtil.eq(field, UIHelper.getValue(model, field, false)));
                        }
                        else if (fieldValue.equalsIgnoreCase("null"))
                        {
                            query.add(RestrictionsFactoryUtil.isNull(field));
                        }
                    }
                }
                Class<?> entityUtilClass = returnEntityUTIL(Class.forName(modelClassName));
                Method queryMethod = entityUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
                Object list = queryMethod.invoke(null, query);
                List listObj = (List) list;
                Object tmpObject = null;
                for (Object tobj : listObj)
                {
                    Object tpkValue = pkMethod.invoke(tobj);
                    Double tobjectValue = new Double(String.valueOf(tpkValue));
                    if (tmpObject == null)
                    {
                        tmpObject = tobj;
                    }
                    else
                    {
                        Object toldpkValue = pkMethod.invoke(tmpObject);
                        Double toldObjValueP = new Double(String.valueOf(toldpkValue));
                        if (toldObjValueP < tobjectValue)
                        {
                            tmpObject = tobj;
                        }
                    }
                }
                if (tmpObject != null)
                {
                    objModel = tmpObject;
                }
            }
        }
        catch (Exception ex)
        {
            logger.error(ex.getMessage());
            logger.debug(ex);
        }
        String params = getParams(objModel, columnNames);
        logger.debug("Send Params :" + params);
        sendDelayedRequest(command, params);
    }


    /**
     * Sends the delayed request.
     *
     * @param command the command
     * @param params the params
     * @return true, if successful
     */
    private boolean sendDelayedRequest(String command, String params)
    {
        Thread runnableObj = new Thread()
        {

            private String command;
            private String params;


            @Override
            public void run()
            {
                long timeout = GetterUtil.getLong(ConfUtil.get("cache.refresh.timeout.millis"));
                try
                {
                    if (timeout == 0)
                    {
                        timeout = 30000;
                    }
                    Thread.sleep(timeout);
                }
                catch (Exception ex)
                {
                }
                sendRefreshCommand();
            }


            private void sendRefreshCommand()
            {
                boolean status = CacheReloadClient.getInstance().sendCacheRefreshRequest(getCommand(), getParams());
                if (status)
                {
                    logger.info("Command :" + getCommand() + " sent to server nodes with param " + getParams());
                }
                else
                {
                    logger.error("Failed to send Command :" + getCommand() + " to server nodes with param " + getParams());
                }
            }


            public Thread setCommandParam(String command, String params)
            {
                this.command = command;
                this.params = params;
                return this;
            }


            public String getCommand()
            {
                return command;
            }


            public String getParams()
            {
                return params;
            }
        }.setCommandParam(command, params);
        executor.execute(runnableObj);
        return true;
    }


    /**
     * Formats the object type name.
     *
     * @param objectTypePassed the object type passed
     * @return the string
     */
    private String formatObjectTypeName(String objectTypePassed)
    {
        String objectType = objectTypePassed;
        if (objectType != null)
        {
            objectType = objectType.replace("Impl", "");
            objectType = objectType.substring(objectType.lastIndexOf("."));
            objectType = objectType.replace(".", "");
            return objectType;
        }
        return "";
    }


    /**
     * Returns the entity util.
     *
     * @param entity the entity
     * @return the class
     * @throws ClassNotFoundException the class not found exception
     */
    public Class<?> returnEntityUTIL(Class<?> entity) throws ClassNotFoundException
    {
        Class<?> localServiceUtil = Class.forName(AjaxHelper.SERVICE_PACKAGE + entity.getSimpleName() + "LocalServiceUtil");
        return localServiceUtil;
    }


    /**
     * Returns the parameter.
     *
     * @param model the model
     * @param columnNames the column names
     * @return the params
     */
    private String getParams(Object model, String columnNames)
    {
        List<String> values = new ArrayList<String>();
        String[] columns = columnNames.split(",");
        for (String column : columns)
        {
            values.add(String.valueOf(UIHelper.getValue(model, column)));
        }
        return StringUtils.join(values, ":");
    }

    /**
     * A factory for creating CacheRefreshThreadFactory.
     */
    private static class CacheRefreshThreadFactory implements ThreadFactory
    {

        /** The integer. */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Instantiates a new provisioning cache refresh thread factory.
         */
        public CacheRefreshThreadFactory()
        {
            logger.info("Initialized CacheRefreshThreadFactory with [" + threadCount + "] threads");
        }


        /*
         * (non-Javadoc)
         * 
         * @see java.util.concurrent.ThreadFactory#newThread(java.lang.Runnable)
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "-Cache-Refresh-Thread-" + integer.getAndIncrement());
        }
    }
}