/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.util;

import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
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
 * The class ClassFinder is used to find classes.
 */
public class DelegateProcessotClassFinder
{

    private static final Log _logger = LogFactoryUtil.getLog(DelegateProcessotClassFinder.class);


    /**
     * Finds the sub classes.
     *
     * @param packageName the package name
     * @param className the class name
     * @return the sets the
     */
    public static Set<String> findDelegateProcessorSubclasses()
    {
        Set<String> classSet = new HashSet<String>();
        try
        {
            Bundle bundle = FrameworkUtil.getBundle(RequestProcessorAbstract.class);
            ServiceReference<?>[] serviceReferences = bundle.getBundleContext().getServiceReferences(RequestProcessorAbstract.class.getName(), null);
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
            _logger.error("" + e.getMessage());
        }
        _logger.trace("Delegate Processot classSet:" + classSet);
        return classSet;
    }
}