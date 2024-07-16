// Decompiled by DJ v3.12.12.96 Copyright 2011 Atanas Neshkov Date: 2/23/2012 2:17:25 PM
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: DataItem.java
package com.alepo.notification.processors.vo;

import java.io.Serializable;


/**
 * Represents a serializable data item with a key-value pair structure. It is used to
 * store and transmit data entries.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class DataItem implements Serializable
{

    /**
     * Provides a string representation of the DataItem instance, typically combining the
     * key and value.
     *
     * @return A string representation of the DataItem instance.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "DataItem [key=" + key + ", value=" + value + "]";
    }


    /**
     * Default constructor for creating an instance of DataItem with no initial key or
     * value.
     *
     * @AIGeneratedComment.
     */
    public DataItem()
    {
    }


    /**
     * Constructs a new DataItem with the specified key and value.
     *
     * @param key The key for the new data item.
     * @param value The value to be associated with the key.
     *
     * @AIGeneratedComment.
     */
    public DataItem(String key, String value)
    {
        this.key = key;
        this.value = value;
    }


    /**
     * Retrieves the key associated with the data item.
     *
     * @return The key of the data item.
     *
     * @AIGeneratedComment.
     */
    public String getKey()
    {
        return key;
    }


    /**
     * Assigns a new key to the data item.
     *
     * @param key The new key to be set for the data item.
     *
     * @AIGeneratedComment.
     */
    public void setKey(String key)
    {
        this.key = key;
    }


    /**
     * Retrieves the value of the data item.
     *
     * @return The current value of the data item.
     *
     * @AIGeneratedComment.
     */
    public String getValue()
    {
        return value;
    }


    /**
     * Sets the value of the data item to the specified string.
     *
     * @param value The new value to set for the data item.
     *
     * @AIGeneratedComment.
     */
    public void setValue(String value)
    {
        this.value = value;
    }

    private String key;
    private String value;
}