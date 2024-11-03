package com.alepo.se.workflow.pojo;

/**
 * The KeyParam class represents a key-value pair for parameters. It implements
 * Serializable interface to allow KeyParam objects to be serialized. This class provides
 * methods to set and get the key and value, as well as methods for object comparison and
 * hash code generation.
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
     * Constructs a new KeyParam object with default values. This default constructor
     * initializes the key and value to null. It is used to create a KeyParam object
     * before setting its properties.
     *
     * @AIGeneratedComment.
     */
    public KeyParam()
    {
    }


    /**
     * Constructs a new KeyParam object with the specified key and value. This constructor
     * initializes the KeyParam with a key-value pair.
     *
     * @param key The key to initialize this KeyParam object with.
     * @param value The value to be associated with the key.
     *
     * @AIGeneratedComment.
     */
    public KeyParam(java.lang.String key, java.lang.String value)
    {
        this.key = key;
        this.value = value;
    }


    /**
     * Retrieves the key associated with this KeyParam object. This method provides access
     * to the key property.
     *
     * @return The current key held within this KeyParam object.
     *
     * @AIGeneratedComment.
     */
    public java.lang.String getKey()
    {
        return key;
    }


    /**
     * Sets the key of this KeyParam object to the specified string. This method allows
     * changing the key that this object represents.
     *
     * @param key The string to set as the key for this KeyParam object.
     *
     * @AIGeneratedComment.
     */
    public void setKey(java.lang.String key)
    {
        this.key = key;
    }


    /**
     * Retrieves the value associated with this KeyParam object. This method provides
     * access to the value property.
     *
     * @return The current value held within this KeyParam object.
     *
     * @AIGeneratedComment.
     */
    public java.lang.String getValue()
    {
        return value;
    }


    /**
     * Sets the value of this KeyParam object to the specified string. This method allows
     * modifying the value associated with the key.
     *
     * @param value The string to set as the value for this KeyParam object.
     *
     * @AIGeneratedComment.
     */
    public void setValue(java.lang.String value)
    {
        this.value = value;
    }

    private java.lang.Object __equalsCalc = null;


    /**
     * Compares this KeyParam object with the specified object for equality. This method
     * is synchronized to ensure thread safety during the comparison. The comparison takes
     * into account the key and value properties.
     *
     * @param obj The object to be compared with this KeyParam object.
     * @return true if the specified object is equal to this KeyParam object; false
     *         otherwise.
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
     * Calculates and returns the hash code for this KeyParam object. This method is
     * synchronized to make it thread-safe as it might be accessed by multiple threads.
     * The hash code is computed based on the key and value properties of the KeyParam
     * object.
     *
     * @return The hash code of this KeyParam object.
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
}
