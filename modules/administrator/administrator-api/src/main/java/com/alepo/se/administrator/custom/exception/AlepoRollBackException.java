package com.alepo.se.administrator.custom.exception;

import com.alepo.se.administrator.specs.DelegateResponseIntf;

public class AlepoRollBackException extends Exception implements AlepoException
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private String errorKey = "";
    private String[] arg = null;
    /** The error code. */
    private Long errorCode;
    /** The error message. */
    private String errorMessage;


    public AlepoRollBackException(String errorKey, Throwable th, String... arg)
    {
        super("errorKey: " + errorKey, th);
        this.arg = new String[arg.length];
        this.arg = arg;
        this.errorKey = errorKey;
    }


    public AlepoRollBackException(String errorKey, String... arg)
    {
        this.arg = new String[arg.length];
        this.arg = arg;
        this.errorKey = errorKey;
    }


    public AlepoRollBackException(DelegateResponseIntf oldResponse)
    {
        this.errorCode = oldResponse.getStatusCode();
        this.errorMessage = oldResponse.getStatusMessage();
    }


    @Override
    public String getErrorKey()
    {
        return this.errorKey;
    }


    public void setErrorKey(String errorKey)
    {
        this.errorKey = errorKey;
    }


    public String[] getArg()
    {
        return arg;
    }


    public void setArg(String[] arg)
    {
        this.arg = arg;
    }


    @Override
    public Long getErrorCode()
    {
        return this.errorCode;
    }


    @Override
    public String getErrorMessage()
    {
        return this.errorMessage;
    }
}