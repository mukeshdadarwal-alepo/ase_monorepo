package com.alepo.se.administrator.custom.exception;

import com.alepo.se.administrator.specs.DelegateResponseIntf;


public class AlepoRollBackException extends RuntimeException implements AlepoException
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private String errorKey = "";
    private String[] args = null;
    /** The error code. */
    private Long errorCode;
    /** The error message. */
    private String errorMessage;


    public AlepoRollBackException(String errorKey, Throwable th, String... arg)
    {
        super("errorKey: " + errorKey, th);
        this.args = new String[arg.length];
        this.args = arg;
        this.errorKey = errorKey;
    }


    public AlepoRollBackException(String errorKey, String... arg)
    {
        this.args = new String[arg.length];
        this.args = arg;
        this.errorKey = errorKey;
    }


    public AlepoRollBackException(DelegateResponseIntf oldResponse)
    {
        this.errorCode = oldResponse.getStatusCode();
        this.errorMessage = oldResponse.getStatusMessage();
        this.errorKey = oldResponse.getStatusKey();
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


    public String[] getArgs()
    {
        return args;
    }


    public void setArgs(String[] args)
    {
        this.args = args;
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