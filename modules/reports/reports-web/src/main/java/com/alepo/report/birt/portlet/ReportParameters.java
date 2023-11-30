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
}
