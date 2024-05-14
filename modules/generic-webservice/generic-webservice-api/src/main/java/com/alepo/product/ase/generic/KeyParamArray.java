package com.alepo.product.ase.generic;

import com.alepo.product.ase.model.KeyParam;


public class KeyParamArray
{

    private KeyParam[] keyParam;


    /**
     * @return the keyParam
     */
    public KeyParam[] getKeyParam()
    {
        return keyParam;
    }


    /**
     * @param keyParam the keyParam to set
     */
    public void setKeyParam(KeyParam[] keyParam)
    {
        this.keyParam = keyParam;
    }


    public String toString()
    {
        StringBuffer buff = new StringBuffer("{");
        buff.append("keyParam[]=[");
        for (int i = 0; i < keyParam.length; i++)
        {
            buff.append("\n\t" + keyParam[i]);
        }
        buff.append("]");
        buff.append("}");;
        return buff.toString();
    }
}
