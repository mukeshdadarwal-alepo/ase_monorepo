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
package com.alepo.se.crm.pc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.TaxTypesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TaxTypesSoap implements Serializable
{

    public static TaxTypesSoap toSoapModel(TaxTypes model)
    {
        TaxTypesSoap soapModel = new TaxTypesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTaxTypeIndex(model.getTaxTypeIndex());
        soapModel.setName(model.getName());
        soapModel.setState(model.getState());
        soapModel.setTaxOneDesc(model.getTaxOneDesc());
        soapModel.setTaxOneRate(model.getTaxOneRate());
        soapModel.setTaxOneApplyState(model.isTaxOneApplyState());
        soapModel.setTaxTwoDesc(model.getTaxTwoDesc());
        soapModel.setTaxTwoRate(model.getTaxTwoRate());
        soapModel.setTaxTwoApplyState(model.isTaxTwoApplyState());
        soapModel.setTaxThreeDesc(model.getTaxThreeDesc());
        soapModel.setTaxThreeRate(model.getTaxThreeRate());
        soapModel.setTaxThreeApplyState(model.isTaxThreeApplyState());
        soapModel.setTaxOneGlCode(model.getTaxOneGlCode());
        soapModel.setTaxTwoGlCode(model.getTaxTwoGlCode());
        soapModel.setTaxThreeGlCode(model.getTaxThreeGlCode());
        soapModel.setInclusive(model.isInclusive());
        soapModel.setUseExternalTaxService(model.isUseExternalTaxService());
        return soapModel;
    }


    public static TaxTypesSoap[] toSoapModels(TaxTypes[] models)
    {
        TaxTypesSoap[] soapModels = new TaxTypesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TaxTypesSoap[][] toSoapModels(TaxTypes[][] models)
    {
        TaxTypesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TaxTypesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TaxTypesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TaxTypesSoap[] toSoapModels(List<TaxTypes> models)
    {
        List<TaxTypesSoap> soapModels = new ArrayList<TaxTypesSoap>(models.size());
        for (TaxTypes model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TaxTypesSoap[soapModels.size()]);
    }


    public TaxTypesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _taxTypeIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTaxTypeIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTaxTypeIndex()
    {
        return _taxTypeIndex;
    }


    public void setTaxTypeIndex(long taxTypeIndex)
    {
        _taxTypeIndex = taxTypeIndex;
    }


    public String getName()
    {
        return _name;
    }


    public void setName(String name)
    {
        _name = name;
    }


    public String getState()
    {
        return _state;
    }


    public void setState(String state)
    {
        _state = state;
    }


    public String getTaxOneDesc()
    {
        return _taxOneDesc;
    }


    public void setTaxOneDesc(String taxOneDesc)
    {
        _taxOneDesc = taxOneDesc;
    }


    public float getTaxOneRate()
    {
        return _taxOneRate;
    }


    public void setTaxOneRate(float taxOneRate)
    {
        _taxOneRate = taxOneRate;
    }


    public boolean getTaxOneApplyState()
    {
        return _taxOneApplyState;
    }


    public boolean isTaxOneApplyState()
    {
        return _taxOneApplyState;
    }


    public void setTaxOneApplyState(boolean taxOneApplyState)
    {
        _taxOneApplyState = taxOneApplyState;
    }


    public String getTaxTwoDesc()
    {
        return _taxTwoDesc;
    }


    public void setTaxTwoDesc(String taxTwoDesc)
    {
        _taxTwoDesc = taxTwoDesc;
    }


    public float getTaxTwoRate()
    {
        return _taxTwoRate;
    }


    public void setTaxTwoRate(float taxTwoRate)
    {
        _taxTwoRate = taxTwoRate;
    }


    public boolean getTaxTwoApplyState()
    {
        return _taxTwoApplyState;
    }


    public boolean isTaxTwoApplyState()
    {
        return _taxTwoApplyState;
    }


    public void setTaxTwoApplyState(boolean taxTwoApplyState)
    {
        _taxTwoApplyState = taxTwoApplyState;
    }


    public String getTaxThreeDesc()
    {
        return _taxThreeDesc;
    }


    public void setTaxThreeDesc(String taxThreeDesc)
    {
        _taxThreeDesc = taxThreeDesc;
    }


    public float getTaxThreeRate()
    {
        return _taxThreeRate;
    }


    public void setTaxThreeRate(float taxThreeRate)
    {
        _taxThreeRate = taxThreeRate;
    }


    public boolean getTaxThreeApplyState()
    {
        return _taxThreeApplyState;
    }


    public boolean isTaxThreeApplyState()
    {
        return _taxThreeApplyState;
    }


    public void setTaxThreeApplyState(boolean taxThreeApplyState)
    {
        _taxThreeApplyState = taxThreeApplyState;
    }


    public int getTaxOneGlCode()
    {
        return _taxOneGlCode;
    }


    public void setTaxOneGlCode(int taxOneGlCode)
    {
        _taxOneGlCode = taxOneGlCode;
    }


    public int getTaxTwoGlCode()
    {
        return _taxTwoGlCode;
    }


    public void setTaxTwoGlCode(int taxTwoGlCode)
    {
        _taxTwoGlCode = taxTwoGlCode;
    }


    public int getTaxThreeGlCode()
    {
        return _taxThreeGlCode;
    }


    public void setTaxThreeGlCode(int taxThreeGlCode)
    {
        _taxThreeGlCode = taxThreeGlCode;
    }


    public boolean getInclusive()
    {
        return _inclusive;
    }


    public boolean isInclusive()
    {
        return _inclusive;
    }


    public void setInclusive(boolean inclusive)
    {
        _inclusive = inclusive;
    }


    public boolean getUseExternalTaxService()
    {
        return _useExternalTaxService;
    }


    public boolean isUseExternalTaxService()
    {
        return _useExternalTaxService;
    }


    public void setUseExternalTaxService(boolean useExternalTaxService)
    {
        _useExternalTaxService = useExternalTaxService;
    }

    private long _companyId;
    private long _taxTypeIndex;
    private String _name;
    private String _state;
    private String _taxOneDesc;
    private float _taxOneRate;
    private boolean _taxOneApplyState;
    private String _taxTwoDesc;
    private float _taxTwoRate;
    private boolean _taxTwoApplyState;
    private String _taxThreeDesc;
    private float _taxThreeRate;
    private boolean _taxThreeApplyState;
    private int _taxOneGlCode;
    private int _taxTwoGlCode;
    private int _taxThreeGlCode;
    private boolean _inclusive;
    private boolean _useExternalTaxService;
}