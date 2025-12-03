package com.alepo.product.ase.model;

public class KeyParam
{

    private String key;
    private String Value;


    public String getKey()
    {
        return key;
    }


    public void setKey(String key)
    {
        this.key = key;
    }


    public String getValue()
    {
        return Value;
    }


    public void setValue(String value)
    {
        Value = value;
    }


    public void setKeyValue(String key, String value)
    {
        this.key = key;
        this.Value = value;
    }


    public String toString()
    {
        StringBuffer buff = new StringBuffer("{");
        buff.append("key=" + key + ", value=" + Value);
        buff.append("}");
        return buff.toString();
    }
}
