package com.alepo.test.transition.action;

import com.alepo.stateful.Transition;
import com.alepo.stateful.StateFul.ExecutionPhase;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.test.event.UserEvent;
import com.alepo.test.model.User;
import com.alepo.test.state.UserState;

public class UserExtendedTransition extends Transition<User, UserState, UserEvent> {

  public UserExtendedTransition(UserState from, UserState to, UserEvent event) {
    super(from, to, event);
  }

  @Override
  public void executeOnException(User entity, StateFullContext context, Exception e,
      ExecutionPhase ePhase) {
    entity.notify("ExecuteOnExceptionCalled");
  }


}
