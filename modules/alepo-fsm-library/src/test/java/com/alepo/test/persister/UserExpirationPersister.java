package com.alepo.test.persister;

import com.alepo.stateful.Persister;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.test.model.User;

public class UserExpirationPersister implements Persister<User> {

  @Override
  public User perform(User user, StateFullContext context) {
    // TODO Auto-generated method stub
    return user;
  }

}
