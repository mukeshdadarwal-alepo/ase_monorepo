package com.alepo.se.administrator.utils;

import com.liferay.portal.kernel.language.UTF8Control;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Enumeration;
import java.util.Locale;
import java.util.ResourceBundle;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The StatusCodeResourceBundle class, a subclass of ResourceBundle, provides a way to
 * handle locale-specific objects and is used to manage status code messages.
 *
 * This class implements the StatusCodeResourceBundleService interface and is designed to
 * handle the retrieval and management of status codes and their corresponding messages
 * which are used throughout the application to maintain consistency in error handling.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = "language.id=en_US", service = StatusCodeResourceBundleService.class)
public class StatusCodeResourceBundle extends ResourceBundle implements StatusCodeResourceBundleService
{

    /**
     * Activates the resource bundle service. This method is typically called when the
     * service is starting up and is responsible for initializing and loading the
     * necessary resources.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        if (_log.isInfoEnabled())
        {
            _log.info("Blade Error Resource Bundle Deployed!");
        }
        reloadResource();
        registerWatcherServiceOnContentPath();
    }


    /**
     * Triggers the reloading of the resource bundle. This method can be called to
     * manually refresh the resources if they have been updated. It is useful in scenarios
     * where resource content can change during the runtime of the application.
     *
     * @AIGeneratedComment.
     */
    public void reloadResource()
    {
        try
        {
            File file = new File(System.getProperties().getProperty("catalina.base") + File.separator + "webapps" + File.separator + "ROOT"
                    + File.separator + "WEB-INF" + File.separator + "classes");
            URL[] urls = {file.toURI().toURL()};
            ClassLoader loader = new URLClassLoader(urls);
            this._resourceBundle = ResourceBundle.getBundle("content.Error_Messages", Locale.getDefault(), loader);
        }
        catch (Exception e)
        {
            this._resourceBundle = ResourceBundle.getBundle("content.Error_Messages", UTF8Control.INSTANCE);
        }
    }


    /**
     * Initializes and registers a WatchService to monitor changes in the content path.
     * This is typically used for dynamic reloading of resources when their underlying
     * content changes. It ensures that the latest content is always served without
     * needing to restart the application.
     *
     * @AIGeneratedComment.
     */
    private void registerWatcherServiceOnContentPath()
    {
        ResourceReloadThread watcher = new ResourceReloadThread(this);
        Thread watcherThread = new Thread(watcher);
        watcherThread.start();
    }


    /**
     * Retrieves the error message associated with a specific error key. This method is
     * typically used to fetch user-friendly error messages that correspond to internal
     * error codes.
     *
     * @param errorKey the key representing the error
     * @return the error message corresponding to the provided error key
     *
     * @AIGeneratedComment.
     */
    @Override
    public String getErrorKey(String errorKey)
    {
        return _resourceBundle.getString(errorKey);
    }


    /**
     * Returns an enumeration of the keys from the resource bundle. This method should be
     * implemented by the subclass to allow enumeration of resource keys.
     *
     * @return an Enumeration of the keys contained in this ResourceBundle
     *
     * @AIGeneratedComment.
     */
    @Override
    public Enumeration<String> getKeys()
    {
        return _resourceBundle.getKeys();
    }


    /**
     * Retrieves the object associated with the given key from the resource bundle. This
     * method is called by the ResourceBundle's getObject method and is intended to be
     * overridden by subclasses that manage their own resources.
     *
     * @param key the key for the desired object
     * @return the object for the given key
     *
     * @AIGeneratedComment.
     */
    @Override
    protected Object handleGetObject(String key)
    {
        return _resourceBundle.getObject(key);
    }

    private static final Log _log = LogFactoryUtil.getLog(StatusCodeResourceBundle.class);
    private ResourceBundle _resourceBundle;
}