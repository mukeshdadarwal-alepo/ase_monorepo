package com.alepo.se.crm.inventory.enums;

public enum InventoryState {
    AVAILABLE(0), LINKED(1), CONFIRMED(2);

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
