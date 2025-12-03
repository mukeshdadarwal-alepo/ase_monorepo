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
 * {@link com.alepo.se.crm.pc.service.http.TaxTypesExtendedServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TaxTypesExtendedSoap implements Serializable
{

    public static TaxTypesExtendedSoap toSoapModel(TaxTypesExtended model)
    {
        TaxTypesExtendedSoap soapModel = new TaxTypesExtendedSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTaxTypeExtendedIndex(model.getTaxTypeExtendedIndex());
        soapModel.setTaxTypeIndex(model.getTaxTypeIndex());
        soapModel.setTaxFourDesc(model.getTaxFourDesc());
        soapModel.setTaxFourRate(model.getTaxFourRate());
        soapModel.setTaxFourApplyState(model.isTaxFourApplyState());
        soapModel.setTaxFourGlCode(model.getTaxFourGlCode());
        soapModel.setTaxFiveDesc(model.getTaxFiveDesc());
        soapModel.setTaxFiveRate(model.getTaxFiveRate());
        soapModel.setTaxFiveApplyState(model.isTaxFiveApplyState());
        soapModel.setTaxFiveGlCode(model.getTaxFiveGlCode());
        soapModel.setTaxSixDesc(model.getTaxSixDesc());
        soapModel.setTaxSixRate(model.getTaxSixRate());
        soapModel.setTaxSixApplyState(model.isTaxSixApplyState());
        soapModel.setTaxSixGlCode(model.getTaxSixGlCode());
        soapModel.setTaxSevenDesc(model.getTaxSevenDesc());
        soapModel.setTaxSevenRate(model.getTaxSevenRate());
        soapModel.setTaxSevenApplyState(model.isTaxSevenApplyState());
        soapModel.setTaxSevenGlCode(model.getTaxSevenGlCode());
        soapModel.setTaxEightDesc(model.getTaxEightDesc());
        soapModel.setTaxEightRate(model.getTaxEightRate());
        soapModel.setTaxEightApplyState(model.isTaxEightApplyState());
        soapModel.setTaxEightGlCode(model.getTaxEightGlCode());
        soapModel.setTaxNineDesc(model.getTaxNineDesc());
        soapModel.setTaxNineRate(model.getTaxNineRate());
        soapModel.setTaxNineApplyState(model.isTaxNineApplyState());
        soapModel.setTaxNineGlCode(model.getTaxNineGlCode());
        soapModel.setTaxTenDesc(model.getTaxTenDesc());
        soapModel.setTaxTenRate(model.getTaxTenRate());
        soapModel.setTaxTenApplyState(model.isTaxTenApplyState());
        soapModel.setTaxTenGlCode(model.getTaxTenGlCode());
        return soapModel;
    }


    public static TaxTypesExtendedSoap[] toSoapModels(TaxTypesExtended[] models)
    {
        TaxTypesExtendedSoap[] soapModels = new TaxTypesExtendedSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TaxTypesExtendedSoap[][] toSoapModels(TaxTypesExtended[][] models)
    {
        TaxTypesExtendedSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TaxTypesExtendedSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TaxTypesExtendedSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TaxTypesExtendedSoap[] toSoapModels(List<TaxTypesExtended> models)
    {
        List<TaxTypesExtendedSoap> soapModels = new ArrayList<TaxTypesExtendedSoap>(models.size());
        for (TaxTypesExtended model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TaxTypesExtendedSoap[soapModels.size()]);
    }


    public TaxTypesExtendedSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _taxTypeExtendedIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTaxTypeExtendedIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTaxTypeExtendedIndex()
    {
        return _taxTypeExtendedIndex;
    }


    public void setTaxTypeExtendedIndex(long taxTypeExtendedIndex)
    {
        _taxTypeExtendedIndex = taxTypeExtendedIndex;
    }


    public long getTaxTypeIndex()
    {
        return _taxTypeIndex;
    }


    public void setTaxTypeIndex(long taxTypeIndex)
    {
        _taxTypeIndex = taxTypeIndex;
    }


    public String getTaxFourDesc()
    {
        return _taxFourDesc;
    }


    public void setTaxFourDesc(String taxFourDesc)
    {
        _taxFourDesc = taxFourDesc;
    }


    public float getTaxFourRate()
    {
        return _taxFourRate;
    }


    public void setTaxFourRate(float taxFourRate)
    {
        _taxFourRate = taxFourRate;
    }


    public boolean getTaxFourApplyState()
    {
        return _taxFourApplyState;
    }


    public boolean isTaxFourApplyState()
    {
        return _taxFourApplyState;
    }


    public void setTaxFourApplyState(boolean taxFourApplyState)
    {
        _taxFourApplyState = taxFourApplyState;
    }


    public int getTaxFourGlCode()
    {
        return _taxFourGlCode;
    }


    public void setTaxFourGlCode(int taxFourGlCode)
    {
        _taxFourGlCode = taxFourGlCode;
    }


    public String getTaxFiveDesc()
    {
        return _taxFiveDesc;
    }


    public void setTaxFiveDesc(String taxFiveDesc)
    {
        _taxFiveDesc = taxFiveDesc;
    }


    public float getTaxFiveRate()
    {
        return _taxFiveRate;
    }


    public void setTaxFiveRate(float taxFiveRate)
    {
        _taxFiveRate = taxFiveRate;
    }


    public boolean getTaxFiveApplyState()
    {
        return _taxFiveApplyState;
    }


    public boolean isTaxFiveApplyState()
    {
        return _taxFiveApplyState;
    }


    public void setTaxFiveApplyState(boolean taxFiveApplyState)
    {
        _taxFiveApplyState = taxFiveApplyState;
    }


    public int getTaxFiveGlCode()
    {
        return _taxFiveGlCode;
    }


    public void setTaxFiveGlCode(int taxFiveGlCode)
    {
        _taxFiveGlCode = taxFiveGlCode;
    }


    public String getTaxSixDesc()
    {
        return _taxSixDesc;
    }


    public void setTaxSixDesc(String taxSixDesc)
    {
        _taxSixDesc = taxSixDesc;
    }


    public float getTaxSixRate()
    {
        return _taxSixRate;
    }


    public void setTaxSixRate(float taxSixRate)
    {
        _taxSixRate = taxSixRate;
    }


    public boolean getTaxSixApplyState()
    {
        return _taxSixApplyState;
    }


    public boolean isTaxSixApplyState()
    {
        return _taxSixApplyState;
    }


    public void setTaxSixApplyState(boolean taxSixApplyState)
    {
        _taxSixApplyState = taxSixApplyState;
    }


    public int getTaxSixGlCode()
    {
        return _taxSixGlCode;
    }


    public void setTaxSixGlCode(int taxSixGlCode)
    {
        _taxSixGlCode = taxSixGlCode;
    }


    public String getTaxSevenDesc()
    {
        return _taxSevenDesc;
    }


    public void setTaxSevenDesc(String taxSevenDesc)
    {
        _taxSevenDesc = taxSevenDesc;
    }


    public float getTaxSevenRate()
    {
        return _taxSevenRate;
    }


    public void setTaxSevenRate(float taxSevenRate)
    {
        _taxSevenRate = taxSevenRate;
    }


    public boolean getTaxSevenApplyState()
    {
        return _taxSevenApplyState;
    }


    public boolean isTaxSevenApplyState()
    {
        return _taxSevenApplyState;
    }


    public void setTaxSevenApplyState(boolean taxSevenApplyState)
    {
        _taxSevenApplyState = taxSevenApplyState;
    }


    public int getTaxSevenGlCode()
    {
        return _taxSevenGlCode;
    }


    public void setTaxSevenGlCode(int taxSevenGlCode)
    {
        _taxSevenGlCode = taxSevenGlCode;
    }


    public String getTaxEightDesc()
    {
        return _taxEightDesc;
    }


    public void setTaxEightDesc(String taxEightDesc)
    {
        _taxEightDesc = taxEightDesc;
    }


    public float getTaxEightRate()
    {
        return _taxEightRate;
    }


    public void setTaxEightRate(float taxEightRate)
    {
        _taxEightRate = taxEightRate;
    }


    public boolean getTaxEightApplyState()
    {
        return _taxEightApplyState;
    }


    public boolean isTaxEightApplyState()
    {
        return _taxEightApplyState;
    }


    public void setTaxEightApplyState(boolean taxEightApplyState)
    {
        _taxEightApplyState = taxEightApplyState;
    }


    public int getTaxEightGlCode()
    {
        return _taxEightGlCode;
    }


    public void setTaxEightGlCode(int taxEightGlCode)
    {
        _taxEightGlCode = taxEightGlCode;
    }


    public String getTaxNineDesc()
    {
        return _taxNineDesc;
    }


    public void setTaxNineDesc(String taxNineDesc)
    {
        _taxNineDesc = taxNineDesc;
    }


    public float getTaxNineRate()
    {
        return _taxNineRate;
    }


    public void setTaxNineRate(float taxNineRate)
    {
        _taxNineRate = taxNineRate;
    }


    public boolean getTaxNineApplyState()
    {
        return _taxNineApplyState;
    }


    public boolean isTaxNineApplyState()
    {
        return _taxNineApplyState;
    }


    public void setTaxNineApplyState(boolean taxNineApplyState)
    {
        _taxNineApplyState = taxNineApplyState;
    }


    public int getTaxNineGlCode()
    {
        return _taxNineGlCode;
    }


    public void setTaxNineGlCode(int taxNineGlCode)
    {
        _taxNineGlCode = taxNineGlCode;
    }


    public String getTaxTenDesc()
    {
        return _taxTenDesc;
    }


    public void setTaxTenDesc(String taxTenDesc)
    {
        _taxTenDesc = taxTenDesc;
    }


    public float getTaxTenRate()
    {
        return _taxTenRate;
    }


    public void setTaxTenRate(float taxTenRate)
    {
        _taxTenRate = taxTenRate;
    }


    public boolean getTaxTenApplyState()
    {
        return _taxTenApplyState;
    }


    public boolean isTaxTenApplyState()
    {
        return _taxTenApplyState;
    }


    public void setTaxTenApplyState(boolean taxTenApplyState)
    {
        _taxTenApplyState = taxTenApplyState;
    }


    public int getTaxTenGlCode()
    {
        return _taxTenGlCode;
    }


    public void setTaxTenGlCode(int taxTenGlCode)
    {
        _taxTenGlCode = taxTenGlCode;
    }

    private long _companyId;
    private long _taxTypeExtendedIndex;
    private long _taxTypeIndex;
    private String _taxFourDesc;
    private float _taxFourRate;
    private boolean _taxFourApplyState;
    private int _taxFourGlCode;
    private String _taxFiveDesc;
    private float _taxFiveRate;
    private boolean _taxFiveApplyState;
    private int _taxFiveGlCode;
    private String _taxSixDesc;
    private float _taxSixRate;
    private boolean _taxSixApplyState;
    private int _taxSixGlCode;
    private String _taxSevenDesc;
    private float _taxSevenRate;
    private boolean _taxSevenApplyState;
    private int _taxSevenGlCode;
    private String _taxEightDesc;
    private float _taxEightRate;
    private boolean _taxEightApplyState;
    private int _taxEightGlCode;
    private String _taxNineDesc;
    private float _taxNineRate;
    private boolean _taxNineApplyState;
    private int _taxNineGlCode;
    private String _taxTenDesc;
    private float _taxTenRate;
    private boolean _taxTenApplyState;
    private int _taxTenGlCode;
}