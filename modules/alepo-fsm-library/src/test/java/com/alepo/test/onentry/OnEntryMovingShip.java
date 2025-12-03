package com.alepo.test.onentry;

import com.alepo.stateful.OnEntry;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.test.event.ShipEvent;
import com.alepo.test.model.Ship;
import com.alepo.test.state.ShipState;

public class OnEntryMovingShip implements OnEntry<Ship, ShipState, ShipEvent> {

  @Override
  public void process(Ship ship, ShipState sourceState, ShipState targetState, ShipEvent event,
      StateFullContext context) {
    ship.notify(this.getClass().getCanonicalName());
  }

}
