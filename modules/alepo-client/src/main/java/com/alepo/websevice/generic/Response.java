/**
 * Response.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.alepo.websevice.generic;

public class Response  implements java.io.Serializable 
{
    private java.lang.String errorCode;

    private java.lang.String errorMessage;

    private com.alepo.websevice.generic.KeyParam[] keyParam;

    private com.alepo.websevice.generic.KeyParamArray[] keyParamArray;

    public Response() 
    {
    }

    public Response(
           java.lang.String errorCode,
           java.lang.String errorMessage,
           com.alepo.websevice.generic.KeyParam[] keyParam,
           com.alepo.websevice.generic.KeyParamArray[] keyParamArray) 
    {
           this.errorCode = errorCode;
           this.errorMessage = errorMessage;
           this.keyParam = keyParam;
           this.keyParamArray = keyParamArray;
    }


    /**
     * Returns the error code value for this response.
     * 
     * @return errorCode
     */
    public java.lang.String getErrorCode() 
    {
        return errorCode;
    }


    /**
     * Sets the error code value for this response.
     * 
     * @param errorCode
     */
    public void setErrorCode(java.lang.String errorCode) 
    {
        this.errorCode = errorCode;
    }


    /**
     * Returns the error message value for this response.
     * 
     * @return errorMessage
     */
    public java.lang.String getErrorMessage() 
    {
        return errorMessage;
    }


    /**
     * Sets the error message value for this response.
     * 
     * @param errorMessage
     */
    public void setErrorMessage(java.lang.String errorMessage) 
    {
        this.errorMessage = errorMessage;
    }


    /**
     * Returns the key parameter value for this response.
     * 
     * @return keyParam
     */
    public com.alepo.websevice.generic.KeyParam[] getKeyParam() 
    {
        return keyParam;
    }


    /**
     * Sets the key parameter value for this response.
     * 
     * @param keyParam
     */
    public void setKeyParam(com.alepo.websevice.generic.KeyParam[] keyParam) 
    {
        this.keyParam = keyParam;
    }


    /**
     * Returns the key parameter array value for this response.
     * 
     * @return keyParamArray
     */
    public com.alepo.websevice.generic.KeyParamArray[] getKeyParamArray() 
    {
        return keyParamArray;
    }


    /**
     * Sets the key parameter array value for this response.
     * 
     * @param keyParamArray
     */
    public void setKeyParamArray(com.alepo.websevice.generic.KeyParamArray[] keyParamArray) 
    {
        this.keyParamArray = keyParamArray;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) 
    {
        if (!(obj instanceof Response)) 
        {
            return false;
        }
        Response other = (Response) obj;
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
                && ((this.errorCode == null && other.getErrorCode() == null) 
                || (this.errorCode != null 
                && this.errorCode.equals(other.getErrorCode()))) 
                && ((this.errorMessage == null && other.getErrorMessage() == null) 
                || (this.errorMessage != null 
                && this.errorMessage.equals(other.getErrorMessage())))
                && ((this.keyParam == null && other.getKeyParam()==null) 
                || (this.keyParam != null 
                && java.util.Arrays.equals(this.keyParam, other.getKeyParam()))) 
                && ((this.keyParamArray == null && other.getKeyParamArray() == null) 
                || (this.keyParamArray != null 
                && java.util.Arrays.equals(this.keyParamArray, other.getKeyParamArray())));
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
        if (getErrorCode() != null) 
        {
            hashCode += getErrorCode().hashCode();
        }
        if (getErrorMessage() != null) 
        {
            hashCode += getErrorMessage().hashCode();
        }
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
        if (getKeyParamArray() != null) 
        {
            for (int i = 0;i < java.lang.reflect.Array.getLength(getKeyParamArray()); i++) 
            {
                java.lang.Object obj = java.lang.reflect.Array.get(getKeyParamArray(), i);
                if (obj != null && !obj.getClass().isArray()) 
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
        new org.apache.axis.description.TypeDesc(Response.class, true);

    static 
    {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://generic.ase.product.alepo.com", "Response"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("errorCode");
        elemField.setXmlName(new javax.xml.namespace.QName("", "errorCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.xmlsoap.org/soap/encoding/", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("errorMessage");
        elemField.setXmlName(new javax.xml.namespace.QName("", "errorMessage"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.xmlsoap.org/soap/encoding/", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyParam");
        elemField.setXmlName(new javax.xml.namespace.QName("", "keyParam"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://model.ase.product.alepo.com", "KeyParam"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyParamArray");
        elemField.setXmlName(new javax.xml.namespace.QName("", "keyParamArray"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://generic.ase.product.alepo.com", "KeyParamArray"));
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
