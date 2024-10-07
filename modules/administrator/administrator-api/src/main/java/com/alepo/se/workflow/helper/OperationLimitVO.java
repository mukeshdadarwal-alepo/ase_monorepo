package com.alepo.se.workflow.helper;

import java.util.ArrayList;
import java.util.List;


/**
 * The OperationLimitVO class represents the operation limits for a given entity.
 *
 * This class encapsulates the limits on the number of operations that can be performed
 * over different time periods (daily, weekly, monthly, yearly). It provides constructors
 * to initialize these values and methods to retrieve them.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class OperationLimitVO
{

    private int limitPerDay = 0;
    private int limitPerWeek = 0;
    private int limitPerMonth = 0;
    private int limitPerYear = 0;
    /**
     * A list to store non-zero operation limit values as strings. This list is used to
     * keep track of which operation limits have been set to non-zero values.
     *
     * @AIGeneratedComment.
     */
    private List<String> nonZeroList = new ArrayList<String>();


    /**
     * Default constructor for OperationLimitVO. Initializes a new instance with default
     * values for operation limits. Typically, further initialization is required.
     *
     * @AIGeneratedComment.
     */
    public OperationLimitVO()
    {
        super();
    }


    /**
     * Constructs an OperationLimitVO with limits for daily, weekly, and monthly
     * operations. This constructor initializes the operation limits with the provided
     * values, excluding the yearly limit.
     *
     * @param limitPerDay The maximum number of operations allowed per day.
     * @param limitPerWeek The maximum number of operations allowed per week.
     * @param limitPerMonth The maximum number of operations allowed per month.
     *
     * @AIGeneratedComment.
     */
    public OperationLimitVO(int limitPerDay, int limitPerWeek, int limitPerMonth)
    {
        super();
        this.limitPerDay = limitPerDay;
        this.limitPerWeek = limitPerWeek;
        this.limitPerMonth = limitPerMonth;
    }


    /**
     * Constructs an OperationLimitVO with limits for daily, weekly, monthly, and yearly
     * operations. This constructor initializes the operation limits with the provided
     * values for each time period.
     *
     * @param limitPerDay The maximum number of operations allowed per day.
     * @param limitPerWeek The maximum number of operations allowed per week.
     * @param limitPerMonth The maximum number of operations allowed per month.
     * @param limitPerYear The maximum number of operations allowed per year.
     *
     * @AIGeneratedComment.
     */
    public OperationLimitVO(int limitPerDay, int limitPerWeek, int limitPerMonth, int limitPerYear)
    {
        super();
        this.limitPerDay = limitPerDay;
        this.limitPerWeek = limitPerWeek;
        this.limitPerMonth = limitPerMonth;
        this.limitPerYear = limitPerYear;
    }


    /**
     * Retrieves the daily operation limit. This method returns the maximum number of
     * operations that can be performed in a single day.
     *
     * @return The daily operation limit as an integer.
     *
     * @AIGeneratedComment.
     */
    public int getLimitPerDay()
    {
        return limitPerDay;
    }


    /**
     * Sets the daily limit for a particular metric or resource. This daily cap is
     * utilized to regulate daily operations and prevent overuse within a 24-hour period.
     * 
     * @param limitPerDay The maximum allowable amount for the day.
     *
     * @AIGeneratedComment.
     */
    public void setLimitPerDay(int limitPerDay)
    {
        this.limitPerDay = limitPerDay;
    }


    /**
     * Fetches the currently set weekly limit for a metric or resource. This limit is used
     * to guide operational decisions and maintain adherence to weekly constraints.
     * 
     * @return The weekly limit currently in effect.
     *
     * @AIGeneratedComment.
     */
    public int getLimitPerWeek()
    {
        return limitPerWeek;
    }


    /**
     * Configures the weekly limit for a specified metric or resource. This setting is
     * important for managing short-term usage and ensuring weekly quotas are not
     * exceeded.
     * 
     * @param limitPerWeek The limit to be enforced on a weekly basis.
     *
     * @AIGeneratedComment.
     */
    public void setLimitPerWeek(int limitPerWeek)
    {
        this.limitPerWeek = limitPerWeek;
    }


    /**
     * Obtains the set monthly limit for a metric or resource. This value is crucial for
     * monitoring and enforcing monthly usage caps.
     * 
     * @return The monthly limit that has been established.
     *
     * @AIGeneratedComment.
     */
    public int getLimitPerMonth()
    {
        return limitPerMonth;
    }


    /**
     * Assigns the monthly limit for a certain metric or resource. This value is typically
     * used to control usage or access within a monthly period.
     * 
     * @param limitPerMonth The monthly limit to set.
     *
     * @AIGeneratedComment.
     */
    public void setLimitPerMonth(int limitPerMonth)
    {
        this.limitPerMonth = limitPerMonth;
    }


    /**
     * Retrieves the currently set annual limit for a metric or resource. This limit is
     * checked against during processing to ensure compliance with defined thresholds.
     * 
     * @return The set annual limit.
     *
     * @AIGeneratedComment.
     */
    public int getLimitPerYear()
    {
        return limitPerYear;
    }


    /**
     * Sets the annual limit for a particular metric or resource. This value is used to
     * enforce caps or thresholds on a yearly basis.
     * 
     * @param limitPerYear The maximum allowable limit for the year.
     *
     * @AIGeneratedComment.
     */
    public void setLimitPerYear(int limitPerYear)
    {
        this.limitPerYear = limitPerYear;
    }


    /**
     * Retrieves the list of strings that are set to represent non-zero values. This list
     * can be used for validation or other business logic that requires a collection of
     * non-zero elements.
     * 
     * @return The list of non-zero representation strings.
     *
     * @AIGeneratedComment.
     */
    public List<String> getNonZeroList()
    {
        return nonZeroList;
    }


    /**
     * Sets the list of strings where each element is expected to represent a non-zero
     * value. This list is used to validate elements and ensure they meet certain criteria
     * before processing.
     * 
     * @param nonZeroList The list of strings to be set, with the expectation that none of
     *            the strings represent a zero value.
     *
     * @AIGeneratedComment.
     */
    public void setNonZeroList(List<String> nonZeroList)
    {
        this.nonZeroList = nonZeroList;
    }


    /**
     * Generates a string representation of the current state of the object. This
     * typically includes the values of its properties for easier debugging and logging
     * purposes.
     * 
     * @return A string that textually represents the object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "OperationLimitVO [limitPerDay=" + limitPerDay + ", limitPerWeek=" + limitPerWeek + ", limitPerMonth=" + limitPerMonth
                + ", limitPerYear=" + limitPerYear + "]";
    }
}
