package com.alepo.se.workflow.service.tracker;

import java.util.HashSet;
import java.util.Set;

import org.osgi.service.component.annotations.Component;


@Component(service = ProcessorClassService.class)
public class ProcessorClassImpl implements ProcessorClassService
{

    @Override
    public Set<String> getProcessorClasses()
    {
        Set<String> set = new HashSet<String>();
        set.add("workflow");
        /*
         * ClassPathScanningCandidateComponentProvider provider = new
         * ClassPathScanningCandidateComponentProvider(false);
         * provider.addIncludeFilter(new AssignableTypeFilter(claz));
         * 
         * // scan in org.example.package Set<String> setOfClass =
         * provider.findCandidateComponents(packageName).stream().map(component -> {
         * 
         * Class cls = null; System.out.println(cls); try { cls =
         * Class.forName(component.getBeanClassName()); } catch (ClassNotFoundException e)
         * {
         * 
         * } return cls.getName(); }).collect(Collectors.toSet()); return setOfClass;
         */
        return set;
    }
}
