package com.alepo.se.administrator.utils;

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

    private StatusCodeResourceBundleService statusCodeResourceBundle;
    private CustomResourceBundle customResourceBundle;
    private File watchedFolder;


    public ResourceReloadThread(CustomResourceBundle customResourceBundle, StatusCodeResourceBundleService statusCodeResourceBundle,
            File watchedFolder)
    {
        this.customResourceBundle = customResourceBundle;
        this.statusCodeResourceBundle = statusCodeResourceBundle;
        this.watchedFolder = watchedFolder;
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
            e.printStackTrace();
        }
        catch (InterruptedException e)
        {
            e.printStackTrace();
        }
    }


    private void reloadResource()
    {
        customResourceBundle.reloadResource();
        statusCodeResourceBundle.reloadResource();
    }
}
