package com.alepo.se.administrator.custom.exception;

public class ErrorCodeProcessorException extends Exception implements AlepoException
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private Long _errorCode;
    private String _errorMessage;


    public ErrorCodeProcessorException()
    {
    }


    public ErrorCodeProcessorException(long ec, String em)
    {
        _errorCode = ec;
        setErrorMessage(em);
    }


    public Long getErrorCode()
    {
        return this._errorCode;
    }


    public void setErrorCode(Long errorCode)
    {
        this._errorCode = errorCode;
    }


    public void setErrorMessage(String _errorMessage)
    {
        this._errorMessage = _errorMessage;
    }


    public String getErrorMessage()
    {
        return _errorMessage;
    }


    @Override
    public String getErrorKey()
    {
        // TODO Auto-generated method stub
        return null;
    }


    @Override
    public String[] getArgs()
    {
        // TODO Auto-generated method stub
        return null;
    }
}