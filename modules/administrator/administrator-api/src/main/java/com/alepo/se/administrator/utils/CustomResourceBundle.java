/**
 * Copyright 2000-present Liferay, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 * file except in compliance with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under
 * the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */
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
import org.osgi.service.component.annotations.Reference;


/**
 * @author Liferay
 */
@Component(immediate = true, property = "language.id=en_US", service = ResourceBundle.class)
public class CustomResourceBundle extends ResourceBundle
{

    private File file = new File(System.getProperties().getProperty("catalina.base") + File.separator + "webapps" + File.separator + "ROOT"
            + File.separator + "WEB-INF" + File.separator + "classes");
    private StatusCodeResourceBundleService statusCodeResourceBundle;


    @Reference(unbind = "-")
    protected void setCustomErrorResourceBundle(StatusCodeResourceBundleService statusCodeResourceBundle)
    {
        this.statusCodeResourceBundle = statusCodeResourceBundle;
    }


    @Activate
    public void activate()
    {
        _log.info("CustomResourceBundle Bundle Deployed! - filePath:" + file);
        registerWatcherServiceOnContentPath();
        reloadResource();
    }


    private void registerWatcherServiceOnContentPath()
    {
        ResourceReloadThread watcher = new ResourceReloadThread(this, statusCodeResourceBundle, file);
        Thread watcherThread = new Thread(watcher);
        watcherThread.start();
    }


    public void reloadResource()
    {
        try
        {
            URL[] urls = {file.toURI().toURL()};
            ClassLoader loader = new URLClassLoader(urls);
            this._resourceBundle = ResourceBundle.getBundle("content.Language", Locale.getDefault(), loader, UTF8Control.INSTANCE);
        }
        catch (Exception e)
        {
            this._resourceBundle = ResourceBundle.getBundle("content.Language", UTF8Control.INSTANCE);
        }
    }


    @Override
    public Enumeration<String> getKeys()
    {
        return _resourceBundle.getKeys();
    }


    @Override
    protected Object handleGetObject(String key)
    {
        return _resourceBundle.getObject(key);
    }

    private static final Log _log = LogFactoryUtil.getLog(CustomResourceBundle.class);
    private ResourceBundle _resourceBundle;
}