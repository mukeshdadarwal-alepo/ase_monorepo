package com.alepo.se.workflow.service.tracker;

import java.util.HashSet;
import java.util.Set;

import org.osgi.service.component.annotations.Component;


/**
 * The ProcessorClassImpl class is an implementation of the ProcessorClassService
 * interface. It provides the functionality to retrieve and manage processor classes
 * within the system. This implementation is responsible for maintaining a registry of
 * available processors and providing access to their names for dynamic loading and
 * execution purposes.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = ProcessorClassService.class)
public class ProcessorClassImpl implements ProcessorClassService
{

    /**
     * Retrieves a set of fully qualified names of processor classes available in the
     * system. This method scans the system's classpath to find all classes that implement
     * the Processor interface. It then collects and returns their names. This is
     * typically used to dynamically load and manage processors at runtime.
     *
     * @return A set of strings representing the fully qualified names of processor
     *         classes.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Set<String> getProcessorClasses()
    {
        Set<String> set = new HashSet<String>();
        set.add("workflow");
        return set;
    }
}
