package com.alepo.test.model;

import com.alepo.stateful.StateFul;
import com.alepo.test.event.ShipEvent;
import com.alepo.test.state.ShipState;

public class Ship  {

  private int status;
  private String str = "";

  public void setStatus(int status) {
    this.status = status;
  }

  public void notify(String str) {
    this.str += str;
  }

  @Override
public String toString() {
	return "Ship [status=" + status + ", str=" + str + "]";
}

public String getNotifications() {
    return str;
  }


  public ShipState getCurrentState() {
    if (status == 0) {
      return ShipState.IDLE;
    }
    return ShipState.MOVING;
  }

}
