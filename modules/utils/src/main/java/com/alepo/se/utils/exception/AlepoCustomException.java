/*
 * Alepo Copyright
 */
package com.alepo.se.utils.exception;

import com.alepo.se.administrator.custom.exception.AlepoException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.utils.Status;
import com.alepo.se.utils.StatusCodeUtil;


// TODO: Auto-generated Javadoc
/**
 * The class AlepoCustomException extends exception and implements Alepo's custom exception.
 */
public class AlepoCustomException extends Exception implements AlepoException
{

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    /** The error code. */
    private Long errorCode;
    /** The error message. */
    private String errorMessage;
    /** The error key. */
    private String errorKey;
    /** The operation. */
    private String operation;
    /** The args. */
    private String[] args;


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.AlepoException#getErrorCode()
     */
    public Long getErrorCode()
    {
        return errorCode;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.AlepoException#getErrorMessage()
     */
    public String getErrorMessage()
    {
        return this.errorMessage;
    }


    /**
     * Instantiates a new Alepo custom exception based on operation and Alepo roll back exception.
     *
     * @param operation the operation
     * @param exception the exception
     */
    public AlepoCustomException(String operation, AlepoRollBackException exception)
    {
        Status status = StatusCodeUtil.getInstance().getStatusCodeAndMessage(operation, exception.getErrorKey(), exception.getArg());
        this.errorKey = exception.getErrorKey();
        this.errorCode = status.getStatusCode();
        this.setArgs(exception.getArg());
        this.errorMessage = status.getStatusMessage();
    }


    /**
     * Instantiates a new Alepo custom exception based on Alepo roll back exception.
     *
     * @param exception the exception
     */
    public AlepoCustomException(AlepoRollBackException exception)
    {
        this("", exception);
    }


    /**
     * Instantiates a new Alepo custom exception based on error key.
     * 
     * @param errorKey the error key
     */
    public AlepoCustomException(String errorKey)
    {
        this("", errorKey);
    }


    /**
     * Instantiates a new Alepo custom exception based on operation and error key.
     * 
     * @param operation the operation
     * @param errorKey the error key
     */
    public AlepoCustomException(String operation, String errorKey)
    {
        setAttributes(operation, errorKey, new String[0]);
    }


    /**
     * Instantiates a new Alepo custom exception based on operation, error key and multiple arguments.
     * 
     * @param operation the operation
     * @param errorKey the error key
     * @param args the args
     */
    public AlepoCustomException(String operation, String errorKey, String... args)
    {
        setAttributes(operation, errorKey, args);
    }


    /**
     * Instantiates a new Alepo custom exception based on operation, error key, throwable exception and multiple arguments.
     *
     * @param operation the operation
     * @param errorKey the error key
     * @param exception the exception
     * @param args the args
     */
    public AlepoCustomException(String operation, String errorKey, Throwable exception, String... args)
    {
        super(exception);
        setAttributes(operation, errorKey, args);
    }


    /**
     * Sets the attributes.
     *
     * @param operation the operation
     * @param errorKey the error key
     * @param args the args
     */
    private void setAttributes(String operation, String errorKey, String... args)
    {
        Status status = StatusCodeUtil.getInstance().getStatusCodeAndMessage(operation, errorKey, args);
        this.errorKey = errorKey;
        this.errorCode = status.getStatusCode();
        this.errorMessage = status.getStatusMessage();
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.AlepoException#getErrorKey()
     */
    public String getErrorKey()
    {
        return errorKey;
    }


    /**
     * Sets the error key based on operation, error key and multiple arguments.
     * 
     * @param operation the operation
     * @param errorKey the error key
     * @param args the args
     */
    public void setErrorKey(String operation, String errorKey, String... args)
    {
        this.setOperation(operation);
        this.errorKey = errorKey;
        this.setArgs(args);
    }


    /**
     * Sets the error key based on operation and error key.
     * 
     * @param operation the operation
     * @param errorKey the error key
     */
    public void setErrorKey(String operation, String errorKey)
    {
        setErrorKey(operation, errorKey, new String[0]);
    }


    /**
     * Sets the error key based on Alepo roll back exception, operation, error key and multiple arguments.
     * 
     * @param exception the exception
     * @param operation the operation
     * @param errorKey the error key
     * @param args the args
     */
    public void setErrorKey(AlepoRollBackException exception, String operation, String errorKey, String... args)
    {
        Status status = StatusCodeUtil.getInstance().getStatusCodeAndMessage(operation, errorKey, args);
        this.errorKey = errorKey;
        this.errorCode = status.getStatusCode();
        this.errorMessage = exception.getErrorMessage() + " " + status.getStatusMessage();
    }


    /**
     * Returns the operation.
     *
     * @return the operation
     */
    public String getOperation()
    {
        return operation;
    }


    /**
     * Sets the operation.
     *
     * @param operation the new operation
     */
    public void setOperation(String operation)
    {
        this.operation = operation;
    }


    /**
     * Returns the arguments.
     *
     * @return the args
     */
    public String[] getArgs()
    {
        if (args != null)
        {
            return args.clone();
        }
        return new String[]{};
    }


    /**
     * Sets the arguments.
     *
     * @param args the new args
     */
    private void setArgs(String[] args)
    {
        if (args != null)
        {
            this.args = args.clone();
        }
    }
}
