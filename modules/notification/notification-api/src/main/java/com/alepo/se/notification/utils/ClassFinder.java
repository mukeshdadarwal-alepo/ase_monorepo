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


/**
 * The ClassFinder class is designed to locate and provide the subclasses of a given class
 * within a specified package. It is typically used for dynamically finding classes that
 * extend a certain base class or implement a particular interface.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ClassFinder
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * The method findSubclasses searches for all subclasses of the provided class within
     * the specified package. It returns a set of class names that are subclasses of the
     * specified class.
     *
     * @param packageName The name of the package to search within.
     * @param claz The class object used as a reference to find its subclasses.
     * @return A set of class names that are subclasses of the specified class within the
     *         given package.
     *
     * @AIGeneratedComment.
     */
    public Set<String> findSubclasses(String packageName, Class claz)
    {
        /**
         * Initializes an empty set of class names that will be used to store the
         * subclasses found.
         *
         * @AIGeneratedComment.
         */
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