package com.alepo.se.batchjob.bulkprocess.vo;

import javax.portlet.ActionRequest;

import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.batchjob.bulkprocess.util.ConcurrentProcessorUtil;


public class ParallelProcessData
{

    public long getBatchImportLogIndex()
    {
        return batchImportLogIndex;
    }


    public void setBatchImportLogIndex(long batchImportLogIndex)
    {
        this.batchImportLogIndex = batchImportLogIndex;
    }


    public String[] getpKeys()
    {
        return pKeys;
    }


    public void setpKeys(String[] pKeys)
    {
        this.pKeys = pKeys;
    }


    public GenericPortlet getGenericAction()
    {
        return genericPortlet;
    }


    public void setGenericAction(GenericPortlet genericPortlet)
    {
        this.genericPortlet = genericPortlet;
    }


    public ConcurrentProcessorUtil getConcurrentProcessorUtil()
    {
        return concurrentProcessorUtil;
    }


    public void setConcurrentProcessorUtil(ConcurrentProcessorUtil concurrentProcessorUtil)
    {
        this.concurrentProcessorUtil = concurrentProcessorUtil;
    }

    private long batchImportLogIndex;
    private String[] pKeys;
    private GenericPortlet genericPortlet;
    private ConcurrentProcessorUtil concurrentProcessorUtil;
    private ActionRequest actionRequest;


    public ActionRequest getActionRequest()
    {
        return actionRequest;
    }


    public void setActionRequest(ActionRequest actionRequest)
    {
        this.actionRequest = actionRequest;
    }
}
