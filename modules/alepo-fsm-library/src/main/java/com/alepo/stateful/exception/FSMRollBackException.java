package com.alepo.stateful.exception;


/**
 * Whenever this exception is thrown framework tries to revert back the object(? what type of object) to its previous
 * state, reverting back all of its properties as they were previous.
 * 
 * @author ManMohan Vyas
 * 
 */
public class FSMRollBackException extends RuntimeException {

  /**
   * 
   */
  private static final long serialVersionUID = 1L;

}
