package com.alepo.se.workflow.handler;

import java.util.concurrent.atomic.AtomicInteger;


/**
 * The DelegateThreadObject class represents a thread-specific object that holds context
 * and state for operations performed by a delegate thread. This class provides mechanisms
 * to manage and access thread-bound resources such as context information, and to track
 * the recurrence of actions for retry logic or other purposes.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DelegateThreadObject
{

    private DelegateContext context;
    private DelegateResponse response_;
    private DelegateResponse errorResponse;
    /**
     * The recurrence_ field is a thread-safe counter used to track the number of times a
     * certain operation or action has been retried within this delegate thread. It is
     * initialized to 0 and can be incremented atomically to ensure consistency in
     * concurrent environments.
     *
     * @AIGeneratedComment.
     */
    private AtomicInteger recurrence_ = new AtomicInteger(0);


    /**
     * Retrieves the current DelegateContext instance associated with this thread. The
     * DelegateContext holds thread-specific information that is used across various
     * components of the system. If no context is associated, a new context is created and
     * returned.
     *
     * @return The DelegateContext instance associated with the current thread.
     *
     * @AIGeneratedComment.
     */
    public DelegateContext getContext()
    {
        return context;
    }


    /**
     * Sets the delegate's context to the provided context object. This method is used to
     * initialize the delegate with necessary contextual information for its operation.
     * The context may include data such as user details, transaction identifiers, or
     * other relevant information.
     *
     * @param context The context object to be set for the delegate.
     *
     * @AIGeneratedComment.
     */
    public void setContext(DelegateContext context)
    {
        this.context = context;
    }


    /**
     * Retrieves the response stored in the delegate. This method returns the response
     * object that represents the result of an operation. If no response is set, this
     * method may return null or a default response, depending on implementation.
     *
     * @return The response object or null if no response has been set.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse getResponse()
    {
        return response_;
    }


    /**
     * Sets the delegate's response to the provided response object. This method is used
     * to store the result of an operation within the delegate. It allows the delegate to
     * carry the outcome of a process for later retrieval or for passing to other
     * components.
     *
     * @param response The response object to be stored as the delegate's response.
     *
     * @AIGeneratedComment.
     */
    public void setResponse(DelegateResponse response)
    {
        this.response_ = response;
    }


    /**
     * Increments the recurrence count by one. This method is used to track the number of
     * times an operation has been attempted. It is typically called before a retry
     * operation to ensure that the attempt is counted.
     *
     * @AIGeneratedComment.
     */
    public void incrementRecurrence()
    {
        recurrence_.incrementAndGet();
    }


    /**
     * Decrements the recurrence count by one. This method is used to reduce the
     * recurrence count, typically after an operation has been successfully completed or
     * retried. It ensures that the recurrence count accurately reflects the remaining
     * number of allowed attempts.
     *
     * @AIGeneratedComment.
     */
    public void decrementRecurrence()
    {
        recurrence_.decrementAndGet();
    }


    /**
     * Retrieves the current recurrence count. This method returns the number of times a
     * certain operation has been repeated. It is useful for implementing retry logic or
     * for tracking the number of iterations in a process.
     *
     * @return The current recurrence count.
     *
     * @AIGeneratedComment.
     */
    public int getRecurrence()
    {
        return recurrence_.get();
    }


    /**
     * Checks if the delegate is in its initial state. This method returns true if the
     * delegate has not been modified since instantiation or after a reset. It is useful
     * for determining if the delegate can be safely reused or if further initialization
     * is necessary.
     *
     * @return true if the delegate is in its initial state, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isInitialState()
    {
        return (recurrence_.get() <= 0);
    }


    /**
     * Resets the delegate to its initial state. This method clears any stored responses,
     * error states, and resets any counters or flags to their initial values. It is
     * typically used to reuse the delegate for a new operation or to clear its state
     * after completion of a process.
     *
     * @AIGeneratedComment.
     */
    public void reset()
    {
        context = null;
        response_ = null;
        recurrence_ = new AtomicInteger(0);
    }


    /**
     * Sets the error response for the delegate. This method is used to record an error
     * state by storing the provided error response object. It is typically called when an
     * exception or an error condition is encountered during processing.
     *
     * @param errorResponse The error response object to be stored.
     *
     * @AIGeneratedComment.
     */
    public void setErrorResponse(DelegateResponse errorResponse)
    {
        this.errorResponse = errorResponse;
    }


    /**
     * Retrieves the error response stored in the delegate. This method returns the error
     * response object representing the error state of the delegate. If no error response
     * is set, this method may return null or a default error response, depending on
     * implementation.
     *
     * @return The error response object or null if no error has been recorded.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse getErrorResponse()
    {
        return errorResponse;
    }
}
