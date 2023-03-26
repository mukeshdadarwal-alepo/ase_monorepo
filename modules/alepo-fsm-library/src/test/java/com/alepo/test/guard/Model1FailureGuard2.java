package com.alepo.test.guard;

import com.alepo.stateful.Guard;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.test.event.Model1Event;
import com.alepo.test.model.Model1;
import com.alepo.test.state.Model1State;

public class Model1FailureGuard2 implements Guard<Model1, Model1State, Model1Event> {

  @Override
  public String getDescription() {
    // TODO Auto-generated method stub
    return "Just another failure guard";
  }

  @Override
  public boolean isStatisfied(Model1 entity, Model1State sourceState, Model1State targetState,
      Model1Event event, StateFullContext context) {
    return false;
  }

}
