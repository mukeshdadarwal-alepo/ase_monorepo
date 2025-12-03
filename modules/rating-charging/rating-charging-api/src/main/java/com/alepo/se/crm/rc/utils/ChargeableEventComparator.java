package com.alepo.se.crm.rc.utils;

import com.alepo.se.crm.rc.model.ChargeableEvent;

import java.util.Comparator;


/**
 * Provides comparison logic for ChargeableEvent objects based on their priority. This
 * final class cannot be subclassed and is used to obtain a Comparator that can sort
 * ChargeableEvents according to business logic defined for priority ordering.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class ChargeableEventComparator
{

    /**
     * Private constructor to prevent instantiation of this comparator class. The class is
     * designed to be used in a static context.
     *
     * @AIGeneratedComment.
     */
    private ChargeableEventComparator()
    {
    }


    /**
     * Retrieves a Comparator for ChargeableEvent objects that uses their priority for
     * comparison. This comparator can be used to sort a collection of ChargeableEvent
     * objects by their priority.
     *
     * @return A Comparator that compares ChargeableEvent objects based on their priority.
     *
     * @AIGeneratedComment.
     */
    public static Comparator<ChargeableEvent> getPriorityComparator()
    {
        return new Comparator<ChargeableEvent>()
        {

            /**
             * Compares two ChargeableEvent objects to determine their ordering with
             * respect to priority. The comparison is based on the priority value where a
             * lower priority number indicates higher priority.
             *
             * @param o1 The first ChargeableEvent to be compared.
             * @param o2 The second ChargeableEvent to be compared.
             * @return A negative integer, zero, or a positive integer as the first
             *         argument is less than, equal to, or greater than the second.
             *
             * @AIGeneratedComment.
             */
            @Override
            public int compare(ChargeableEvent o1, ChargeableEvent o2)
            {
                if (o1.getPriority() == o2.getPriority())
                {
                    return 0;
                }
                else if (o1.getPriority() > o2.getPriority())
                {
                    return 1;
                }
                else
                {
                    return -1;
                }
            }
        };
    }
}