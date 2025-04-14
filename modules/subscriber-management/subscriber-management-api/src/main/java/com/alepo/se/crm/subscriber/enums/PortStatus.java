package com.alepo.se.crm.subscriber.enums;

/**
 * Enum representing various status of portRequests.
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
     * Gets the integer value of the port Status.
     *
     * @return the integer value of the status.
     */
    public Integer getIntValue()
    {
        return val;
    }


    /**
     * Gets the formatted name of the port status. Converts the enum name to proper case
     * format (first letter capitalized, rest lowercase).
     * 
     * @return the formatted string representation of the port status
     */
    public String getFormattedName()
    {
        String name = this.name().toLowerCase();
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }
}
