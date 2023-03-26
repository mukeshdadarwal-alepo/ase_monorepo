package com.alepo.stateful;

import com.alepo.stateful.context.StateFullContext;

/**
 * The class implementing this interface is responsible for actually setting the state of stateful
 * Object.
 * 
 * @author ManMohan Vyas
 * 
 *@param <M> Represents model entity for which stateful behavior needs to be implemented.
 */
public interface Persister<M> {

  public abstract M perform(M m, StateFullContext context);
}
