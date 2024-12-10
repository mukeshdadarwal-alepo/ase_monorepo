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

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link InventoryRepository}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepository
 * @generated
 */
public class InventoryRepositoryWrapper extends BaseModelWrapper<InventoryRepository>
        implements
            InventoryRepository,
            ModelWrapper<InventoryRepository>
{

    public InventoryRepositoryWrapper(InventoryRepository inventoryRepository)
    {
        super(inventoryRepository);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("inventoryRepositoryIndex", getInventoryRepositoryIndex());
        attributes.put("inventoryItem", getInventoryItem());
        attributes.put("userIndex", getUserIndex());
        attributes.put("dateOfUse", getDateOfUse());
        attributes.put("createDate", getCreateDate());
        attributes.put("inventoryTypeIndex", getInventoryTypeIndex());
        attributes.put("status", getStatus());
        attributes.put("inputData1", getInputData1());
        attributes.put("inputData2", getInputData2());
        attributes.put("inputData3", getInputData3());
        attributes.put("inputData4", getInputData4());
        attributes.put("inputData5", getInputData5());
        attributes.put("inputData6", getInputData6());
        attributes.put("inputData7", getInputData7());
        attributes.put("inputData8", getInputData8());
        attributes.put("inputData9", getInputData9());
        attributes.put("inputData10", getInputData10());
        attributes.put("inputData11", getInputData11());
        attributes.put("inputData12", getInputData12());
        attributes.put("inputData13", getInputData13());
        attributes.put("inputData14", getInputData14());
        attributes.put("inputData15", getInputData15());
        attributes.put("inputData16", getInputData16());
        attributes.put("inputData17", getInputData17());
        attributes.put("inputData18", getInputData18());
        attributes.put("inputData19", getInputData19());
        attributes.put("inputData20", getInputData20());
        attributes.put("inputData21", getInputData21());
        attributes.put("inputData22", getInputData22());
        attributes.put("inputData23", getInputData23());
        attributes.put("inputData24", getInputData24());
        attributes.put("inputData25", getInputData25());
        attributes.put("inputData26", getInputData26());
        attributes.put("inputData27", getInputData27());
        attributes.put("inputData28", getInputData28());
        attributes.put("inputData29", getInputData29());
        attributes.put("inputData30", getInputData30());
        attributes.put("releaseDate", getReleaseDate());
        attributes.put("inventoryType", getInventoryType());
        attributes.put("quarantinePeriod", getQuarantinePeriod());
        attributes.put("batchNumber", getBatchNumber());
        attributes.put("location", getLocation());
        attributes.put("cost", getCost());
        attributes.put("serialNumber", getSerialNumber());
        attributes.put("totalCapacity", getTotalCapacity());
        attributes.put("availableCapacity", getAvailableCapacity());
        attributes.put("reservedCapacity", getReservedCapacity());
        attributes.put("esimStatus", getEsimStatus());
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
        Long inventoryRepositoryIndex = (Long) attributes.get("inventoryRepositoryIndex");
        if (inventoryRepositoryIndex != null)
        {
            setInventoryRepositoryIndex(inventoryRepositoryIndex);
        }
        String inventoryItem = (String) attributes.get("inventoryItem");
        if (inventoryItem != null)
        {
            setInventoryItem(inventoryItem);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Date dateOfUse = (Date) attributes.get("dateOfUse");
        if (dateOfUse != null)
        {
            setDateOfUse(dateOfUse);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Integer inventoryTypeIndex = (Integer) attributes.get("inventoryTypeIndex");
        if (inventoryTypeIndex != null)
        {
            setInventoryTypeIndex(inventoryTypeIndex);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        String inputData1 = (String) attributes.get("inputData1");
        if (inputData1 != null)
        {
            setInputData1(inputData1);
        }
        String inputData2 = (String) attributes.get("inputData2");
        if (inputData2 != null)
        {
            setInputData2(inputData2);
        }
        String inputData3 = (String) attributes.get("inputData3");
        if (inputData3 != null)
        {
            setInputData3(inputData3);
        }
        String inputData4 = (String) attributes.get("inputData4");
        if (inputData4 != null)
        {
            setInputData4(inputData4);
        }
        String inputData5 = (String) attributes.get("inputData5");
        if (inputData5 != null)
        {
            setInputData5(inputData5);
        }
        String inputData6 = (String) attributes.get("inputData6");
        if (inputData6 != null)
        {
            setInputData6(inputData6);
        }
        String inputData7 = (String) attributes.get("inputData7");
        if (inputData7 != null)
        {
            setInputData7(inputData7);
        }
        String inputData8 = (String) attributes.get("inputData8");
        if (inputData8 != null)
        {
            setInputData8(inputData8);
        }
        String inputData9 = (String) attributes.get("inputData9");
        if (inputData9 != null)
        {
            setInputData9(inputData9);
        }
        String inputData10 = (String) attributes.get("inputData10");
        if (inputData10 != null)
        {
            setInputData10(inputData10);
        }
        String inputData11 = (String) attributes.get("inputData11");
        if (inputData11 != null)
        {
            setInputData11(inputData11);
        }
        String inputData12 = (String) attributes.get("inputData12");
        if (inputData12 != null)
        {
            setInputData12(inputData12);
        }
        String inputData13 = (String) attributes.get("inputData13");
        if (inputData13 != null)
        {
            setInputData13(inputData13);
        }
        String inputData14 = (String) attributes.get("inputData14");
        if (inputData14 != null)
        {
            setInputData14(inputData14);
        }
        String inputData15 = (String) attributes.get("inputData15");
        if (inputData15 != null)
        {
            setInputData15(inputData15);
        }
        String inputData16 = (String) attributes.get("inputData16");
        if (inputData16 != null)
        {
            setInputData16(inputData16);
        }
        String inputData17 = (String) attributes.get("inputData17");
        if (inputData17 != null)
        {
            setInputData17(inputData17);
        }
        String inputData18 = (String) attributes.get("inputData18");
        if (inputData18 != null)
        {
            setInputData18(inputData18);
        }
        String inputData19 = (String) attributes.get("inputData19");
        if (inputData19 != null)
        {
            setInputData19(inputData19);
        }
        String inputData20 = (String) attributes.get("inputData20");
        if (inputData20 != null)
        {
            setInputData20(inputData20);
        }
        String inputData21 = (String) attributes.get("inputData21");
        if (inputData21 != null)
        {
            setInputData21(inputData21);
        }
        String inputData22 = (String) attributes.get("inputData22");
        if (inputData22 != null)
        {
            setInputData22(inputData22);
        }
        String inputData23 = (String) attributes.get("inputData23");
        if (inputData23 != null)
        {
            setInputData23(inputData23);
        }
        String inputData24 = (String) attributes.get("inputData24");
        if (inputData24 != null)
        {
            setInputData24(inputData24);
        }
        String inputData25 = (String) attributes.get("inputData25");
        if (inputData25 != null)
        {
            setInputData25(inputData25);
        }
        String inputData26 = (String) attributes.get("inputData26");
        if (inputData26 != null)
        {
            setInputData26(inputData26);
        }
        String inputData27 = (String) attributes.get("inputData27");
        if (inputData27 != null)
        {
            setInputData27(inputData27);
        }
        String inputData28 = (String) attributes.get("inputData28");
        if (inputData28 != null)
        {
            setInputData28(inputData28);
        }
        String inputData29 = (String) attributes.get("inputData29");
        if (inputData29 != null)
        {
            setInputData29(inputData29);
        }
        String inputData30 = (String) attributes.get("inputData30");
        if (inputData30 != null)
        {
            setInputData30(inputData30);
        }
        Date releaseDate = (Date) attributes.get("releaseDate");
        if (releaseDate != null)
        {
            setReleaseDate(releaseDate);
        }
        Integer inventoryType = (Integer) attributes.get("inventoryType");
        if (inventoryType != null)
        {
            setInventoryType(inventoryType);
        }
        Integer quarantinePeriod = (Integer) attributes.get("quarantinePeriod");
        if (quarantinePeriod != null)
        {
            setQuarantinePeriod(quarantinePeriod);
        }
        String batchNumber = (String) attributes.get("batchNumber");
        if (batchNumber != null)
        {
            setBatchNumber(batchNumber);
        }
        String location = (String) attributes.get("location");
        if (location != null)
        {
            setLocation(location);
        }
        Double cost = (Double) attributes.get("cost");
        if (cost != null)
        {
            setCost(cost);
        }
        String serialNumber = (String) attributes.get("serialNumber");
        if (serialNumber != null)
        {
            setSerialNumber(serialNumber);
        }
        Integer totalCapacity = (Integer) attributes.get("totalCapacity");
        if (totalCapacity != null)
        {
            setTotalCapacity(totalCapacity);
        }
        Integer availableCapacity = (Integer) attributes.get("availableCapacity");
        if (availableCapacity != null)
        {
            setAvailableCapacity(availableCapacity);
        }
        Integer reservedCapacity = (Integer) attributes.get("reservedCapacity");
        if (reservedCapacity != null)
        {
            setReservedCapacity(reservedCapacity);
        }
        Integer esimStatus = (Integer) attributes.get("esimStatus");
        if (esimStatus != null)
        {
            setEsimStatus(esimStatus);
        }
    }


    /**
     * Returns the available capacity of this inventory repository.
     *
     * @return the available capacity of this inventory repository
     */
    @Override
    public int getAvailableCapacity()
    {
        return model.getAvailableCapacity();
    }


    /**
     * Returns the batch number of this inventory repository.
     *
     * @return the batch number of this inventory repository
     */
    @Override
    public String getBatchNumber()
    {
        return model.getBatchNumber();
    }


    /**
     * Returns the company ID of this inventory repository.
     *
     * @return the company ID of this inventory repository
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the cost of this inventory repository.
     *
     * @return the cost of this inventory repository
     */
    @Override
    public double getCost()
    {
        return model.getCost();
    }


    /**
     * Returns the create date of this inventory repository.
     *
     * @return the create date of this inventory repository
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the date of use of this inventory repository.
     *
     * @return the date of use of this inventory repository
     */
    @Override
    public Date getDateOfUse()
    {
        return model.getDateOfUse();
    }


    /**
     * Returns the esim status of this inventory repository.
     *
     * @return the esim status of this inventory repository
     */
    @Override
    public int getEsimStatus()
    {
        return model.getEsimStatus();
    }


    /**
     * Returns the input data1 of this inventory repository.
     *
     * @return the input data1 of this inventory repository
     */
    @Override
    public String getInputData1()
    {
        return model.getInputData1();
    }


    /**
     * Returns the input data10 of this inventory repository.
     *
     * @return the input data10 of this inventory repository
     */
    @Override
    public String getInputData10()
    {
        return model.getInputData10();
    }


    /**
     * Returns the input data11 of this inventory repository.
     *
     * @return the input data11 of this inventory repository
     */
    @Override
    public String getInputData11()
    {
        return model.getInputData11();
    }


    /**
     * Returns the input data12 of this inventory repository.
     *
     * @return the input data12 of this inventory repository
     */
    @Override
    public String getInputData12()
    {
        return model.getInputData12();
    }


    /**
     * Returns the input data13 of this inventory repository.
     *
     * @return the input data13 of this inventory repository
     */
    @Override
    public String getInputData13()
    {
        return model.getInputData13();
    }


    /**
     * Returns the input data14 of this inventory repository.
     *
     * @return the input data14 of this inventory repository
     */
    @Override
    public String getInputData14()
    {
        return model.getInputData14();
    }


    /**
     * Returns the input data15 of this inventory repository.
     *
     * @return the input data15 of this inventory repository
     */
    @Override
    public String getInputData15()
    {
        return model.getInputData15();
    }


    /**
     * Returns the input data16 of this inventory repository.
     *
     * @return the input data16 of this inventory repository
     */
    @Override
    public String getInputData16()
    {
        return model.getInputData16();
    }


    /**
     * Returns the input data17 of this inventory repository.
     *
     * @return the input data17 of this inventory repository
     */
    @Override
    public String getInputData17()
    {
        return model.getInputData17();
    }


    /**
     * Returns the input data18 of this inventory repository.
     *
     * @return the input data18 of this inventory repository
     */
    @Override
    public String getInputData18()
    {
        return model.getInputData18();
    }


    /**
     * Returns the input data19 of this inventory repository.
     *
     * @return the input data19 of this inventory repository
     */
    @Override
    public String getInputData19()
    {
        return model.getInputData19();
    }


    /**
     * Returns the input data2 of this inventory repository.
     *
     * @return the input data2 of this inventory repository
     */
    @Override
    public String getInputData2()
    {
        return model.getInputData2();
    }


    /**
     * Returns the input data20 of this inventory repository.
     *
     * @return the input data20 of this inventory repository
     */
    @Override
    public String getInputData20()
    {
        return model.getInputData20();
    }


    /**
     * Returns the input data21 of this inventory repository.
     *
     * @return the input data21 of this inventory repository
     */
    @Override
    public String getInputData21()
    {
        return model.getInputData21();
    }


    /**
     * Returns the input data22 of this inventory repository.
     *
     * @return the input data22 of this inventory repository
     */
    @Override
    public String getInputData22()
    {
        return model.getInputData22();
    }


    /**
     * Returns the input data23 of this inventory repository.
     *
     * @return the input data23 of this inventory repository
     */
    @Override
    public String getInputData23()
    {
        return model.getInputData23();
    }


    /**
     * Returns the input data24 of this inventory repository.
     *
     * @return the input data24 of this inventory repository
     */
    @Override
    public String getInputData24()
    {
        return model.getInputData24();
    }


    /**
     * Returns the input data25 of this inventory repository.
     *
     * @return the input data25 of this inventory repository
     */
    @Override
    public String getInputData25()
    {
        return model.getInputData25();
    }


    /**
     * Returns the input data26 of this inventory repository.
     *
     * @return the input data26 of this inventory repository
     */
    @Override
    public String getInputData26()
    {
        return model.getInputData26();
    }


    /**
     * Returns the input data27 of this inventory repository.
     *
     * @return the input data27 of this inventory repository
     */
    @Override
    public String getInputData27()
    {
        return model.getInputData27();
    }


    /**
     * Returns the input data28 of this inventory repository.
     *
     * @return the input data28 of this inventory repository
     */
    @Override
    public String getInputData28()
    {
        return model.getInputData28();
    }


    /**
     * Returns the input data29 of this inventory repository.
     *
     * @return the input data29 of this inventory repository
     */
    @Override
    public String getInputData29()
    {
        return model.getInputData29();
    }


    /**
     * Returns the input data3 of this inventory repository.
     *
     * @return the input data3 of this inventory repository
     */
    @Override
    public String getInputData3()
    {
        return model.getInputData3();
    }


    /**
     * Returns the input data30 of this inventory repository.
     *
     * @return the input data30 of this inventory repository
     */
    @Override
    public String getInputData30()
    {
        return model.getInputData30();
    }


    /**
     * Returns the input data4 of this inventory repository.
     *
     * @return the input data4 of this inventory repository
     */
    @Override
    public String getInputData4()
    {
        return model.getInputData4();
    }


    /**
     * Returns the input data5 of this inventory repository.
     *
     * @return the input data5 of this inventory repository
     */
    @Override
    public String getInputData5()
    {
        return model.getInputData5();
    }


    /**
     * Returns the input data6 of this inventory repository.
     *
     * @return the input data6 of this inventory repository
     */
    @Override
    public String getInputData6()
    {
        return model.getInputData6();
    }


    /**
     * Returns the input data7 of this inventory repository.
     *
     * @return the input data7 of this inventory repository
     */
    @Override
    public String getInputData7()
    {
        return model.getInputData7();
    }


    /**
     * Returns the input data8 of this inventory repository.
     *
     * @return the input data8 of this inventory repository
     */
    @Override
    public String getInputData8()
    {
        return model.getInputData8();
    }


    /**
     * Returns the input data9 of this inventory repository.
     *
     * @return the input data9 of this inventory repository
     */
    @Override
    public String getInputData9()
    {
        return model.getInputData9();
    }


    /**
     * Returns the inventory item of this inventory repository.
     *
     * @return the inventory item of this inventory repository
     */
    @Override
    public String getInventoryItem()
    {
        return model.getInventoryItem();
    }


    /**
     * Returns the inventory repository index of this inventory repository.
     *
     * @return the inventory repository index of this inventory repository
     */
    @Override
    public long getInventoryRepositoryIndex()
    {
        return model.getInventoryRepositoryIndex();
    }


    /**
     * Returns the inventory type of this inventory repository.
     *
     * @return the inventory type of this inventory repository
     */
    @Override
    public int getInventoryType()
    {
        return model.getInventoryType();
    }


    /**
     * Returns the inventory type index of this inventory repository.
     *
     * @return the inventory type index of this inventory repository
     */
    @Override
    public int getInventoryTypeIndex()
    {
        return model.getInventoryTypeIndex();
    }


    /**
     * Returns the location of this inventory repository.
     *
     * @return the location of this inventory repository
     */
    @Override
    public String getLocation()
    {
        return model.getLocation();
    }


    /**
     * Returns the primary key of this inventory repository.
     *
     * @return the primary key of this inventory repository
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the quarantine period of this inventory repository.
     *
     * @return the quarantine period of this inventory repository
     */
    @Override
    public int getQuarantinePeriod()
    {
        return model.getQuarantinePeriod();
    }


    /**
     * Returns the release date of this inventory repository.
     *
     * @return the release date of this inventory repository
     */
    @Override
    public Date getReleaseDate()
    {
        return model.getReleaseDate();
    }


    /**
     * Returns the reserved capacity of this inventory repository.
     *
     * @return the reserved capacity of this inventory repository
     */
    @Override
    public int getReservedCapacity()
    {
        return model.getReservedCapacity();
    }


    /**
     * Returns the serial number of this inventory repository.
     *
     * @return the serial number of this inventory repository
     */
    @Override
    public String getSerialNumber()
    {
        return model.getSerialNumber();
    }


    /**
     * Returns the status of this inventory repository.
     *
     * @return the status of this inventory repository
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the total capacity of this inventory repository.
     *
     * @return the total capacity of this inventory repository
     */
    @Override
    public int getTotalCapacity()
    {
        return model.getTotalCapacity();
    }


    /**
     * Returns the user index of this inventory repository.
     *
     * @return the user index of this inventory repository
     */
    @Override
    public long getUserIndex()
    {
        return model.getUserIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the available capacity of this inventory repository.
     *
     * @param availableCapacity the available capacity of this inventory repository
     */
    @Override
    public void setAvailableCapacity(int availableCapacity)
    {
        model.setAvailableCapacity(availableCapacity);
    }


    /**
     * Sets the batch number of this inventory repository.
     *
     * @param batchNumber the batch number of this inventory repository
     */
    @Override
    public void setBatchNumber(String batchNumber)
    {
        model.setBatchNumber(batchNumber);
    }


    /**
     * Sets the company ID of this inventory repository.
     *
     * @param companyId the company ID of this inventory repository
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the cost of this inventory repository.
     *
     * @param cost the cost of this inventory repository
     */
    @Override
    public void setCost(double cost)
    {
        model.setCost(cost);
    }


    /**
     * Sets the create date of this inventory repository.
     *
     * @param createDate the create date of this inventory repository
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the date of use of this inventory repository.
     *
     * @param dateOfUse the date of use of this inventory repository
     */
    @Override
    public void setDateOfUse(Date dateOfUse)
    {
        model.setDateOfUse(dateOfUse);
    }


    /**
     * Sets the esim status of this inventory repository.
     *
     * @param esimStatus the esim status of this inventory repository
     */
    @Override
    public void setEsimStatus(int esimStatus)
    {
        model.setEsimStatus(esimStatus);
    }


    /**
     * Sets the input data1 of this inventory repository.
     *
     * @param inputData1 the input data1 of this inventory repository
     */
    @Override
    public void setInputData1(String inputData1)
    {
        model.setInputData1(inputData1);
    }


    /**
     * Sets the input data10 of this inventory repository.
     *
     * @param inputData10 the input data10 of this inventory repository
     */
    @Override
    public void setInputData10(String inputData10)
    {
        model.setInputData10(inputData10);
    }


    /**
     * Sets the input data11 of this inventory repository.
     *
     * @param inputData11 the input data11 of this inventory repository
     */
    @Override
    public void setInputData11(String inputData11)
    {
        model.setInputData11(inputData11);
    }


    /**
     * Sets the input data12 of this inventory repository.
     *
     * @param inputData12 the input data12 of this inventory repository
     */
    @Override
    public void setInputData12(String inputData12)
    {
        model.setInputData12(inputData12);
    }


    /**
     * Sets the input data13 of this inventory repository.
     *
     * @param inputData13 the input data13 of this inventory repository
     */
    @Override
    public void setInputData13(String inputData13)
    {
        model.setInputData13(inputData13);
    }


    /**
     * Sets the input data14 of this inventory repository.
     *
     * @param inputData14 the input data14 of this inventory repository
     */
    @Override
    public void setInputData14(String inputData14)
    {
        model.setInputData14(inputData14);
    }


    /**
     * Sets the input data15 of this inventory repository.
     *
     * @param inputData15 the input data15 of this inventory repository
     */
    @Override
    public void setInputData15(String inputData15)
    {
        model.setInputData15(inputData15);
    }


    /**
     * Sets the input data16 of this inventory repository.
     *
     * @param inputData16 the input data16 of this inventory repository
     */
    @Override
    public void setInputData16(String inputData16)
    {
        model.setInputData16(inputData16);
    }


    /**
     * Sets the input data17 of this inventory repository.
     *
     * @param inputData17 the input data17 of this inventory repository
     */
    @Override
    public void setInputData17(String inputData17)
    {
        model.setInputData17(inputData17);
    }


    /**
     * Sets the input data18 of this inventory repository.
     *
     * @param inputData18 the input data18 of this inventory repository
     */
    @Override
    public void setInputData18(String inputData18)
    {
        model.setInputData18(inputData18);
    }


    /**
     * Sets the input data19 of this inventory repository.
     *
     * @param inputData19 the input data19 of this inventory repository
     */
    @Override
    public void setInputData19(String inputData19)
    {
        model.setInputData19(inputData19);
    }


    /**
     * Sets the input data2 of this inventory repository.
     *
     * @param inputData2 the input data2 of this inventory repository
     */
    @Override
    public void setInputData2(String inputData2)
    {
        model.setInputData2(inputData2);
    }


    /**
     * Sets the input data20 of this inventory repository.
     *
     * @param inputData20 the input data20 of this inventory repository
     */
    @Override
    public void setInputData20(String inputData20)
    {
        model.setInputData20(inputData20);
    }


    /**
     * Sets the input data21 of this inventory repository.
     *
     * @param inputData21 the input data21 of this inventory repository
     */
    @Override
    public void setInputData21(String inputData21)
    {
        model.setInputData21(inputData21);
    }


    /**
     * Sets the input data22 of this inventory repository.
     *
     * @param inputData22 the input data22 of this inventory repository
     */
    @Override
    public void setInputData22(String inputData22)
    {
        model.setInputData22(inputData22);
    }


    /**
     * Sets the input data23 of this inventory repository.
     *
     * @param inputData23 the input data23 of this inventory repository
     */
    @Override
    public void setInputData23(String inputData23)
    {
        model.setInputData23(inputData23);
    }


    /**
     * Sets the input data24 of this inventory repository.
     *
     * @param inputData24 the input data24 of this inventory repository
     */
    @Override
    public void setInputData24(String inputData24)
    {
        model.setInputData24(inputData24);
    }


    /**
     * Sets the input data25 of this inventory repository.
     *
     * @param inputData25 the input data25 of this inventory repository
     */
    @Override
    public void setInputData25(String inputData25)
    {
        model.setInputData25(inputData25);
    }


    /**
     * Sets the input data26 of this inventory repository.
     *
     * @param inputData26 the input data26 of this inventory repository
     */
    @Override
    public void setInputData26(String inputData26)
    {
        model.setInputData26(inputData26);
    }


    /**
     * Sets the input data27 of this inventory repository.
     *
     * @param inputData27 the input data27 of this inventory repository
     */
    @Override
    public void setInputData27(String inputData27)
    {
        model.setInputData27(inputData27);
    }


    /**
     * Sets the input data28 of this inventory repository.
     *
     * @param inputData28 the input data28 of this inventory repository
     */
    @Override
    public void setInputData28(String inputData28)
    {
        model.setInputData28(inputData28);
    }


    /**
     * Sets the input data29 of this inventory repository.
     *
     * @param inputData29 the input data29 of this inventory repository
     */
    @Override
    public void setInputData29(String inputData29)
    {
        model.setInputData29(inputData29);
    }


    /**
     * Sets the input data3 of this inventory repository.
     *
     * @param inputData3 the input data3 of this inventory repository
     */
    @Override
    public void setInputData3(String inputData3)
    {
        model.setInputData3(inputData3);
    }


    /**
     * Sets the input data30 of this inventory repository.
     *
     * @param inputData30 the input data30 of this inventory repository
     */
    @Override
    public void setInputData30(String inputData30)
    {
        model.setInputData30(inputData30);
    }


    /**
     * Sets the input data4 of this inventory repository.
     *
     * @param inputData4 the input data4 of this inventory repository
     */
    @Override
    public void setInputData4(String inputData4)
    {
        model.setInputData4(inputData4);
    }


    /**
     * Sets the input data5 of this inventory repository.
     *
     * @param inputData5 the input data5 of this inventory repository
     */
    @Override
    public void setInputData5(String inputData5)
    {
        model.setInputData5(inputData5);
    }


    /**
     * Sets the input data6 of this inventory repository.
     *
     * @param inputData6 the input data6 of this inventory repository
     */
    @Override
    public void setInputData6(String inputData6)
    {
        model.setInputData6(inputData6);
    }


    /**
     * Sets the input data7 of this inventory repository.
     *
     * @param inputData7 the input data7 of this inventory repository
     */
    @Override
    public void setInputData7(String inputData7)
    {
        model.setInputData7(inputData7);
    }


    /**
     * Sets the input data8 of this inventory repository.
     *
     * @param inputData8 the input data8 of this inventory repository
     */
    @Override
    public void setInputData8(String inputData8)
    {
        model.setInputData8(inputData8);
    }


    /**
     * Sets the input data9 of this inventory repository.
     *
     * @param inputData9 the input data9 of this inventory repository
     */
    @Override
    public void setInputData9(String inputData9)
    {
        model.setInputData9(inputData9);
    }


    /**
     * Sets the inventory item of this inventory repository.
     *
     * @param inventoryItem the inventory item of this inventory repository
     */
    @Override
    public void setInventoryItem(String inventoryItem)
    {
        model.setInventoryItem(inventoryItem);
    }


    /**
     * Sets the inventory repository index of this inventory repository.
     *
     * @param inventoryRepositoryIndex the inventory repository index of this inventory
     *            repository
     */
    @Override
    public void setInventoryRepositoryIndex(long inventoryRepositoryIndex)
    {
        model.setInventoryRepositoryIndex(inventoryRepositoryIndex);
    }


    /**
     * Sets the inventory type of this inventory repository.
     *
     * @param inventoryType the inventory type of this inventory repository
     */
    @Override
    public void setInventoryType(int inventoryType)
    {
        model.setInventoryType(inventoryType);
    }


    /**
     * Sets the inventory type index of this inventory repository.
     *
     * @param inventoryTypeIndex the inventory type index of this inventory repository
     */
    @Override
    public void setInventoryTypeIndex(int inventoryTypeIndex)
    {
        model.setInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Sets the location of this inventory repository.
     *
     * @param location the location of this inventory repository
     */
    @Override
    public void setLocation(String location)
    {
        model.setLocation(location);
    }


    /**
     * Sets the primary key of this inventory repository.
     *
     * @param primaryKey the primary key of this inventory repository
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the quarantine period of this inventory repository.
     *
     * @param quarantinePeriod the quarantine period of this inventory repository
     */
    @Override
    public void setQuarantinePeriod(int quarantinePeriod)
    {
        model.setQuarantinePeriod(quarantinePeriod);
    }


    /**
     * Sets the release date of this inventory repository.
     *
     * @param releaseDate the release date of this inventory repository
     */
    @Override
    public void setReleaseDate(Date releaseDate)
    {
        model.setReleaseDate(releaseDate);
    }


    /**
     * Sets the reserved capacity of this inventory repository.
     *
     * @param reservedCapacity the reserved capacity of this inventory repository
     */
    @Override
    public void setReservedCapacity(int reservedCapacity)
    {
        model.setReservedCapacity(reservedCapacity);
    }


    /**
     * Sets the serial number of this inventory repository.
     *
     * @param serialNumber the serial number of this inventory repository
     */
    @Override
    public void setSerialNumber(String serialNumber)
    {
        model.setSerialNumber(serialNumber);
    }


    /**
     * Sets the status of this inventory repository.
     *
     * @param status the status of this inventory repository
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the total capacity of this inventory repository.
     *
     * @param totalCapacity the total capacity of this inventory repository
     */
    @Override
    public void setTotalCapacity(int totalCapacity)
    {
        model.setTotalCapacity(totalCapacity);
    }


    /**
     * Sets the user index of this inventory repository.
     *
     * @param userIndex the user index of this inventory repository
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected InventoryRepositoryWrapper wrap(InventoryRepository inventoryRepository)
    {
        return new InventoryRepositoryWrapper(inventoryRepository);
    }
}