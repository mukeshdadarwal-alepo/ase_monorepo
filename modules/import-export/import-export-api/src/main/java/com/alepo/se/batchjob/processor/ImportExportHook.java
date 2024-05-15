package com.alepo.se.batchjob.processor;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;

import java.util.List;
import java.util.Map;
import java.util.Set;


public interface ImportExportHook
{

    public Map<String, Set<String>> process(String entity, List list, Map<String, Set<String>> map);


    public DelegateResponse convert(DelegateContext ctx, String entity);
}
