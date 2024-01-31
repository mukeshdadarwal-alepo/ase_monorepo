package com.alepo.se.administrator.pojo;

import com.alepo.se.administrator.specs.PipelineExecutorIntf;

import java.util.Iterator;


public class TransactionCommitHandlerVO
{

    private PipelineExecutorIntf currentProcessor;
    private TransactionCommitHandlerVO nextHandler;
    private Iterator<PipelineExecutorIntf> processorIterator;


    public PipelineExecutorIntf getCurrentProcessor()
    {
        return currentProcessor;
    }


    public void setCurrentProcessor(PipelineExecutorIntf currentProcessor)
    {
        this.currentProcessor = currentProcessor;
    }


    public TransactionCommitHandlerVO getNextHandler()
    {
        return nextHandler;
    }


    public void setNextHandler(TransactionCommitHandlerVO nextHandler)
    {
        this.nextHandler = nextHandler;
    }


    public Iterator<PipelineExecutorIntf> getProcessorIterator()
    {
        return processorIterator;
    }


    public void setProcessorIterator(Iterator<PipelineExecutorIntf> processorIterator)
    {
        this.processorIterator = processorIterator;
    }
}