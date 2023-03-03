/*
 * Alepo Copyright
 */
package com.alepo.product.ase.utils;

import java.util.Comparator;

import com.alepo.product.ase.model.ChargeableEvent;


// TODO: Auto-generated Javadoc
/**
 * The class ChargeableEventComparator instantiates a new chargeable event comparator and returns the priority comparator.
 *
 * @author alepo
 */
public final class ChargeableEventComparator
{

    /**
     * Instantiates a new chargeable event comparator.
     */
    private ChargeableEventComparator()
    {
    }


    /**
     * Returns the priority comparator.
     *
     * @return the priority comparator
     */
    public static Comparator<ChargeableEvent> getPriorityComparator()
    {
        return new Comparator<ChargeableEvent>()
        {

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
