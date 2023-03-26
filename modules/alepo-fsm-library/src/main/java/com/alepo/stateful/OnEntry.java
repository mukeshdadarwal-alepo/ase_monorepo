package com.alepo.stateful;

import com.alepo.stateful.context.StateFullContext;

/**
 * 
 * The class implementing the interface can be registered <where?> to do the work that 
 * should always be done on the entry of target state.
 * 
 * @author ManMohan Vyas
 * 
 *TODO keep same description in all the classes for these parameters
 * @param <M> Represents model entity for which stateful behavior needs to be implemented.
 * @param <E> E represents the events that are allowed for the FSM of <M>
 * @param <S> S represents the state object for state machine which is allowed for the FSM.
 */
public interface OnEntry<M, S extends Enum<?>, E extends Enum<?>> {

  /**
   * TODO provide javadoc
   *  Some desc like process task on entity 
   * 
   * @param entity
   * @param sourceState
   * @param finalState
   * @param e
   * @param context
   */
  public void process(M entity, S sourceState, S targetState, E event, StateFullContext context);
}
