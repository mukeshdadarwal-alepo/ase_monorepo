package com.alepo.test.model;

import com.alepo.stateful.StateFul;
import com.alepo.test.event.UserEvent;
import com.alepo.test.state.UserState;


public class User extends StateFul<User, UserState, UserEvent>
{

    private int status = 0;
    private String str = "";


    protected int getStatus()
    {
        return status;
    }


    public void setStatus(int status)
    {
        this.status = status;
    }


    public void notify(String str)
    {
        this.str += str;
    }


    public String getNotifications()
    {
        return str;
    }


    @Override
    public UserState getCurrentState()
    {
        if (this.getStatus() == 0)
        {
            return UserState.ACTIVE;
        }
        else
        {
            return UserState.EXPIRED;
        }
    }


    @Override
    public User getEntity()
    {
        return null;
    }
}
