/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.util;

import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashSet;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.framework.InvalidSyntaxException;
import org.osgi.framework.ServiceReference;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AssignableTypeFilter;


// TODO: Auto-generated Javadoc
/**
 * The class ClassFinder is used to find classes.
 */
public class DelegateProcessorClassFinder
{

    private static final Log _logger = LogFactoryUtil.getLog(DelegateProcessorClassFinder.class);
    private static Set<String> modelClass = new HashSet<>();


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


    /**
     * Finds the sub classes.
     *
     * @param packageName the package name
     * @param className the class name
     * @return the sets the
     */
    public static Set<String> findModelClassesByName()
    {
        try
        {
            if (modelClass.size() == 0)
            {
                ClassPathScanningCandidateComponentProvider provider = new ClassPathScanningCandidateComponentProvider(false);
                provider.addIncludeFilter(new AssignableTypeFilter(PersistedModel.class));
                // scan in org.example.package
                Set<BeanDefinition> components = provider.findCandidateComponents("com/alepo/se");
                for (BeanDefinition component : components)
                {
                    try
                    {
                        Class cls = Class.forName(component.getBeanClassName());
                        _logger.trace("Model cls :" + cls);
                    }
                    catch (ClassNotFoundException e)
                    {
                        _logger.error("Error occurred: "+e.getMessage());
                    }
                }
                //
                Bundle bundle = FrameworkUtil.getBundle(RequestProcessorAbstract.class);
                ServiceReference<?>[] serviceReferences = bundle.getBundleContext().getServiceReferences(PersistedModel.class.getName(), null);
                for (ServiceReference<?> ref : serviceReferences)
                {
                    if (ref instanceof PersistedModel)
                    {
                        String className = (String) ref.getProperty("component.name");
                        modelClass.add(className);
                    }
                }
                _logger.trace("Model classSet:" + modelClass);
            }
        }
        catch (RuntimeException | InvalidSyntaxException e)
        {
            _logger.error("" + e.getMessage());
        }
        return modelClass;
    }
}