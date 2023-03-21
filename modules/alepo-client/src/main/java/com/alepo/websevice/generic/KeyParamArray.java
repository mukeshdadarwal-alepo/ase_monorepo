/**
 * KeyParamArray.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.alepo.websevice.generic;

public class KeyParamArray  implements java.io.Serializable 
{
    private com.alepo.websevice.generic.KeyParam[] keyParam;

    public KeyParamArray() 
    {
    }

    public KeyParamArray(
           com.alepo.websevice.generic.KeyParam[] keyParam) 
    {
           this.keyParam = keyParam;
    }


    /**
     * Returns the key parameter value for this key parameter array.
     * 
     * @return keyParam
     */
    public com.alepo.websevice.generic.KeyParam[] getKeyParam() 
    {
        return keyParam;
    }


    /**
     * Sets the key parameter value for this key parameter array.
     * 
     * @param keyParam
     */
    public void setKeyParam(com.alepo.websevice.generic.KeyParam[] keyParam) 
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
        equals = true 
                 && ((this.keyParam == null && other.getKeyParam() == null) 
                 || (this.keyParam != null 
                 && java.util.Arrays.equals(this.keyParam, other.getKeyParam())));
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
            for (int i=0; i<java.lang.reflect.Array.getLength(getKeyParam()); i++) 
            {
                java.lang.Object obj = java.lang.reflect.Array.get(getKeyParam(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) 
                {
                    hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(KeyParamArray.class, true);

    static 
    {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://generic.ase.product.alepo.com", "KeyParamArray"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyParam");
        elemField.setXmlName(new javax.xml.namespace.QName("", "keyParam"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://model.ase.product.alepo.com", "KeyParam"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Returns the type metadata object.
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() 
    {
        return typeDesc;
    }

    /**
     * Returns the custom serializer.
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class javaType,  
           javax.xml.namespace.QName xmlType) 
    {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            javaType, xmlType, typeDesc);
    }

    /**
     * Returns the custom de-serializer.
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class javaType,  
           javax.xml.namespace.QName xmlType) 
    {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            javaType, xmlType, typeDesc);
    }

}
