package com.alepo.test.transition.action;

import com.alepo.stateful.Transition;
import com.alepo.stateful.StateFul.ExecutionPhase;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.stateful.exception.NoTransitionPossibleExeption;
import com.alepo.test.event.Model1Event;
import com.alepo.test.model.Model1;
import com.alepo.test.state.Model1State;

public class ExtendedTransition extends Transition<Model1, Model1State, Model1Event> {

  public ExtendedTransition(Model1State from, Model1State to, Model1Event event) {
    super(from, to, event);
  }

  @Override
  public void executeOnException(Model1 entity, StateFullContext context, Exception e,
      ExecutionPhase phase) {
   entity.notify("ExecuteOnExceptionCalled");
  }

}
