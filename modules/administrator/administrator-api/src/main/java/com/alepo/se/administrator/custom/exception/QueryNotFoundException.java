/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.custom.exception;

// TODO: Auto-generated Javadoc
/**
 * The Class QueryNotFoundException.
 */
public class QueryNotFoundException extends Exception
{

    /** The _error code. */
    private Integer _errorCode;
    
    /** The _error message. */
    private String _errorMessage;
    
    /** The _parameters. */
    private String _parameters;


    /**
     * Instantiates a new query not found exception.
     *
     * @param errorCode the error code
     * @param errorMessage the error message
     * @param th the th
     */
    public QueryNotFoundException(Integer errorCode, String errorMessage, Throwable th)
    {
        super("errorCode: " + errorCode + ", errorMessage: " + errorMessage, th);
        _errorCode = errorCode;
        _errorMessage = errorMessage;
    }


    /**
     * Instantiates a new query not found exception.
     *
     * @param errorCode the error code
     * @param errorMessage the error message
     */
    public QueryNotFoundException(Integer errorCode, String errorMessage)
    {
        super("errorCode: " + errorCode + ", errorMessage: " + errorMessage);
        _errorCode = errorCode;
        _errorMessage = errorMessage;
    }


    /**
     * Gets the _error code.
     *
     * @return the _error code
     */
    public Integer get_errorCode()
    {
        return _errorCode;
    }


    /**
     * Sets the _error code.
     *
     * @param _errorCode the new _error code
     */
    public void set_errorCode(Integer _errorCode)
    {
        this._errorCode = _errorCode;
    }


    /**
     * Gets the _error message.
     *
     * @return the _error message
     */
    public String get_errorMessage()
    {
        return _errorMessage;
    }


    /**
     * Sets the _error message.
     *
     * @param _errorMessage the new _error message
     */
    public void set_errorMessage(String _errorMessage)
    {
        this._errorMessage = _errorMessage;
    }


    /**
     * Gets the _parameters.
     *
     * @return the _parameters
     */
    public String get_parameters()
    {
        return _parameters;
    }


    /**
     * Sets the _parameters.
     *
     * @param _parameters the new _parameters
     */
    public void set_parameters(String _parameters)
    {
        this._parameters = _parameters;
    }
}
