package com.alepo.se.administrator.utils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;


public class ResourceReloadThread implements Runnable
{

    private static final Log logger = LogFactoryUtil.getLog(ResourceReloadThread.class);
    private StatusCodeResourceBundleService statusCodeResourceBundle;
    private File watchedFolder = new File(System.getProperties().getProperty("catalina.base") + File.separator + "webapps" + File.separator + "ROOT"
            + File.separator + "WEB-INF" + File.separator + "classes");;


    public ResourceReloadThread(StatusCodeResourceBundleService statusCodeResourceBundle)
    {
        this.statusCodeResourceBundle = statusCodeResourceBundle;
    }


    @Override
    public void run()
    {
        /**
         * Following code it to be optimized so that it is run only once on modify instead
         * of multiple times
         */
        try
        {
            WatchService watchService = FileSystems.getDefault().newWatchService();
            Path path = Paths.get(watchedFolder + File.separator + "content");
            path.register(watchService, StandardWatchEventKinds.ENTRY_MODIFY);
            WatchKey key;
            while ((key = watchService.take()) != null)
            {
                for (WatchEvent<?> event : key.pollEvents())
                {
                    System.out.println("Event kind:" + event.kind() + ". File affected: " + event.context() + ".");
                }
                reloadResource();
                key.reset();
            }
        }
        catch (IOException e)
        {
            logger.warn("Error occurred: " + e.getMessage());
        }
        catch (InterruptedException e)
        {
            logger.warn("Error occurred: " + e.getMessage());
        }
    }


    private void reloadResource()
    {
        statusCodeResourceBundle.reloadResource();
    }
}
