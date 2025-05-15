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
package com.alepo.se.crm.billing.model;

import com.alepo.se.crm.billing.service.persistence.BillsSectionsPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.billing.service.http.BillsSectionsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BillsSectionsSoap implements Serializable
{

    public static BillsSectionsSoap toSoapModel(BillsSections model)
    {
        BillsSectionsSoap soapModel = new BillsSectionsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setBillSectionIndex(model.getBillSectionIndex());
        soapModel.setBillIndex(model.getBillIndex());
        soapModel.setType(model.getType());
        soapModel.setCharge(model.getCharge());
        soapModel.setInfoOne(model.getInfoOne());
        soapModel.setInfoTwo(model.getInfoTwo());
        soapModel.setInfoThree(model.getInfoThree());
        soapModel.setRemark(model.getRemark());
        soapModel.setGlCode(model.getGlCode());
        soapModel.setForeignCurrencyCharge(model.getForeignCurrencyCharge());
        soapModel.setCustomField1(model.getCustomField1());
        soapModel.setCustomField2(model.getCustomField2());
        soapModel.setCustomField3(model.getCustomField3());
        soapModel.setCustomField4(model.getCustomField4());
        soapModel.setCustomField5(model.getCustomField5());
        soapModel.setServiceTransactionIndex(model.getServiceTransactionIndex());
        soapModel.setServiceOptionIndex(model.getServiceOptionIndex());
        soapModel.setProductIndex(model.getProductIndex());
        soapModel.setServiceIdentifier(model.getServiceIdentifier());
        return soapModel;
    }


    public static BillsSectionsSoap[] toSoapModels(BillsSections[] models)
    {
        BillsSectionsSoap[] soapModels = new BillsSectionsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static BillsSectionsSoap[][] toSoapModels(BillsSections[][] models)
    {
        BillsSectionsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new BillsSectionsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new BillsSectionsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static BillsSectionsSoap[] toSoapModels(List<BillsSections> models)
    {
        List<BillsSectionsSoap> soapModels = new ArrayList<BillsSectionsSoap>(models.size());
        for (BillsSections model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new BillsSectionsSoap[soapModels.size()]);
    }


    public BillsSectionsSoap()
    {
    }


    public BillsSectionsPK getPrimaryKey()
    {
        return new BillsSectionsPK(_billSectionIndex, _billIndex);
    }


    public void setPrimaryKey(BillsSectionsPK pk)
    {
        setBillSectionIndex(pk.billSectionIndex);
        setBillIndex(pk.billIndex);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getBillSectionIndex()
    {
        return _billSectionIndex;
    }


    public void setBillSectionIndex(long billSectionIndex)
    {
        _billSectionIndex = billSectionIndex;
    }


    public int getBillIndex()
    {
        return _billIndex;
    }


    public void setBillIndex(int billIndex)
    {
        _billIndex = billIndex;
    }


    public int getType()
    {
        return _type;
    }


    public void setType(int type)
    {
        _type = type;
    }


    public float getCharge()
    {
        return _charge;
    }


    public void setCharge(float charge)
    {
        _charge = charge;
    }


    public int getInfoOne()
    {
        return _infoOne;
    }


    public void setInfoOne(int infoOne)
    {
        _infoOne = infoOne;
    }


    public int getInfoTwo()
    {
        return _infoTwo;
    }


    public void setInfoTwo(int infoTwo)
    {
        _infoTwo = infoTwo;
    }


    public int getInfoThree()
    {
        return _infoThree;
    }


    public void setInfoThree(int infoThree)
    {
        _infoThree = infoThree;
    }


    public String getRemark()
    {
        return _remark;
    }


    public void setRemark(String remark)
    {
        _remark = remark;
    }


    public int getGlCode()
    {
        return _glCode;
    }


    public void setGlCode(int glCode)
    {
        _glCode = glCode;
    }


    public float getForeignCurrencyCharge()
    {
        return _foreignCurrencyCharge;
    }


    public void setForeignCurrencyCharge(float foreignCurrencyCharge)
    {
        _foreignCurrencyCharge = foreignCurrencyCharge;
    }


    public String getCustomField1()
    {
        return _customField1;
    }


    public void setCustomField1(String customField1)
    {
        _customField1 = customField1;
    }


    public String getCustomField2()
    {
        return _customField2;
    }


    public void setCustomField2(String customField2)
    {
        _customField2 = customField2;
    }


    public String getCustomField3()
    {
        return _customField3;
    }


    public void setCustomField3(String customField3)
    {
        _customField3 = customField3;
    }


    public String getCustomField4()
    {
        return _customField4;
    }


    public void setCustomField4(String customField4)
    {
        _customField4 = customField4;
    }


    public String getCustomField5()
    {
        return _customField5;
    }


    public void setCustomField5(String customField5)
    {
        _customField5 = customField5;
    }


    public Long getServiceTransactionIndex()
    {
        return _serviceTransactionIndex;
    }


    public void setServiceTransactionIndex(Long serviceTransactionIndex)
    {
        _serviceTransactionIndex = serviceTransactionIndex;
    }


    public int getServiceOptionIndex()
    {
        return _serviceOptionIndex;
    }


    public void setServiceOptionIndex(int serviceOptionIndex)
    {
        _serviceOptionIndex = serviceOptionIndex;
    }


    public int getProductIndex()
    {
        return _productIndex;
    }


    public void setProductIndex(int productIndex)
    {
        _productIndex = productIndex;
    }


    public String getServiceIdentifier()
    {
        return _serviceIdentifier;
    }


    public void setServiceIdentifier(String serviceIdentifier)
    {
        _serviceIdentifier = serviceIdentifier;
    }

    private long _companyId;
    private long _billSectionIndex;
    private int _billIndex;
    private int _type;
    private float _charge;
    private int _infoOne;
    private int _infoTwo;
    private int _infoThree;
    private String _remark;
    private int _glCode;
    private float _foreignCurrencyCharge;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private Long _serviceTransactionIndex;
    private int _serviceOptionIndex;
    private int _productIndex;
    private String _serviceIdentifier;
}