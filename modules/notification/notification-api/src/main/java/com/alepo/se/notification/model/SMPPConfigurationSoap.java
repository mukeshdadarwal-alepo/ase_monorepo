/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.notification.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.notification.service.http.SMPPConfigurationServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SMPPConfigurationSoap implements Serializable
{

    public static SMPPConfigurationSoap toSoapModel(SMPPConfiguration model)
    {
        SMPPConfigurationSoap soapModel = new SMPPConfigurationSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRecId(model.getRecId());
        soapModel.setHost(model.getHost());
        soapModel.setPort(model.getPort());
        soapModel.setSystemtype(model.getSystemtype());
        soapModel.setTypeofnumberbind(model.getTypeofnumberbind());
        soapModel.setPlanindicatorbind(model.getPlanindicatorbind());
        soapModel.setServicetype(model.getServicetype());
        soapModel.setTypeofnumberdest(model.getTypeofnumberdest());
        soapModel.setPlanindicatordest(model.getPlanindicatordest());
        soapModel.setEsmclass(model.getEsmclass());
        soapModel.setTypeofnumbersource(model.getTypeofnumbersource());
        soapModel.setPlanindicatorsource(model.getPlanindicatorsource());
        soapModel.setSourceaddress(model.getSourceaddress());
        soapModel.setSystemid(model.getSystemid());
        soapModel.setPassword(model.getPassword());
        return soapModel;
    }


    public static SMPPConfigurationSoap[] toSoapModels(SMPPConfiguration[] models)
    {
        SMPPConfigurationSoap[] soapModels = new SMPPConfigurationSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SMPPConfigurationSoap[][] toSoapModels(SMPPConfiguration[][] models)
    {
        SMPPConfigurationSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SMPPConfigurationSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SMPPConfigurationSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SMPPConfigurationSoap[] toSoapModels(List<SMPPConfiguration> models)
    {
        List<SMPPConfigurationSoap> soapModels = new ArrayList<SMPPConfigurationSoap>(models.size());
        for (SMPPConfiguration model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SMPPConfigurationSoap[soapModels.size()]);
    }


    public SMPPConfigurationSoap()
    {
    }


    public int getPrimaryKey()
    {
        return _recId;
    }


    public void setPrimaryKey(int pk)
    {
        setRecId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public int getRecId()
    {
        return _recId;
    }


    public void setRecId(int recId)
    {
        _recId = recId;
    }


    public String getHost()
    {
        return _host;
    }


    public void setHost(String host)
    {
        _host = host;
    }


    public String getPort()
    {
        return _port;
    }


    public void setPort(String port)
    {
        _port = port;
    }


    public String getSystemtype()
    {
        return _systemtype;
    }


    public void setSystemtype(String systemtype)
    {
        _systemtype = systemtype;
    }


    public String getTypeofnumberbind()
    {
        return _typeofnumberbind;
    }


    public void setTypeofnumberbind(String typeofnumberbind)
    {
        _typeofnumberbind = typeofnumberbind;
    }


    public String getPlanindicatorbind()
    {
        return _planindicatorbind;
    }


    public void setPlanindicatorbind(String planindicatorbind)
    {
        _planindicatorbind = planindicatorbind;
    }


    public String getServicetype()
    {
        return _servicetype;
    }


    public void setServicetype(String servicetype)
    {
        _servicetype = servicetype;
    }


    public String getTypeofnumberdest()
    {
        return _typeofnumberdest;
    }


    public void setTypeofnumberdest(String typeofnumberdest)
    {
        _typeofnumberdest = typeofnumberdest;
    }


    public String getPlanindicatordest()
    {
        return _planindicatordest;
    }


    public void setPlanindicatordest(String planindicatordest)
    {
        _planindicatordest = planindicatordest;
    }


    public String getEsmclass()
    {
        return _esmclass;
    }


    public void setEsmclass(String esmclass)
    {
        _esmclass = esmclass;
    }


    public String getTypeofnumbersource()
    {
        return _typeofnumbersource;
    }


    public void setTypeofnumbersource(String typeofnumbersource)
    {
        _typeofnumbersource = typeofnumbersource;
    }


    public String getPlanindicatorsource()
    {
        return _planindicatorsource;
    }


    public void setPlanindicatorsource(String planindicatorsource)
    {
        _planindicatorsource = planindicatorsource;
    }


    public String getSourceaddress()
    {
        return _sourceaddress;
    }


    public void setSourceaddress(String sourceaddress)
    {
        _sourceaddress = sourceaddress;
    }


    public String getSystemid()
    {
        return _systemid;
    }


    public void setSystemid(String systemid)
    {
        _systemid = systemid;
    }


    public String getPassword()
    {
        return _password;
    }


    public void setPassword(String password)
    {
        _password = password;
    }

    private long _companyId;
    private int _recId;
    private String _host;
    private String _port;
    private String _systemtype;
    private String _typeofnumberbind;
    private String _planindicatorbind;
    private String _servicetype;
    private String _typeofnumberdest;
    private String _planindicatordest;
    private String _esmclass;
    private String _typeofnumbersource;
    private String _planindicatorsource;
    private String _sourceaddress;
    private String _systemid;
    private String _password;
}