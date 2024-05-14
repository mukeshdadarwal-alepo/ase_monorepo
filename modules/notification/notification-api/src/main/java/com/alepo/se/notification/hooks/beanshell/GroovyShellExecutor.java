/*
 * Alepo Copyright
 */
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
 * The class GroovyShellExecutor implements the groovy shell scripting executor interface.
 */
public class GroovyShellExecutor implements ScriptingExecutor
{

    private static GroovyShellExecutor executor = new GroovyShellExecutor();
    private Map<String, ExecutionInstance> executionInstances = new HashMap<String, ExecutionInstance>();
    protected static final Log logger = LogFactoryUtil.getLog(GroovyShellExecutor.class);


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.hooks.beanshell.ScriptingExecutor#eval(java.util.Set,
     * java.util.Map, java.lang.String)
     */
    @Override
    public Object eval(String eventName, String script, Map<String, Object> resultMap, Map<String, Object> dataItems, TriggerRequest triggerRequest,
            Event event)
    {
        Script instance = getExecutionInstance(eventName, script);
        return instance.invokeMethod("execute", new Object[]{resultMap, dataItems, triggerRequest, event});
    }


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


    public static GroovyShellExecutor getInstance()
    {
        return executor;
    }

    static class ExecutionInstance
    {

        private int hashCode;
        private Script script;


        public int getHashCode()
        {
            return hashCode;
        }


        public Script getScript()
        {
            return script;
        }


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