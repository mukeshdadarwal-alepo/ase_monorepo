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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link InstalmentCharge}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InstalmentCharge
 * @generated
 */
public class InstalmentChargeWrapper extends BaseModelWrapper<InstalmentCharge> implements InstalmentCharge, ModelWrapper<InstalmentCharge>
{

    public InstalmentChargeWrapper(InstalmentCharge instalmentCharge)
    {
        super(instalmentCharge);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("instalmentChargeIndex", getInstalmentChargeIndex());
        attributes.put("serviceOptionIndex", getServiceOptionIndex());
        attributes.put("serviceIndex", getServiceIndex());
        attributes.put("billed", getBilled());
        attributes.put("charge", getCharge());
        attributes.put("userIndex", getUserIndex());
        attributes.put("chargeDate", getChargeDate());
        attributes.put("billDate", getBillDate());
        attributes.put("productIndex", getProductIndex());
        attributes.put("chargeType", getChargeType());
        attributes.put("instalmentNumber", getInstalmentNumber());
        attributes.put("billIndex", getBillIndex());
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
        Long instalmentChargeIndex = (Long) attributes.get("instalmentChargeIndex");
        if (instalmentChargeIndex != null)
        {
            setInstalmentChargeIndex(instalmentChargeIndex);
        }
        Long serviceOptionIndex = (Long) attributes.get("serviceOptionIndex");
        if (serviceOptionIndex != null)
        {
            setServiceOptionIndex(serviceOptionIndex);
        }
        Long serviceIndex = (Long) attributes.get("serviceIndex");
        if (serviceIndex != null)
        {
            setServiceIndex(serviceIndex);
        }
        Integer billed = (Integer) attributes.get("billed");
        if (billed != null)
        {
            setBilled(billed);
        }
        Double charge = (Double) attributes.get("charge");
        if (charge != null)
        {
            setCharge(charge);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Date chargeDate = (Date) attributes.get("chargeDate");
        if (chargeDate != null)
        {
            setChargeDate(chargeDate);
        }
        Date billDate = (Date) attributes.get("billDate");
        if (billDate != null)
        {
            setBillDate(billDate);
        }
        Long productIndex = (Long) attributes.get("productIndex");
        if (productIndex != null)
        {
            setProductIndex(productIndex);
        }
        Integer chargeType = (Integer) attributes.get("chargeType");
        if (chargeType != null)
        {
            setChargeType(chargeType);
        }
        Integer instalmentNumber = (Integer) attributes.get("instalmentNumber");
        if (instalmentNumber != null)
        {
            setInstalmentNumber(instalmentNumber);
        }
        Long billIndex = (Long) attributes.get("billIndex");
        if (billIndex != null)
        {
            setBillIndex(billIndex);
        }
    }


    /**
     * Returns the bill date of this instalment charge.
     *
     * @return the bill date of this instalment charge
     */
    @Override
    public Date getBillDate()
    {
        return model.getBillDate();
    }


    /**
     * Returns the billed of this instalment charge.
     *
     * @return the billed of this instalment charge
     */
    @Override
    public int getBilled()
    {
        return model.getBilled();
    }


    /**
     * Returns the bill index of this instalment charge.
     *
     * @return the bill index of this instalment charge
     */
    @Override
    public long getBillIndex()
    {
        return model.getBillIndex();
    }


    /**
     * Returns the charge of this instalment charge.
     *
     * @return the charge of this instalment charge
     */
    @Override
    public double getCharge()
    {
        return model.getCharge();
    }


    /**
     * Returns the charge date of this instalment charge.
     *
     * @return the charge date of this instalment charge
     */
    @Override
    public Date getChargeDate()
    {
        return model.getChargeDate();
    }


    /**
     * Returns the charge type of this instalment charge.
     *
     * @return the charge type of this instalment charge
     */
    @Override
    public int getChargeType()
    {
        return model.getChargeType();
    }


    /**
     * Returns the company ID of this instalment charge.
     *
     * @return the company ID of this instalment charge
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the instalment charge index of this instalment charge.
     *
     * @return the instalment charge index of this instalment charge
     */
    @Override
    public long getInstalmentChargeIndex()
    {
        return model.getInstalmentChargeIndex();
    }


    /**
     * Returns the instalment number of this instalment charge.
     *
     * @return the instalment number of this instalment charge
     */
    @Override
    public int getInstalmentNumber()
    {
        return model.getInstalmentNumber();
    }


    /**
     * Returns the primary key of this instalment charge.
     *
     * @return the primary key of this instalment charge
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the product index of this instalment charge.
     *
     * @return the product index of this instalment charge
     */
    @Override
    public Long getProductIndex()
    {
        return model.getProductIndex();
    }


    /**
     * Returns the service index of this instalment charge.
     *
     * @return the service index of this instalment charge
     */
    @Override
    public Long getServiceIndex()
    {
        return model.getServiceIndex();
    }


    /**
     * Returns the service option index of this instalment charge.
     *
     * @return the service option index of this instalment charge
     */
    @Override
    public Long getServiceOptionIndex()
    {
        return model.getServiceOptionIndex();
    }


    /**
     * Returns the user index of this instalment charge.
     *
     * @return the user index of this instalment charge
     */
    @Override
    public Long getUserIndex()
    {
        return model.getUserIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bill date of this instalment charge.
     *
     * @param billDate the bill date of this instalment charge
     */
    @Override
    public void setBillDate(Date billDate)
    {
        model.setBillDate(billDate);
    }


    /**
     * Sets the billed of this instalment charge.
     *
     * @param billed the billed of this instalment charge
     */
    @Override
    public void setBilled(int billed)
    {
        model.setBilled(billed);
    }


    /**
     * Sets the bill index of this instalment charge.
     *
     * @param billIndex the bill index of this instalment charge
     */
    @Override
    public void setBillIndex(long billIndex)
    {
        model.setBillIndex(billIndex);
    }


    /**
     * Sets the charge of this instalment charge.
     *
     * @param charge the charge of this instalment charge
     */
    @Override
    public void setCharge(double charge)
    {
        model.setCharge(charge);
    }


    /**
     * Sets the charge date of this instalment charge.
     *
     * @param chargeDate the charge date of this instalment charge
     */
    @Override
    public void setChargeDate(Date chargeDate)
    {
        model.setChargeDate(chargeDate);
    }


    /**
     * Sets the charge type of this instalment charge.
     *
     * @param chargeType the charge type of this instalment charge
     */
    @Override
    public void setChargeType(int chargeType)
    {
        model.setChargeType(chargeType);
    }


    /**
     * Sets the company ID of this instalment charge.
     *
     * @param companyId the company ID of this instalment charge
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the instalment charge index of this instalment charge.
     *
     * @param instalmentChargeIndex the instalment charge index of this instalment charge
     */
    @Override
    public void setInstalmentChargeIndex(long instalmentChargeIndex)
    {
        model.setInstalmentChargeIndex(instalmentChargeIndex);
    }


    /**
     * Sets the instalment number of this instalment charge.
     *
     * @param instalmentNumber the instalment number of this instalment charge
     */
    @Override
    public void setInstalmentNumber(int instalmentNumber)
    {
        model.setInstalmentNumber(instalmentNumber);
    }


    /**
     * Sets the primary key of this instalment charge.
     *
     * @param primaryKey the primary key of this instalment charge
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the product index of this instalment charge.
     *
     * @param productIndex the product index of this instalment charge
     */
    @Override
    public void setProductIndex(Long productIndex)
    {
        model.setProductIndex(productIndex);
    }


    /**
     * Sets the service index of this instalment charge.
     *
     * @param serviceIndex the service index of this instalment charge
     */
    @Override
    public void setServiceIndex(Long serviceIndex)
    {
        model.setServiceIndex(serviceIndex);
    }


    /**
     * Sets the service option index of this instalment charge.
     *
     * @param serviceOptionIndex the service option index of this instalment charge
     */
    @Override
    public void setServiceOptionIndex(Long serviceOptionIndex)
    {
        model.setServiceOptionIndex(serviceOptionIndex);
    }


    /**
     * Sets the user index of this instalment charge.
     *
     * @param userIndex the user index of this instalment charge
     */
    @Override
    public void setUserIndex(Long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected InstalmentChargeWrapper wrap(InstalmentCharge instalmentCharge)
    {
        return new InstalmentChargeWrapper(instalmentCharge);
    }
}