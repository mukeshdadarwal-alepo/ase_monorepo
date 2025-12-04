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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link InventoryType}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryType
 * @generated
 */
public class InventoryTypeWrapper extends BaseModelWrapper<InventoryType> implements InventoryType, ModelWrapper<InventoryType>
{

    public InventoryTypeWrapper(InventoryType inventoryType)
    {
        super(inventoryType);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("inventoryTypeIndex", getInventoryTypeIndex());
        attributes.put("inventoryTypeName", getInventoryTypeName());
        attributes.put("description", getDescription());
        attributes.put("category", getCategory());
        attributes.put("subcategory", getSubcategory());
        attributes.put("quarantinePeriod", getQuarantinePeriod());
        attributes.put("threshold", getThreshold());
        attributes.put("inputDataLabel1", getInputDataLabel1());
        attributes.put("inputDataLabel2", getInputDataLabel2());
        attributes.put("inputDataLabel3", getInputDataLabel3());
        attributes.put("inputDataLabel4", getInputDataLabel4());
        attributes.put("inputDataLabel5", getInputDataLabel5());
        attributes.put("inputDataLabel6", getInputDataLabel6());
        attributes.put("inputDataLabel7", getInputDataLabel7());
        attributes.put("inputDataLabel8", getInputDataLabel8());
        attributes.put("inputDataLabel9", getInputDataLabel9());
        attributes.put("inputDataLabel10", getInputDataLabel10());
        attributes.put("inputDataLabel11", getInputDataLabel11());
        attributes.put("inputDataLabel12", getInputDataLabel12());
        attributes.put("inputDataLabel13", getInputDataLabel13());
        attributes.put("inputDataLabel14", getInputDataLabel14());
        attributes.put("inputDataLabel15", getInputDataLabel15());
        attributes.put("inputDataLabel16", getInputDataLabel16());
        attributes.put("inputDataLabel17", getInputDataLabel17());
        attributes.put("inputDataLabel18", getInputDataLabel18());
        attributes.put("inputDataLabel19", getInputDataLabel19());
        attributes.put("inputDataLabel20", getInputDataLabel20());
        attributes.put("inputDataLabel21", getInputDataLabel21());
        attributes.put("inputDataLabel22", getInputDataLabel22());
        attributes.put("inputDataLabel23", getInputDataLabel23());
        attributes.put("inputDataLabel24", getInputDataLabel24());
        attributes.put("inputDataLabel25", getInputDataLabel25());
        attributes.put("inputDataLabel26", getInputDataLabel26());
        attributes.put("inputDataLabel27", getInputDataLabel27());
        attributes.put("inputDataLabel28", getInputDataLabel28());
        attributes.put("inputDataLabel29", getInputDataLabel29());
        attributes.put("inputDataLabel30", getInputDataLabel30());
        attributes.put("cost", getCost());
        attributes.put("isSaleable", isIsSaleable());
        attributes.put("saleableTag", getSaleableTag());
        attributes.put("totalCapacity", getTotalCapacity());
        attributes.put("isAutoAccept", isIsAutoAccept());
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
        Long inventoryTypeIndex = (Long) attributes.get("inventoryTypeIndex");
        if (inventoryTypeIndex != null)
        {
            setInventoryTypeIndex(inventoryTypeIndex);
        }
        String inventoryTypeName = (String) attributes.get("inventoryTypeName");
        if (inventoryTypeName != null)
        {
            setInventoryTypeName(inventoryTypeName);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Integer category = (Integer) attributes.get("category");
        if (category != null)
        {
            setCategory(category);
        }
        Integer subcategory = (Integer) attributes.get("subcategory");
        if (subcategory != null)
        {
            setSubcategory(subcategory);
        }
        Integer quarantinePeriod = (Integer) attributes.get("quarantinePeriod");
        if (quarantinePeriod != null)
        {
            setQuarantinePeriod(quarantinePeriod);
        }
        Integer threshold = (Integer) attributes.get("threshold");
        if (threshold != null)
        {
            setThreshold(threshold);
        }
        String inputDataLabel1 = (String) attributes.get("inputDataLabel1");
        if (inputDataLabel1 != null)
        {
            setInputDataLabel1(inputDataLabel1);
        }
        String inputDataLabel2 = (String) attributes.get("inputDataLabel2");
        if (inputDataLabel2 != null)
        {
            setInputDataLabel2(inputDataLabel2);
        }
        String inputDataLabel3 = (String) attributes.get("inputDataLabel3");
        if (inputDataLabel3 != null)
        {
            setInputDataLabel3(inputDataLabel3);
        }
        String inputDataLabel4 = (String) attributes.get("inputDataLabel4");
        if (inputDataLabel4 != null)
        {
            setInputDataLabel4(inputDataLabel4);
        }
        String inputDataLabel5 = (String) attributes.get("inputDataLabel5");
        if (inputDataLabel5 != null)
        {
            setInputDataLabel5(inputDataLabel5);
        }
        String inputDataLabel6 = (String) attributes.get("inputDataLabel6");
        if (inputDataLabel6 != null)
        {
            setInputDataLabel6(inputDataLabel6);
        }
        String inputDataLabel7 = (String) attributes.get("inputDataLabel7");
        if (inputDataLabel7 != null)
        {
            setInputDataLabel7(inputDataLabel7);
        }
        String inputDataLabel8 = (String) attributes.get("inputDataLabel8");
        if (inputDataLabel8 != null)
        {
            setInputDataLabel8(inputDataLabel8);
        }
        String inputDataLabel9 = (String) attributes.get("inputDataLabel9");
        if (inputDataLabel9 != null)
        {
            setInputDataLabel9(inputDataLabel9);
        }
        String inputDataLabel10 = (String) attributes.get("inputDataLabel10");
        if (inputDataLabel10 != null)
        {
            setInputDataLabel10(inputDataLabel10);
        }
        String inputDataLabel11 = (String) attributes.get("inputDataLabel11");
        if (inputDataLabel11 != null)
        {
            setInputDataLabel11(inputDataLabel11);
        }
        String inputDataLabel12 = (String) attributes.get("inputDataLabel12");
        if (inputDataLabel12 != null)
        {
            setInputDataLabel12(inputDataLabel12);
        }
        String inputDataLabel13 = (String) attributes.get("inputDataLabel13");
        if (inputDataLabel13 != null)
        {
            setInputDataLabel13(inputDataLabel13);
        }
        String inputDataLabel14 = (String) attributes.get("inputDataLabel14");
        if (inputDataLabel14 != null)
        {
            setInputDataLabel14(inputDataLabel14);
        }
        String inputDataLabel15 = (String) attributes.get("inputDataLabel15");
        if (inputDataLabel15 != null)
        {
            setInputDataLabel15(inputDataLabel15);
        }
        String inputDataLabel16 = (String) attributes.get("inputDataLabel16");
        if (inputDataLabel16 != null)
        {
            setInputDataLabel16(inputDataLabel16);
        }
        String inputDataLabel17 = (String) attributes.get("inputDataLabel17");
        if (inputDataLabel17 != null)
        {
            setInputDataLabel17(inputDataLabel17);
        }
        String inputDataLabel18 = (String) attributes.get("inputDataLabel18");
        if (inputDataLabel18 != null)
        {
            setInputDataLabel18(inputDataLabel18);
        }
        String inputDataLabel19 = (String) attributes.get("inputDataLabel19");
        if (inputDataLabel19 != null)
        {
            setInputDataLabel19(inputDataLabel19);
        }
        String inputDataLabel20 = (String) attributes.get("inputDataLabel20");
        if (inputDataLabel20 != null)
        {
            setInputDataLabel20(inputDataLabel20);
        }
        String inputDataLabel21 = (String) attributes.get("inputDataLabel21");
        if (inputDataLabel21 != null)
        {
            setInputDataLabel21(inputDataLabel21);
        }
        String inputDataLabel22 = (String) attributes.get("inputDataLabel22");
        if (inputDataLabel22 != null)
        {
            setInputDataLabel22(inputDataLabel22);
        }
        String inputDataLabel23 = (String) attributes.get("inputDataLabel23");
        if (inputDataLabel23 != null)
        {
            setInputDataLabel23(inputDataLabel23);
        }
        String inputDataLabel24 = (String) attributes.get("inputDataLabel24");
        if (inputDataLabel24 != null)
        {
            setInputDataLabel24(inputDataLabel24);
        }
        String inputDataLabel25 = (String) attributes.get("inputDataLabel25");
        if (inputDataLabel25 != null)
        {
            setInputDataLabel25(inputDataLabel25);
        }
        String inputDataLabel26 = (String) attributes.get("inputDataLabel26");
        if (inputDataLabel26 != null)
        {
            setInputDataLabel26(inputDataLabel26);
        }
        String inputDataLabel27 = (String) attributes.get("inputDataLabel27");
        if (inputDataLabel27 != null)
        {
            setInputDataLabel27(inputDataLabel27);
        }
        String inputDataLabel28 = (String) attributes.get("inputDataLabel28");
        if (inputDataLabel28 != null)
        {
            setInputDataLabel28(inputDataLabel28);
        }
        String inputDataLabel29 = (String) attributes.get("inputDataLabel29");
        if (inputDataLabel29 != null)
        {
            setInputDataLabel29(inputDataLabel29);
        }
        String inputDataLabel30 = (String) attributes.get("inputDataLabel30");
        if (inputDataLabel30 != null)
        {
            setInputDataLabel30(inputDataLabel30);
        }
        Double cost = (Double) attributes.get("cost");
        if (cost != null)
        {
            setCost(cost);
        }
        Boolean isSaleable = (Boolean) attributes.get("isSaleable");
        if (isSaleable != null)
        {
            setIsSaleable(isSaleable);
        }
        String saleableTag = (String) attributes.get("saleableTag");
        if (saleableTag != null)
        {
            setSaleableTag(saleableTag);
        }
        Integer totalCapacity = (Integer) attributes.get("totalCapacity");
        if (totalCapacity != null)
        {
            setTotalCapacity(totalCapacity);
        }
        Boolean isAutoAccept = (Boolean) attributes.get("isAutoAccept");
        if (isAutoAccept != null)
        {
            setIsAutoAccept(isAutoAccept);
        }
    }


    /**
     * Returns the category of this inventory type.
     *
     * @return the category of this inventory type
     */
    @Override
    public Integer getCategory()
    {
        return model.getCategory();
    }


    /**
     * Returns the company ID of this inventory type.
     *
     * @return the company ID of this inventory type
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the cost of this inventory type.
     *
     * @return the cost of this inventory type
     */
    @Override
    public double getCost()
    {
        return model.getCost();
    }


    /**
     * Returns the description of this inventory type.
     *
     * @return the description of this inventory type
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the input data label1 of this inventory type.
     *
     * @return the input data label1 of this inventory type
     */
    @Override
    public String getInputDataLabel1()
    {
        return model.getInputDataLabel1();
    }


    /**
     * Returns the input data label10 of this inventory type.
     *
     * @return the input data label10 of this inventory type
     */
    @Override
    public String getInputDataLabel10()
    {
        return model.getInputDataLabel10();
    }


    /**
     * Returns the input data label11 of this inventory type.
     *
     * @return the input data label11 of this inventory type
     */
    @Override
    public String getInputDataLabel11()
    {
        return model.getInputDataLabel11();
    }


    /**
     * Returns the input data label12 of this inventory type.
     *
     * @return the input data label12 of this inventory type
     */
    @Override
    public String getInputDataLabel12()
    {
        return model.getInputDataLabel12();
    }


    /**
     * Returns the input data label13 of this inventory type.
     *
     * @return the input data label13 of this inventory type
     */
    @Override
    public String getInputDataLabel13()
    {
        return model.getInputDataLabel13();
    }


    /**
     * Returns the input data label14 of this inventory type.
     *
     * @return the input data label14 of this inventory type
     */
    @Override
    public String getInputDataLabel14()
    {
        return model.getInputDataLabel14();
    }


    /**
     * Returns the input data label15 of this inventory type.
     *
     * @return the input data label15 of this inventory type
     */
    @Override
    public String getInputDataLabel15()
    {
        return model.getInputDataLabel15();
    }


    /**
     * Returns the input data label16 of this inventory type.
     *
     * @return the input data label16 of this inventory type
     */
    @Override
    public String getInputDataLabel16()
    {
        return model.getInputDataLabel16();
    }


    /**
     * Returns the input data label17 of this inventory type.
     *
     * @return the input data label17 of this inventory type
     */
    @Override
    public String getInputDataLabel17()
    {
        return model.getInputDataLabel17();
    }


    /**
     * Returns the input data label18 of this inventory type.
     *
     * @return the input data label18 of this inventory type
     */
    @Override
    public String getInputDataLabel18()
    {
        return model.getInputDataLabel18();
    }


    /**
     * Returns the input data label19 of this inventory type.
     *
     * @return the input data label19 of this inventory type
     */
    @Override
    public String getInputDataLabel19()
    {
        return model.getInputDataLabel19();
    }


    /**
     * Returns the input data label2 of this inventory type.
     *
     * @return the input data label2 of this inventory type
     */
    @Override
    public String getInputDataLabel2()
    {
        return model.getInputDataLabel2();
    }


    /**
     * Returns the input data label20 of this inventory type.
     *
     * @return the input data label20 of this inventory type
     */
    @Override
    public String getInputDataLabel20()
    {
        return model.getInputDataLabel20();
    }


    /**
     * Returns the input data label21 of this inventory type.
     *
     * @return the input data label21 of this inventory type
     */
    @Override
    public String getInputDataLabel21()
    {
        return model.getInputDataLabel21();
    }


    /**
     * Returns the input data label22 of this inventory type.
     *
     * @return the input data label22 of this inventory type
     */
    @Override
    public String getInputDataLabel22()
    {
        return model.getInputDataLabel22();
    }


    /**
     * Returns the input data label23 of this inventory type.
     *
     * @return the input data label23 of this inventory type
     */
    @Override
    public String getInputDataLabel23()
    {
        return model.getInputDataLabel23();
    }


    /**
     * Returns the input data label24 of this inventory type.
     *
     * @return the input data label24 of this inventory type
     */
    @Override
    public String getInputDataLabel24()
    {
        return model.getInputDataLabel24();
    }


    /**
     * Returns the input data label25 of this inventory type.
     *
     * @return the input data label25 of this inventory type
     */
    @Override
    public String getInputDataLabel25()
    {
        return model.getInputDataLabel25();
    }


    /**
     * Returns the input data label26 of this inventory type.
     *
     * @return the input data label26 of this inventory type
     */
    @Override
    public String getInputDataLabel26()
    {
        return model.getInputDataLabel26();
    }


    /**
     * Returns the input data label27 of this inventory type.
     *
     * @return the input data label27 of this inventory type
     */
    @Override
    public String getInputDataLabel27()
    {
        return model.getInputDataLabel27();
    }


    /**
     * Returns the input data label28 of this inventory type.
     *
     * @return the input data label28 of this inventory type
     */
    @Override
    public String getInputDataLabel28()
    {
        return model.getInputDataLabel28();
    }


    /**
     * Returns the input data label29 of this inventory type.
     *
     * @return the input data label29 of this inventory type
     */
    @Override
    public String getInputDataLabel29()
    {
        return model.getInputDataLabel29();
    }


    /**
     * Returns the input data label3 of this inventory type.
     *
     * @return the input data label3 of this inventory type
     */
    @Override
    public String getInputDataLabel3()
    {
        return model.getInputDataLabel3();
    }


    /**
     * Returns the input data label30 of this inventory type.
     *
     * @return the input data label30 of this inventory type
     */
    @Override
    public String getInputDataLabel30()
    {
        return model.getInputDataLabel30();
    }


    /**
     * Returns the input data label4 of this inventory type.
     *
     * @return the input data label4 of this inventory type
     */
    @Override
    public String getInputDataLabel4()
    {
        return model.getInputDataLabel4();
    }


    /**
     * Returns the input data label5 of this inventory type.
     *
     * @return the input data label5 of this inventory type
     */
    @Override
    public String getInputDataLabel5()
    {
        return model.getInputDataLabel5();
    }


    /**
     * Returns the input data label6 of this inventory type.
     *
     * @return the input data label6 of this inventory type
     */
    @Override
    public String getInputDataLabel6()
    {
        return model.getInputDataLabel6();
    }


    /**
     * Returns the input data label7 of this inventory type.
     *
     * @return the input data label7 of this inventory type
     */
    @Override
    public String getInputDataLabel7()
    {
        return model.getInputDataLabel7();
    }


    /**
     * Returns the input data label8 of this inventory type.
     *
     * @return the input data label8 of this inventory type
     */
    @Override
    public String getInputDataLabel8()
    {
        return model.getInputDataLabel8();
    }


    /**
     * Returns the input data label9 of this inventory type.
     *
     * @return the input data label9 of this inventory type
     */
    @Override
    public String getInputDataLabel9()
    {
        return model.getInputDataLabel9();
    }


    /**
     * Returns the inventory type index of this inventory type.
     *
     * @return the inventory type index of this inventory type
     */
    @Override
    public long getInventoryTypeIndex()
    {
        return model.getInventoryTypeIndex();
    }


    /**
     * Returns the inventory type name of this inventory type.
     *
     * @return the inventory type name of this inventory type
     */
    @Override
    public String getInventoryTypeName()
    {
        return model.getInventoryTypeName();
    }


    /**
     * Returns the is auto accept of this inventory type.
     *
     * @return the is auto accept of this inventory type
     */
    @Override
    public boolean getIsAutoAccept()
    {
        return model.getIsAutoAccept();
    }


    /**
     * Returns the is saleable of this inventory type.
     *
     * @return the is saleable of this inventory type
     */
    @Override
    public boolean getIsSaleable()
    {
        return model.getIsSaleable();
    }


    /**
     * Returns the primary key of this inventory type.
     *
     * @return the primary key of this inventory type
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the quarantine period of this inventory type.
     *
     * @return the quarantine period of this inventory type
     */
    @Override
    public Integer getQuarantinePeriod()
    {
        return model.getQuarantinePeriod();
    }


    /**
     * Returns the saleable tag of this inventory type.
     *
     * @return the saleable tag of this inventory type
     */
    @Override
    public String getSaleableTag()
    {
        return model.getSaleableTag();
    }


    /**
     * Returns the subcategory of this inventory type.
     *
     * @return the subcategory of this inventory type
     */
    @Override
    public Integer getSubcategory()
    {
        return model.getSubcategory();
    }


    /**
     * Returns the threshold of this inventory type.
     *
     * @return the threshold of this inventory type
     */
    @Override
    public Integer getThreshold()
    {
        return model.getThreshold();
    }


    /**
     * Returns the total capacity of this inventory type.
     *
     * @return the total capacity of this inventory type
     */
    @Override
    public int getTotalCapacity()
    {
        return model.getTotalCapacity();
    }


    /**
     * Returns <code>true</code> if this inventory type is is auto accept.
     *
     * @return <code>true</code> if this inventory type is is auto accept;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsAutoAccept()
    {
        return model.isIsAutoAccept();
    }


    /**
     * Returns <code>true</code> if this inventory type is is saleable.
     *
     * @return <code>true</code> if this inventory type is is saleable; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isIsSaleable()
    {
        return model.isIsSaleable();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the category of this inventory type.
     *
     * @param category the category of this inventory type
     */
    @Override
    public void setCategory(Integer category)
    {
        model.setCategory(category);
    }


    /**
     * Sets the company ID of this inventory type.
     *
     * @param companyId the company ID of this inventory type
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the cost of this inventory type.
     *
     * @param cost the cost of this inventory type
     */
    @Override
    public void setCost(double cost)
    {
        model.setCost(cost);
    }


    /**
     * Sets the description of this inventory type.
     *
     * @param description the description of this inventory type
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the input data label1 of this inventory type.
     *
     * @param inputDataLabel1 the input data label1 of this inventory type
     */
    @Override
    public void setInputDataLabel1(String inputDataLabel1)
    {
        model.setInputDataLabel1(inputDataLabel1);
    }


    /**
     * Sets the input data label10 of this inventory type.
     *
     * @param inputDataLabel10 the input data label10 of this inventory type
     */
    @Override
    public void setInputDataLabel10(String inputDataLabel10)
    {
        model.setInputDataLabel10(inputDataLabel10);
    }


    /**
     * Sets the input data label11 of this inventory type.
     *
     * @param inputDataLabel11 the input data label11 of this inventory type
     */
    @Override
    public void setInputDataLabel11(String inputDataLabel11)
    {
        model.setInputDataLabel11(inputDataLabel11);
    }


    /**
     * Sets the input data label12 of this inventory type.
     *
     * @param inputDataLabel12 the input data label12 of this inventory type
     */
    @Override
    public void setInputDataLabel12(String inputDataLabel12)
    {
        model.setInputDataLabel12(inputDataLabel12);
    }


    /**
     * Sets the input data label13 of this inventory type.
     *
     * @param inputDataLabel13 the input data label13 of this inventory type
     */
    @Override
    public void setInputDataLabel13(String inputDataLabel13)
    {
        model.setInputDataLabel13(inputDataLabel13);
    }


    /**
     * Sets the input data label14 of this inventory type.
     *
     * @param inputDataLabel14 the input data label14 of this inventory type
     */
    @Override
    public void setInputDataLabel14(String inputDataLabel14)
    {
        model.setInputDataLabel14(inputDataLabel14);
    }


    /**
     * Sets the input data label15 of this inventory type.
     *
     * @param inputDataLabel15 the input data label15 of this inventory type
     */
    @Override
    public void setInputDataLabel15(String inputDataLabel15)
    {
        model.setInputDataLabel15(inputDataLabel15);
    }


    /**
     * Sets the input data label16 of this inventory type.
     *
     * @param inputDataLabel16 the input data label16 of this inventory type
     */
    @Override
    public void setInputDataLabel16(String inputDataLabel16)
    {
        model.setInputDataLabel16(inputDataLabel16);
    }


    /**
     * Sets the input data label17 of this inventory type.
     *
     * @param inputDataLabel17 the input data label17 of this inventory type
     */
    @Override
    public void setInputDataLabel17(String inputDataLabel17)
    {
        model.setInputDataLabel17(inputDataLabel17);
    }


    /**
     * Sets the input data label18 of this inventory type.
     *
     * @param inputDataLabel18 the input data label18 of this inventory type
     */
    @Override
    public void setInputDataLabel18(String inputDataLabel18)
    {
        model.setInputDataLabel18(inputDataLabel18);
    }


    /**
     * Sets the input data label19 of this inventory type.
     *
     * @param inputDataLabel19 the input data label19 of this inventory type
     */
    @Override
    public void setInputDataLabel19(String inputDataLabel19)
    {
        model.setInputDataLabel19(inputDataLabel19);
    }


    /**
     * Sets the input data label2 of this inventory type.
     *
     * @param inputDataLabel2 the input data label2 of this inventory type
     */
    @Override
    public void setInputDataLabel2(String inputDataLabel2)
    {
        model.setInputDataLabel2(inputDataLabel2);
    }


    /**
     * Sets the input data label20 of this inventory type.
     *
     * @param inputDataLabel20 the input data label20 of this inventory type
     */
    @Override
    public void setInputDataLabel20(String inputDataLabel20)
    {
        model.setInputDataLabel20(inputDataLabel20);
    }


    /**
     * Sets the input data label21 of this inventory type.
     *
     * @param inputDataLabel21 the input data label21 of this inventory type
     */
    @Override
    public void setInputDataLabel21(String inputDataLabel21)
    {
        model.setInputDataLabel21(inputDataLabel21);
    }


    /**
     * Sets the input data label22 of this inventory type.
     *
     * @param inputDataLabel22 the input data label22 of this inventory type
     */
    @Override
    public void setInputDataLabel22(String inputDataLabel22)
    {
        model.setInputDataLabel22(inputDataLabel22);
    }


    /**
     * Sets the input data label23 of this inventory type.
     *
     * @param inputDataLabel23 the input data label23 of this inventory type
     */
    @Override
    public void setInputDataLabel23(String inputDataLabel23)
    {
        model.setInputDataLabel23(inputDataLabel23);
    }


    /**
     * Sets the input data label24 of this inventory type.
     *
     * @param inputDataLabel24 the input data label24 of this inventory type
     */
    @Override
    public void setInputDataLabel24(String inputDataLabel24)
    {
        model.setInputDataLabel24(inputDataLabel24);
    }


    /**
     * Sets the input data label25 of this inventory type.
     *
     * @param inputDataLabel25 the input data label25 of this inventory type
     */
    @Override
    public void setInputDataLabel25(String inputDataLabel25)
    {
        model.setInputDataLabel25(inputDataLabel25);
    }


    /**
     * Sets the input data label26 of this inventory type.
     *
     * @param inputDataLabel26 the input data label26 of this inventory type
     */
    @Override
    public void setInputDataLabel26(String inputDataLabel26)
    {
        model.setInputDataLabel26(inputDataLabel26);
    }


    /**
     * Sets the input data label27 of this inventory type.
     *
     * @param inputDataLabel27 the input data label27 of this inventory type
     */
    @Override
    public void setInputDataLabel27(String inputDataLabel27)
    {
        model.setInputDataLabel27(inputDataLabel27);
    }


    /**
     * Sets the input data label28 of this inventory type.
     *
     * @param inputDataLabel28 the input data label28 of this inventory type
     */
    @Override
    public void setInputDataLabel28(String inputDataLabel28)
    {
        model.setInputDataLabel28(inputDataLabel28);
    }


    /**
     * Sets the input data label29 of this inventory type.
     *
     * @param inputDataLabel29 the input data label29 of this inventory type
     */
    @Override
    public void setInputDataLabel29(String inputDataLabel29)
    {
        model.setInputDataLabel29(inputDataLabel29);
    }


    /**
     * Sets the input data label3 of this inventory type.
     *
     * @param inputDataLabel3 the input data label3 of this inventory type
     */
    @Override
    public void setInputDataLabel3(String inputDataLabel3)
    {
        model.setInputDataLabel3(inputDataLabel3);
    }


    /**
     * Sets the input data label30 of this inventory type.
     *
     * @param inputDataLabel30 the input data label30 of this inventory type
     */
    @Override
    public void setInputDataLabel30(String inputDataLabel30)
    {
        model.setInputDataLabel30(inputDataLabel30);
    }


    /**
     * Sets the input data label4 of this inventory type.
     *
     * @param inputDataLabel4 the input data label4 of this inventory type
     */
    @Override
    public void setInputDataLabel4(String inputDataLabel4)
    {
        model.setInputDataLabel4(inputDataLabel4);
    }


    /**
     * Sets the input data label5 of this inventory type.
     *
     * @param inputDataLabel5 the input data label5 of this inventory type
     */
    @Override
    public void setInputDataLabel5(String inputDataLabel5)
    {
        model.setInputDataLabel5(inputDataLabel5);
    }


    /**
     * Sets the input data label6 of this inventory type.
     *
     * @param inputDataLabel6 the input data label6 of this inventory type
     */
    @Override
    public void setInputDataLabel6(String inputDataLabel6)
    {
        model.setInputDataLabel6(inputDataLabel6);
    }


    /**
     * Sets the input data label7 of this inventory type.
     *
     * @param inputDataLabel7 the input data label7 of this inventory type
     */
    @Override
    public void setInputDataLabel7(String inputDataLabel7)
    {
        model.setInputDataLabel7(inputDataLabel7);
    }


    /**
     * Sets the input data label8 of this inventory type.
     *
     * @param inputDataLabel8 the input data label8 of this inventory type
     */
    @Override
    public void setInputDataLabel8(String inputDataLabel8)
    {
        model.setInputDataLabel8(inputDataLabel8);
    }


    /**
     * Sets the input data label9 of this inventory type.
     *
     * @param inputDataLabel9 the input data label9 of this inventory type
     */
    @Override
    public void setInputDataLabel9(String inputDataLabel9)
    {
        model.setInputDataLabel9(inputDataLabel9);
    }


    /**
     * Sets the inventory type index of this inventory type.
     *
     * @param inventoryTypeIndex the inventory type index of this inventory type
     */
    @Override
    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        model.setInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Sets the inventory type name of this inventory type.
     *
     * @param inventoryTypeName the inventory type name of this inventory type
     */
    @Override
    public void setInventoryTypeName(String inventoryTypeName)
    {
        model.setInventoryTypeName(inventoryTypeName);
    }


    /**
     * Sets whether this inventory type is is auto accept.
     *
     * @param isAutoAccept the is auto accept of this inventory type
     */
    @Override
    public void setIsAutoAccept(boolean isAutoAccept)
    {
        model.setIsAutoAccept(isAutoAccept);
    }


    /**
     * Sets whether this inventory type is is saleable.
     *
     * @param isSaleable the is saleable of this inventory type
     */
    @Override
    public void setIsSaleable(boolean isSaleable)
    {
        model.setIsSaleable(isSaleable);
    }


    /**
     * Sets the primary key of this inventory type.
     *
     * @param primaryKey the primary key of this inventory type
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the quarantine period of this inventory type.
     *
     * @param quarantinePeriod the quarantine period of this inventory type
     */
    @Override
    public void setQuarantinePeriod(Integer quarantinePeriod)
    {
        model.setQuarantinePeriod(quarantinePeriod);
    }


    /**
     * Sets the saleable tag of this inventory type.
     *
     * @param saleableTag the saleable tag of this inventory type
     */
    @Override
    public void setSaleableTag(String saleableTag)
    {
        model.setSaleableTag(saleableTag);
    }


    /**
     * Sets the subcategory of this inventory type.
     *
     * @param subcategory the subcategory of this inventory type
     */
    @Override
    public void setSubcategory(Integer subcategory)
    {
        model.setSubcategory(subcategory);
    }


    /**
     * Sets the threshold of this inventory type.
     *
     * @param threshold the threshold of this inventory type
     */
    @Override
    public void setThreshold(Integer threshold)
    {
        model.setThreshold(threshold);
    }


    /**
     * Sets the total capacity of this inventory type.
     *
     * @param totalCapacity the total capacity of this inventory type
     */
    @Override
    public void setTotalCapacity(int totalCapacity)
    {
        model.setTotalCapacity(totalCapacity);
    }


    @Override
    protected InventoryTypeWrapper wrap(InventoryType inventoryType)
    {
        return new InventoryTypeWrapper(inventoryType);
    }
}