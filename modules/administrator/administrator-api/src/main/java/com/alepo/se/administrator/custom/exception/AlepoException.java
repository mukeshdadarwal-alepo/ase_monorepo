package com.alepo.se.administrator.custom.exception;

public interface AlepoException
{

    public Long getErrorCode();


    public String getErrorMessage();


    public String getErrorKey();


    public String[] getArgs();
}
