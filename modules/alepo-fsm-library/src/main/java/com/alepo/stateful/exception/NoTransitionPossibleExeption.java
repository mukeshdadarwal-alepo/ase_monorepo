package com.alepo.stateful.exception;

import java.util.HashSet;
import java.util.Set;

import com.alepo.stateful.Guard;

/**
 * Exception is thrown when all guards fails.
 * Should this be runtimeexception?
 * @author ManMohan Vyas
 * 
 */
public class NoTransitionPossibleExeption extends Exception {

  private String _state = null;
  private String _event = null;
  @SuppressWarnings("unchecked")
  private Set<Class<? extends Guard>> _failedGuards = new HashSet<Class<? extends Guard>>();
  /**
	 * 
	 */
  private static final long serialVersionUID = 1L;

 

  public NoTransitionPossibleExeption(String state, String event, Set<Class<? extends Guard>> failedGuards) {
    super("None of the defined Transitions for Source State: " + state + ", event: " + event
        + " are possible due to Guard(s) failure, failedGuards: " + failedGuards);
    _state = state;
    _event = event;
    _failedGuards = failedGuards;
  }

  public String getState() {
    return _state;
  }


  public String getEvent() {
    return _event;
  }

  @SuppressWarnings("unchecked")
  public Set<Class<? extends Guard>> getFailedGuards() {
    return _failedGuards;
  }



}
