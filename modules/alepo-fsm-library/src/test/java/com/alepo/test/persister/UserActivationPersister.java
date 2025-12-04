package com.alepo.test.persister;

import com.alepo.stateful.Persister;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.test.model.User;

public class UserActivationPersister implements Persister<User> {

  @Override
  public User perform(User user, StateFullContext context) {
    user.setStatus(0);
    return null;
  }

}
