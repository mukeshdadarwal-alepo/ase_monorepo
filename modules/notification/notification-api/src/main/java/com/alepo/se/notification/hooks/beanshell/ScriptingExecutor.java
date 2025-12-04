// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: ScriptingExecutor.java
package com.alepo.se.notification.hooks.beanshell;

import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.se.notification.model.Event;

import java.util.Map;


// Referenced classes of package com.alepo.product.ase.hooks.beanshell:
// ScriptingException, ExecutionException
/**
 * The ScriptingExecutor interface defines the contract for executing scripts within an
 * application.
 *
 * Implementations of this interface should handle the execution of various types of
 * scripts, such as JavaScript, Groovy, or other scripting languages. The interface is
 * designed to provide a common protocol for script execution, allowing for flexibility
 * and extensibility in the types of scripts that can be run.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface ScriptingExecutor
{

    Object eval(String eventName, String script, Map<String, Object> map, Map<String, Object> map2, TriggerRequest triggerRequest, Event event);
}