package com.alepo.jmx.helper;

import java.util.logging.Logger;

import com.alepo.jmx.beans.AlepoConfiguration;

import java.util.Map;
import java.util.Queue;


public class ConfigPollingHelper extends Thread
{

    private static Logger log = Logger.getLogger(AlepoConfiguration.class.getName());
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
                log.severe(e.getMessage());
            }
            try
            {
                Thread.sleep(ConfigFileHelper.getConfigObj().getLong("cm.queue.polling.time"));
            }
            catch (InterruptedException e)
            {
                log.severe(e.getMessage());
            }
            log.info("Configuration Helper Finished Loop...");
        }
    }
}
