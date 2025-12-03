// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: BeanShellExecutor.java
package com.alepo.se.notification.hooks.beanshell;

import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.se.notification.model.Event;
import com.alepo.se.workflow.helper.GroovyConverter;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Map;

import groovy.lang.GroovyShell;
import groovy.lang.Script;


/**
 * The GroovyShellExecutor class is responsible for executing Groovy scripts within the
 * application. It implements the ScriptingExecutor interface and provides functionality
 * to execute scripts, manage script execution instances, and maintain a cache of compiled
 * scripts for performance.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class GroovyShellExecutor implements ScriptingExecutor
{

    /**
     * The singleton instance of GroovyShellExecutor. This static instance is used to
     * provide a centralized point of access to the executor.
     *
     * @AIGeneratedComment.
     */
    /**
     * A map holding the execution instances indexed by their associated event names. This
     * allows for script reuse and efficient management of script execution contexts.
     *
     * @AIGeneratedComment.
     */
    private static GroovyShellExecutor executor = new GroovyShellExecutor();
    private Map<String, ExecutionInstance> executionInstances = new HashMap<String, ExecutionInstance>();
    protected static final Log logger = LogFactoryUtil.getLog(GroovyShellExecutor.class);


    /**
     * Evaluates the given script in the context of the specified event and updates the
     * resultMap with the results. This method orchestrates the execution flow, preparing
     * the necessary context for the script.
     *
     * @param eventName The name of the event to handle.
     * @param script The script code to be evaluated.
     * @param resultMap A map to store the results of the script execution.
     * @param dataItems A map containing data items required for the script execution.
     * @param triggerRequest The trigger request associated with the event.
     * @param event The event that triggered the script execution.
     * @return The result of the script evaluation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Object eval(String eventName, String script, Map<String, Object> resultMap, Map<String, Object> dataItems, TriggerRequest triggerRequest,
            Event event)
    {
        Script instance = getExecutionInstance(eventName, script);
        return instance.invokeMethod("execute", new Object[]{resultMap, dataItems, triggerRequest, event});
    }


    /**
     * Retrieves or creates an ExecutionInstance for the given event and script. If an
     * instance already exists for the event, it is returned; otherwise, a new one is
     * created.
     *
     * @param eventName The name of the event triggering script execution.
     * @param script The script code to be executed.
     * @return The corresponding Script object for the eventName.
     *
     * @AIGeneratedComment.
     */
    private Script getExecutionInstance(String eventName, String script)
    {
        if (executionInstances.containsKey(eventName))
        {
            ExecutionInstance executionInstance = executionInstances.get(eventName);
            if (executionInstance.getHashCode() == script.hashCode())
            {
                return executionInstance.getScript();
            }
        }
        ExecutionInstance executionInstance = ExecutionInstance.createExecutionInstance(script);
        executionInstances.put(eventName, executionInstance);
        return executionInstance.getScript();
    }


    /**
     * Provides access to the singleton instance of GroovyShellExecutor.
     *
     * @return The singleton instance of GroovyShellExecutor.
     *
     * @AIGeneratedComment.
     */
    public static GroovyShellExecutor getInstance()
    {
        return executor;
    }

    /**
     * Represents an execution instance for a script. This static inner class encapsulates
     * the details of a script execution context, including the script itself and any
     * execution results.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    static class ExecutionInstance
    {

        private int hashCode;
        private Script script;


        /**
         * Computes and returns the hash code for this execution instance. This can be
         * used to uniquely identify an instance based on its contents or state.
         *
         * @return The computed hash code.
         *
         * @AIGeneratedComment.
         */
        public int getHashCode()
        {
            return hashCode;
        }


        /**
         * Retrieves the compiled script associated with this executor.
         *
         * @return The compiled Script object.
         *
         * @AIGeneratedComment.
         */
        public Script getScript()
        {
            return script;
        }


        /**
         * Creates a new ExecutionInstance with the provided script contents.
         *
         * @param scriptContents The script code to be executed by the instance.
         * @return A new instance of ExecutionInstance initialized with the given script.
         *
         * @AIGeneratedComment.
         */
        public static ExecutionInstance createExecutionInstance(String scriptContents)
        {
            ExecutionInstance instance = new ExecutionInstance();
            instance.hashCode = scriptContents.hashCode();
            String methodDefinition = " def execute(java.util.TreeMap resultMap, java.util.TreeMap  dataItemsMap, com.alepo.notification.processors.vo.TriggerRequest request, com.alepo.se.notification.model.Event event)";
            String returnStatement = " return resultMap;";
            String convertContents = GroovyConverter.convertContents(scriptContents, methodDefinition, returnStatement);
            logger.debug("Converted Contents" + convertContents);
            instance.script = new GroovyShell().parse(convertContents);
            instance.script.setProperty("logger", logger);
            return instance;
        }
    }
}