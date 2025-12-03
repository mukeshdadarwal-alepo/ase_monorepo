package com.alepo.test.persister;

import com.alepo.stateful.Persister;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.test.model.Door;

public class DoorOpenPersister implements Persister<Door> {

  @Override
  public Door perform(Door door, StateFullContext context) {
    door.setStatus(0);
    return door;
  }

}
