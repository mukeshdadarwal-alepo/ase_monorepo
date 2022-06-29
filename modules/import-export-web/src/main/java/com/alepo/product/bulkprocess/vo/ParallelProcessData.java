package com.alepo.product.bulkprocess.vo;

import javax.portlet.ActionRequest;

import com.alepo.action.GenericAction;
import com.alepo.product.bulkprocess.util.ConcurrentProcessorUtil;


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


    public GenericAction getGenericAction()
    {
        return genericAction;
    }


    public void setGenericAction(GenericAction genericAction)
    {
        this.genericAction = genericAction;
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
    private GenericAction genericAction;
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
