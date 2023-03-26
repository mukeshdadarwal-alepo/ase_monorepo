package com.alepo.test.onexit;

import com.alepo.stateful.OnExit;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.test.event.ShipEvent;
import com.alepo.test.model.Ship;
import com.alepo.test.state.ShipState;

public class OnExitIdleShip implements OnExit<Ship, ShipState, ShipEvent> {

  @Override
  public void process(Ship ship, ShipState sourceState, ShipState finalState, ShipEvent e,
      StateFullContext context) {
    ship.notify(this.getClass().getCanonicalName());
  }

}
