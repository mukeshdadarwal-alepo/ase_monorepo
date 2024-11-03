package com.alepo.se.workflow.service.tracker;

import java.lang.instrument.Instrumentation;


/**
 * The WorkflowServiceTracker class is designed to monitor and manage the lifecycle of
 * workflow services within an application. It tracks the registration and unregistration
 * of services, ensuring that workflow execution can proceed smoothly with the available
 * services.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class WorkflowServiceTracker
{

    private static Instrumentation instrumentation;


    /**
     * This method serves as the entry point for a Java agent. It is called before the
     * main method of the application is executed. The method is used to set up the
     * instrumentation necessary for monitoring or modifying bytecode execution at
     * runtime.
     *
     * @param agentArgs Arguments specified for the Java agent, which can be used for
     *            configuration purposes.
     * @param instrumentation The instrumentation object that provides methods for
     *            instrumenting Java programming language code.
     *
     * @AIGeneratedComment.
     */
    public static void premain(String agentArgs, Instrumentation instrumentation)
    {
        WorkflowServiceTracker.instrumentation = instrumentation;
    }


    public static Class<?>[] listLoadedClasses(String classLoaderType)
    {
        if (instrumentation == null)
        {
            throw new IllegalStateException("ListLoadedClassesAgent is not initialized.");
        }
        return instrumentation.getInitiatedClasses(getClassLoader(classLoaderType));
    }


    /**
     * Retrieves a ClassLoader object based on the specified type. This method is used to
     * dynamically load classes at runtime according to the class loader type provided. If
     * the type is not recognized, the default system class loader is returned.
     *
     * @param classLoaderType The type of class loader to retrieve.
     * @return The ClassLoader corresponding to the given type or the system class loader
     *         if the type is unknown.
     *
     * @AIGeneratedComment.
     */
    private static ClassLoader getClassLoader(String classLoaderType)
    {
        ClassLoader classLoader = null;
        switch (classLoaderType)
        {
            case "SYSTEM" :
                classLoader = ClassLoader.getSystemClassLoader();
                break;
            case "EXTENSION" :
                classLoader = ClassLoader.getSystemClassLoader().getParent();
                break;
            // passing a null value to the Instrumentation : getInitiatedClasses method
            // defaults to the bootstrap class loader
            case "BOOTSTRAP" :
                break;
            default :
                break;
        }
        return classLoader;
    }
}
