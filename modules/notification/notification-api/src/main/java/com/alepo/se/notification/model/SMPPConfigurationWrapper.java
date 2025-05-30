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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SMPPConfiguration}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SMPPConfiguration
 * @generated
 */
public class SMPPConfigurationWrapper extends BaseModelWrapper<SMPPConfiguration> implements ModelWrapper<SMPPConfiguration>, SMPPConfiguration
{

    public SMPPConfigurationWrapper(SMPPConfiguration smppConfiguration)
    {
        super(smppConfiguration);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("recId", getRecId());
        attributes.put("host", getHost());
        attributes.put("port", getPort());
        attributes.put("systemtype", getSystemtype());
        attributes.put("typeofnumberbind", getTypeofnumberbind());
        attributes.put("planindicatorbind", getPlanindicatorbind());
        attributes.put("servicetype", getServicetype());
        attributes.put("typeofnumberdest", getTypeofnumberdest());
        attributes.put("planindicatordest", getPlanindicatordest());
        attributes.put("esmclass", getEsmclass());
        attributes.put("typeofnumbersource", getTypeofnumbersource());
        attributes.put("planindicatorsource", getPlanindicatorsource());
        attributes.put("sourceaddress", getSourceaddress());
        attributes.put("systemid", getSystemid());
        attributes.put("password", getPassword());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Integer recId = (Integer) attributes.get("recId");
        if (recId != null)
        {
            setRecId(recId);
        }
        String host = (String) attributes.get("host");
        if (host != null)
        {
            setHost(host);
        }
        String port = (String) attributes.get("port");
        if (port != null)
        {
            setPort(port);
        }
        String systemtype = (String) attributes.get("systemtype");
        if (systemtype != null)
        {
            setSystemtype(systemtype);
        }
        String typeofnumberbind = (String) attributes.get("typeofnumberbind");
        if (typeofnumberbind != null)
        {
            setTypeofnumberbind(typeofnumberbind);
        }
        String planindicatorbind = (String) attributes.get("planindicatorbind");
        if (planindicatorbind != null)
        {
            setPlanindicatorbind(planindicatorbind);
        }
        String servicetype = (String) attributes.get("servicetype");
        if (servicetype != null)
        {
            setServicetype(servicetype);
        }
        String typeofnumberdest = (String) attributes.get("typeofnumberdest");
        if (typeofnumberdest != null)
        {
            setTypeofnumberdest(typeofnumberdest);
        }
        String planindicatordest = (String) attributes.get("planindicatordest");
        if (planindicatordest != null)
        {
            setPlanindicatordest(planindicatordest);
        }
        String esmclass = (String) attributes.get("esmclass");
        if (esmclass != null)
        {
            setEsmclass(esmclass);
        }
        String typeofnumbersource = (String) attributes.get("typeofnumbersource");
        if (typeofnumbersource != null)
        {
            setTypeofnumbersource(typeofnumbersource);
        }
        String planindicatorsource = (String) attributes.get("planindicatorsource");
        if (planindicatorsource != null)
        {
            setPlanindicatorsource(planindicatorsource);
        }
        String sourceaddress = (String) attributes.get("sourceaddress");
        if (sourceaddress != null)
        {
            setSourceaddress(sourceaddress);
        }
        String systemid = (String) attributes.get("systemid");
        if (systemid != null)
        {
            setSystemid(systemid);
        }
        String password = (String) attributes.get("password");
        if (password != null)
        {
            setPassword(password);
        }
    }


    /**
     * Returns the company ID of this smpp configuration.
     *
     * @return the company ID of this smpp configuration
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the esmclass of this smpp configuration.
     *
     * @return the esmclass of this smpp configuration
     */
    @Override
    public String getEsmclass()
    {
        return model.getEsmclass();
    }


    /**
     * Returns the host of this smpp configuration.
     *
     * @return the host of this smpp configuration
     */
    @Override
    public String getHost()
    {
        return model.getHost();
    }


    /**
     * Returns the password of this smpp configuration.
     *
     * @return the password of this smpp configuration
     */
    @Override
    public String getPassword()
    {
        return model.getPassword();
    }


    /**
     * Returns the planindicatorbind of this smpp configuration.
     *
     * @return the planindicatorbind of this smpp configuration
     */
    @Override
    public String getPlanindicatorbind()
    {
        return model.getPlanindicatorbind();
    }


    /**
     * Returns the planindicatordest of this smpp configuration.
     *
     * @return the planindicatordest of this smpp configuration
     */
    @Override
    public String getPlanindicatordest()
    {
        return model.getPlanindicatordest();
    }


    /**
     * Returns the planindicatorsource of this smpp configuration.
     *
     * @return the planindicatorsource of this smpp configuration
     */
    @Override
    public String getPlanindicatorsource()
    {
        return model.getPlanindicatorsource();
    }


    /**
     * Returns the port of this smpp configuration.
     *
     * @return the port of this smpp configuration
     */
    @Override
    public String getPort()
    {
        return model.getPort();
    }


    /**
     * Returns the primary key of this smpp configuration.
     *
     * @return the primary key of this smpp configuration
     */
    @Override
    public int getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rec ID of this smpp configuration.
     *
     * @return the rec ID of this smpp configuration
     */
    @Override
    public int getRecId()
    {
        return model.getRecId();
    }


    /**
     * Returns the servicetype of this smpp configuration.
     *
     * @return the servicetype of this smpp configuration
     */
    @Override
    public String getServicetype()
    {
        return model.getServicetype();
    }


    /**
     * Returns the sourceaddress of this smpp configuration.
     *
     * @return the sourceaddress of this smpp configuration
     */
    @Override
    public String getSourceaddress()
    {
        return model.getSourceaddress();
    }


    /**
     * Returns the systemid of this smpp configuration.
     *
     * @return the systemid of this smpp configuration
     */
    @Override
    public String getSystemid()
    {
        return model.getSystemid();
    }


    /**
     * Returns the systemtype of this smpp configuration.
     *
     * @return the systemtype of this smpp configuration
     */
    @Override
    public String getSystemtype()
    {
        return model.getSystemtype();
    }


    /**
     * Returns the typeofnumberbind of this smpp configuration.
     *
     * @return the typeofnumberbind of this smpp configuration
     */
    @Override
    public String getTypeofnumberbind()
    {
        return model.getTypeofnumberbind();
    }


    /**
     * Returns the typeofnumberdest of this smpp configuration.
     *
     * @return the typeofnumberdest of this smpp configuration
     */
    @Override
    public String getTypeofnumberdest()
    {
        return model.getTypeofnumberdest();
    }


    /**
     * Returns the typeofnumbersource of this smpp configuration.
     *
     * @return the typeofnumbersource of this smpp configuration
     */
    @Override
    public String getTypeofnumbersource()
    {
        return model.getTypeofnumbersource();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this smpp configuration.
     *
     * @param companyId the company ID of this smpp configuration
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the esmclass of this smpp configuration.
     *
     * @param esmclass the esmclass of this smpp configuration
     */
    @Override
    public void setEsmclass(String esmclass)
    {
        model.setEsmclass(esmclass);
    }


    /**
     * Sets the host of this smpp configuration.
     *
     * @param host the host of this smpp configuration
     */
    @Override
    public void setHost(String host)
    {
        model.setHost(host);
    }


    /**
     * Sets the password of this smpp configuration.
     *
     * @param password the password of this smpp configuration
     */
    @Override
    public void setPassword(String password)
    {
        model.setPassword(password);
    }


    /**
     * Sets the planindicatorbind of this smpp configuration.
     *
     * @param planindicatorbind the planindicatorbind of this smpp configuration
     */
    @Override
    public void setPlanindicatorbind(String planindicatorbind)
    {
        model.setPlanindicatorbind(planindicatorbind);
    }


    /**
     * Sets the planindicatordest of this smpp configuration.
     *
     * @param planindicatordest the planindicatordest of this smpp configuration
     */
    @Override
    public void setPlanindicatordest(String planindicatordest)
    {
        model.setPlanindicatordest(planindicatordest);
    }


    /**
     * Sets the planindicatorsource of this smpp configuration.
     *
     * @param planindicatorsource the planindicatorsource of this smpp configuration
     */
    @Override
    public void setPlanindicatorsource(String planindicatorsource)
    {
        model.setPlanindicatorsource(planindicatorsource);
    }


    /**
     * Sets the port of this smpp configuration.
     *
     * @param port the port of this smpp configuration
     */
    @Override
    public void setPort(String port)
    {
        model.setPort(port);
    }


    /**
     * Sets the primary key of this smpp configuration.
     *
     * @param primaryKey the primary key of this smpp configuration
     */
    @Override
    public void setPrimaryKey(int primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rec ID of this smpp configuration.
     *
     * @param recId the rec ID of this smpp configuration
     */
    @Override
    public void setRecId(int recId)
    {
        model.setRecId(recId);
    }


    /**
     * Sets the servicetype of this smpp configuration.
     *
     * @param servicetype the servicetype of this smpp configuration
     */
    @Override
    public void setServicetype(String servicetype)
    {
        model.setServicetype(servicetype);
    }


    /**
     * Sets the sourceaddress of this smpp configuration.
     *
     * @param sourceaddress the sourceaddress of this smpp configuration
     */
    @Override
    public void setSourceaddress(String sourceaddress)
    {
        model.setSourceaddress(sourceaddress);
    }


    /**
     * Sets the systemid of this smpp configuration.
     *
     * @param systemid the systemid of this smpp configuration
     */
    @Override
    public void setSystemid(String systemid)
    {
        model.setSystemid(systemid);
    }


    /**
     * Sets the systemtype of this smpp configuration.
     *
     * @param systemtype the systemtype of this smpp configuration
     */
    @Override
    public void setSystemtype(String systemtype)
    {
        model.setSystemtype(systemtype);
    }


    /**
     * Sets the typeofnumberbind of this smpp configuration.
     *
     * @param typeofnumberbind the typeofnumberbind of this smpp configuration
     */
    @Override
    public void setTypeofnumberbind(String typeofnumberbind)
    {
        model.setTypeofnumberbind(typeofnumberbind);
    }


    /**
     * Sets the typeofnumberdest of this smpp configuration.
     *
     * @param typeofnumberdest the typeofnumberdest of this smpp configuration
     */
    @Override
    public void setTypeofnumberdest(String typeofnumberdest)
    {
        model.setTypeofnumberdest(typeofnumberdest);
    }


    /**
     * Sets the typeofnumbersource of this smpp configuration.
     *
     * @param typeofnumbersource the typeofnumbersource of this smpp configuration
     */
    @Override
    public void setTypeofnumbersource(String typeofnumbersource)
    {
        model.setTypeofnumbersource(typeofnumbersource);
    }


    @Override
    protected SMPPConfigurationWrapper wrap(SMPPConfiguration smppConfiguration)
    {
        return new SMPPConfigurationWrapper(smppConfiguration);
    }
}