package com.alepo.product.ase.generic;

import com.alepo.product.ase.model.KeyParam;


public class Request
{

    private String salt;
    private String sessionId;
    private String subSystemId;
    private String subSystemPassword;
    private KeyParam[] keyParam;


    public String getSessionId()
    {
        return sessionId;
    }


    public void setSessionId(String sessionId)
    {
        this.sessionId = sessionId;
    }


    public String getSubSystemId()
    {
        return subSystemId;
    }


    public void setSubSystemId(String subSystemId)
    {
        this.subSystemId = subSystemId;
    }


    public String getSubSystemPassword()
    {
        return subSystemPassword;
    }


    public void setSubSystemPassword(String subSystemPassword)
    {
        this.subSystemPassword = subSystemPassword;
    }


    public KeyParam[] getKeyParam()
    {
        return keyParam;
    }


    public void setKeyParam(KeyParam[] keyParam)
    {
        this.keyParam = keyParam;
    }


    public String getSalt()
    {
        return salt;
    }


    public void setSalt(String salt)
    {
        this.salt = salt;
    }


    public String toString()
    {
        StringBuffer buff = new StringBuffer("{");
        buff.append("salt=" + salt + ", sessionId=" + sessionId + ", subSystemId=" + subSystemId);
        buff.append(", keyParam[]=[");
        if (keyParam != null)
        {
            for (int i = 0; i < keyParam.length; i++)
            {
                if (!(keyParam[i].getKey()).equalsIgnoreCase("subSystemPassword"))
                {
                    buff.append("\n\t" + keyParam[i]);
                }
            }
        }
        buff.append("]");
        buff.append("}");
        return buff.toString();
    }
}
