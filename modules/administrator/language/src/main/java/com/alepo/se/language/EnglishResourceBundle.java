package com.alepo.se.language;

import com.liferay.portal.kernel.language.UTF8Control;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Enumeration;
import java.util.Locale;
import java.util.ResourceBundle;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;


@Component(
        property = {"language.id=en_US"}, //
        configurationPid = "com.alepo.se.language.LanguageResourceConfiguration", //
        service = ResourceBundle.class)
public class EnglishResourceBundle extends ResourceBundle
{

    private File file = new File(System.getProperties().getProperty("catalina.base") + File.separator + "webapps" + File.separator + "ROOT"
            + File.separator + "WEB-INF" + File.separator + "classes");
    private ResourceBundle _resourceBundle = ResourceBundle.getBundle("content.Language", UTF8Control.INSTANCE);


    @Activate
    private void activate()
    {
        reloadResource();
    }


    @Modified
    public void reloadResource()
    {
        try
        {
            URL[] urls = {file.toURI().toURL()};
            ClassLoader loader = new URLClassLoader(urls);
            this._resourceBundle = ResourceBundle.getBundle("content.Language", Locale.forLanguageTag("en"), loader, UTF8Control.INSTANCE);
        }
        catch (Exception e)
        {
            // TODO: handle exception
        }
    }


    @Override
    protected Object handleGetObject(String key)
    {
        return _resourceBundle.getObject(key);
    }


    @Override
    public Enumeration<String> getKeys()
    {
        return _resourceBundle.getKeys();
    }
}