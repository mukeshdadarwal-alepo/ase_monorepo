package com.alepo.se.crm.subscriber.enums;

/**
 * Enum representing various states of inventory.
 */
public enum PortStatus {
    INITIATED(0), PENDING_AUTHORIZATION(1), APPROVED(2), IN_PROGRESS(3), REJECTED(4), COMPLETED(5), FAILED(6);

    private final Integer val;


    /**
     * Constructor for the enum.
     *
     * @param val the integer value associated with the state.
     */
    PortStatus(int val)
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
    public static PortStatus getPortStatusName(int value)
    {
        for (PortStatus state : PortStatus.values())
        {
            if (state.getIntValue() == value)
            {
                return state;
            }
        }
        return INITIATED;
    }


    /**
     * Returns the name of the enum constant in a formatted manner (e.g., "In Progress").
     *
     * @return the formatted name of the enum constant.
     */
    public String getFormattedName()
    {
        String name = this.name().toLowerCase();
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }
}
