package com.alepo.test.persister;

import com.alepo.stateful.Persister;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.test.model.Ship;

public class ShipMovingPersister implements Persister<Ship> {

  @Override
  public Ship perform(Ship ship, StateFullContext context) {
    ship.setStatus(1);
    return ship;
  }

}
