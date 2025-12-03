package com.alepo.stateful;

import com.alepo.stateful.context.StateFullContext;

/**
 * This is the action that is associated with the Source state, Target state and
 * event tuple. TODO write about transitions in FSM, coceptual understanding
 * would be helpful
 * 
 * @author ManMohan Vyas TODO same desc
 * @param <M>
 *            Represents model entity for which stateful behavior needs to be
 *            implemented.
 * @param <E>
 *            E represents the events that are allowed for the FSM of <M>
 * @param <S>
 *            S represents the state object for state machine which is allowed
 *            for the FSM.
 */
public interface TransitionAction<M, S, E> {

	/**
	 * Some desc
	 * 
	 * @param entity
	 * @param sourceState
	 * @param finalState
	 * @param e
	 * @param context
	 * @throws Exception
	 */
	public void process(M entity, S sourceState, S finalState, E e, StateFullContext context) throws Exception;

}
