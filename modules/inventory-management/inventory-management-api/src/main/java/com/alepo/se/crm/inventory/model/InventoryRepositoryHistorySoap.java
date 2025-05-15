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
package com.alepo.se.crm.inventory.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.inventory.service.http.InventoryRepositoryHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class InventoryRepositoryHistorySoap implements Serializable
{

    public static InventoryRepositoryHistorySoap toSoapModel(InventoryRepositoryHistory model)
    {
        InventoryRepositoryHistorySoap soapModel = new InventoryRepositoryHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setInventoryRepositoryHistoryIndex(model.getInventoryRepositoryHistoryIndex());
        soapModel.setInventoryRepositoryIndex(model.getInventoryRepositoryIndex());
        soapModel.setQuarantinePeriod(model.getQuarantinePeriod());
        soapModel.setReleaseDate(model.getReleaseDate());
        soapModel.setOperation(model.getOperation());
        soapModel.setPerformedOn(model.getPerformedOn());
        soapModel.setPerformedBy(model.getPerformedBy());
        soapModel.setPerformedByType(model.getPerformedByType());
        soapModel.setToLocation(model.getToLocation());
        soapModel.setToLocationType(model.getToLocationType());
        soapModel.setFromLocation(model.getFromLocation());
        soapModel.setFromLocationType(model.getFromLocationType());
        soapModel.setOldStatus(model.getOldStatus());
        soapModel.setNewStatus(model.getNewStatus());
        soapModel.setOldEsimStatus(model.getOldEsimStatus());
        soapModel.setNewEsimStatus(model.getNewEsimStatus());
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
        soapModel.setCustomDate1(model.getCustomDate1());
        soapModel.setCustomDate2(model.getCustomDate2());
        soapModel.setCustomDate3(model.getCustomDate3());
        soapModel.setCustomDate4(model.getCustomDate4());
        soapModel.setCustomDate5(model.getCustomDate5());
        return soapModel;
    }


    public static InventoryRepositoryHistorySoap[] toSoapModels(InventoryRepositoryHistory[] models)
    {
        InventoryRepositoryHistorySoap[] soapModels = new InventoryRepositoryHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static InventoryRepositoryHistorySoap[][] toSoapModels(InventoryRepositoryHistory[][] models)
    {
        InventoryRepositoryHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new InventoryRepositoryHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new InventoryRepositoryHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static InventoryRepositoryHistorySoap[] toSoapModels(List<InventoryRepositoryHistory> models)
    {
        List<InventoryRepositoryHistorySoap> soapModels = new ArrayList<InventoryRepositoryHistorySoap>(models.size());
        for (InventoryRepositoryHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new InventoryRepositoryHistorySoap[soapModels.size()]);
    }


    public InventoryRepositoryHistorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _inventoryRepositoryHistoryIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setInventoryRepositoryHistoryIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getInventoryRepositoryHistoryIndex()
    {
        return _inventoryRepositoryHistoryIndex;
    }


    public void setInventoryRepositoryHistoryIndex(long inventoryRepositoryHistoryIndex)
    {
        _inventoryRepositoryHistoryIndex = inventoryRepositoryHistoryIndex;
    }


    public long getInventoryRepositoryIndex()
    {
        return _inventoryRepositoryIndex;
    }


    public void setInventoryRepositoryIndex(long inventoryRepositoryIndex)
    {
        _inventoryRepositoryIndex = inventoryRepositoryIndex;
    }


    public int getQuarantinePeriod()
    {
        return _quarantinePeriod;
    }


    public void setQuarantinePeriod(int quarantinePeriod)
    {
        _quarantinePeriod = quarantinePeriod;
    }


    public Date getReleaseDate()
    {
        return _releaseDate;
    }


    public void setReleaseDate(Date releaseDate)
    {
        _releaseDate = releaseDate;
    }


    public String getOperation()
    {
        return _operation;
    }


    public void setOperation(String operation)
    {
        _operation = operation;
    }


    public Date getPerformedOn()
    {
        return _performedOn;
    }


    public void setPerformedOn(Date performedOn)
    {
        _performedOn = performedOn;
    }


    public String getPerformedBy()
    {
        return _performedBy;
    }


    public void setPerformedBy(String performedBy)
    {
        _performedBy = performedBy;
    }


    public String getPerformedByType()
    {
        return _performedByType;
    }


    public void setPerformedByType(String performedByType)
    {
        _performedByType = performedByType;
    }


    public String getToLocation()
    {
        return _toLocation;
    }


    public void setToLocation(String toLocation)
    {
        _toLocation = toLocation;
    }


    public String getToLocationType()
    {
        return _toLocationType;
    }


    public void setToLocationType(String toLocationType)
    {
        _toLocationType = toLocationType;
    }


    public String getFromLocation()
    {
        return _fromLocation;
    }


    public void setFromLocation(String fromLocation)
    {
        _fromLocation = fromLocation;
    }


    public String getFromLocationType()
    {
        return _fromLocationType;
    }


    public void setFromLocationType(String fromLocationType)
    {
        _fromLocationType = fromLocationType;
    }


    public int getOldStatus()
    {
        return _oldStatus;
    }


    public void setOldStatus(int oldStatus)
    {
        _oldStatus = oldStatus;
    }


    public int getNewStatus()
    {
        return _newStatus;
    }


    public void setNewStatus(int newStatus)
    {
        _newStatus = newStatus;
    }


    public int getOldEsimStatus()
    {
        return _oldEsimStatus;
    }


    public void setOldEsimStatus(int oldEsimStatus)
    {
        _oldEsimStatus = oldEsimStatus;
    }


    public int getNewEsimStatus()
    {
        return _newEsimStatus;
    }


    public void setNewEsimStatus(int newEsimStatus)
    {
        _newEsimStatus = newEsimStatus;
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
    private long _inventoryRepositoryHistoryIndex;
    private long _inventoryRepositoryIndex;
    private int _quarantinePeriod;
    private Date _releaseDate;
    private String _operation;
    private Date _performedOn;
    private String _performedBy;
    private String _performedByType;
    private String _toLocation;
    private String _toLocationType;
    private String _fromLocation;
    private String _fromLocationType;
    private int _oldStatus;
    private int _newStatus;
    private int _oldEsimStatus;
    private int _newEsimStatus;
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
    private Date _customDate1;
    private Date _customDate2;
    private Date _customDate3;
    private Date _customDate4;
    private Date _customDate5;
}