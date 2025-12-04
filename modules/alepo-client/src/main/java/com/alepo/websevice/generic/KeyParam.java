package com.alepo.websevice.generic;

/**
 * The KeyParam class, represents a simple key-value pair.
 *
 * This class provides a basic structure for storing and transporting a single pair of
 * related data elements, where one is identified as the 'key' and the other as its
 * 'value'. It implements Serializable interface to allow key-value pairs to be easily
 * persisted and transferred.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class KeyParam implements java.io.Serializable
{

    private java.lang.String key;
    private java.lang.String value;


    /**
     * Default constructor for KeyParam class. This constructor creates a KeyParam object
     * without setting the key and value. It is useful when the key and value will be set
     * using setter methods at a later point.
     *
     * @AIGeneratedComment.
     */
    public KeyParam()
    {
    }


    /**
     * Constructs a new KeyParam with the specified key and value. This constructor is
     * typically used to create a key-value pair for data transmission or storage.
     *
     * @param key The key of the key-value pair.
     * @param value The value associated with the key.
     *
     * @AIGeneratedComment.
     */
    public KeyParam(java.lang.String key, java.lang.String value)
    {
        this.key = key;
        this.value = value;
    }


    /**
     * Retrieves the key associated with this KeyParam object. This method is used to
     * access the key for various purposes such as data lookup, configuration management,
     * or as a part of a larger data processing operation.
     *
     * @return The string key of the KeyParam object.
     *
     * @AIGeneratedComment.
     */
    public java.lang.String getKey()
    {
        return key;
    }


    /**
     * Sets the key of this KeyParam object. This method allows the key associated with
     * the KeyParam to be changed or initialized. It is typically used during object
     * creation or when altering the key for a particular use case.
     *
     * @param key The new key to be set for the KeyParam object.
     *
     * @AIGeneratedComment.
     */
    public void setKey(java.lang.String key)
    {
        this.key = key;
    }


    /**
     * Retrieves the value associated with this KeyParam object. This method is used to
     * obtain the current value stored in the KeyParam. It can be utilized wherever the
     * value needs to be accessed, such as in configuration retrieval or data processing.
     *
     * @return The string value stored in the KeyParam object.
     *
     * @AIGeneratedComment.
     */
    public java.lang.String getValue()
    {
        return value;
    }


    /**
     * Sets the value of this KeyParam object. This method allows the modification of the
     * value associated with the key of this KeyParam. It may be used to update the value
     * in scenarios such as configuration changes or data updates.
     *
     * @param value The new value to be set for the KeyParam object.
     *
     * @AIGeneratedComment.
     */
    public void setValue(java.lang.String value)
    {
        this.value = value;
    }

    private java.lang.Object __equalsCalc = null;


    /**
     * Compares this KeyParam object with another object for equality. This method is
     * synchronized to ensure thread-safety when checking for equality in a multithreaded
     * context. It checks whether the provided object is of the same class and has the
     * same key and value.
     *
     * @param obj The object to be compared with this KeyParam object for equality.
     * @return A boolean indicating whether the provided object is equal to this KeyParam
     *         object.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Computes a hash code for the current KeyParam object. This implementation is
     * synchronized to prevent concurrent modification issues in a multithreaded
     * environment. The hash code is primarily used in hash tables, such as those used in
     * Java Collections Framework.
     *
     * @return An integer representing the hash code value for the current object.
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

    /**
     * Static field that holds the TypeDesc object for the KeyParam class. This object is
     * initialized with metadata information that is used by the Axis serialization and
     * deserialization mechanisms.
     *
     * @AIGeneratedComment.
     */
    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc = new org.apache.axis.description.TypeDesc(KeyParam.class, true);
    static
    {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://model.ase.product.alepo.com", "KeyParam"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("key");
        elemField.setXmlName(new javax.xml.namespace.QName("", "key"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.xmlsoap.org/soap/encoding/", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("value");
        elemField.setXmlName(new javax.xml.namespace.QName("", "value"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.xmlsoap.org/soap/encoding/", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
    }


    /**
     * Provides access to the TypeDesc object that stores metadata about the KeyParam
     * class. This metadata includes information about XML schema mappings, serialized
     * fields, and other class-level data used in serialization and deserialization
     * processes.
     *
     * @return The TypeDesc object containing metadata about the KeyParam class.
     *
     * @AIGeneratedComment.
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc()
    {
        return typeDesc;
    }


    /**
     * Retrieves a serializer for the specified mechanism type, Java type, and XML type.
     * This method is commonly used to serialize Java objects into their XML
     * representation for SOAP message construction.
     *
     * @param mechType The mechanism type of the serialization (e.g., 'SOAP-ENC').
     * @param javaType The Java class of the objects to be serialized.
     * @param xmlType The QName representing the XML schema type that the serializer will
     *            handle.
     * @return An instance of Serializer that can be used to serialize Java objects into
     *         XML.
     *
     * @AIGeneratedComment.
     */
    public static org.apache.axis.encoding.Serializer getSerializer(java.lang.String mechType, java.lang.Class javaType,
            javax.xml.namespace.QName xmlType)
    {
        return new org.apache.axis.encoding.ser.BeanSerializer(javaType, xmlType, typeDesc);
    }


    /**
     * Retrieves a deserializer for the specified mechanism type, Java type, and XML type.
     * This method is typically used in the context of SOAP message processing to
     * deserialize complex types from their XML representation into Java objects.
     *
     * @param mechType The mechanism type of the deserialization (e.g., 'SOAP-ENC').
     * @param javaType The Java class that the deserializer should produce.
     * @param xmlType The QName representing the XML schema type that the deserializer
     *            will handle.
     * @return An instance of Deserializer that can be used to deserialize the specified
     *         XML type into a Java object.
     *
     * @AIGeneratedComment.
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(java.lang.String mechType, java.lang.Class javaType,
            javax.xml.namespace.QName xmlType)
    {
        return new org.apache.axis.encoding.ser.BeanDeserializer(javaType, xmlType, typeDesc);
    }
}
