package com.alepo.se.extension.larimport;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;


public class LarImportHelper
{

    private static final Log _log = LogFactoryUtil.getLog(LarImportHelper.class);
    private ExecutorService executor = Executors.newSingleThreadExecutor();


    public void importLar(File larFile)
    {
        Thread thread = new Thread(() -> {
            try
            {
                Thread.sleep(15000);
            }
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
            Future<?> future = startImportTask(larFile);
            while (!future.isDone())
            {
                _log.info("Import lar is in progress, please do not stop the server, next update in 5 seconds...");
                try
                {
                    Thread.sleep(5000);
                }
                catch (InterruptedException e)
                {
                    e.printStackTrace();
                }
            }
            if (future.isDone())
            {
                _log.warn(
                        "Lar import task seems to be completed, this does not mean the lar is imported successfully, check the logs for details status , or try to login to system !");
            }
        });
        thread.start();
    }


    public Future<?> startImportTask(File larFile)
    {
        Runnable task = new Thread(new LarImporterThread(larFile));
        return executor.submit(task);
    }
}
