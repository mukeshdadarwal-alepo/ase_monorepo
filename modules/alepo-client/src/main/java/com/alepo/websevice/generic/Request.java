/**
 * Request.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.alepo.websevice.generic;

public class Request  implements java.io.Serializable 
{
    private com.alepo.websevice.generic.KeyParam[] keyParam;

    private java.lang.String salt;

    private java.lang.String sessionId;

    private java.lang.String subSystemId;

    private java.lang.String subSystemPassword;

    public Request() 
    {
    }

    public Request(
           com.alepo.websevice.generic.KeyParam[] keyParam,
           java.lang.String salt,
           java.lang.String sessionId,
           java.lang.String subSystemId,
           java.lang.String subSystemPassword) 
    {
           this.keyParam = keyParam;
           this.salt = salt;
           this.sessionId = sessionId;
           this.subSystemId = subSystemId;
           this.subSystemPassword = subSystemPassword;
    }


    /**
     * Returns the key parameter value for this request.
     * 
     * @return keyParam
     */
    public com.alepo.websevice.generic.KeyParam[] getKeyParam() 
    {
        return keyParam;
    }


    /**
     * Sets the key parameter value for this request.
     * 
     * @param keyParam
     */
    public void setKeyParam(com.alepo.websevice.generic.KeyParam[] keyParam) 
    {
        this.keyParam = keyParam;
    }


    /**
     * Returns the salt value for this request.
     * 
     * @return salt
     */
    public java.lang.String getSalt() 
    {
        return salt;
    }


    /**
     * Sets the salt value for this request.
     * 
     * @param salt
     */
    public void setSalt(java.lang.String salt) 
    {
        this.salt = salt;
    }


    /**
     * Returns the session id value for this request.
     * 
     * @return sessionId
     */
    public java.lang.String getSessionId() 
    {
        return sessionId;
    }


    /**
     * Sets the session id value for this request.
     * 
     * @param sessionId
     */
    public void setSessionId(java.lang.String sessionId) 
    {
        this.sessionId = sessionId;
    }


    /**
     * Returns the sub system id value for this request.
     * 
     * @return subSystemId
     */
    public java.lang.String getSubSystemId() 
    {
        return subSystemId;
    }


    /**
     * Sets the sub system id value for this request.
     * 
     * @param subSystemId
     */
    public void setSubSystemId(java.lang.String subSystemId) 
    {
        this.subSystemId = subSystemId;
    }


    /**
     * Returns the sub system password value for this request.
     * 
     * @return subSystemPassword
     */
    public java.lang.String getSubSystemPassword() 
    {
        return subSystemPassword;
    }


    /**
     * Sets the sub system password value for this request.
     * 
     * @param subSystemPassword
     */
    public void setSubSystemPassword(java.lang.String subSystemPassword) 
    {
        this.subSystemPassword = subSystemPassword;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) 
    {
        if (!(obj instanceof Request)) 
        {
            return false;
        }
        Request other = (Request) obj;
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
                && java.util.Arrays.equals(this.keyParam, other.getKeyParam()))) 
                && ((this.salt == null && other.getSalt() == null) 
                || (this.salt != null 
                && this.salt.equals(other.getSalt()))) 
                && ((this.sessionId == null && other.getSessionId() == null) 
                ||  (this.sessionId != null 
                && this.sessionId.equals(other.getSessionId()))) 
                &&((this.subSystemId == null && other.getSubSystemId() == null) 
                ||  (this.subSystemId != null 
                && this.subSystemId.equals(other.getSubSystemId()))) 
                &&((this.subSystemPassword == null && other.getSubSystemPassword() == null) 
                || (this.subSystemPassword != null 
                && this.subSystemPassword.equals(other.getSubSystemPassword())));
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
        if (getSalt() != null) 
        {
            hashCode += getSalt().hashCode();
        }
        if (getSessionId() != null) 
        {
            hashCode += getSessionId().hashCode();
        }
        if (getSubSystemId() != null) 
        {
            hashCode += getSubSystemId().hashCode();
        }
        if (getSubSystemPassword() != null) 
        {
            hashCode += getSubSystemPassword().hashCode();
        }
        __hashCodeCalc = false;
        return hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Request.class, true);

    static 
    {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://generic.ase.product.alepo.com", "Request"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyParam");
        elemField.setXmlName(new javax.xml.namespace.QName("", "keyParam"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://model.ase.product.alepo.com", "KeyParam"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("salt");
        elemField.setXmlName(new javax.xml.namespace.QName("", "salt"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.xmlsoap.org/soap/encoding/", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sessionId");
        elemField.setXmlName(new javax.xml.namespace.QName("", "sessionId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.xmlsoap.org/soap/encoding/", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subSystemId");
        elemField.setXmlName(new javax.xml.namespace.QName("", "subSystemId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.xmlsoap.org/soap/encoding/", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subSystemPassword");
        elemField.setXmlName(new javax.xml.namespace.QName("", "subSystemPassword"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.xmlsoap.org/soap/encoding/", "string"));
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
