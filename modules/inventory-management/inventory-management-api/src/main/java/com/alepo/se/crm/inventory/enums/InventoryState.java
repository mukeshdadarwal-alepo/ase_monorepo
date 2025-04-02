package com.alepo.se.crm.inventory.enums;

/**
 * Enum representing various states of inventory.
 */
public enum InventoryState {
    UNKNOWN(-1), AVAILABLE(0), ALLOCATED(1), LINKED(2), CONFIRMED(3), RELEASED(4), DOWNLOADED(5), INSTALLED(6), ERROR(7), UNAVAILABLE(8), CREATED(
            9), DISABLED(10), ENABLED(11), DELETED(12), QUARANTINE(13);

    private final Integer val;


    /**
     * Constructor for the enum.
     *
     * @param val the integer value associated with the state.
     */
    InventoryState(int val)
    {
        this.val = val;
    }


    /**
     * Gets the integer value of the inventory state.
     *
     * @return the integer value of the state.
     */
    public Integer getIntValue()
    {
        return val;
    }


    /**
     * Retrieves the InventoryState corresponding to the provided integer value.
     *
     * @param value the integer value of the inventory state.
     * @return the corresponding InventoryState, or UNKNOWN if no match is found.
     */
    public static InventoryState getInventoryStateName(int value)
    {
        for (InventoryState state : InventoryState.values())
        {
            if (state.getIntValue() == value)
            {
                return state;
            }
        }
        return UNKNOWN;
    }


    /**
     * Returns the name of the enum constant in a formatted manner (e.g., "Available").
     *
     * @return the formatted name of the enum constant.
     */
    public String getFormattedName()
    {
        String name = this.name().toLowerCase();
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }
}
