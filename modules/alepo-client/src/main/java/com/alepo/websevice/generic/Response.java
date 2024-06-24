package com.alepo.websevice.generic;

/**
 * The Response class represents a generic response structure used in web services. It is
 * designed to encapsulate the outcome of a service request, including any error codes,
 * messages, and additional parameters that may be needed by clients. This class
 * implements the Serializable interface, allowing response objects to be easily
 * transmitted over the network.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class Response implements java.io.Serializable
{

    private java.lang.String errorCode;
    private java.lang.String errorMessage;
    private com.alepo.websevice.generic.KeyParam[] keyParam;
    private com.alepo.websevice.generic.KeyParamArray[] keyParamArray;


    /**
     * Default constructor for the Response class. Initializes a new instance of the
     * Response object. This constructor is used to create a response object with no
     * initial error code or message.
     *
     * @AIGeneratedComment.
     */
    public Response()
    {
    }


    /**
     * Constructs a new Response object with specified error details and additional key
     * parameters. This constructor is typically used to create a response object that
     * encapsulates error information along with any relevant data that may be useful for
     * the client.
     *
     * @param errorCode The error code associated with the response.
     * @param errorMessage The detailed error message.
     * @param keyParam An array of KeyParam objects representing additional data.
     * @param keyParamArray An array of KeyParamArray objects representing structured
     *            additional data.
     *
     * @AIGeneratedComment.
     */
    public Response(java.lang.String errorCode, java.lang.String errorMessage, com.alepo.websevice.generic.KeyParam[] keyParam,
            com.alepo.websevice.generic.KeyParamArray[] keyParamArray)
    {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.keyParam = keyParam;
        this.keyParamArray = keyParamArray;
    }


    /**
     * Retrieves the error code assigned to the response. The error code is an identifier
     * used to represent the specific type of error encountered.
     *
     * @return The error code as a string.
     *
     * @AIGeneratedComment.
     */
    public java.lang.String getErrorCode()
    {
        return errorCode;
    }


    /**
     * Assigns an error code to the response. The error code is typically a predefined
     * string that can be used to identify the type of error that occurred during the
     * request's processing.
     *
     * @param errorCode The error code as a string.
     *
     * @AIGeneratedComment.
     */
    public void setErrorCode(java.lang.String errorCode)
    {
        this.errorCode = errorCode;
    }


    /**
     * Retrieves the error message associated with the response. This message provides
     * additional information about an error or issue that was encountered.
     *
     * @return The error message as a string.
     *
     * @AIGeneratedComment.
     */
    public java.lang.String getErrorMessage()
    {
        return errorMessage;
    }


    /**
     * Sets the error message for the response. This message is intended to provide
     * additional information about an error or issue encountered during a request's
     * processing.
     *
     * @param errorMessage The human-readable error message to be set.
     *
     * @AIGeneratedComment.
     */
    public void setErrorMessage(java.lang.String errorMessage)
    {
        this.errorMessage = errorMessage;
    }


    /**
     * Retrieves the array of KeyParam objects set for this instance. This method can be
     * used to access the key-value parameters that were previously set and may be
     * required for operations such as web service responses.
     *
     * @return KeyParam[] An array of KeyParam objects.
     *
     * @AIGeneratedComment.
     */
    public com.alepo.websevice.generic.KeyParam[] getKeyParam()
    {
        return keyParam;
    }


    /**
     * Sets the array of KeyParam objects for this instance. This method allows setting
     * multiple key-value parameters, which can be used in various operations such as web
     * service requests.
     *
     * @param keyParam An array of KeyParam objects to be set.
     *
     * @AIGeneratedComment.
     */
    public void setKeyParam(com.alepo.websevice.generic.KeyParam[] keyParam)
    {
        this.keyParam = keyParam;
    }


    /**
     * Retrieves the array of KeyParamArray objects set for this instance. This method can
     * be used to access the key-value parameter arrays that were previously set and may
     * be required for operations such as web service responses.
     *
     * @return KeyParamArray[] An array of KeyParamArray objects.
     *
     * @AIGeneratedComment.
     */
    public com.alepo.websevice.generic.KeyParamArray[] getKeyParamArray()
    {
        return keyParamArray;
    }


    /**
     * Sets the array of KeyParamArray objects for this instance. This method allows
     * setting multiple key-value parameter arrays, which can be used in various
     * operations such as web service requests.
     *
     * @param keyParamArray An array of KeyParamArray objects to be set.
     *
     * @AIGeneratedComment.
     */
    public void setKeyParamArray(com.alepo.websevice.generic.KeyParamArray[] keyParamArray)
    {
        this.keyParamArray = keyParamArray;
    }

    private java.lang.Object __equalsCalc = null;


    /**
     * Compares this instance with the specified object for equality. The method is
     * synchronized to prevent multiple threads from interfering with the comparison on
     * the same object instance.
     *
     * @param obj The object to be compared with this instance.
     * @return boolean true if the specified object is equal to this instance; false
     *         otherwise.
     *
     * @AIGeneratedComment.
     */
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
                        || (this.errorCode != null && this.errorCode.equals(other.getErrorCode())))
                && ((this.errorMessage == null && other.getErrorMessage() == null)
                        || (this.errorMessage != null && this.errorMessage.equals(other.getErrorMessage())))
                && ((this.keyParam == null && other.getKeyParam() == null)
                        || (this.keyParam != null && java.util.Arrays.equals(this.keyParam, other.getKeyParam())))
                && ((this.keyParamArray == null && other.getKeyParamArray() == null)
                        || (this.keyParamArray != null && java.util.Arrays.equals(this.keyParamArray, other.getKeyParamArray())));
        __equalsCalc = null;
        return equals;
    }

    private boolean __hashCodeCalc = false;


    /**
     * Computes a hash code for this instance to support the use in hash tables. The
     * method is synchronized to prevent multiple threads from interfering with each
     * other's computation on the same object instance.
     *
     * @return int The computed hash code of this instance.
     *
     * @AIGeneratedComment.
     */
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
            for (int i = 0; i < java.lang.reflect.Array.getLength(getKeyParamArray()); i++)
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

    /**
     * A static initialization of the type descriptor for the Response class. This
     * descriptor includes metadata used by the serialization and deserialization
     * mechanisms of the Apache Axis framework. The 'true' parameter indicates that this
     * descriptor is for a class that represents an XML schema type.
     *
     * @AIGeneratedComment.
     */
    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc = new org.apache.axis.description.TypeDesc(Response.class, true);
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
     * Provides the TypeDesc (type descriptor) for the class associated with this
     * serializer/deserializer. The TypeDesc contains metadata about the class, such as
     * XML schema information, which is used during serialization and deserialization
     * processes.
     *
     * @return TypeDesc The type descriptor for the class.
     *
     * @AIGeneratedComment.
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc()
    {
        return typeDesc;
    }


    /**
     * Retrieves a Serializer instance for the specified mechanism type, Java type, and
     * XML type. This static method is typically used in SOAP message processing to
     * serialize Java objects to XML based on the provided parameters.
     *
     * @param mechType The serialization mechanism type.
     * @param javaType The Java class of the object to be serialized.
     * @param xmlType The QName that represents the XML schema type.
     * @return Serializer An instance of Serializer that can be used to serialize Java
     *         objects to XML data.
     *
     * @AIGeneratedComment.
     */
    public static org.apache.axis.encoding.Serializer getSerializer(java.lang.String mechType, java.lang.Class javaType,
            javax.xml.namespace.QName xmlType)
    {
        return new org.apache.axis.encoding.ser.BeanSerializer(javaType, xmlType, typeDesc);
    }


    /**
     * Retrieves a Deserializer instance for the specified mechanism type, Java type, and
     * XML type. This static method is typically used in SOAP message processing to
     * deserialize complex types from XML to Java objects based on the provided
     * parameters.
     *
     * @param mechType The deserialization mechanism type.
     * @param javaType The Java class to which the XML data will be deserialized.
     * @param xmlType The QName that represents the XML schema type.
     * @return Deserializer An instance of Deserializer that can be used to deserialize
     *         XML data to the specified Java type.
     *
     * @AIGeneratedComment.
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(java.lang.String mechType, java.lang.Class javaType,
            javax.xml.namespace.QName xmlType)
    {
        return new org.apache.axis.encoding.ser.BeanDeserializer(javaType, xmlType, typeDesc);
    }
}
