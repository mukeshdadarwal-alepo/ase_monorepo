package com.alepo.se.administrator.utils;

/**
 * The Result class is a container for capturing the state of an object at two distinct
 * points: the original state and the current state after modifications. It is typically
 * used to track changes or to perform comparisons between the two states.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class Result
{

    private final Object originalValue_;
    private final Object currentValue_;


    /**
     * Constructs a new Result object with specified original and current values. This is
     * used to represent the state of an object before and after certain operations.
     *
     * @param originalValue The initial value before any changes.
     * @param currentValue The value after changes have been applied.
     *
     * @AIGeneratedComment.
     */
    public Result(Object originalValue, Object currentValue)
    {
        super();
        this.originalValue_ = originalValue;
        this.currentValue_ = currentValue;
    }


    /**
     * Retrieves the original value stored in this Result object. This value is the
     * initial state before any modifications.
     *
     * @return The original value held within the Result object.
     *
     * @AIGeneratedComment.
     */
    public Object getOriginalValue()
    {
        return originalValue_;
    }


    /**
     * Retrieves the current value stored in this Result object. This value is expected to
     * be the updated state, after any modifications have been applied.
     *
     * @return The current value held within the Result object.
     *
     * @AIGeneratedComment.
     */
    public Object getCurrentValue()
    {
        return currentValue_;
    }


    /**
     * Converts the state of this Result object into a human-readable string
     * representation. This typically includes the string representation of both original
     * and current value.
     *
     * @return A string representation of the Result object's state.
     *
     * @AIGeneratedComment.
     */
    public String toString()
    {
        return "[Database Value=" + originalValue_ + ", Object Value=" + currentValue_ + "]";
    }
}
