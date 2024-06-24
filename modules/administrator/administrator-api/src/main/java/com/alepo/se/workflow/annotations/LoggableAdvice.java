package com.alepo.se.workflow.annotations;

import com.liferay.portal.kernel.aop.AopMethodInvocation;
import com.liferay.portal.kernel.aop.ChainableMethodAdvice;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.service.ServiceContext;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Map;


/**
 * The LoggableAdvice class provides advice for method invocations that should be logged.
 * It extends ChainableMethodAdvice to allow for the chaining of multiple advices. This
 * class is responsible for creating the logging context and managing the pre- and
 * post-invocation logging logic.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class LoggableAdvice extends ChainableMethodAdvice
{

    private static final Log _log = LogFactoryUtil.getLog(LoggableAdvice.class);


    /**
     * Creates a context for a method invocation based on the target class, the method
     * itself, and any relevant annotations. This context can include various metadata
     * that is used throughout the method's execution lifecycle, such as logging or
     * security details.
     *
     * @param targetClass The class that contains the method to be invoked.
     * @param method The method for which the context is being created.
     * @param annotations A map of annotations present on the method, which may influence
     *            the context creation.
     * @return An object representing the method context, which may be used by advice or
     *         interceptors.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Object createMethodContext(Class<?> targetClass, Method method, Map<Class<? extends Annotation>, Annotation> annotations)
    {
        Loggable loggable = (Loggable) annotations.get(Loggable.class);
        if (loggable == null)
        {
            return null;
        }
        Class<?> returnType = method.getReturnType();
        _log.info("LoggableAdvice.createMethodContext()" + returnType);
        if (!BaseModel.class.isAssignableFrom(returnType))
        {
            if (_log.isWarnEnabled())
            {
                _log.warn(method + " does not have a valid return type");
            }
            return null;
        }
        return new LoggableContext(returnType.getName(), loggable.level(), _getServiceContextParameterIndex(method));
    }


    /**
     * Post-processing logic for a method invocation that has completed successfully. This
     * method is called after a method returns successfully and can be used to perform
     * tasks such as logging the result or performing clean-up operations.
     *
     * @param aopMethodInvocation The proxy method invocation that has been executed.
     * @param arguments The arguments with which the method was called.
     * @param result The result returned by the method execution.
     * @throws Throwable If any error occurs during post-processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected void afterReturning(AopMethodInvocation aopMethodInvocation, Object[] arguments, Object result) throws Throwable
    {
        if (result == null)
        {
            return;
        }
        _log.debug("In the loggable Advice");
        LoggableContext indexableContext = aopMethodInvocation.getAdviceMethodContext();
        String name = indexableContext._name;
        _log.debug("Skipping indexing read only index for " + name);
        return;
    }


    /**
     * Retrieves the index of the service context parameter for a given method. This index
     * is used to identify the parameter within the method's parameter list that
     * represents the service context required for logging.
     *
     * @param method The method for which the service context parameter index is needed.
     * @return The index of the service context parameter, or -1 if not found.
     *
     * @AIGeneratedComment.
     */
    private int _getServiceContextParameterIndex(Method method)
    {
        Class<?>[] parameterTypes = method.getParameterTypes();
        for (int i = parameterTypes.length - 1; i >= 0; i--)
        {
            if (ServiceContext.class.isAssignableFrom(parameterTypes[i]))
            {
                return i;
            }
        }
        return -1;
    }

    /**
     * The LoggableContext is a private static inner class that represents a context for
     * logging. It holds the details necessary for logging such as the name of the
     * context, the logging level, and the service context index. These details are used
     * by the LoggableAdvice class to create structured log messages.
     *
     * @AIGeneratedComment.
     */
    private static class LoggableContext
    {

        private final String _level;
        private final String _name;
        private final int _serviceContextIndex;


        /**
         * Constructs a new LoggableContext with the provided name, level, and service
         * context index. This context is used for logging purposes, encapsulating the
         * necessary details for consistent logging.
         *
         * @param name The name of the logging context.
         * @param level The log level associated with this context.
         * @param serviceContextIndex The index of the service context in the logging data
         *            structure.
         *
         * @AIGeneratedComment.
         */
        private LoggableContext(String name, String level, int serviceContextIndex)
        {
            _name = name;
            _level = level;
            _serviceContextIndex = serviceContextIndex;
        }
    }
}
