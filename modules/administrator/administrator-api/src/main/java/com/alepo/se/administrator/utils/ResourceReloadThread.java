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


/**
 * The ResourceReloadThread class is responsible for monitoring a specific folder for
 * changes and reloading resources as needed. It implements the Runnable interface,
 * allowing it to be executed by a thread. The main purpose of this class is to ensure
 * that any updates to resource files are reflected in the application without requiring a
 * restart.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class ResourceReloadThread implements Runnable
{

    private static final Log logger = LogFactoryUtil.getLog(ResourceReloadThread.class);
    /**
     * Represents the folder that is being watched for changes. The folder location is
     * determined by concatenating the system property 'catalina.base' with the path to
     * the 'ROOT' directory under 'webapps'. This is typically used to monitor the folder
     * where resource files are expected to change.
     *
     * @AIGeneratedComment.
     */
    private StatusCodeResourceBundleService statusCodeResourceBundle;
    private File watchedFolder = new File(System.getProperties().getProperty("catalina.base") + File.separator + "webapps" + File.separator + "ROOT"
            + File.separator + "WEB-INF" + File.separator + "classes");;


    /**
     * Constructs a new ResourceReloadThread with a reference to the
     * StatusCodeResourceBundleService. This service is used to manage the resource
     * bundles that need to be reloaded.
     *
     * @param statusCodeResourceBundle The StatusCodeResourceBundleService instance to use
     *            for resource bundle management.
     *
     * @AIGeneratedComment.
     */
    public ResourceReloadThread(StatusCodeResourceBundleService statusCodeResourceBundle)
    {
        this.statusCodeResourceBundle = statusCodeResourceBundle;
    }


    /**
     * The entry point for the thread execution. This method is invoked when the thread is
     * started. It contains the logic to monitor the resource folder for changes and
     * trigger a reload of resources when a change is detected.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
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


    /**
     * Reloads the resource by refreshing the underlying resource bundle. This method is
     * intended to be called when there is a change detected in the resource files. It
     * ensures that the latest resource content is loaded and available for use.
     *
     * @AIGeneratedComment.
     */
    private void reloadResource()
    {
        statusCodeResourceBundle.reloadResource();
    }
}
