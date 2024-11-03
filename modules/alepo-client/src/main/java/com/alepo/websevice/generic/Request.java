package com.alepo.websevice.generic;

/**
 * Represents a serializable request object in the system. This class encapsulates all the
 * necessary data for a request, including key parameters, session information, and
 * security data. It implements Serializable to allow the request object to be serialized
 * for network transmission or storage.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class Request implements java.io.Serializable
{

    private com.alepo.websevice.generic.KeyParam[] keyParam;
    private java.lang.String salt;
    private java.lang.String sessionId;
    private java.lang.String subSystemId;
    private java.lang.String subSystemPassword;


    /**
     * Default constructor for creating an instance of Request. This constructor
     * initializes a new Request object with default values.
     *
     * @AIGeneratedComment.
     */
    public Request()
    {
    }


    /**
     * Constructs a new Request object with the specified key parameters, salt, session
     * ID, subsystem ID, and subsystem password. This constructor initializes the request
     * with all the necessary data required for processing.
     *
     * @param keyParam An array of KeyParam objects for the request.
     * @param salt The cryptographic salt for the request.
     * @param sessionId The session ID for the request context.
     * @param subSystemId The identifier for the subsystem initiating the request.
     * @param subSystemPassword The password for the subsystem.
     *
     * @AIGeneratedComment.
     */
    public Request(com.alepo.websevice.generic.KeyParam[] keyParam, java.lang.String salt, java.lang.String sessionId, java.lang.String subSystemId,
            java.lang.String subSystemPassword)
    {
        this.keyParam = keyParam;
        this.salt = salt;
        this.sessionId = sessionId;
        this.subSystemId = subSystemId;
        this.subSystemPassword = subSystemPassword;
    }


    /**
     * Retrieves the array of key parameters associated with the request. These parameters
     * include key-value pairs necessary for the processing of the request.
     *
     * @return An array of KeyParam objects representing the key parameters.
     *
     * @AIGeneratedComment.
     */
    public com.alepo.websevice.generic.KeyParam[] getKeyParam()
    {
        return keyParam;
    }


    /**
     * Sets the array of key parameters for the request. These parameters are used to
     * convey key-value pairs that are essential for request processing.
     *
     * @param keyParam An array of KeyParam objects representing the key parameters for
     *            the request.
     *
     * @AIGeneratedComment.
     */
    public void setKeyParam(com.alepo.websevice.generic.KeyParam[] keyParam)
    {
        this.keyParam = keyParam;
    }


    /**
     * Retrieves the salt value used in cryptographic operations for the current request.
     * This value is essential for maintaining data integrity and security through hashing
     * or encryption.
     *
     * @return The cryptographic salt as a string.
     *
     * @AIGeneratedComment.
     */
    public java.lang.String getSalt()
    {
        return salt;
    }


    /**
     * Sets the salt value for the request, which is used in cryptographic operations.
     * This value is typically used for hashing or encryption to ensure data integrity and
     * security.
     *
     * @param salt The cryptographic salt as a string.
     *
     * @AIGeneratedComment.
     */
    public void setSalt(java.lang.String salt)
    {
        this.salt = salt;
    }


    /**
     * Retrieves the session ID associated with the current request. This ID is used to
     * identify the session in the context of the request processing.
     *
     * @return The session ID as a string.
     *
     * @AIGeneratedComment.
     */
    public java.lang.String getSessionId()
    {
        return sessionId;
    }


    /**
     * Sets the session ID for the current request context. This ID is used to track the
     * session in which the request is being processed.
     *
     * @param sessionId The unique identifier for the session.
     *
     * @AIGeneratedComment.
     */
    public void setSessionId(java.lang.String sessionId)
    {
        this.sessionId = sessionId;
    }


    /**
     * Retrieves the identifier of the subsystem associated with this Request instance.
     * The subsystem ID is used to uniquely identify the subsystem within the system.
     *
     * @return The identifier of the subsystem.
     *
     * @AIGeneratedComment.
     */
    public java.lang.String getSubSystemId()
    {
        return subSystemId;
    }


    /**
     * Assigns an identifier to the subsystem associated with this Request instance. The
     * subsystem ID is used to uniquely identify the subsystem within the system.
     *
     * @param subSystemId The identifier to set for the subsystem.
     *
     * @AIGeneratedComment.
     */
    public void setSubSystemId(java.lang.String subSystemId)
    {
        this.subSystemId = subSystemId;
    }


    /**
     * Retrieves the password of the subsystem associated with this Request instance. The
     * password is required for subsystem authentication and secure operation.
     *
     * @return The password of the subsystem.
     *
     * @AIGeneratedComment.
     */
    public java.lang.String getSubSystemPassword()
    {
        return subSystemPassword;
    }


    /**
     * Sets the password for the subsystem associated with this Request instance. The
     * password is used to authenticate the subsystem to ensure secure communication and
     * operation.
     *
     * @param subSystemPassword The password to set for the subsystem.
     *
     * @AIGeneratedComment.
     */
    public void setSubSystemPassword(java.lang.String subSystemPassword)
    {
        this.subSystemPassword = subSystemPassword;
    }

    private java.lang.Object __equalsCalc = null;


    /**
     * Compares the current instance with another object for equality. This method is
     * synchronized to prevent multiple threads from accessing the object's state
     * simultaneously which could lead to inconsistent equality results. Two instances of
     * the Request class are considered equal if they have the same state.
     *
     * @param obj The object to compare with the current instance.
     * @return true if the specified object is equal to the current instance; false
     *         otherwise.
     *
     * @AIGeneratedComment.
     */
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
                        || (this.keyParam != null && java.util.Arrays.equals(this.keyParam, other.getKeyParam())))
                && ((this.salt == null && other.getSalt() == null) || (this.salt != null && this.salt.equals(other.getSalt())))
                && ((this.sessionId == null && other.getSessionId() == null)
                        || (this.sessionId != null && this.sessionId.equals(other.getSessionId())))
                && ((this.subSystemId == null && other.getSubSystemId() == null)
                        || (this.subSystemId != null && this.subSystemId.equals(other.getSubSystemId())))
                && ((this.subSystemPassword == null && other.getSubSystemPassword() == null)
                        || (this.subSystemPassword != null && this.subSystemPassword.equals(other.getSubSystemPassword())));
        __equalsCalc = null;
        return equals;
    }

    private boolean __hashCodeCalc = false;


    /**
     * Computes a hash code for the current instance of the Request class. This method is
     * synchronized to prevent multiple threads from computing the hash code
     * simultaneously which could lead to inconsistent results. The hash code is used to
     * determine the bucket in a hash table and should be generated based on the object's
     * state.
     *
     * @return The computed hash code of the current object instance.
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

    /**
     * A static TypeDesc object that holds the schema type information for the Request
     * class. This descriptor is initialized with the Request class and is used by the
     * serialization and deserialization processes to convert instances of Request to and
     * from XML.
     *
     * @AIGeneratedComment.
     */
    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc = new org.apache.axis.description.TypeDesc(Request.class, true);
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
     * Provides access to the TypeDesc object that describes the schema type information
     * of the Request class. The TypeDesc object contains metadata about the class
     * structure and is used for serialization and deserialization of the class instances
     * to and from XML.
     *
     * @return The TypeDesc instance containing the schema type information of the Request
     *         class.
     *
     * @AIGeneratedComment.
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc()
    {
        return typeDesc;
    }


    /**
     * Retrieves a serializer for the specified mechanism type, Java type, and XML type.
     * This method is used for dynamic retrieval of serializer instances which are
     * responsible for converting Java objects into XML data based on the specified XML
     * schema type.
     *
     * @param mechType The serialization mechanism type.
     * @param javaType The Java class from which the XML data will be serialized.
     * @param xmlType The QName of the XML schema type.
     * @return An instance of Serializer that can be used to serialize Java objects into
     *         XML data.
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
     * This method is used for dynamic retrieval of deserializer instances which are
     * responsible for converting XML data into Java objects based on the specified XML
     * schema type.
     *
     * @param mechType The deserialization mechanism type.
     * @param javaType The Java class to which the XML data will be deserialized.
     * @param xmlType The QName of the XML schema type.
     * @return An instance of Deserializer that can be used to deserialize XML data into
     *         the specified Java type.
     *
     * @AIGeneratedComment.
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(java.lang.String mechType, java.lang.Class javaType,
            javax.xml.namespace.QName xmlType)
    {
        return new org.apache.axis.encoding.ser.BeanDeserializer(javaType, xmlType, typeDesc);
    }
}
