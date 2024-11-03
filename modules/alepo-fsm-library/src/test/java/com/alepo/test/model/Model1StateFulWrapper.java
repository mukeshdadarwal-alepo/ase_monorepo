package com.alepo.test.model;

import com.alepo.stateful.StateFul;
import com.alepo.test.event.Model1Event;
import com.alepo.test.state.Model1State;


public class Model1StateFulWrapper extends StateFul<Model1, Model1State, Model1Event>
{

    Model1 _model = null;


    public Model1StateFulWrapper(Model1 model, Class<?> clas)
    {
        super(model, clas);
        _model = model;
    }


    @Override
    public Model1State getCurrentState()
    {
        if (_model.getStatus() == 0)
        {
            return Model1State.State1;
        }
        else if (_model.getStatus() == 4)
        {
            return Model1State.State4;
        }
        return Model1State.State3;
    }


    @Override
    public Model1 getEntity()
    {
        return _model;
    }
}
