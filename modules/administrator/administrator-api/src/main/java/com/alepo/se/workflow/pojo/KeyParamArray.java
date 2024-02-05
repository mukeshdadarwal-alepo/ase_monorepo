/**
 * KeyParamArray.java
 *
 * This file was auto-generated from WSDL by the Apache Axis 1.4 Apr 22, 2006 (06:55:48
 * PDT) WSDL2Java emitter.
 */
package com.alepo.se.workflow.pojo;

public class KeyParamArray implements java.io.Serializable
{

    private com.alepo.se.workflow.pojo.KeyParam[] keyParam;


    public KeyParamArray()
    {
    }


    public KeyParamArray(com.alepo.se.workflow.pojo.KeyParam[] keyParam)
    {
        this.keyParam = keyParam;
    }


    /**
     * Returns the key parameter value for this key parameter array.
     * 
     * @return keyParam
     */
    public com.alepo.se.workflow.pojo.KeyParam[] getKeyParam()
    {
        return keyParam;
    }


    /**
     * Sets the key parameter value for this key parameter array.
     * 
     * @param keyParam
     */
    public void setKeyParam(com.alepo.se.workflow.pojo.KeyParam[] keyParam)
    {
        this.keyParam = keyParam;
    }

    private java.lang.Object __equalsCalc = null;


    public synchronized boolean equals(java.lang.Object obj)
    {
        if (!(obj instanceof KeyParamArray))
        {
            return false;
        }
        KeyParamArray other = (KeyParamArray) obj;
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
        equals = true && ((this.keyParam == null && other.getKeyParam() == null)
                || (this.keyParam != null && java.util.Arrays.equals(this.keyParam, other.getKeyParam())));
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
        if (getKeyParam() != null)
        {
            for (int i = 0; i < java.lang.reflect.Array.getLength(getKeyParam()); i++)
            {
                java.lang.Object obj = java.lang.reflect.Array.get(getKeyParam(), i);
                if (obj != null && !obj.getClass().isArray())
                {
                    hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return hashCode;
    }
}
