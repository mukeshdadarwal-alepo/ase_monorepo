/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler.listener.impl.audit;

import java.util.LinkedList;
import java.util.Map;


/**
 * The class DelegateThreadObject is used to set and return the delegate response status.
 */
public class AuditTrailThreadObject
{

    private LinkedList<Map<Integer, Object>> list = new LinkedList<>();


    public LinkedList<Map<Integer, Object>> getList()
    {
        return list;
    }


    public void setList(LinkedList<Map<Integer, Object>> list)
    {
        this.list = list;
    }


    public void add(Map<Integer, Object> list)
    {
        this.list.add(list);
    }


    public void clearList()
    {
        this.list.clear();
    }
}
