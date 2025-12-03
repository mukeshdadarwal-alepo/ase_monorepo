package com.alepo.se.batchjob.processor;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;

import java.util.List;
import java.util.Map;
import java.util.Set;


/**
 * The ImportExportHook interface defines the contract for hooks that can intercept and
 * modify the behavior of import and export operations.
 *
 * Implementations of this interface can provide custom logic to process data before it is
 * exported or after it is imported, allowing for data transformation, validation, or
 * other preprocessing steps.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface ImportExportHook
{

    public Map<String, Set<String>> process(String entity, List list, Map<String, Set<String>> map);


    public DelegateResponse convert(DelegateContext ctx, String entity);
}
