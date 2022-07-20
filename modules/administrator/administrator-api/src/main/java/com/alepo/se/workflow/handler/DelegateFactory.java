/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler;

import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;


// TODO: Auto-generated Javadoc
/**
 * The class DelegateFactory acts as a factory for creating delegate objects.
 * 
 */
public class DelegateFactory
{

    /** The Constant _logger. */
    public static final Log _logger = LogFactoryUtil.getLog(DelegateFactory.class);
    
    /** The _processor map. */
    private static Map<String, Map<String, RequestProcessorAbstract>> _processorMap = new HashMap<String, Map<String, RequestProcessorAbstract>>();
    
    /** The Constant _NO_ARGUMENT_. */
    private static final String _NO_ARGUMENT_ = "_ALEPO_NO_ARGUMENT_CONSTANT_";
    
    /** The instance. */
    private static DelegateFactory instance = new DelegateFactory();


    /**
     * Cleans the processor map.
     */
    public void cleanProcessorMap()
    {
        _processorMap.clear();
    }


    /**
     * Returns the argument based request processor.
     *
     * @param className the class name
     * @param constParam the const param
     * @param operationName the operation name
     * @return the argument based request processor
     * @throws Exception the exception
     */
    public RequestProcessorAbstract getArgumentBasedRequestProcessor(String className, String constParam,
            String operationName) throws Exception
    {
        _logger.info("OperationName=" + operationName + ", delegateClass=" + className);
        _logger.trace("OperationName=" + operationName + ", delegateClass=" + className + ", delegateParam="
                + constParam);
        if (_processorMap.containsKey(className))
        {
            Map<String, RequestProcessorAbstract> map = _processorMap.get(className);
            if (map.containsKey(constParam))
            {
                _logger.info("Factory already contains a instance with same characteristic, hence returning same");
                return map.get(constParam);
            }
        }
        Class<?> c = Class.forName(className);
        RequestProcessorAbstract requestProcessorAbstract = null;
        if (constParam.equalsIgnoreCase(_NO_ARGUMENT_))
        {
            Constructor<?> constructor = c.getConstructor();
            requestProcessorAbstract = (RequestProcessorAbstract) constructor.newInstance();
        }
        else
        {
            Constructor<?> constructor = c.getConstructor(String.class);
            requestProcessorAbstract = (RequestProcessorAbstract) constructor.newInstance(constParam);
        }
        if (_processorMap.containsKey(className))
        {
            _logger.debug("Delegate already present in factory appending instance of new characteristcs : config: "
                    + constParam + ", delegate: " + className);
            Map<String, RequestProcessorAbstract> map = _processorMap.get(className);
            map.put(constParam, requestProcessorAbstract);
        }
        else
        {
            _logger.debug("Adding delegate to factory with '" + constParam + "' config, className: " + className + "["
                    + constParam + "]");
            Map<String, RequestProcessorAbstract> map = new HashMap<String, RequestProcessorAbstract>();
            map.put(constParam, requestProcessorAbstract);
            _processorMap.put(className, map);
        }
        return requestProcessorAbstract;
    }


    /**
     * Returns the no argument request processor.
     *
     * @param className the class name
     * @param operationName the operation name
     * @return the no argument request processor
     * @throws Exception the exception
     */
    public RequestProcessorAbstract getNoArgumentRequestProcessor(String className, String operationName)
            throws Exception
    {
        return getArgumentBasedRequestProcessor(className, _NO_ARGUMENT_, operationName);
    }


    /**
     * Returns the single instance of delegate factory.
     *
     * @return single instance of DelegateFactory
     */
    public static DelegateFactory getInstance()
    {
        return instance;
    }
}
