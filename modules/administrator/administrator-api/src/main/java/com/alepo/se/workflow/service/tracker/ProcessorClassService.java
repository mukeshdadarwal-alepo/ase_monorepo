package com.alepo.se.workflow.service.tracker;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The ProcessorClassService interface declares the necessary methods that a class must
 * implement to process various tasks. This interface is typically implemented by service
 * classes that handle business logic operations, such as data processing, workflow
 * execution, or any other domain-specific processing tasks.
 *
 * Implementing classes are expected to define the logic for each method to perform the
 * intended processing in accordance with the application's business requirements.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@ProviderType
public interface ProcessorClassService
{

    public Set<String> getProcessorClasses();
}
