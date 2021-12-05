// Decompiled by DJ v3.12.12.96 Copyright 2011 Atanas Neshkov  Date: 2/23/2012 2:17:25 PM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) 
// Source File Name:   DataItem.java

package com.alepo.se.notification.processors.pojo;

import java.io.Serializable;


public class DataItem
    implements Serializable
{

    @Override
    public String toString()
    {
        return "DataItem [key=" + key + ", value=" + value + "]";
    }

    public DataItem()
    {
    }

    public DataItem(String key, String value)
    {
        this.key = key;
        this.value = value;
    }

    public String getKey()
    {
        return key;
    }

    public void setKey(String key)
    {
        this.key = key;
    }

    public String getValue()
    {
        return value;
    }

    public void setValue(String value)
    {
        this.value = value;
    }

    private String key;
    private String value;
}