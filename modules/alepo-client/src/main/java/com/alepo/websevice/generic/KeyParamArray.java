package com.alepo.websevice.generic;

/**
 * The KeyParamArray class serves as a serializable container for key-parameter pairs. It
 * is designed to hold an array of keys and their corresponding parameters, allowing for
 * easy transmission over streams that require serialization, such as when sending objects
 * over a network or storing them in files. This class is particularly useful in scenarios
 * where key-value data needs to be bundled together and manipulated as a single
 * serializable entity.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class KeyParamArray implements java.io.Serializable
{

    private com.alepo.websevice.generic.KeyParam[] keyParam;


    /**
     * Constructs a new, empty KeyParamArray instance. This default constructor creates an
     * instance without any initial key parameters, allowing for subsequent addition of
     * key-value pairs.
     *
     * @AIGeneratedComment.
     */
    public KeyParamArray()
    {
    }


    /**
     * Constructs a new KeyParamArray instance with the specified array of KeyParam
     * objects. This constructor initializes the instance with key parameters that
     * represent key-value pairs.
     *
     * @param keyParam The array of KeyParam objects to initialize the instance with.
     *
     * @AIGeneratedComment.
     */
    public KeyParamArray(com.alepo.websevice.generic.KeyParam[] keyParam)
    {
        this.keyParam = keyParam;
    }


    /**
     * Retrieves the array of KeyParam objects associated with this instance. This method
     * provides access to the key parameters stored within this instance, typically for
     * the purpose of data retrieval or processing.
     *
     * @return An array of KeyParam objects that contain key-value pair data.
     *
     * @AIGeneratedComment.
     */
    public com.alepo.websevice.generic.KeyParam[] getKeyParam()
    {
        return keyParam;
    }


    /**
     * Sets the array of KeyParam objects for this instance. This method allows the
     * modification of the key parameters associated with this instance, effectively
     * updating the data structure that stores the key-value pairs.
     *
     * @param keyParam The array of KeyParam objects to set.
     *
     * @AIGeneratedComment.
     */
    public void setKeyParam(com.alepo.websevice.generic.KeyParam[] keyParam)
    {
        this.keyParam = keyParam;
    }

    private java.lang.Object __equalsCalc = null;


    /**
     * Compares this instance with the specified object for equality. The comparison is
     * performed in a synchronized manner to ensure thread safety during the comparison.
     *
     * @param obj The object to be compared with this instance.
     * @return true if the specified object is equal to this instance; false otherwise.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Computes and returns the hash code for this instance. The hash code is calculated
     * in a synchronized manner to ensure thread safety when the object is accessed by
     * multiple threads.
     *
     * @return The hash code of this instance.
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

    /**
     * Initializes a static TypeDesc object for the KeyParamArray class with default
     * settings. This static member holds schema information for the KeyParamArray class
     * used in serialization and deserialization processes.
     *
     * @AIGeneratedComment.
     */
    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc = new org.apache.axis.description.TypeDesc(KeyParamArray.class, true);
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
     * Provides access to the TypeDesc object that describes the schema for the associated
     * Java class. The TypeDesc object contains metadata about the class, such as XML
     * schema information, which is used by the serialization and deserialization
     * mechanisms.
     *
     * @return The TypeDesc object for the class that contains schema details.
     *
     * @AIGeneratedComment.
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc()
    {
        return typeDesc;
    }


    /**
     * Retrieves a serializer for the specified mechanism type, Java type, and XML type.
     * This method is utilized within SOAP to acquire a serializer capable of converting
     * Java objects to XML according to the specified XML schema definition.
     *
     * @param mechType The serialization mechanism type.
     * @param javaType The Java class that the serializer will convert to XML.
     * @param xmlType The QName of the XML schema type that the serializer will handle.
     * @return An instance of Serializer that can be used to serialize Java objects into
     *         XML content.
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
     * This method is used in the context of SOAP to obtain a deserializer that can
     * convert from XML to Java objects according to the specified XML schema definition.
     *
     * @param mechType The deserialization mechanism type.
     * @param javaType The Java class that the deserializer needs to produce.
     * @param xmlType The QName of the XML schema type that the deserializer will handle.
     * @return An instance of Deserializer that can be used to deserialize XML content
     *         into Java objects.
     *
     * @AIGeneratedComment.
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(java.lang.String mechType, java.lang.Class javaType,
            javax.xml.namespace.QName xmlType)
    {
        return new org.apache.axis.encoding.ser.BeanDeserializer(javaType, xmlType, typeDesc);
    }
}
