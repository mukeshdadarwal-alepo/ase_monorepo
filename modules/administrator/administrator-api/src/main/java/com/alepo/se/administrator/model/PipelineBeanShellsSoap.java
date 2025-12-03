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
package com.alepo.se.administrator.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.administrator.service.http.PipelineBeanShellsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PipelineBeanShellsSoap implements Serializable
{

    public static PipelineBeanShellsSoap toSoapModel(PipelineBeanShells model)
    {
        PipelineBeanShellsSoap soapModel = new PipelineBeanShellsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setProcessorIndex(model.getProcessorIndex());
        soapModel.setBeanShellScript(model.getBeanShellScript());
        return soapModel;
    }


    public static PipelineBeanShellsSoap[] toSoapModels(PipelineBeanShells[] models)
    {
        PipelineBeanShellsSoap[] soapModels = new PipelineBeanShellsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PipelineBeanShellsSoap[][] toSoapModels(PipelineBeanShells[][] models)
    {
        PipelineBeanShellsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PipelineBeanShellsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PipelineBeanShellsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PipelineBeanShellsSoap[] toSoapModels(List<PipelineBeanShells> models)
    {
        List<PipelineBeanShellsSoap> soapModels = new ArrayList<PipelineBeanShellsSoap>(models.size());
        for (PipelineBeanShells model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PipelineBeanShellsSoap[soapModels.size()]);
    }


    public PipelineBeanShellsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _processorIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setProcessorIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getProcessorIndex()
    {
        return _processorIndex;
    }


    public void setProcessorIndex(long processorIndex)
    {
        _processorIndex = processorIndex;
    }


    public String getBeanShellScript()
    {
        return _beanShellScript;
    }


    public void setBeanShellScript(String beanShellScript)
    {
        _beanShellScript = beanShellScript;
    }

    private long _companyId;
    private long _processorIndex;
    private String _beanShellScript;
}