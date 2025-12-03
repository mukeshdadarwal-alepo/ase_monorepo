package com.alepo.stateful.exception;


/**
 * The exception is thrown when, a event fired on the state is NOT allowed for the current state of
 * stateful Object.
 * 
 * @author ManMohan Vyas
 * 
 */
public class NoTransitionDefinedException extends Exception {
  /**
	 * 
	 */
  private static final long serialVersionUID = 1L;
  private String _stateName;
  private String _event;

  public NoTransitionDefinedException(String stateName, String event) {

    super("NoTransitionDefined!! No transition is defined for State: " + stateName
        + ", and Event: " + event.toString() + ".");
    _event = event;
    _stateName = stateName;

  }

  public String getStateName() {
    return _stateName;
  }

  public String getEvent() {
    return _event;
  }


}
