package com.alepo.test.transition.action;

import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.test.event.ShipEvent;
import com.alepo.test.model.Ship;
import com.alepo.test.state.ShipState;

public class IdleToMovingTransitionAction implements TransitionAction<Ship, ShipState, ShipEvent> {

  @Override
  public void process(Ship ship, ShipState sourceState, ShipState finalState, ShipEvent e,
      StateFullContext context) {
    ship.notify(IdleToMovingTransitionAction.class.getCanonicalName());
    if (context != null && context.containsKey("contextKey")) {
      ship.notify(context.getValue("contextKey").toString());
    }
  }

}
