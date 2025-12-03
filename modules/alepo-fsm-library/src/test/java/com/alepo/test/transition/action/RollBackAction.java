package com.alepo.test.transition.action;

import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.stateful.exception.FSMRollBackException;
import com.alepo.test.event.Model1Event;
import com.alepo.test.model.Model1;
import com.alepo.test.state.Model1State;

/**
 * 
 * Throws the rollBack Exception
 * @author ManMohan Vyas
 *
 */
public class RollBackAction implements TransitionAction<Model1, Model1State, Model1Event>{

  @Override
  public void process(Model1 entity, Model1State sourceState, Model1State finalState,
      Model1Event e, StateFullContext context) {
    throw new FSMRollBackException();
    
  }

  
  
}
