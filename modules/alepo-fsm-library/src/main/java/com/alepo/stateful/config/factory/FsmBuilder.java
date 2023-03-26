package com.alepo.stateful.config.factory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.alepo.stateful.OnEntry;
import com.alepo.stateful.OnExit;
import com.alepo.stateful.Persister;
import com.alepo.stateful.Transition;
import com.alepo.stateful.config.StateConfigExecutor;
import com.alepo.stateful.config.impl.StateConfigExecutorImpl;

/**
 * Builder Factory, loads the configuration for constructing the Finite State Machine.
 * Can we write about best practices for using this builder. How many builder instances can be created?
 * these builders will be for a operation or something else? basically what will a fsm represent
 * method desc is must
 * @author ManMohan Vyas
 * 
 * @param <M> Represents model entity for which stateful behavior needs to be implemented.
 * 
 * @param <S> Represents the state class valid for the of the wrapped transition.
 * 
 * @param <E> E represents the events that are allowed for the FSM of <M>
 */
public class FsmBuilder<M, S extends Enum<?>, E extends Enum<?>> {

  private Set<Transition<M, S, E>> _transitions = new HashSet<Transition<M, S, E>>();
  private Map<S, Persister<M>> _persister = new HashMap<S, Persister<M>>();
  private Map<S, List<OnExit<M, S, E>>> _onExitPerformers = new HashMap<S, List<OnExit<M, S, E>>>();

  private Map<S, List<OnEntry<M, S, E>>> _onEntryPerformers =
      new HashMap<S, List<OnEntry<M, S, E>>>();
  private Class<?> _clas = null;

  public FsmBuilder(Class<?> clas) {
    _clas = clas;
  }

  public Class<?> getFsmClass() {
    return _clas;
  }

  public FsmBuilder<M, S, E> addTransition(Transition<M, S, E> transition) {

    _transitions.add(transition);

    return this;
  }

  public FsmBuilder<M, S, E> addPersister(S state, Persister<M> persister) {
    _persister.put(state, persister);
    return this;
  }

  public FsmBuilder<M, S, E> addOnExitAction(S state, OnExit<M, S, E> onExitPerformer) {
    if (!_onExitPerformers.containsKey(state)) {
      _onExitPerformers.put(state, new ArrayList<OnExit<M, S, E>>());
    }
    _onExitPerformers.get(state).add(onExitPerformer);
    return this;
  }



  public FsmBuilder<M, S, E> addOnEntryAction(S state, OnEntry<M, S, E> onEntryPerformer) {
    if (!_onEntryPerformers.containsKey(state)) {
      _onEntryPerformers.put(state, new ArrayList<OnEntry<M, S, E>>());
    }

    _onEntryPerformers.get(state).add(onEntryPerformer);
    return this;
  }

  private StateConfigExecutor<M, S, E> getStateFulExecutor() {
    return new StateConfigExecutorImpl<M, S, E>(_transitions, _persister, _onExitPerformers,
         _onEntryPerformers);
  }

  public void done() {
    ConfigFactory.register(getFsmClass(), getStateFulExecutor());
  }
}
