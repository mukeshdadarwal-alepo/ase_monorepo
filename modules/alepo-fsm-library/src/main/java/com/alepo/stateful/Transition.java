package com.alepo.stateful;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.alepo.stateful.StateFul.ExecutionPhase;
import com.alepo.stateful.context.StateFullContext;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * 
 * The class holds the information of source state, event that can change the object from source to 
 * final(? is it next state or final state?) state.
 * Why this class is abstract? there is no abstract method, is it a miss?
 * Provide javadoc for methods
 * @author ManMohan Vyas
 * 
 * 
 * @param <M> Represents model entity for which stateful behavior needs to be implemented.
 * @param <E> E represents the events that are allowed for the FSM of <M>
 * @param <S> S represents the state object for state machine which is allowed for the FSM.
 */
public abstract class Transition<M, S, E> {

  private S _from;
  private E _event;
  private S _to;
  private List<Guard<M, S, E>> _guards = new ArrayList<Guard<M, S, E>>();
  private List<TransitionAction<M, S, E>> _transitionActions =
      new ArrayList<TransitionAction<M, S, E>>();
  private static Logger _logger = LoggerFactory.getLogger(Transition.class.getName());

  public Transition(S from, S to, E event) {
    _from = from;
    _event = event;
    _to = to;
  }

  public final Transition<M, S, E> addGuard(Guard<M, S, E> guard) {
    _guards.add(guard);
    return this;

  }

  public final Transition<M, S, E> addTransitionAction(TransitionAction<M, S, E> transitionAction) {
    _transitionActions.add(transitionAction);
    return this;
  }

  protected final List<TransitionAction<M, S, E>> getTransitionActions() {
    return _transitionActions;
  }


  public final S getFromState() {
    return _from;
  }

  public final E getEvent() {
    return _event;
  }

  public final S getToState() {
    return _to;
  }

  public final GuardResult areGuardsSatified(M entity, StateFullContext context) {
    for (Guard<M, S, E> guard : _guards) {

      boolean isSatisfied =
          guard.isStatisfied(entity, getFromState(), getToState(), getEvent(), context);
      if (!isSatisfied) {
        _logger.info("Guard " + guard.getClass().getCanonicalName() + ", results to false");
        return new GuardResult(false, guard.getClass());
      }
    }
    return new GuardResult(true, null);
  }

  public final void executeAllTransitionActions(M entity, StateFullContext context) throws Exception {
    for (TransitionAction<M, S, E> tAction : getTransitionActions()) {
      tAction.process(entity, getFromState(), getToState(), _event, context);
    }
  }

  public final boolean isSourceAndEventSame(Transition<M, S, E> transition) {
    if (transition.getFromState() == getFromState() && transition.getEvent() == getEvent()) {
      return true;

    }
    return false;

  }

  @Override
  public String toString() {
    return "fromState: " + getFromState() + ", toState: " + getToState() + ", event" + getEvent();
  }

  public final JsonObject toJSON() {

    JsonObject jTransition = new JsonObject();
    JsonArray jGuards = new JsonArray();
    JsonArray jTransitionActions = new JsonArray();
    jTransition.addProperty("source", _from.toString());
    jTransition.addProperty("target", _to.toString());
    jTransition.addProperty("event", _event.toString());
    for (Guard<M, S, E> guard : _guards) {
      JsonElement jGuard = new JsonPrimitive(guard.getClass().getCanonicalName());
      jGuards.add(jGuard);

    }
    if (_guards.size() > 0) {
      jTransition.add("guards", jGuards);
    }
    for (TransitionAction<M, S, E> tAction : _transitionActions) {
      JsonElement jTransitionAction = new JsonPrimitive(tAction.getClass().getCanonicalName());
      jTransitionActions.add(jTransitionAction);

    }
    if (_transitionActions.size() > 0) {
      jTransition.add("tActions", jTransitionActions);
    }

    return jTransition;

  }



  /**
   * The clean up function, the function is called if any exception occurs while performing the
   * transaction.
   * 
   * @param entity
   * @param context
   * @param e
   * @param ePhase
   */
  public void executeOnException(final M entity, StateFullContext context, Exception e,
      ExecutionPhase ePhase) {

  }


  public static class GuardResult {
    private boolean _success;
    private Class<? extends Guard> _failedGuard = null;

    public boolean isSuccess() {
      return _success;
    }


    @SuppressWarnings("unchecked")
    public Class<? extends Guard> getFailedGuard() {
      return _failedGuard;
    }

    public GuardResult(boolean success, Class<? extends Guard> failedGuard) {
      _success = success;
      _failedGuard = failedGuard;
    }

  }

}
