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
 * @author Shuyang Zhou
 */
public class LoggableAdvice extends ChainableMethodAdvice
{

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

    private static final Log _log = LogFactoryUtil.getLog(LoggableAdvice.class);

    private static class LoggableContext
    {

        private LoggableContext(String name, String level, int serviceContextIndex)
        {
            _name = name;
            _level = level;
            _serviceContextIndex = serviceContextIndex;
        }

        private final String _level;
        private final String _name;
        private final int _serviceContextIndex;
    }
}