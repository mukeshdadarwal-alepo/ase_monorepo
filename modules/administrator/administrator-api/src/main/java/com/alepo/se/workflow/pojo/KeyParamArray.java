package com.alepo.se.workflow.pojo;

/**
 * The KeyParamArray class represents a serializable array of KeyParam objects. It is
 * designed to hold a collection of parameters that can be used across various parts of
 * the system where a serializable form of parameter collection is required.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class KeyParamArray implements java.io.Serializable
{

    private com.alepo.se.workflow.pojo.KeyParam[] keyParam;


    /**
     * Constructs a new, empty KeyParamArray instance. This default constructor
     * initializes the KeyParamArray with no KeyParams.
     *
     * @AIGeneratedComment.
     */
    public KeyParamArray()
    {
    }


    /**
     * Constructs a new KeyParamArray instance with the specified array of KeyParam
     * objects. This constructor initializes the KeyParamArray with a predefined set of
     * KeyParams.
     *
     * @param keyParam the array of KeyParam objects to initialize the KeyParamArray.
     *
     * @AIGeneratedComment.
     */
    public KeyParamArray(com.alepo.se.workflow.pojo.KeyParam[] keyParam)
    {
        this.keyParam = keyParam;
    }


    /**
     * Retrieves the array of KeyParam objects from this KeyParamArray instance. This
     * method provides access to the internal array of KeyParams.
     *
     * @return the array of KeyParam objects contained in this KeyParamArray.
     *
     * @AIGeneratedComment.
     */
    public com.alepo.se.workflow.pojo.KeyParam[] getKeyParam()
    {
        return keyParam;
    }


    /**
     * Sets the array of KeyParam objects for this KeyParamArray instance. This method
     * allows updating the internal array of KeyParams.
     *
     * @param keyParam the array of KeyParam objects to set.
     *
     * @AIGeneratedComment.
     */
    public void setKeyParam(com.alepo.se.workflow.pojo.KeyParam[] keyParam)
    {
        this.keyParam = keyParam;
    }

    private java.lang.Object __equalsCalc = null;


    /**
     * Compares this KeyParamArray instance with the specified object for equality. The
     * method is synchronized to avoid inconsistent behavior in a multi-threaded scenario.
     * It checks if the provided object is an instance of KeyParamArray and then compares
     * the internal data structures for equality.
     *
     * @param obj the object to be compared with this KeyParamArray instance.
     * @return true if the specified object is equal to this KeyParamArray, false
     *         otherwise.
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
     * Calculates and returns the hash code for the KeyParamArray object. This method is
     * synchronized to make it thread-safe, ensuring that the hash code computation is
     * consistent even in a multi-threaded environment.
     *
     * @return the computed hash code of the KeyParamArray object.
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
}
