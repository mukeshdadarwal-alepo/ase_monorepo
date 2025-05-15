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
 * This class is a wrapper for {@link InventoryRepositoryHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepositoryHistory
 * @generated
 */
public class InventoryRepositoryHistoryWrapper extends BaseModelWrapper<InventoryRepositoryHistory>
        implements
            InventoryRepositoryHistory,
            ModelWrapper<InventoryRepositoryHistory>
{

    public InventoryRepositoryHistoryWrapper(InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        super(inventoryRepositoryHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("inventoryRepositoryHistoryIndex", getInventoryRepositoryHistoryIndex());
        attributes.put("inventoryRepositoryIndex", getInventoryRepositoryIndex());
        attributes.put("quarantinePeriod", getQuarantinePeriod());
        attributes.put("releaseDate", getReleaseDate());
        attributes.put("operation", getOperation());
        attributes.put("performedOn", getPerformedOn());
        attributes.put("performedBy", getPerformedBy());
        attributes.put("performedByType", getPerformedByType());
        attributes.put("toLocation", getToLocation());
        attributes.put("toLocationType", getToLocationType());
        attributes.put("fromLocation", getFromLocation());
        attributes.put("fromLocationType", getFromLocationType());
        attributes.put("oldStatus", getOldStatus());
        attributes.put("newStatus", getNewStatus());
        attributes.put("oldEsimStatus", getOldEsimStatus());
        attributes.put("newEsimStatus", getNewEsimStatus());
        attributes.put("customField1", getCustomField1());
        attributes.put("customField2", getCustomField2());
        attributes.put("customField3", getCustomField3());
        attributes.put("customField4", getCustomField4());
        attributes.put("customField5", getCustomField5());
        attributes.put("customNumField1", getCustomNumField1());
        attributes.put("customNumField2", getCustomNumField2());
        attributes.put("customNumField3", getCustomNumField3());
        attributes.put("customNumField4", getCustomNumField4());
        attributes.put("customNumField5", getCustomNumField5());
        attributes.put("customDate1", getCustomDate1());
        attributes.put("customDate2", getCustomDate2());
        attributes.put("customDate3", getCustomDate3());
        attributes.put("customDate4", getCustomDate4());
        attributes.put("customDate5", getCustomDate5());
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
        Long inventoryRepositoryHistoryIndex = (Long) attributes.get("inventoryRepositoryHistoryIndex");
        if (inventoryRepositoryHistoryIndex != null)
        {
            setInventoryRepositoryHistoryIndex(inventoryRepositoryHistoryIndex);
        }
        Long inventoryRepositoryIndex = (Long) attributes.get("inventoryRepositoryIndex");
        if (inventoryRepositoryIndex != null)
        {
            setInventoryRepositoryIndex(inventoryRepositoryIndex);
        }
        Integer quarantinePeriod = (Integer) attributes.get("quarantinePeriod");
        if (quarantinePeriod != null)
        {
            setQuarantinePeriod(quarantinePeriod);
        }
        Date releaseDate = (Date) attributes.get("releaseDate");
        if (releaseDate != null)
        {
            setReleaseDate(releaseDate);
        }
        String operation = (String) attributes.get("operation");
        if (operation != null)
        {
            setOperation(operation);
        }
        Date performedOn = (Date) attributes.get("performedOn");
        if (performedOn != null)
        {
            setPerformedOn(performedOn);
        }
        String performedBy = (String) attributes.get("performedBy");
        if (performedBy != null)
        {
            setPerformedBy(performedBy);
        }
        String performedByType = (String) attributes.get("performedByType");
        if (performedByType != null)
        {
            setPerformedByType(performedByType);
        }
        String toLocation = (String) attributes.get("toLocation");
        if (toLocation != null)
        {
            setToLocation(toLocation);
        }
        String toLocationType = (String) attributes.get("toLocationType");
        if (toLocationType != null)
        {
            setToLocationType(toLocationType);
        }
        String fromLocation = (String) attributes.get("fromLocation");
        if (fromLocation != null)
        {
            setFromLocation(fromLocation);
        }
        String fromLocationType = (String) attributes.get("fromLocationType");
        if (fromLocationType != null)
        {
            setFromLocationType(fromLocationType);
        }
        Integer oldStatus = (Integer) attributes.get("oldStatus");
        if (oldStatus != null)
        {
            setOldStatus(oldStatus);
        }
        Integer newStatus = (Integer) attributes.get("newStatus");
        if (newStatus != null)
        {
            setNewStatus(newStatus);
        }
        Integer oldEsimStatus = (Integer) attributes.get("oldEsimStatus");
        if (oldEsimStatus != null)
        {
            setOldEsimStatus(oldEsimStatus);
        }
        Integer newEsimStatus = (Integer) attributes.get("newEsimStatus");
        if (newEsimStatus != null)
        {
            setNewEsimStatus(newEsimStatus);
        }
        String customField1 = (String) attributes.get("customField1");
        if (customField1 != null)
        {
            setCustomField1(customField1);
        }
        String customField2 = (String) attributes.get("customField2");
        if (customField2 != null)
        {
            setCustomField2(customField2);
        }
        String customField3 = (String) attributes.get("customField3");
        if (customField3 != null)
        {
            setCustomField3(customField3);
        }
        String customField4 = (String) attributes.get("customField4");
        if (customField4 != null)
        {
            setCustomField4(customField4);
        }
        String customField5 = (String) attributes.get("customField5");
        if (customField5 != null)
        {
            setCustomField5(customField5);
        }
        Double customNumField1 = (Double) attributes.get("customNumField1");
        if (customNumField1 != null)
        {
            setCustomNumField1(customNumField1);
        }
        Double customNumField2 = (Double) attributes.get("customNumField2");
        if (customNumField2 != null)
        {
            setCustomNumField2(customNumField2);
        }
        Double customNumField3 = (Double) attributes.get("customNumField3");
        if (customNumField3 != null)
        {
            setCustomNumField3(customNumField3);
        }
        Double customNumField4 = (Double) attributes.get("customNumField4");
        if (customNumField4 != null)
        {
            setCustomNumField4(customNumField4);
        }
        Double customNumField5 = (Double) attributes.get("customNumField5");
        if (customNumField5 != null)
        {
            setCustomNumField5(customNumField5);
        }
        Date customDate1 = (Date) attributes.get("customDate1");
        if (customDate1 != null)
        {
            setCustomDate1(customDate1);
        }
        Date customDate2 = (Date) attributes.get("customDate2");
        if (customDate2 != null)
        {
            setCustomDate2(customDate2);
        }
        Date customDate3 = (Date) attributes.get("customDate3");
        if (customDate3 != null)
        {
            setCustomDate3(customDate3);
        }
        Date customDate4 = (Date) attributes.get("customDate4");
        if (customDate4 != null)
        {
            setCustomDate4(customDate4);
        }
        Date customDate5 = (Date) attributes.get("customDate5");
        if (customDate5 != null)
        {
            setCustomDate5(customDate5);
        }
    }


    /**
     * Returns the company ID of this inventory repository history.
     *
     * @return the company ID of this inventory repository history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the custom date1 of this inventory repository history.
     *
     * @return the custom date1 of this inventory repository history
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this inventory repository history.
     *
     * @return the custom date2 of this inventory repository history
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom date3 of this inventory repository history.
     *
     * @return the custom date3 of this inventory repository history
     */
    @Override
    public Date getCustomDate3()
    {
        return model.getCustomDate3();
    }


    /**
     * Returns the custom date4 of this inventory repository history.
     *
     * @return the custom date4 of this inventory repository history
     */
    @Override
    public Date getCustomDate4()
    {
        return model.getCustomDate4();
    }


    /**
     * Returns the custom date5 of this inventory repository history.
     *
     * @return the custom date5 of this inventory repository history
     */
    @Override
    public Date getCustomDate5()
    {
        return model.getCustomDate5();
    }


    /**
     * Returns the custom field1 of this inventory repository history.
     *
     * @return the custom field1 of this inventory repository history
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this inventory repository history.
     *
     * @return the custom field2 of this inventory repository history
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this inventory repository history.
     *
     * @return the custom field3 of this inventory repository history
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this inventory repository history.
     *
     * @return the custom field4 of this inventory repository history
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this inventory repository history.
     *
     * @return the custom field5 of this inventory repository history
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom num field1 of this inventory repository history.
     *
     * @return the custom num field1 of this inventory repository history
     */
    @Override
    public double getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this inventory repository history.
     *
     * @return the custom num field2 of this inventory repository history
     */
    @Override
    public double getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this inventory repository history.
     *
     * @return the custom num field3 of this inventory repository history
     */
    @Override
    public double getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this inventory repository history.
     *
     * @return the custom num field4 of this inventory repository history
     */
    @Override
    public double getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this inventory repository history.
     *
     * @return the custom num field5 of this inventory repository history
     */
    @Override
    public double getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the from location of this inventory repository history.
     *
     * @return the from location of this inventory repository history
     */
    @Override
    public String getFromLocation()
    {
        return model.getFromLocation();
    }


    /**
     * Returns the from location type of this inventory repository history.
     *
     * @return the from location type of this inventory repository history
     */
    @Override
    public String getFromLocationType()
    {
        return model.getFromLocationType();
    }


    /**
     * Returns the inventory repository history index of this inventory repository
     * history.
     *
     * @return the inventory repository history index of this inventory repository history
     */
    @Override
    public long getInventoryRepositoryHistoryIndex()
    {
        return model.getInventoryRepositoryHistoryIndex();
    }


    /**
     * Returns the inventory repository index of this inventory repository history.
     *
     * @return the inventory repository index of this inventory repository history
     */
    @Override
    public long getInventoryRepositoryIndex()
    {
        return model.getInventoryRepositoryIndex();
    }


    /**
     * Returns the new esim status of this inventory repository history.
     *
     * @return the new esim status of this inventory repository history
     */
    @Override
    public int getNewEsimStatus()
    {
        return model.getNewEsimStatus();
    }


    /**
     * Returns the new status of this inventory repository history.
     *
     * @return the new status of this inventory repository history
     */
    @Override
    public int getNewStatus()
    {
        return model.getNewStatus();
    }


    /**
     * Returns the old esim status of this inventory repository history.
     *
     * @return the old esim status of this inventory repository history
     */
    @Override
    public int getOldEsimStatus()
    {
        return model.getOldEsimStatus();
    }


    /**
     * Returns the old status of this inventory repository history.
     *
     * @return the old status of this inventory repository history
     */
    @Override
    public int getOldStatus()
    {
        return model.getOldStatus();
    }


    /**
     * Returns the operation of this inventory repository history.
     *
     * @return the operation of this inventory repository history
     */
    @Override
    public String getOperation()
    {
        return model.getOperation();
    }


    /**
     * Returns the performed by of this inventory repository history.
     *
     * @return the performed by of this inventory repository history
     */
    @Override
    public String getPerformedBy()
    {
        return model.getPerformedBy();
    }


    /**
     * Returns the performed by type of this inventory repository history.
     *
     * @return the performed by type of this inventory repository history
     */
    @Override
    public String getPerformedByType()
    {
        return model.getPerformedByType();
    }


    /**
     * Returns the performed on of this inventory repository history.
     *
     * @return the performed on of this inventory repository history
     */
    @Override
    public Date getPerformedOn()
    {
        return model.getPerformedOn();
    }


    /**
     * Returns the primary key of this inventory repository history.
     *
     * @return the primary key of this inventory repository history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the quarantine period of this inventory repository history.
     *
     * @return the quarantine period of this inventory repository history
     */
    @Override
    public int getQuarantinePeriod()
    {
        return model.getQuarantinePeriod();
    }


    /**
     * Returns the release date of this inventory repository history.
     *
     * @return the release date of this inventory repository history
     */
    @Override
    public Date getReleaseDate()
    {
        return model.getReleaseDate();
    }


    /**
     * Returns the to location of this inventory repository history.
     *
     * @return the to location of this inventory repository history
     */
    @Override
    public String getToLocation()
    {
        return model.getToLocation();
    }


    /**
     * Returns the to location type of this inventory repository history.
     *
     * @return the to location type of this inventory repository history
     */
    @Override
    public String getToLocationType()
    {
        return model.getToLocationType();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this inventory repository history.
     *
     * @param companyId the company ID of this inventory repository history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the custom date1 of this inventory repository history.
     *
     * @param customDate1 the custom date1 of this inventory repository history
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this inventory repository history.
     *
     * @param customDate2 the custom date2 of this inventory repository history
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the custom date3 of this inventory repository history.
     *
     * @param customDate3 the custom date3 of this inventory repository history
     */
    @Override
    public void setCustomDate3(Date customDate3)
    {
        model.setCustomDate3(customDate3);
    }


    /**
     * Sets the custom date4 of this inventory repository history.
     *
     * @param customDate4 the custom date4 of this inventory repository history
     */
    @Override
    public void setCustomDate4(Date customDate4)
    {
        model.setCustomDate4(customDate4);
    }


    /**
     * Sets the custom date5 of this inventory repository history.
     *
     * @param customDate5 the custom date5 of this inventory repository history
     */
    @Override
    public void setCustomDate5(Date customDate5)
    {
        model.setCustomDate5(customDate5);
    }


    /**
     * Sets the custom field1 of this inventory repository history.
     *
     * @param customField1 the custom field1 of this inventory repository history
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this inventory repository history.
     *
     * @param customField2 the custom field2 of this inventory repository history
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this inventory repository history.
     *
     * @param customField3 the custom field3 of this inventory repository history
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this inventory repository history.
     *
     * @param customField4 the custom field4 of this inventory repository history
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this inventory repository history.
     *
     * @param customField5 the custom field5 of this inventory repository history
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom num field1 of this inventory repository history.
     *
     * @param customNumField1 the custom num field1 of this inventory repository history
     */
    @Override
    public void setCustomNumField1(double customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this inventory repository history.
     *
     * @param customNumField2 the custom num field2 of this inventory repository history
     */
    @Override
    public void setCustomNumField2(double customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this inventory repository history.
     *
     * @param customNumField3 the custom num field3 of this inventory repository history
     */
    @Override
    public void setCustomNumField3(double customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this inventory repository history.
     *
     * @param customNumField4 the custom num field4 of this inventory repository history
     */
    @Override
    public void setCustomNumField4(double customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this inventory repository history.
     *
     * @param customNumField5 the custom num field5 of this inventory repository history
     */
    @Override
    public void setCustomNumField5(double customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the from location of this inventory repository history.
     *
     * @param fromLocation the from location of this inventory repository history
     */
    @Override
    public void setFromLocation(String fromLocation)
    {
        model.setFromLocation(fromLocation);
    }


    /**
     * Sets the from location type of this inventory repository history.
     *
     * @param fromLocationType the from location type of this inventory repository history
     */
    @Override
    public void setFromLocationType(String fromLocationType)
    {
        model.setFromLocationType(fromLocationType);
    }


    /**
     * Sets the inventory repository history index of this inventory repository history.
     *
     * @param inventoryRepositoryHistoryIndex the inventory repository history index of
     *            this inventory repository history
     */
    @Override
    public void setInventoryRepositoryHistoryIndex(long inventoryRepositoryHistoryIndex)
    {
        model.setInventoryRepositoryHistoryIndex(inventoryRepositoryHistoryIndex);
    }


    /**
     * Sets the inventory repository index of this inventory repository history.
     *
     * @param inventoryRepositoryIndex the inventory repository index of this inventory
     *            repository history
     */
    @Override
    public void setInventoryRepositoryIndex(long inventoryRepositoryIndex)
    {
        model.setInventoryRepositoryIndex(inventoryRepositoryIndex);
    }


    /**
     * Sets the new esim status of this inventory repository history.
     *
     * @param newEsimStatus the new esim status of this inventory repository history
     */
    @Override
    public void setNewEsimStatus(int newEsimStatus)
    {
        model.setNewEsimStatus(newEsimStatus);
    }


    /**
     * Sets the new status of this inventory repository history.
     *
     * @param newStatus the new status of this inventory repository history
     */
    @Override
    public void setNewStatus(int newStatus)
    {
        model.setNewStatus(newStatus);
    }


    /**
     * Sets the old esim status of this inventory repository history.
     *
     * @param oldEsimStatus the old esim status of this inventory repository history
     */
    @Override
    public void setOldEsimStatus(int oldEsimStatus)
    {
        model.setOldEsimStatus(oldEsimStatus);
    }


    /**
     * Sets the old status of this inventory repository history.
     *
     * @param oldStatus the old status of this inventory repository history
     */
    @Override
    public void setOldStatus(int oldStatus)
    {
        model.setOldStatus(oldStatus);
    }


    /**
     * Sets the operation of this inventory repository history.
     *
     * @param operation the operation of this inventory repository history
     */
    @Override
    public void setOperation(String operation)
    {
        model.setOperation(operation);
    }


    /**
     * Sets the performed by of this inventory repository history.
     *
     * @param performedBy the performed by of this inventory repository history
     */
    @Override
    public void setPerformedBy(String performedBy)
    {
        model.setPerformedBy(performedBy);
    }


    /**
     * Sets the performed by type of this inventory repository history.
     *
     * @param performedByType the performed by type of this inventory repository history
     */
    @Override
    public void setPerformedByType(String performedByType)
    {
        model.setPerformedByType(performedByType);
    }


    /**
     * Sets the performed on of this inventory repository history.
     *
     * @param performedOn the performed on of this inventory repository history
     */
    @Override
    public void setPerformedOn(Date performedOn)
    {
        model.setPerformedOn(performedOn);
    }


    /**
     * Sets the primary key of this inventory repository history.
     *
     * @param primaryKey the primary key of this inventory repository history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the quarantine period of this inventory repository history.
     *
     * @param quarantinePeriod the quarantine period of this inventory repository history
     */
    @Override
    public void setQuarantinePeriod(int quarantinePeriod)
    {
        model.setQuarantinePeriod(quarantinePeriod);
    }


    /**
     * Sets the release date of this inventory repository history.
     *
     * @param releaseDate the release date of this inventory repository history
     */
    @Override
    public void setReleaseDate(Date releaseDate)
    {
        model.setReleaseDate(releaseDate);
    }


    /**
     * Sets the to location of this inventory repository history.
     *
     * @param toLocation the to location of this inventory repository history
     */
    @Override
    public void setToLocation(String toLocation)
    {
        model.setToLocation(toLocation);
    }


    /**
     * Sets the to location type of this inventory repository history.
     *
     * @param toLocationType the to location type of this inventory repository history
     */
    @Override
    public void setToLocationType(String toLocationType)
    {
        model.setToLocationType(toLocationType);
    }


    @Override
    protected InventoryRepositoryHistoryWrapper wrap(InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        return new InventoryRepositoryHistoryWrapper(inventoryRepositoryHistory);
    }
}