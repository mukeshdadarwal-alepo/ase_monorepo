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


/**
 * The DelegateProcessorClassFinder class is responsible for discovering and cataloging
 * delegate processor classes within the application. It provides static methods to find
 * model classes and subclasses of DelegateProcessor, which are essential for the dynamic
 * loading and execution of application logic.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DelegateProcessorClassFinder
{

    /**
     * A static collection that holds the names of model classes identified within the
     * application. This set is used to cache the class names for quick access and to
     * avoid repeated scanning of the classpath.
     *
     * @AIGeneratedComment.
     */
    private static final Log _logger = LogFactoryUtil.getLog(DelegateProcessorClassFinder.class);
    private static Set<String> modelClass = new HashSet<>();


    /**
     * The method findDelegateProcessorSubclasses, searches for and compiles a set of
     * subclasses that extend the DelegateProcessor base class. This is typically used for
     * dynamically loading processor classes that are responsible for handling specific
     * tasks or business logic in the application.
     *
     * @return A set of strings containing the fully qualified names of all discovered
     *         subclasses of DelegateProcessor.
     *
     * @AIGeneratedComment.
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
     * The method findModelClassesByName, locates and returns a set of names of classes
     * that are considered model classes within the application. It searches through the
     * classpath to identify classes that fulfill certain criteria, such as having
     * specific annotations or extending certain base classes.
     *
     * @return A set of strings representing the fully qualified names of model classes
     *         found.
     *
     * @AIGeneratedComment.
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
                        _logger.error("Error occurred: " + e.getMessage());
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