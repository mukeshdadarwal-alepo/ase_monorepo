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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.ContractServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ContractSoap implements Serializable
{

    public static ContractSoap toSoapModel(Contract model)
    {
        ContractSoap soapModel = new ContractSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setContractIndex(model.getContractIndex());
        soapModel.setName(model.getName());
        soapModel.setDescription(model.getDescription());
        soapModel.setTenure(model.getTenure());
        soapModel.setAvailableFrom(model.getAvailableFrom());
        soapModel.setWithdrawOn(model.getWithdrawOn());
        soapModel.setCustomField1(model.getCustomField1());
        soapModel.setCustomField2(model.getCustomField2());
        soapModel.setCustomField3(model.getCustomField3());
        soapModel.setCustomField4(model.getCustomField4());
        soapModel.setCustomField5(model.getCustomField5());
        soapModel.setCustomNumField1(model.getCustomNumField1());
        soapModel.setCustomNumField2(model.getCustomNumField2());
        soapModel.setCustomNumField3(model.getCustomNumField3());
        soapModel.setCustomNumField4(model.getCustomNumField4());
        soapModel.setCustomNumField5(model.getCustomNumField5());
        soapModel.setCustomNumField6(model.getCustomNumField6());
        soapModel.setCustomNumField7(model.getCustomNumField7());
        soapModel.setCustomNumField8(model.getCustomNumField8());
        soapModel.setCustomNumField9(model.getCustomNumField9());
        soapModel.setCustomNumField10(model.getCustomNumField10());
        soapModel.setCustomDate1(model.getCustomDate1());
        soapModel.setCustomDate2(model.getCustomDate2());
        soapModel.setCustomDate3(model.getCustomDate3());
        soapModel.setCustomDate4(model.getCustomDate4());
        soapModel.setCustomDate5(model.getCustomDate5());
        return soapModel;
    }


    public static ContractSoap[] toSoapModels(Contract[] models)
    {
        ContractSoap[] soapModels = new ContractSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ContractSoap[][] toSoapModels(Contract[][] models)
    {
        ContractSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ContractSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ContractSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ContractSoap[] toSoapModels(List<Contract> models)
    {
        List<ContractSoap> soapModels = new ArrayList<ContractSoap>(models.size());
        for (Contract model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ContractSoap[soapModels.size()]);
    }


    public ContractSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _contractIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setContractIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getContractIndex()
    {
        return _contractIndex;
    }


    public void setContractIndex(long contractIndex)
    {
        _contractIndex = contractIndex;
    }


    public String getName()
    {
        return _name;
    }


    public void setName(String name)
    {
        _name = name;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public int getTenure()
    {
        return _tenure;
    }


    public void setTenure(int tenure)
    {
        _tenure = tenure;
    }


    public Date getAvailableFrom()
    {
        return _availableFrom;
    }


    public void setAvailableFrom(Date availableFrom)
    {
        _availableFrom = availableFrom;
    }


    public Date getWithdrawOn()
    {
        return _withdrawOn;
    }


    public void setWithdrawOn(Date withdrawOn)
    {
        _withdrawOn = withdrawOn;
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


    public double getCustomNumField1()
    {
        return _customNumField1;
    }


    public void setCustomNumField1(double customNumField1)
    {
        _customNumField1 = customNumField1;
    }


    public double getCustomNumField2()
    {
        return _customNumField2;
    }


    public void setCustomNumField2(double customNumField2)
    {
        _customNumField2 = customNumField2;
    }


    public double getCustomNumField3()
    {
        return _customNumField3;
    }


    public void setCustomNumField3(double customNumField3)
    {
        _customNumField3 = customNumField3;
    }


    public double getCustomNumField4()
    {
        return _customNumField4;
    }


    public void setCustomNumField4(double customNumField4)
    {
        _customNumField4 = customNumField4;
    }


    public double getCustomNumField5()
    {
        return _customNumField5;
    }


    public void setCustomNumField5(double customNumField5)
    {
        _customNumField5 = customNumField5;
    }


    public long getCustomNumField6()
    {
        return _customNumField6;
    }


    public void setCustomNumField6(long customNumField6)
    {
        _customNumField6 = customNumField6;
    }


    public long getCustomNumField7()
    {
        return _customNumField7;
    }


    public void setCustomNumField7(long customNumField7)
    {
        _customNumField7 = customNumField7;
    }


    public long getCustomNumField8()
    {
        return _customNumField8;
    }


    public void setCustomNumField8(long customNumField8)
    {
        _customNumField8 = customNumField8;
    }


    public long getCustomNumField9()
    {
        return _customNumField9;
    }


    public void setCustomNumField9(long customNumField9)
    {
        _customNumField9 = customNumField9;
    }


    public long getCustomNumField10()
    {
        return _customNumField10;
    }


    public void setCustomNumField10(long customNumField10)
    {
        _customNumField10 = customNumField10;
    }


    public Date getCustomDate1()
    {
        return _customDate1;
    }


    public void setCustomDate1(Date customDate1)
    {
        _customDate1 = customDate1;
    }


    public Date getCustomDate2()
    {
        return _customDate2;
    }


    public void setCustomDate2(Date customDate2)
    {
        _customDate2 = customDate2;
    }


    public Date getCustomDate3()
    {
        return _customDate3;
    }


    public void setCustomDate3(Date customDate3)
    {
        _customDate3 = customDate3;
    }


    public Date getCustomDate4()
    {
        return _customDate4;
    }


    public void setCustomDate4(Date customDate4)
    {
        _customDate4 = customDate4;
    }


    public Date getCustomDate5()
    {
        return _customDate5;
    }


    public void setCustomDate5(Date customDate5)
    {
        _customDate5 = customDate5;
    }

    private long _companyId;
    private long _contractIndex;
    private String _name;
    private String _description;
    private int _tenure;
    private Date _availableFrom;
    private Date _withdrawOn;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private double _customNumField1;
    private double _customNumField2;
    private double _customNumField3;
    private double _customNumField4;
    private double _customNumField5;
    private long _customNumField6;
    private long _customNumField7;
    private long _customNumField8;
    private long _customNumField9;
    private long _customNumField10;
    private Date _customDate1;
    private Date _customDate2;
    private Date _customDate3;
    private Date _customDate4;
    private Date _customDate5;
}