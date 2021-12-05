/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: ScriptingExecutor.java
package com.alepo.se.notification.hooks.beanshell;

import com.alepo.se.notification.model.Event;
import com.alepo.se.notification.processors.pojo.TriggerRequest;

import java.util.Map;

// TODO: Auto-generated Javadoc
// Referenced classes of package com.alepo.product.ase.hooks.beanshell:
// ScriptingException, ExecutionException
/**
 * This is the interface for ScriptingExecutor.
 */
public interface ScriptingExecutor {

	/**
	 * Evaluates the request.
	 * 
	 * @param set              the set
	 * @param map              the map
	 * @param event
	 * @param triggerRequest
	 * @param map2
	 * @param returnStatement
	 * @param methodDefinition
	 * @param s                the s
	 * @return the object
	 * @throws ScriptingException the scripting exception
	 */
	Object eval(String eventName, String script, Map<String, Object> map, Map<String, Object> map2,
			TriggerRequest triggerRequest, Event event);
}