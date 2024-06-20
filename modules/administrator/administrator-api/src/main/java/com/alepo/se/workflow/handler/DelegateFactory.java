package com.alepo.se.workflow.handler;

import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;


/**
 * The DelegateFactory class serves as a centralized factory for creating and managing
 * RequestProcessorAbstract instances.
 *
 * It employs the singleton pattern to ensure a single instance is used throughout the
 * application. It provides methods to create request processors with or without
 * initialization parameters, and to manage the lifecycle of these processors through a
 * map.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DelegateFactory
{

    public static final Log _logger = LogFactoryUtil.getLog(DelegateFactory.class);
    /**
     * A map to hold RequestProcessorAbstract instances keyed by className and
     * operationName. This structure allows for the caching and retrieval of processor
     * instances, reducing the need for repeated instantiation and improving performance.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, Map<String, RequestProcessorAbstract>> _processorMap = new HashMap<String, Map<String, RequestProcessorAbstract>>();
    private static final String _NO_ARGUMENT_ = "_ALEPO_NO_ARGUMENT_CONSTANT_";
    /**
     * The single instance of DelegateFactory for the singleton pattern. This static
     * variable holds the one and only instance of the DelegateFactory class, ensuring
     * that the same instance is reused throughout the application.
     *
     * @AIGeneratedComment.
     */
    private static DelegateFactory instance = new DelegateFactory();


    /**
     * Clears all entries from the processor map. This method is used to remove all stored
     * RequestProcessorAbstract instances from the map, effectively resetting the
     * factory's state. It is useful for cleanup operations or when a fresh start is
     * needed.
     *
     * @AIGeneratedComment.
     */
    public void cleanProcessorMap()
    {
        _processorMap.clear();
    }


    /**
     * Retrieves an instance of RequestProcessorAbstract that requires initialization
     * parameters. This method uses reflection to instantiate a RequestProcessor with the
     * provided className, constParam, and operationName. It is used when the processor
     * needs additional data (constParam) to be passed during its construction.
     *
     * @param className The fully qualified name of the class to instantiate.
     * @param constParam The constant parameter required by the processor's constructor.
     * @param operationName The operation that the processor will perform.
     * @return An instance of the requested RequestProcessorAbstract with the specified
     *         parameters.
     * @throws Exception if there is an error during instantiation or if the parameters
     *             are invalid.
     *
     * @AIGeneratedComment.
     */
    public RequestProcessorAbstract getArgumentBasedRequestProcessor(String className, String constParam, String operationName) throws Exception
    {
        _logger.trace("OperationName=" + operationName + ", delegateClass=" + className + ", delegateParam=" + constParam);
        if (_processorMap.containsKey(className))
        {
            Map<String, RequestProcessorAbstract> map = _processorMap.get(className);
            if (map.containsKey(constParam))
            {
                _logger.debug("Factory already contains a instance with same characteristic, hence returning same");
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
            _logger.trace("Delegate already present in factory appending instance of new characteristcs : config: " + constParam + ", delegate: "
                    + className);
            Map<String, RequestProcessorAbstract> map = _processorMap.get(className);
            map.put(constParam, requestProcessorAbstract);
        }
        else
        {
            _logger.trace("Adding delegate to factory with '" + constParam + "' config, className: " + className + "[" + constParam + "]");
            Map<String, RequestProcessorAbstract> map = new HashMap<String, RequestProcessorAbstract>();
            map.put(constParam, requestProcessorAbstract);
            _processorMap.put(className, map);
        }
        return requestProcessorAbstract;
    }


    /**
     * Retrieves an instance of RequestProcessorAbstract that does not require
     * initialization parameters. The method uses reflection to instantiate a
     * RequestProcessor based on the provided className and operationName. It is typically
     * used when the processor does not need additional data to perform its operations.
     *
     * @param className The fully qualified name of the class to instantiate.
     * @param operationName The operation that the processor will perform.
     * @return An instance of the requested RequestProcessorAbstract.
     * @throws Exception if there is an error during instantiation.
     *
     * @AIGeneratedComment.
     */
    public RequestProcessorAbstract getNoArgumentRequestProcessor(String className, String operationName) throws Exception
    {
        return getArgumentBasedRequestProcessor(className, _NO_ARGUMENT_, operationName);
    }


    /**
     * Provides a singleton instance of the DelegateFactory class. This method ensures
     * that only one instance of the DelegateFactory is created and used throughout the
     * application, following the singleton design pattern.
     *
     * @return The single instance of DelegateFactory.
     *
     * @AIGeneratedComment.
     */
    public static DelegateFactory getInstance()
    {
        return instance;
    }
}
