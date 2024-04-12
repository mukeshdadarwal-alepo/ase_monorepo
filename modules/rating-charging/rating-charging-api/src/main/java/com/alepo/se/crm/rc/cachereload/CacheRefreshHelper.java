package com.alepo.se.crm.rc.cachereload;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.util.GetterUtil;
import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;

import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;


@Component(service = CacheRefreshHelper.class)
public class CacheRefreshHelper
{

    /** The logger. */
    private static final Log logger = LogFactoryUtil.getLog(CacheRefreshHelper.class);
    private final CacheObjectProperties configurationObj;


    public CacheRefreshHelper()
    {
        configurationObj = CacheObjectProperties.getInstance();
    }


    /**
     * Sends the delayed request.
     *
     * @param command the command
     * @param params  the params
     */
    public void sendDelayedRequest(String command, String params)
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
                catch (Exception ignored)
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
        int threadCount = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Misc", "CacheRefreshThreads", "admin.conf"), 10);
        ExecutorService executor = Executors.newFixedThreadPool(threadCount, new CacheRefreshHelper.CacheRefreshThreadFactory(threadCount));
        executor.execute(runnableObj);
    }


    /**
     * Returns the parameter.
     *
     * @param model       the model
     * @param columnNames the column names
     * @return the params
     */
    public String getParams(BaseModel<?> model, String columnNames)
    {
        List<String> values = new ArrayList<>();
        String[] columns = columnNames.split(StringPoolExt.COMMA);
        Map<String, Object> map = model.getModelAttributes();
        for (Map.Entry<String, Object> entry : map.entrySet())
        {
            if (Arrays.stream(columns).anyMatch(column -> column.trim().equalsIgnoreCase(entry.getKey())))
            {
                values.add(String.valueOf(entry.getValue()));
            }
        }
        return StringUtils.join(values, StringPoolExt.COLON);
    }


    public void onAfterUpdate(BaseModel<?> model)
    {
        // get ColumnNames
        String className = model.getModelClass().getSimpleName();
        String columnNames = configurationObj.getConfig(className + StringPoolExt.PERIOD + "UpdateColumns");
        // get Command
        logger.debug("Entity :" + className);
        String command = configurationObj.getConfig(className + StringPoolExt.PERIOD + "UpdateCommand");
        if (command.equals(StringPoolExt.BLANK))
        {
            command = "Update" + className;
        }
        if (columnNames.equals(StringPoolExt.BLANK))
        {
            columnNames = "primaryKey";
        }
        String params = getParams(model, columnNames);
        logger.debug("Send Params :" + params);
        sendDelayedRequest(command, params);
    }


    public void onAfterRemove(BaseModel<?> model)
    {
        String className = model.getModelClass().getSimpleName();
        // get ColumnNames
        String columnNames = configurationObj.getConfig(className + StringPoolExt.PERIOD + "DeleteColumns");
        // get Command
        logger.debug("Entity :" + className);
        String command = configurationObj.getConfig(className + StringPoolExt.PERIOD + "DeleteCommand");
        if (command.equals(StringPoolExt.BLANK))
        {
            command = "Delete" + className;
        }
        if (columnNames.equals(StringPoolExt.BLANK))
        {
            columnNames = "primaryKey";
        }
        String params = getParams(model, columnNames);
        logger.debug("Send Params :" + params);
        sendDelayedRequest(command, params);
    }


    public void onAfterCreate(BaseModel<?> model)
    {
        BaseModel<?> objModel = model;
        //
        String className = model.getModelClass().getSimpleName();
        // get Command
        String command = configurationObj.getConfig(className + StringPoolExt.PERIOD + "AddCommand");
        //
        String columnNames = configurationObj.getConfig(className + StringPoolExt.PERIOD + "AddColumns");
        if (command.equals(StringPoolExt.BLANK))
        {
            command = "Add" + className;
        }
        if (columnNames.equals(StringPoolExt.BLANK))
        {
            columnNames = "primaryKey";
        }
        try
        {
            DynamicQuery query = DynamicQueryFactoryUtil.forClass(model.getClass(), this.getClass().getClassLoader());
            Map<String, Object> modelAttributes = model.getModelAttributes();
            modelAttributes.forEach((field, value) -> {
                if (value == null || "null".equalsIgnoreCase(String.valueOf(value)))
                {
                    query.add(RestrictionsFactoryUtil.isNull(field));
                }
                else
                {
                    query.add(RestrictionsFactoryUtil.eq(field, value));
                }
            });
            Class<?> entityUtilClass = UIHelper.returnEntityUTIL(model.getModelClass());
            Method queryMethod = entityUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
            List<?> listObj = (List<?>) queryMethod.invoke(null, query);
            BaseModel<?> tmpObject = null;
            for (Object tobj : listObj)
            {
                Object tpkValue = ((BaseModel<?>) tobj).getPrimaryKeyObj();
                double objectValue = Double.parseDouble(String.valueOf(tpkValue));
                if (tmpObject == null)
                {
                    tmpObject = (BaseModel<?>) tobj;
                }
                else
                {
                    Object toldpkValue = ((BaseModel<?>) tmpObject).getPrimaryKeyObj();
                    double toldObjValueP = Double.parseDouble(String.valueOf(toldpkValue));
                    if (toldObjValueP < objectValue)
                    {
                        tmpObject = (BaseModel<?>) tobj;
                    }
                }
            }
            if (tmpObject != null)
            {
                objModel = tmpObject;
            }
        }
        catch (Exception ex)
        {
            logger.error(ex.getMessage());
        }
        String params = getParams(objModel, columnNames);
        logger.debug("Send Params :" + params);
        sendDelayedRequest(command, params);
    }


    public static class CacheRefreshThreadFactory implements ThreadFactory
    {

        /** The integer. */
        private final AtomicInteger integer = new AtomicInteger(1);
        //
        int threadCount = 0;


        /**
         * Instantiates a new provisioning cache refresh thread factory.
         */
        public CacheRefreshThreadFactory(int threadCount)
        {
            this.threadCount = threadCount;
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
