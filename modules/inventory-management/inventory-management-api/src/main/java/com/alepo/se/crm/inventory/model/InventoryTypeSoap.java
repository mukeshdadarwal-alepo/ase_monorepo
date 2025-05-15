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
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.inventory.service.http.InventoryTypeServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class InventoryTypeSoap implements Serializable
{

    public static InventoryTypeSoap toSoapModel(InventoryType model)
    {
        InventoryTypeSoap soapModel = new InventoryTypeSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setInventoryTypeIndex(model.getInventoryTypeIndex());
        soapModel.setInventoryTypeName(model.getInventoryTypeName());
        soapModel.setDescription(model.getDescription());
        soapModel.setCategory(model.getCategory());
        soapModel.setSubcategory(model.getSubcategory());
        soapModel.setQuarantinePeriod(model.getQuarantinePeriod());
        soapModel.setThreshold(model.getThreshold());
        soapModel.setInputDataLabel1(model.getInputDataLabel1());
        soapModel.setInputDataLabel2(model.getInputDataLabel2());
        soapModel.setInputDataLabel3(model.getInputDataLabel3());
        soapModel.setInputDataLabel4(model.getInputDataLabel4());
        soapModel.setInputDataLabel5(model.getInputDataLabel5());
        soapModel.setInputDataLabel6(model.getInputDataLabel6());
        soapModel.setInputDataLabel7(model.getInputDataLabel7());
        soapModel.setInputDataLabel8(model.getInputDataLabel8());
        soapModel.setInputDataLabel9(model.getInputDataLabel9());
        soapModel.setInputDataLabel10(model.getInputDataLabel10());
        soapModel.setInputDataLabel11(model.getInputDataLabel11());
        soapModel.setInputDataLabel12(model.getInputDataLabel12());
        soapModel.setInputDataLabel13(model.getInputDataLabel13());
        soapModel.setInputDataLabel14(model.getInputDataLabel14());
        soapModel.setInputDataLabel15(model.getInputDataLabel15());
        soapModel.setInputDataLabel16(model.getInputDataLabel16());
        soapModel.setInputDataLabel17(model.getInputDataLabel17());
        soapModel.setInputDataLabel18(model.getInputDataLabel18());
        soapModel.setInputDataLabel19(model.getInputDataLabel19());
        soapModel.setInputDataLabel20(model.getInputDataLabel20());
        soapModel.setInputDataLabel21(model.getInputDataLabel21());
        soapModel.setInputDataLabel22(model.getInputDataLabel22());
        soapModel.setInputDataLabel23(model.getInputDataLabel23());
        soapModel.setInputDataLabel24(model.getInputDataLabel24());
        soapModel.setInputDataLabel25(model.getInputDataLabel25());
        soapModel.setInputDataLabel26(model.getInputDataLabel26());
        soapModel.setInputDataLabel27(model.getInputDataLabel27());
        soapModel.setInputDataLabel28(model.getInputDataLabel28());
        soapModel.setInputDataLabel29(model.getInputDataLabel29());
        soapModel.setInputDataLabel30(model.getInputDataLabel30());
        soapModel.setCost(model.getCost());
        soapModel.setIsSaleable(model.isIsSaleable());
        soapModel.setSaleableTag(model.getSaleableTag());
        soapModel.setTotalCapacity(model.getTotalCapacity());
        soapModel.setIsAutoAccept(model.isIsAutoAccept());
        return soapModel;
    }


    public static InventoryTypeSoap[] toSoapModels(InventoryType[] models)
    {
        InventoryTypeSoap[] soapModels = new InventoryTypeSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static InventoryTypeSoap[][] toSoapModels(InventoryType[][] models)
    {
        InventoryTypeSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new InventoryTypeSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new InventoryTypeSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static InventoryTypeSoap[] toSoapModels(List<InventoryType> models)
    {
        List<InventoryTypeSoap> soapModels = new ArrayList<InventoryTypeSoap>(models.size());
        for (InventoryType model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new InventoryTypeSoap[soapModels.size()]);
    }


    public InventoryTypeSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _inventoryTypeIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setInventoryTypeIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getInventoryTypeIndex()
    {
        return _inventoryTypeIndex;
    }


    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        _inventoryTypeIndex = inventoryTypeIndex;
    }


    public String getInventoryTypeName()
    {
        return _inventoryTypeName;
    }


    public void setInventoryTypeName(String inventoryTypeName)
    {
        _inventoryTypeName = inventoryTypeName;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public Integer getCategory()
    {
        return _category;
    }


    public void setCategory(Integer category)
    {
        _category = category;
    }


    public Integer getSubcategory()
    {
        return _subcategory;
    }


    public void setSubcategory(Integer subcategory)
    {
        _subcategory = subcategory;
    }


    public Integer getQuarantinePeriod()
    {
        return _quarantinePeriod;
    }


    public void setQuarantinePeriod(Integer quarantinePeriod)
    {
        _quarantinePeriod = quarantinePeriod;
    }


    public Integer getThreshold()
    {
        return _threshold;
    }


    public void setThreshold(Integer threshold)
    {
        _threshold = threshold;
    }


    public String getInputDataLabel1()
    {
        return _inputDataLabel1;
    }


    public void setInputDataLabel1(String inputDataLabel1)
    {
        _inputDataLabel1 = inputDataLabel1;
    }


    public String getInputDataLabel2()
    {
        return _inputDataLabel2;
    }


    public void setInputDataLabel2(String inputDataLabel2)
    {
        _inputDataLabel2 = inputDataLabel2;
    }


    public String getInputDataLabel3()
    {
        return _inputDataLabel3;
    }


    public void setInputDataLabel3(String inputDataLabel3)
    {
        _inputDataLabel3 = inputDataLabel3;
    }


    public String getInputDataLabel4()
    {
        return _inputDataLabel4;
    }


    public void setInputDataLabel4(String inputDataLabel4)
    {
        _inputDataLabel4 = inputDataLabel4;
    }


    public String getInputDataLabel5()
    {
        return _inputDataLabel5;
    }


    public void setInputDataLabel5(String inputDataLabel5)
    {
        _inputDataLabel5 = inputDataLabel5;
    }


    public String getInputDataLabel6()
    {
        return _inputDataLabel6;
    }


    public void setInputDataLabel6(String inputDataLabel6)
    {
        _inputDataLabel6 = inputDataLabel6;
    }


    public String getInputDataLabel7()
    {
        return _inputDataLabel7;
    }


    public void setInputDataLabel7(String inputDataLabel7)
    {
        _inputDataLabel7 = inputDataLabel7;
    }


    public String getInputDataLabel8()
    {
        return _inputDataLabel8;
    }


    public void setInputDataLabel8(String inputDataLabel8)
    {
        _inputDataLabel8 = inputDataLabel8;
    }


    public String getInputDataLabel9()
    {
        return _inputDataLabel9;
    }


    public void setInputDataLabel9(String inputDataLabel9)
    {
        _inputDataLabel9 = inputDataLabel9;
    }


    public String getInputDataLabel10()
    {
        return _inputDataLabel10;
    }


    public void setInputDataLabel10(String inputDataLabel10)
    {
        _inputDataLabel10 = inputDataLabel10;
    }


    public String getInputDataLabel11()
    {
        return _inputDataLabel11;
    }


    public void setInputDataLabel11(String inputDataLabel11)
    {
        _inputDataLabel11 = inputDataLabel11;
    }


    public String getInputDataLabel12()
    {
        return _inputDataLabel12;
    }


    public void setInputDataLabel12(String inputDataLabel12)
    {
        _inputDataLabel12 = inputDataLabel12;
    }


    public String getInputDataLabel13()
    {
        return _inputDataLabel13;
    }


    public void setInputDataLabel13(String inputDataLabel13)
    {
        _inputDataLabel13 = inputDataLabel13;
    }


    public String getInputDataLabel14()
    {
        return _inputDataLabel14;
    }


    public void setInputDataLabel14(String inputDataLabel14)
    {
        _inputDataLabel14 = inputDataLabel14;
    }


    public String getInputDataLabel15()
    {
        return _inputDataLabel15;
    }


    public void setInputDataLabel15(String inputDataLabel15)
    {
        _inputDataLabel15 = inputDataLabel15;
    }


    public String getInputDataLabel16()
    {
        return _inputDataLabel16;
    }


    public void setInputDataLabel16(String inputDataLabel16)
    {
        _inputDataLabel16 = inputDataLabel16;
    }


    public String getInputDataLabel17()
    {
        return _inputDataLabel17;
    }


    public void setInputDataLabel17(String inputDataLabel17)
    {
        _inputDataLabel17 = inputDataLabel17;
    }


    public String getInputDataLabel18()
    {
        return _inputDataLabel18;
    }


    public void setInputDataLabel18(String inputDataLabel18)
    {
        _inputDataLabel18 = inputDataLabel18;
    }


    public String getInputDataLabel19()
    {
        return _inputDataLabel19;
    }


    public void setInputDataLabel19(String inputDataLabel19)
    {
        _inputDataLabel19 = inputDataLabel19;
    }


    public String getInputDataLabel20()
    {
        return _inputDataLabel20;
    }


    public void setInputDataLabel20(String inputDataLabel20)
    {
        _inputDataLabel20 = inputDataLabel20;
    }


    public String getInputDataLabel21()
    {
        return _inputDataLabel21;
    }


    public void setInputDataLabel21(String inputDataLabel21)
    {
        _inputDataLabel21 = inputDataLabel21;
    }


    public String getInputDataLabel22()
    {
        return _inputDataLabel22;
    }


    public void setInputDataLabel22(String inputDataLabel22)
    {
        _inputDataLabel22 = inputDataLabel22;
    }


    public String getInputDataLabel23()
    {
        return _inputDataLabel23;
    }


    public void setInputDataLabel23(String inputDataLabel23)
    {
        _inputDataLabel23 = inputDataLabel23;
    }


    public String getInputDataLabel24()
    {
        return _inputDataLabel24;
    }


    public void setInputDataLabel24(String inputDataLabel24)
    {
        _inputDataLabel24 = inputDataLabel24;
    }


    public String getInputDataLabel25()
    {
        return _inputDataLabel25;
    }


    public void setInputDataLabel25(String inputDataLabel25)
    {
        _inputDataLabel25 = inputDataLabel25;
    }


    public String getInputDataLabel26()
    {
        return _inputDataLabel26;
    }


    public void setInputDataLabel26(String inputDataLabel26)
    {
        _inputDataLabel26 = inputDataLabel26;
    }


    public String getInputDataLabel27()
    {
        return _inputDataLabel27;
    }


    public void setInputDataLabel27(String inputDataLabel27)
    {
        _inputDataLabel27 = inputDataLabel27;
    }


    public String getInputDataLabel28()
    {
        return _inputDataLabel28;
    }


    public void setInputDataLabel28(String inputDataLabel28)
    {
        _inputDataLabel28 = inputDataLabel28;
    }


    public String getInputDataLabel29()
    {
        return _inputDataLabel29;
    }


    public void setInputDataLabel29(String inputDataLabel29)
    {
        _inputDataLabel29 = inputDataLabel29;
    }


    public String getInputDataLabel30()
    {
        return _inputDataLabel30;
    }


    public void setInputDataLabel30(String inputDataLabel30)
    {
        _inputDataLabel30 = inputDataLabel30;
    }


    public double getCost()
    {
        return _cost;
    }


    public void setCost(double cost)
    {
        _cost = cost;
    }


    public boolean getIsSaleable()
    {
        return _isSaleable;
    }


    public boolean isIsSaleable()
    {
        return _isSaleable;
    }


    public void setIsSaleable(boolean isSaleable)
    {
        _isSaleable = isSaleable;
    }


    public String getSaleableTag()
    {
        return _saleableTag;
    }


    public void setSaleableTag(String saleableTag)
    {
        _saleableTag = saleableTag;
    }


    public int getTotalCapacity()
    {
        return _totalCapacity;
    }


    public void setTotalCapacity(int totalCapacity)
    {
        _totalCapacity = totalCapacity;
    }


    public boolean getIsAutoAccept()
    {
        return _isAutoAccept;
    }


    public boolean isIsAutoAccept()
    {
        return _isAutoAccept;
    }


    public void setIsAutoAccept(boolean isAutoAccept)
    {
        _isAutoAccept = isAutoAccept;
    }

    private long _companyId;
    private long _inventoryTypeIndex;
    private String _inventoryTypeName;
    private String _description;
    private Integer _category;
    private Integer _subcategory;
    private Integer _quarantinePeriod;
    private Integer _threshold;
    private String _inputDataLabel1;
    private String _inputDataLabel2;
    private String _inputDataLabel3;
    private String _inputDataLabel4;
    private String _inputDataLabel5;
    private String _inputDataLabel6;
    private String _inputDataLabel7;
    private String _inputDataLabel8;
    private String _inputDataLabel9;
    private String _inputDataLabel10;
    private String _inputDataLabel11;
    private String _inputDataLabel12;
    private String _inputDataLabel13;
    private String _inputDataLabel14;
    private String _inputDataLabel15;
    private String _inputDataLabel16;
    private String _inputDataLabel17;
    private String _inputDataLabel18;
    private String _inputDataLabel19;
    private String _inputDataLabel20;
    private String _inputDataLabel21;
    private String _inputDataLabel22;
    private String _inputDataLabel23;
    private String _inputDataLabel24;
    private String _inputDataLabel25;
    private String _inputDataLabel26;
    private String _inputDataLabel27;
    private String _inputDataLabel28;
    private String _inputDataLabel29;
    private String _inputDataLabel30;
    private double _cost;
    private boolean _isSaleable;
    private String _saleableTag;
    private int _totalCapacity;
    private boolean _isAutoAccept;
}