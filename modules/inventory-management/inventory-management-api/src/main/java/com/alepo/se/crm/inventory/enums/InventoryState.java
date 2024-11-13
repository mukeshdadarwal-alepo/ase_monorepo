package com.alepo.se.crm.inventory.enums;

public enum InventoryState {
    AVAILABLE(0), ALLOCATED(1), LINKED(2), CONFIRMED(3), RELEASED(4), DOWNLOADED(5), INSTALLED(6), ERROR(7), UNAVAILABLE(8), CREATED(9), DISABLED(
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

    private Integer _val;
}
