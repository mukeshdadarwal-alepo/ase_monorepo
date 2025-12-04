package com.alepo.stateful.impl;

import com.alepo.stateful.Transition;

/**
 * Holds the information of valid transitions between states and their events.
 * provide more details on why is it called default
 * 
 * @author ManMohan Vyas
 * 
 * @param <S>
 *            Represents the state class valid for the of the wrapped
 *            transition.
 * 
 * @param <E>
 *            E represents the events that are allowed for the FSM of <M>
 */
public class DefaultTransition<M, S extends Enum<?>, E extends Enum<?>> extends Transition<M, S, E> {

	public DefaultTransition(S sourceState, S finalState, E event) {
		super(sourceState, finalState, event);
	}

}
