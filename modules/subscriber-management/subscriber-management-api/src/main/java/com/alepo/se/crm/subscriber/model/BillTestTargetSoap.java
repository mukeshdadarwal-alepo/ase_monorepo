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
package com.alepo.se.crm.subscriber.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.BillTestTargetServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BillTestTargetSoap implements Serializable
{

    public static BillTestTargetSoap toSoapModel(BillTestTarget model)
    {
        BillTestTargetSoap soapModel = new BillTestTargetSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setBillTestTargetIndex(model.getBillTestTargetIndex());
        soapModel.setBillTestTargetName(model.getBillTestTargetName());
        soapModel.setBillTestTargetDescription(model.getBillTestTargetDescription());
        soapModel.setCreatedDate(model.getCreatedDate());
        soapModel.setCreatedBy(model.getCreatedBy());
        soapModel.setUpdatedDate(model.getUpdatedDate());
        soapModel.setUpdatedBy(model.getUpdatedBy());
        soapModel.setCustomfield1(model.getCustomfield1());
        soapModel.setCustomfield2(model.getCustomfield2());
        soapModel.setCustomfield3(model.getCustomfield3());
        soapModel.setCustomfield4(model.getCustomfield4());
        soapModel.setCustomfield5(model.getCustomfield5());
        soapModel.setCustomNumField1(model.getCustomNumField1());
        soapModel.setCustomNumField2(model.getCustomNumField2());
        soapModel.setCustomNumField3(model.getCustomNumField3());
        soapModel.setCustomNumField4(model.getCustomNumField4());
        soapModel.setCustomNumField5(model.getCustomNumField5());
        soapModel.setCustomDate1(model.getCustomDate1());
        soapModel.setCustomDate2(model.getCustomDate2());
        soapModel.setCustomDate3(model.getCustomDate3());
        soapModel.setCustomDate4(model.getCustomDate4());
        soapModel.setCustomDate5(model.getCustomDate5());
        return soapModel;
    }


    public static BillTestTargetSoap[] toSoapModels(BillTestTarget[] models)
    {
        BillTestTargetSoap[] soapModels = new BillTestTargetSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static BillTestTargetSoap[][] toSoapModels(BillTestTarget[][] models)
    {
        BillTestTargetSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new BillTestTargetSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new BillTestTargetSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static BillTestTargetSoap[] toSoapModels(List<BillTestTarget> models)
    {
        List<BillTestTargetSoap> soapModels = new ArrayList<BillTestTargetSoap>(models.size());
        for (BillTestTarget model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new BillTestTargetSoap[soapModels.size()]);
    }


    public BillTestTargetSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _billTestTargetIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setBillTestTargetIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getBillTestTargetIndex()
    {
        return _billTestTargetIndex;
    }


    public void setBillTestTargetIndex(long billTestTargetIndex)
    {
        _billTestTargetIndex = billTestTargetIndex;
    }


    public String getBillTestTargetName()
    {
        return _billTestTargetName;
    }


    public void setBillTestTargetName(String billTestTargetName)
    {
        _billTestTargetName = billTestTargetName;
    }


    public String getBillTestTargetDescription()
    {
        return _billTestTargetDescription;
    }


    public void setBillTestTargetDescription(String billTestTargetDescription)
    {
        _billTestTargetDescription = billTestTargetDescription;
    }


    public Date getCreatedDate()
    {
        return _createdDate;
    }


    public void setCreatedDate(Date createdDate)
    {
        _createdDate = createdDate;
    }


    public String getCreatedBy()
    {
        return _createdBy;
    }


    public void setCreatedBy(String createdBy)
    {
        _createdBy = createdBy;
    }


    public Date getUpdatedDate()
    {
        return _updatedDate;
    }


    public void setUpdatedDate(Date updatedDate)
    {
        _updatedDate = updatedDate;
    }


    public String getUpdatedBy()
    {
        return _updatedBy;
    }


    public void setUpdatedBy(String updatedBy)
    {
        _updatedBy = updatedBy;
    }


    public String getCustomfield1()
    {
        return _customfield1;
    }


    public void setCustomfield1(String customfield1)
    {
        _customfield1 = customfield1;
    }


    public String getCustomfield2()
    {
        return _customfield2;
    }


    public void setCustomfield2(String customfield2)
    {
        _customfield2 = customfield2;
    }


    public String getCustomfield3()
    {
        return _customfield3;
    }


    public void setCustomfield3(String customfield3)
    {
        _customfield3 = customfield3;
    }


    public String getCustomfield4()
    {
        return _customfield4;
    }


    public void setCustomfield4(String customfield4)
    {
        _customfield4 = customfield4;
    }


    public String getCustomfield5()
    {
        return _customfield5;
    }


    public void setCustomfield5(String customfield5)
    {
        _customfield5 = customfield5;
    }


    public long getCustomNumField1()
    {
        return _customNumField1;
    }


    public void setCustomNumField1(long customNumField1)
    {
        _customNumField1 = customNumField1;
    }


    public long getCustomNumField2()
    {
        return _customNumField2;
    }


    public void setCustomNumField2(long customNumField2)
    {
        _customNumField2 = customNumField2;
    }


    public long getCustomNumField3()
    {
        return _customNumField3;
    }


    public void setCustomNumField3(long customNumField3)
    {
        _customNumField3 = customNumField3;
    }


    public long getCustomNumField4()
    {
        return _customNumField4;
    }


    public void setCustomNumField4(long customNumField4)
    {
        _customNumField4 = customNumField4;
    }


    public long getCustomNumField5()
    {
        return _customNumField5;
    }


    public void setCustomNumField5(long customNumField5)
    {
        _customNumField5 = customNumField5;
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
    private long _billTestTargetIndex;
    private String _billTestTargetName;
    private String _billTestTargetDescription;
    private Date _createdDate;
    private String _createdBy;
    private Date _updatedDate;
    private String _updatedBy;
    private String _customfield1;
    private String _customfield2;
    private String _customfield3;
    private String _customfield4;
    private String _customfield5;
    private long _customNumField1;
    private long _customNumField2;
    private long _customNumField3;
    private long _customNumField4;
    private long _customNumField5;
    private Date _customDate1;
    private Date _customDate2;
    private Date _customDate3;
    private Date _customDate4;
    private Date _customDate5;
}