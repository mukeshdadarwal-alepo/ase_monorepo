/**
 * 
 */
package com.alepo.se.workflow.helper;

import java.util.ArrayList;
import java.util.List;


/**
 * @author kailas.chougule
 *
 */
public class OperationLimitVO
{

    /** The limit per day. */
    private int limitPerDay = 0;
    /** The limit per week. */
    private int limitPerWeek = 0;
    /** The limit per month. */
    private int limitPerMonth = 0;
    /** The limit per year. */
    private int limitPerYear = 0;
    /** The Non Zero value List */
    private List<String> nonZeroList = new ArrayList<String>();


    /**
     * 
     */
    public OperationLimitVO()
    {
        super();
    }


    /**
     * @param limitPerDay
     * @param limitPerWeek
     * @param limitPerMonth
     */
    public OperationLimitVO(int limitPerDay, int limitPerWeek, int limitPerMonth)
    {
        super();
        this.limitPerDay = limitPerDay;
        this.limitPerWeek = limitPerWeek;
        this.limitPerMonth = limitPerMonth;
    }


    /**
     * @param limitPerDay
     * @param limitPerWeek
     * @param limitPerMonth
     * @param limitPerYear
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
     * @return the limitPerDay
     */
    public int getLimitPerDay()
    {
        return limitPerDay;
    }


    /**
     * @param limitPerDay the limitPerDay to set
     */
    public void setLimitPerDay(int limitPerDay)
    {
        this.limitPerDay = limitPerDay;
    }


    /**
     * @return the limitPerWeek
     */
    public int getLimitPerWeek()
    {
        return limitPerWeek;
    }


    /**
     * @param limitPerWeek the limitPerWeek to set
     */
    public void setLimitPerWeek(int limitPerWeek)
    {
        this.limitPerWeek = limitPerWeek;
    }


    /**
     * @return the limitPerMonth
     */
    public int getLimitPerMonth()
    {
        return limitPerMonth;
    }


    /**
     * @param limitPerMonth the limitPerMonth to set
     */
    public void setLimitPerMonth(int limitPerMonth)
    {
        this.limitPerMonth = limitPerMonth;
    }


    /**
     * @return the limitPerYear
     */
    public int getLimitPerYear()
    {
        return limitPerYear;
    }


    /**
     * @param limitPerYear the limitPerYear to set
     */
    public void setLimitPerYear(int limitPerYear)
    {
        this.limitPerYear = limitPerYear;
    }


    /**
     * @return the nonZeroList
     */
    public List<String> getNonZeroList()
    {
        return nonZeroList;
    }


    /**
     * @param nonZeroList the nonZeroList to set
     */
    public void setNonZeroList(List<String> nonZeroList)
    {
        this.nonZeroList = nonZeroList;
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString()
    {
        return "OperationLimitVO [limitPerDay=" + limitPerDay + ", limitPerWeek=" + limitPerWeek + ", limitPerMonth=" + limitPerMonth
                + ", limitPerYear=" + limitPerYear + "]";
    }
}
