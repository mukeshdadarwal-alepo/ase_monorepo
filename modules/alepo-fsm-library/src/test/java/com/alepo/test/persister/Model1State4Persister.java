package com.alepo.test.persister;

import com.alepo.stateful.Persister;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.test.model.Model1;

public class Model1State4Persister implements Persister<Model1> {

  @Override
  public Model1 perform(Model1 m, StateFullContext context) {
    m.setStatus(4);
    m.notify("I should be rollBacked");
    return m;
  }

}
