package com.alepo.se.workflow.handler.listener.impl.audit;

import java.util.LinkedList;
import java.util.Map;


/**
 * Represents an object used to store and manage audit trail data within a thread.
 *
 * This class provides methods to add, set, clear, and retrieve audit trail entries,
 * encapsulating the audit data within a linked list structure.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AuditTrailThreadObject
{

    /**
     * The internal storage for the audit trail data. It is a linked list where each
     * element is a map that associates an Integer identifier with an object representing
     * the audit information.
     *
     * @AIGeneratedComment.
     */
    private LinkedList<Map<Integer, Object>> list = new LinkedList<>();


    /**
     * Retrieves the current list of audit trail objects. This method returns a linked
     * list of maps, where each map holds audit trail data keyed by an Integer identifier.
     *
     * @return The current list of audit trail data.
     *
     * @AIGeneratedComment.
     */
    public LinkedList<Map<Integer, Object>> getList()
    {
        return list;
    }


    /**
     * Sets the list of audit trail objects to the provided linked list. This method can
     * be used to replace the existing list with a new set of audit trail entries.
     *
     * @param list The linked list containing maps of audit trail data.
     *
     * @AIGeneratedComment.
     */
    public void setList(LinkedList<Map<Integer, Object>> list)
    {
        this.list = list;
    }


    /**
     * Adds a new entry to the audit trail list. The entry is a map where the key is an
     * Integer representing a unique identifier and the value is the object to be audited.
     *
     * @param list The map entry representing the audit trail data to be added.
     *
     * @AIGeneratedComment.
     */
    public void add(Map<Integer, Object> list)
    {
        this.list.add(list);
    }


    /**
     * Clears the list of audit trail objects, removing all entries. This method is
     * typically used when a new audit cycle begins or when the audit data needs to be
     * reset for any reason.
     *
     * @AIGeneratedComment.
     */
    public void clearList()
    {
        this.list.clear();
    }
}
