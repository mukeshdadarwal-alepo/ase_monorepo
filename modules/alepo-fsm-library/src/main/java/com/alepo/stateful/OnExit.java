package com.alepo.stateful;

import com.alepo.stateful.context.StateFullContext;

/**
 * 
 * The class implementing the interface can be registered to do the work that 
 * should always be done on the exit of source state.
 * 
 * @author ManMohan Vyas
 * TODO same desc
* @param <M> Represents model entity for which stateful behavior needs to be implemented.
 * @param <E> E represents the events that are allowed for the FSM of <M>
 * @param <S> S represents the state object for state machine which is allowed for the FSM.
 */
public interface OnExit<M, S extends Enum<?>, E extends Enum<?>> {

    /**
     * add Javadoc
     * @param entity
     * @param sourceState
     * @param finalState
     * @param e
     * @param context
     */
  public void process(M entity, S sourceState, S finalState, E e, StateFullContext context);
}
