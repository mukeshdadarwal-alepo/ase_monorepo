package com.alepo.se.administrator.utils;

public class Result
{

    /** The original value_. */
    private final Object originalValue_;
    /** The current value_. */
    private final Object currentValue_;


    /**
     * Instantiates a new result.
     * 
     * @param originalValue the original value
     * @param currentValue the current value
     */
    public Result(Object originalValue, Object currentValue)
    {
        super();
        this.originalValue_ = originalValue;
        this.currentValue_ = currentValue;
    }


    /**
     * Returns the original value.
     * 
     * @return the original value
     */
    public Object getOriginalValue()
    {
        return originalValue_;
    }


    /**
     * Returns the current value.
     * 
     * @return the current value
     */
    public Object getCurrentValue()
    {
        return currentValue_;
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    public String toString()
    {
        return "[Database Value=" + originalValue_ + ", Object Value=" + currentValue_ + "]";
    }
}
