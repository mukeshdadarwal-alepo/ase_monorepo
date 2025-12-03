package com.alepo.product.ase.generic;

import com.alepo.product.ase.model.KeyParam;


public class Response
{

    private String errorCode;
    private String errorMessage;
    private KeyParamArray[] keyParamArray;
    private KeyParam[] keyParam;


    /**
     * @return the keyParamArray
     */
    public KeyParamArray[] getKeyParamArray()
    {
        return keyParamArray;
    }


    /**
     * @param keyParamArray the keyParamArray to set
     */
    public void setKeyParamArray(KeyParamArray[] keyParamArray)
    {
        this.keyParamArray = keyParamArray;
    }


    /**
     * @return the errorCode
     */
    public String getErrorCode()
    {
        return errorCode;
    }


    /**
     * @return the errorMessage
     */
    public String getErrorMessage()
    {
        return errorMessage;
    }


    public KeyParam[] getKeyParam()
    {
        return keyParam;
    }


    public void setKeyParam(KeyParam[] keyParams)
    {
        this.keyParam = keyParams;
    }


    public String toString()
    {
        StringBuffer buff = new StringBuffer("{");
        buff.append("errorCode=" + errorCode + ", errorMessage=" + errorMessage);
        buff.append(", keyParam[]=[");
        if (keyParam != null)
        {
            for (int i = 0; i < keyParam.length; i++)
            {
                buff.append("\n\t" + keyParam[i]);
            }
        }
        buff.append("]");
        buff.append(", keyParamArray[]=[");
        if (keyParamArray != null)
        {
            for (int i = 0; i < keyParamArray.length; i++)
            {
                buff.append("\n\t" + keyParamArray[i]);
            }
        }
        buff.append("]");
        buff.append("}");
        return buff.toString();
    }


    public void setErrorCode(String errorCode)
    {
        this.errorCode = errorCode;
    }


    public void setErrorMessage(String errorMessage)
    {
        this.errorMessage = errorMessage;
    }
}