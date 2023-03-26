package com.alepo.stateful;

import com.alepo.stateful.context.StateFullContext;

/**
 * TODO write about guard in general, even a definition is good enough
 * The interface is intended to implement the validations that needs to be performed before the transition
 * happens.
 * 
 * @author ManMohan Vyas
 * @param <M> M represents model entity for which stateful behavior needs to be implemented.
 * 
 * @param <S> S represents the state class valid for the wrapped transition.
 * 
 * @param <E> E represents the events that are allowed in the FSM  <M>
 */

public interface Guard<M, S, E> {

    /**TODO add javadoc
     */
  boolean isStatisfied(M entity, S sourceState, S targetState, E event, StateFullContext context);

  /**TODO add javadoc
   */
  String getDescription();


}
