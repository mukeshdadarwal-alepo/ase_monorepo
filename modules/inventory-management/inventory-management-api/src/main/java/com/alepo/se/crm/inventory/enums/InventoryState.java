package com.alepo.se.crm.inventory.enums;

public enum InventoryState {
    UNKNOWN(-1), AVAILABLE(0), ALLOCATED(1), LINKED(2), CONFIRMED(3), RELEASED(4), DOWNLOADED(5), INSTALLED(6), ERROR(7), UNAVAILABLE(8), CREATED(9), DISABLED(
            10), ENABLED(11), DELETED(12), QUARANTINE(13);

    public Integer getIntValue()
    {
        return _val;
    }


    InventoryState()
    {
    }


    InventoryState(int _val)
    {
        this._val = _val;
    }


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
     * Returns the name of the enum constant in normal case (e.g., Available).
     */
    public String getFormattedName()
    {
        String name = this.name().toLowerCase();
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    private Integer _val;
}
