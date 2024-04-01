package com.alepo.test.model;

import com.alepo.stateful.StateFul;
import com.alepo.test.event.DoorEvent;
import com.alepo.test.state.DoorState;


public class Door extends StateFul<Door, DoorState, DoorEvent>
{

    private int status = 0;
    private String str = "";


    public void writeOnDoor(String string)
    {
        str = string;
    }


    public String readWrittenOnDoor()
    {
        return str;
    }


    public void appendWrittenOnDoor(String string)
    {
        str += string;
    }


    protected int getStatus()
    {
        return status;
    }


    public void setStatus(int status)
    {
        this.status = status;
    }


    @Override
    public DoorState getCurrentState()
    {
        if (this.getStatus() == 0)
        {
            return DoorState.OPEN;
        }
        else
        {
            return DoorState.CLOSED;
        }
    }


    @Override
    public Door getEntity()
    {
        return null;
    }
}
