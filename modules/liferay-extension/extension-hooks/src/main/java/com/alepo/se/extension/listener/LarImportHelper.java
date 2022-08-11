package com.alepo.se.extension.listener;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;


public class LarImportHelper
{

    private static final Log _log = LogFactoryUtil.getLog(LarImportHelper.class);
    private ExecutorService executor = Executors.newSingleThreadExecutor();


    public void importLar()
    {
        Future<?> future = startImportTask();
        while (!future.isDone())
        {
            _log.info("Import lar is in progress, please do not stop the server, next update in 10 seconds...");
            try
            {
                Thread.sleep(10000);
            }
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        }
        if (future.isDone())
        {
            _log.info("Lar file imported succcessfully!");
        }
    }


    public Future<?> startImportTask()
    {
        Runnable task = new Thread(new LarImporterThread());
        return executor.submit(task);
    }
}
