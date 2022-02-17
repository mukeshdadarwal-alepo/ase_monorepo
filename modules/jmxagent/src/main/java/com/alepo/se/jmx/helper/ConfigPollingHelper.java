package com.alepo.se.jmx.helper;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;
import java.util.Queue;


public class ConfigPollingHelper extends Thread
{

    private static Log log = LogFactoryUtil.getLog(ConfigPollingHelper.class);
    CommandHelper helper = CommandHelper.getInstance();
    Queue<Map<String, Object>> queue = helper.getQueue();
    public static ConfigPollingHelper instance = new ConfigPollingHelper();


    private ConfigPollingHelper()
    {
    }


    public static ConfigPollingHelper getInstance()
    {
        return instance;
    }


    public void run()
    {
        log.info("Configuration Helper Started...");
        while (true)
        {
            log.info("Configuration Helper Started Loop...");
            try
            {
                while (!queue.isEmpty())
                {
                    Map<String, Object> confObj = queue.poll();
                    log.info("Configuration Helper Processing = " + confObj);
                    helper.processOperation(confObj);
                }
            }
            catch (Exception e)
            {
                log.error(e);
            }
            try
            {
                Thread.sleep(ConfigFileHelper.getConfigObj().getLong("cm.queue.polling.time"));
            }
            catch (InterruptedException e)
            {
                log.error(e);
            }
            log.info("Configuration Helper Finished Loop...");
        }
    }
}
