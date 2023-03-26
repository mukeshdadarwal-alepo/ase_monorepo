package com.alepo.stateful.exception;

/**
 * The Exception is thrown when performer has completed its task but still the state of
 * statefulObject is not changed to desired final state.
 * 
 * @author ManMohan Vyas
 * 
 */
public class TargetStateMisMatchException extends Exception {
  private String _expectedState;
  private String _currentState;
  private static final long serialVersionUID = 1L;

  public TargetStateMisMatchException(String currentState, String expectedState) {
    super("Could not lead CurrentState: " + currentState + ", to ExpectedState: " + expectedState);
    _expectedState = expectedState;
    _currentState = currentState;
  }

  public String getExpectedState() {
    return _expectedState;
  }



  public String getCurrentState() {
    return _currentState;
  }



}
