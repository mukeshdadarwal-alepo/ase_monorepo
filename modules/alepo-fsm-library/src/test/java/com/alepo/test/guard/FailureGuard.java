package com.alepo.test.guard;

import com.alepo.stateful.Guard;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.test.event.DoorEvent;
import com.alepo.test.model.Door;
import com.alepo.test.state.DoorState;

public class FailureGuard implements Guard<Door, DoorState, DoorEvent> {

  @Override
  public String getDescription() {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public boolean isStatisfied(Door door, DoorState sourceState, DoorState targetState,
      DoorEvent event, StateFullContext context) {
    door.appendWrittenOnDoor(this.getClass().getCanonicalName());
    return false;
  }

}
