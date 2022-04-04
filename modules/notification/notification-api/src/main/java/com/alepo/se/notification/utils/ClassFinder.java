/*
 * Alepo Copyright
 */
package com.alepo.se.notification.utils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashSet;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.framework.InvalidSyntaxException;
import org.osgi.framework.ServiceReference;


// TODO: Auto-generated Javadoc
/**
 * The class ClassFinder is used to find the classes or sub classes.
 */
public class ClassFinder
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Finds the sub classes.
     *
     * @param packageName the package name
     * @param className the class name
     * @return the sets the
     */
    public Set<String> findSubclasses(String packageName, Class claz)
    {
        Bundle bundle = FrameworkUtil.getBundle(claz);
        Set<String> classSet = new HashSet<String>();
        try
        {
            ServiceReference<?>[] serviceReferences = bundle.getBundleContext().getServiceReferences(claz.getName(), null);
            for (ServiceReference<?> ref : serviceReferences)
            {
                if (StringUtils.isNotEmpty(GetterUtil.getString(ref.getProperty("component.name"))))
                {
                    String className = (String) ref.getProperty("component.name");
                    classSet.add(className);
                }
            }
        }
        catch (RuntimeException | InvalidSyntaxException e)
        {
            logger.error("" + e.getMessage());
        }
        logger.trace("Delegate Processot classSet:" + classSet);
        return classSet;
    }
}