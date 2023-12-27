package com.alepo.report.birt.portlet;

import org.eclipse.birt.report.engine.api.IScalarParameterDefn;


public class ReportParameters
{

    private String sParameterName;
    private int iParameterType;
    private String sParameterValue;
    private String sDisplayType;
    private String scalarParamType;
    private boolean isRequired;


    public ReportParameters()
    {
        iParameterType = IScalarParameterDefn.TYPE_STRING;
        sParameterValue = "";
        sParameterName = "";
        sDisplayType = "TextBox";
        scalarParamType = "simple";
        isRequired = false;
    }


    public String getScalarParamType()
    {
        return scalarParamType;
    }


    public void setScalarParamType(String scalarParamType)
    {
        this.scalarParamType = scalarParamType;
    }


    public String GetParameterName()
    {
        return sParameterName;
    }


    public void SetParameterName(String psParameterName)
    {
        sParameterName = psParameterName;
    }


    public int GetParameterType()
    {
        return iParameterType;
    }


    public String GetDisplayType()
    {
        return sDisplayType;
    }


    public void SetParameterType(int piParameterType)
    {
        iParameterType = piParameterType;
    }


    public String GetParameterValue()
    {
        return sParameterValue;
    }


    public void SetParameterValue(String psParameterValue)
    {
        sParameterValue = psParameterValue;
    }


    public void SetDisplayType(String psDisplayType)
    {
        sDisplayType = psDisplayType;
    }


    public void setRequired(boolean isRequired)
    {
        this.isRequired = isRequired;
    }


    public boolean isRequired()
    {
        return isRequired;
    }


    /**
     * Sets the parameter type.
     * 
     * @param piParameterType the pi parameter type
     */
    public void setParameterType(int piParameterType)
    {
        this.iParameterType = piParameterType;
    }


    /**
     * Returns the parameter value.
     * 
     * @return the string
     */
    public String getParameterValue()
    {
        return this.sParameterValue;
    }


    /**
     * Sets the parameter value.
     * 
     * @param psParameterValue the ps parameter value
     */
    public void setParameterValue(String psParameterValue)
    {
        this.sParameterValue = psParameterValue;
    }


    /**
     * Sets the display type.
     * 
     * @param psDisplayType the ps display type
     */
    public void setDisplayType(String psDisplayType)
    {
        this.sDisplayType = psDisplayType;
    }


    /**
     * Returns the parameter name.
     * 
     * @return the string
     */
    public String getParameterName()
    {
        return this.sParameterName;
    }


    /**
     * Sets the parameter name.
     * 
     * @param psParameterName the ps parameter name
     */
    public void setParameterName(String psParameterName)
    {
        this.sParameterName = psParameterName;
    }


    /**
     * Returns the parameter type.
     * 
     * @return the int
     */
    public int getParameterType()
    {
        return this.iParameterType;
    }
}
