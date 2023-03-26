package com.alepo.test.helper;

import com.alepo.test.model.Door;
import com.alepo.test.model.Ship;
import com.alepo.test.model.User;

public class Util {

  public static User getActiveUser() {
    User user = new User();
    user.setStatus(0);
    return user;
  }

  public static Ship getIdleShip() {
    Ship ship = new Ship();
    ship.setStatus(0);
    return ship;
  }

  public static Door getOpenDoor() {
    Door door = new Door();
    door.setStatus(0);
    return door;
  }

  public static User getExpiredUser() {
    User user = new User();
    user.setStatus(1);
    return user;
  }


}
