package com.alepo.se.workflow.service.tracker;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


@ProviderType
public interface ProcessorClassService
{

    public Set<String> getProcessorClasses();
}
