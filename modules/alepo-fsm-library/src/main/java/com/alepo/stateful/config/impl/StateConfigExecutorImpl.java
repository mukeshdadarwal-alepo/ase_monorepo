package com.alepo.stateful.config.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.alepo.stateful.OnEntry;
import com.alepo.stateful.OnExit;
import com.alepo.stateful.Persister;
import com.alepo.stateful.Transition;
import com.alepo.stateful.config.StateConfigExecutor;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.stateful.exception.ImproperConfigurationException;
import com.alepo.stateful.exception.NoTransitionDefinedException;
import com.alepo.stateful.impl.DefaultTransition;
import com.google.gson.JsonArray;

/**
 * The class contains functions to execute guards, execute performers, and
 * onExitMethod for FSM. more like executor intf, either add desc for methods in
 * intf or here
 * 
 * @author ManMohan Vyas
 * 
 * @param <M>
 *            Represents model entity for which stateful behavior needs to be
 *            implemented.
 * 
 * @param <S>
 *            Represents the state class valid for the of the wrapped
 *            transition.
 * 
 * @param <E>
 *            E represents the events that are allowed for the FSM of <M>
 */
public class StateConfigExecutorImpl<M, S extends Enum<?>, E extends Enum<?>> implements StateConfigExecutor<M, S, E> {
	private static Logger _logger = LoggerFactory.getLogger(StateConfigExecutorImpl.class.getName());
	private Set<Transition<M, S, E>> _transitions = new HashSet<Transition<M, S, E>>();
	private Map<S, Persister<M>> _performers = new HashMap<S, Persister<M>>();
	private Map<S, List<OnExit<M, S, E>>> _onExitPerformers = new HashMap<S, List<OnExit<M, S, E>>>();

	private Map<S, List<OnEntry<M, S, E>>> _onEntryPerformers = new HashMap<S, List<OnEntry<M, S, E>>>();

	public StateConfigExecutorImpl(Set<Transition<M, S, E>> transitions, Map<S, Persister<M>> performers,
			Map<S, List<OnExit<M, S, E>>> onExitPerformers, Map<S, List<OnEntry<M, S, E>>> onEntryPerformers) {
		_transitions = transitions;
		_performers = performers;
		_onExitPerformers = onExitPerformers;
		_onEntryPerformers = onEntryPerformers;

	}

	public void executePerformer(S finalState, StateFullContext context, M entity)
			throws ImproperConfigurationException {
		Persister<M> performer = _performers.get(finalState);
		if (performer == null) {
			// throw new ImproperConfigurationException("Persister NOT defined
			// for target state: "
			// + finalState);
			return;
		}
		performer.perform(entity, context);

	}

	public void executeOnExit(S sourceState, S finalState, StateFullContext context, M entity, E event) {
		List<OnExit<M, S, E>> onExitList = _onExitPerformers.get(sourceState);
		if (onExitList != null)
			for (OnExit<M, S, E> onExit : onExitList) {
				onExit.process(entity, sourceState, finalState, event, context);
			}

		_logger.info("state: " + sourceState + " has no OnExitPerformers");
		return;

	}

	public List<Transition<M, S, E>> getPossibleTransition(S from, E event) throws NoTransitionDefinedException {
		Transition<M, S, E> transitionTemp = new DefaultTransition<M, S, E>(from, null, event);
		List<Transition<M, S, E>> _list = new ArrayList<Transition<M, S, E>>();
		for (Transition<M, S, E> transition : _transitions) {
			if (transition.isSourceAndEventSame(transitionTemp)) {
				_list.add(transition);
			}
		}
		if (_list.size() == 0) {
			throw new NoTransitionDefinedException(from.toString(), event.toString());
		}
		return _list;
	}

	public void executeOnEntry(S sourceState, S finalState, StateFullContext context, M entity, E event) {
		List<OnEntry<M, S, E>> entryPerformers = _onEntryPerformers.get(finalState);
		if (entryPerformers != null) {
			for (OnEntry<M, S, E> onEntry : entryPerformers) {
				onEntry.process(entity, sourceState, finalState, event, context);
			}
		}
		_logger.info("state: " + finalState + " has no onEntryPerformers");
		return;

	}

	@Override
	public JsonArray getJSONPresentation() {
		JsonArray jTransitions = new JsonArray();

		for (Transition<M, S, E> transition : _transitions) {
			jTransitions.add(transition.toJSON());
		}
		return jTransitions;
	}

}
