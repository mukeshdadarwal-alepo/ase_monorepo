package com.alepo.se.crm.rc.cachereload;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.osgi.service.component.annotations.Component;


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
     * @param params the params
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
     * @param model the model
     * @param columnNames the column names
     * @return the params
     */
    public String getColumnValue(BaseModel<?> model, String columnName)
    {
        return model.getModelAttributes().get(columnName).toString();
    }


    public void onAfterUpdate(BaseModel<?> model)
    {
        // get ColumnNames
        String className = model.getModelClass().getSimpleName();
        String columnName = configurationObj.getConfig(className + StringPoolExt.PERIOD + "UpdateColumns");
        // get Command
        logger.debug("Entity :" + className);
        String command = configurationObj.getConfig(className + StringPoolExt.PERIOD + "UpdateCommand");
        if (command.equals(StringPoolExt.BLANK))
        {
            command = "Update" + className;
        }
        if (columnName.equals(StringPoolExt.BLANK))
        {
            columnName = "primaryKey";
        }
        String params = getColumnValue(model, columnName);
        logger.debug("Send Params :" + params);
        sendDelayedRequest(command, params);
    }


    public void onAfterRemove(BaseModel<?> model)
    {
        String className = model.getModelClass().getSimpleName();
        // get ColumnNames
        String columnName = configurationObj.getConfig(className + StringPoolExt.PERIOD + "DeleteColumns");
        // get Command
        logger.debug("Entity :" + className);
        String command = configurationObj.getConfig(className + StringPoolExt.PERIOD + "DeleteCommand");
        if (command.equals(StringPoolExt.BLANK))
        {
            command = "Delete" + className;
        }
        if (columnName.equals(StringPoolExt.BLANK))
        {
            columnName = "primaryKey";
        }
        String params = getColumnValue(model, columnName);
        logger.debug("Send Params :" + params);
        sendDelayedRequest(command, params);
    }


    public void onAfterCreate(BaseModel<?> model)
    {
        String className = model.getModelClass().getSimpleName();
        // get Command
        String command = configurationObj.getConfig(className + StringPoolExt.PERIOD + "AddCommand");
        // get ColumnName
        String columnName = configurationObj.getConfig(className + StringPoolExt.PERIOD + "AddColumns");
        if (command.equals(StringPoolExt.BLANK))
        {
            command = "Add" + className;
        }
        if (columnName.equals(StringPoolExt.BLANK))
        {
            columnName = "primaryKey";
        }
        String params = getColumnValue(model, columnName);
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
