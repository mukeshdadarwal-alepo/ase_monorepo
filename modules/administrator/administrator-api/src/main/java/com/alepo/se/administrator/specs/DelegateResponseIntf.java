package com.alepo.se.administrator.specs;

/**
 * The DelegateResponseIntf interface defines the contract for callback responses in
 * delegation-based operations.
 *
 * Implementations of this interface are expected to provide the logic for handling the
 * results of asynchronous tasks or delegation processes. It is typically used in
 * scenarios where a task is handed off to a separate execution entity, and the response
 * must be processed upon completion.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public interface DelegateResponseIntf
{

    Long getStatusCode();


    String getStatusMessage();


    String getStatusKey();
}