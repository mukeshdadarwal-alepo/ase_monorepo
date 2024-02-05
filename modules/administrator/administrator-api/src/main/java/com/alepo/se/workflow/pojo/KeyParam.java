/**
 * KeyParam.java
 *
 * This file was auto-generated from WSDL by the Apache Axis 1.4 Apr 22, 2006 (06:55:48
 * PDT) WSDL2Java emitter.
 */
package com.alepo.se.workflow.pojo;

public class KeyParam implements java.io.Serializable
{

    private java.lang.String key;
    private java.lang.String value;


    public KeyParam()
    {
    }


    public KeyParam(java.lang.String key, java.lang.String value)
    {
        this.key = key;
        this.value = value;
    }


    /**
     * Returns the key value for this key parameter.
     * 
     * @return key
     */
    public java.lang.String getKey()
    {
        return key;
    }


    /**
     * Sets the key value for this key parameter.
     * 
     * @param key
     */
    public void setKey(java.lang.String key)
    {
        this.key = key;
    }


    /**
     * Returns the value for this key parameter.
     * 
     * @return value
     */
    public java.lang.String getValue()
    {
        return value;
    }


    /**
     * Sets the value for this key parameter.
     * 
     * @param value
     */
    public void setValue(java.lang.String value)
    {
        this.value = value;
    }

    private java.lang.Object __equalsCalc = null;


    public synchronized boolean equals(java.lang.Object obj)
    {
        if (!(obj instanceof KeyParam))
        {
            return false;
        }
        KeyParam other = (KeyParam) obj;
        if (obj == null)
        {
            return false;
        }
        if (this == obj)
        {
            return true;
        }
        if (__equalsCalc != null)
        {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean equals;
        equals = true && ((this.key == null && other.getKey() == null) || (this.key != null && this.key.equals(other.getKey())))
                && ((this.value == null && other.getValue() == null) || (this.value != null && this.value.equals(other.getValue())));
        __equalsCalc = null;
        return equals;
    }

    private boolean __hashCodeCalc = false;


    public synchronized int hashCode()
    {
        if (__hashCodeCalc)
        {
            return 0;
        }
        __hashCodeCalc = true;
        int hashCode = 1;
        if (getKey() != null)
        {
            hashCode += getKey().hashCode();
        }
        if (getValue() != null)
        {
            hashCode += getValue().hashCode();
        }
        __hashCodeCalc = false;
        return hashCode;
    }
}
