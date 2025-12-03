package com.alepo.se.administrator.pojo;

import com.alepo.se.administrator.specs.PipelineExecutorIntf;

import java.util.Iterator;


/**
 * The TransactionCommitHandlerVO class serves as a value object for holding transaction
 * commit handler data. It encapsulates the state and progression logic for committing
 * transactions, including the current processor, the iterator over processors, and the
 * next handler in the chain.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class TransactionCommitHandlerVO
{

    private PipelineExecutorIntf currentProcessor;
    private TransactionCommitHandlerVO nextHandler;
    private Iterator<PipelineExecutorIntf> processorIterator;


    /**
     * Gets the current processor that is handling the transaction. This method returns
     * the active processor which is currently responsible for executing a specific stage
     * of the transaction processing pipeline.
     *
     * @return The current PipelineExecutorIntf instance processing the transaction.
     *
     * @AIGeneratedComment.
     */
    public PipelineExecutorIntf getCurrentProcessor()
    {
        return currentProcessor;
    }


    /**
     * Sets the current processor that is handling the transaction. The current processor
     * is the active component responsible for processing the transaction at the current
     * stage of the pipeline.
     *
     * @param currentProcessor The PipelineExecutorIntf instance that is currently
     *            processing the transaction.
     *
     * @AIGeneratedComment.
     */
    public void setCurrentProcessor(PipelineExecutorIntf currentProcessor)
    {
        this.currentProcessor = currentProcessor;
    }


    /**
     * Retrieves the next handler in the transaction commit processing chain. This handler
     * is invoked after the current handler's execution.
     *
     * @return The next TransactionCommitHandlerVO in the chain, or null if there is no
     *         subsequent handler.
     *
     * @AIGeneratedComment.
     */
    public TransactionCommitHandlerVO getNextHandler()
    {
        return nextHandler;
    }


    /**
     * Assigns the next handler in the transaction commit processing chain. This method
     * sets the subsequent handler that should be called after the current one completes
     * its task.
     *
     * @param nextHandler The next TransactionCommitHandlerVO in the processing chain.
     *
     * @AIGeneratedComment.
     */
    public void setNextHandler(TransactionCommitHandlerVO nextHandler)
    {
        this.nextHandler = nextHandler;
    }


    /**
     * Retrieves the currently set processor iterator which is an iterator over
     * PipelineExecutorIntf instances. This iterator is used within transaction processing
     * to iterate through the processors.
     *
     * @return An iterator of PipelineExecutorIntf instances, representing the current
     *         processing state.
     *
     * @AIGeneratedComment.
     */
    public Iterator<PipelineExecutorIntf> getProcessorIterator()
    {
        return processorIterator;
    }


    /**
     * Sets the processor iterator to the provided iterator of PipelineExecutorIntf
     * instances. This iterator is used to cycle through a series of processors that
     * handle various stages of transaction processing in a pipeline.
     *
     * @param processorIterator An iterator over a collection of PipelineExecutorIntf
     *            instances.
     *
     * @AIGeneratedComment.
     */
    public void setProcessorIterator(Iterator<PipelineExecutorIntf> processorIterator)
    {
        this.processorIterator = processorIterator;
    }
}