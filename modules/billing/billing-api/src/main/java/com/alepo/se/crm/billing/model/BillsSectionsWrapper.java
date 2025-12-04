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

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link BillsSections}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillsSections
 * @generated
 */
public class BillsSectionsWrapper extends BaseModelWrapper<BillsSections> implements BillsSections, ModelWrapper<BillsSections>
{

    public BillsSectionsWrapper(BillsSections billsSections)
    {
        super(billsSections);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("billSectionIndex", getBillSectionIndex());
        attributes.put("billIndex", getBillIndex());
        attributes.put("type", getType());
        attributes.put("charge", getCharge());
        attributes.put("infoOne", getInfoOne());
        attributes.put("infoTwo", getInfoTwo());
        attributes.put("infoThree", getInfoThree());
        attributes.put("remark", getRemark());
        attributes.put("glCode", getGlCode());
        attributes.put("foreignCurrencyCharge", getForeignCurrencyCharge());
        attributes.put("customField1", getCustomField1());
        attributes.put("customField2", getCustomField2());
        attributes.put("customField3", getCustomField3());
        attributes.put("customField4", getCustomField4());
        attributes.put("customField5", getCustomField5());
        attributes.put("serviceTransactionIndex", getServiceTransactionIndex());
        attributes.put("serviceOptionIndex", getServiceOptionIndex());
        attributes.put("productIndex", getProductIndex());
        attributes.put("serviceIdentifier", getServiceIdentifier());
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
        Long billSectionIndex = (Long) attributes.get("billSectionIndex");
        if (billSectionIndex != null)
        {
            setBillSectionIndex(billSectionIndex);
        }
        Integer billIndex = (Integer) attributes.get("billIndex");
        if (billIndex != null)
        {
            setBillIndex(billIndex);
        }
        Integer type = (Integer) attributes.get("type");
        if (type != null)
        {
            setType(type);
        }
        Float charge = (Float) attributes.get("charge");
        if (charge != null)
        {
            setCharge(charge);
        }
        Integer infoOne = (Integer) attributes.get("infoOne");
        if (infoOne != null)
        {
            setInfoOne(infoOne);
        }
        Integer infoTwo = (Integer) attributes.get("infoTwo");
        if (infoTwo != null)
        {
            setInfoTwo(infoTwo);
        }
        Integer infoThree = (Integer) attributes.get("infoThree");
        if (infoThree != null)
        {
            setInfoThree(infoThree);
        }
        String remark = (String) attributes.get("remark");
        if (remark != null)
        {
            setRemark(remark);
        }
        Integer glCode = (Integer) attributes.get("glCode");
        if (glCode != null)
        {
            setGlCode(glCode);
        }
        Float foreignCurrencyCharge = (Float) attributes.get("foreignCurrencyCharge");
        if (foreignCurrencyCharge != null)
        {
            setForeignCurrencyCharge(foreignCurrencyCharge);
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
        Long serviceTransactionIndex = (Long) attributes.get("serviceTransactionIndex");
        if (serviceTransactionIndex != null)
        {
            setServiceTransactionIndex(serviceTransactionIndex);
        }
        Integer serviceOptionIndex = (Integer) attributes.get("serviceOptionIndex");
        if (serviceOptionIndex != null)
        {
            setServiceOptionIndex(serviceOptionIndex);
        }
        Integer productIndex = (Integer) attributes.get("productIndex");
        if (productIndex != null)
        {
            setProductIndex(productIndex);
        }
        String serviceIdentifier = (String) attributes.get("serviceIdentifier");
        if (serviceIdentifier != null)
        {
            setServiceIdentifier(serviceIdentifier);
        }
    }


    /**
     * Returns the bill index of this bills sections.
     *
     * @return the bill index of this bills sections
     */
    @Override
    public int getBillIndex()
    {
        return model.getBillIndex();
    }


    /**
     * Returns the bill section index of this bills sections.
     *
     * @return the bill section index of this bills sections
     */
    @Override
    public long getBillSectionIndex()
    {
        return model.getBillSectionIndex();
    }


    /**
     * Returns the charge of this bills sections.
     *
     * @return the charge of this bills sections
     */
    @Override
    public float getCharge()
    {
        return model.getCharge();
    }


    /**
     * Returns the company ID of this bills sections.
     *
     * @return the company ID of this bills sections
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the custom field1 of this bills sections.
     *
     * @return the custom field1 of this bills sections
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this bills sections.
     *
     * @return the custom field2 of this bills sections
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this bills sections.
     *
     * @return the custom field3 of this bills sections
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this bills sections.
     *
     * @return the custom field4 of this bills sections
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this bills sections.
     *
     * @return the custom field5 of this bills sections
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the foreign currency charge of this bills sections.
     *
     * @return the foreign currency charge of this bills sections
     */
    @Override
    public float getForeignCurrencyCharge()
    {
        return model.getForeignCurrencyCharge();
    }


    /**
     * Returns the gl code of this bills sections.
     *
     * @return the gl code of this bills sections
     */
    @Override
    public int getGlCode()
    {
        return model.getGlCode();
    }


    /**
     * Returns the info one of this bills sections.
     *
     * @return the info one of this bills sections
     */
    @Override
    public int getInfoOne()
    {
        return model.getInfoOne();
    }


    /**
     * Returns the info three of this bills sections.
     *
     * @return the info three of this bills sections
     */
    @Override
    public int getInfoThree()
    {
        return model.getInfoThree();
    }


    /**
     * Returns the info two of this bills sections.
     *
     * @return the info two of this bills sections
     */
    @Override
    public int getInfoTwo()
    {
        return model.getInfoTwo();
    }


    /**
     * Returns the primary key of this bills sections.
     *
     * @return the primary key of this bills sections
     */
    @Override
    public com.alepo.se.crm.billing.service.persistence.BillsSectionsPK getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the product index of this bills sections.
     *
     * @return the product index of this bills sections
     */
    @Override
    public int getProductIndex()
    {
        return model.getProductIndex();
    }


    /**
     * Returns the remark of this bills sections.
     *
     * @return the remark of this bills sections
     */
    @Override
    public String getRemark()
    {
        return model.getRemark();
    }


    /**
     * Returns the service identifier of this bills sections.
     *
     * @return the service identifier of this bills sections
     */
    @Override
    public String getServiceIdentifier()
    {
        return model.getServiceIdentifier();
    }


    /**
     * Returns the service option index of this bills sections.
     *
     * @return the service option index of this bills sections
     */
    @Override
    public int getServiceOptionIndex()
    {
        return model.getServiceOptionIndex();
    }


    /**
     * Returns the service transaction index of this bills sections.
     *
     * @return the service transaction index of this bills sections
     */
    @Override
    public Long getServiceTransactionIndex()
    {
        return model.getServiceTransactionIndex();
    }


    /**
     * Returns the type of this bills sections.
     *
     * @return the type of this bills sections
     */
    @Override
    public int getType()
    {
        return model.getType();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bill index of this bills sections.
     *
     * @param billIndex the bill index of this bills sections
     */
    @Override
    public void setBillIndex(int billIndex)
    {
        model.setBillIndex(billIndex);
    }


    /**
     * Sets the bill section index of this bills sections.
     *
     * @param billSectionIndex the bill section index of this bills sections
     */
    @Override
    public void setBillSectionIndex(long billSectionIndex)
    {
        model.setBillSectionIndex(billSectionIndex);
    }


    /**
     * Sets the charge of this bills sections.
     *
     * @param charge the charge of this bills sections
     */
    @Override
    public void setCharge(float charge)
    {
        model.setCharge(charge);
    }


    /**
     * Sets the company ID of this bills sections.
     *
     * @param companyId the company ID of this bills sections
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the custom field1 of this bills sections.
     *
     * @param customField1 the custom field1 of this bills sections
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this bills sections.
     *
     * @param customField2 the custom field2 of this bills sections
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this bills sections.
     *
     * @param customField3 the custom field3 of this bills sections
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this bills sections.
     *
     * @param customField4 the custom field4 of this bills sections
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this bills sections.
     *
     * @param customField5 the custom field5 of this bills sections
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the foreign currency charge of this bills sections.
     *
     * @param foreignCurrencyCharge the foreign currency charge of this bills sections
     */
    @Override
    public void setForeignCurrencyCharge(float foreignCurrencyCharge)
    {
        model.setForeignCurrencyCharge(foreignCurrencyCharge);
    }


    /**
     * Sets the gl code of this bills sections.
     *
     * @param glCode the gl code of this bills sections
     */
    @Override
    public void setGlCode(int glCode)
    {
        model.setGlCode(glCode);
    }


    /**
     * Sets the info one of this bills sections.
     *
     * @param infoOne the info one of this bills sections
     */
    @Override
    public void setInfoOne(int infoOne)
    {
        model.setInfoOne(infoOne);
    }


    /**
     * Sets the info three of this bills sections.
     *
     * @param infoThree the info three of this bills sections
     */
    @Override
    public void setInfoThree(int infoThree)
    {
        model.setInfoThree(infoThree);
    }


    /**
     * Sets the info two of this bills sections.
     *
     * @param infoTwo the info two of this bills sections
     */
    @Override
    public void setInfoTwo(int infoTwo)
    {
        model.setInfoTwo(infoTwo);
    }


    /**
     * Sets the primary key of this bills sections.
     *
     * @param primaryKey the primary key of this bills sections
     */
    @Override
    public void setPrimaryKey(com.alepo.se.crm.billing.service.persistence.BillsSectionsPK primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the product index of this bills sections.
     *
     * @param productIndex the product index of this bills sections
     */
    @Override
    public void setProductIndex(int productIndex)
    {
        model.setProductIndex(productIndex);
    }


    /**
     * Sets the remark of this bills sections.
     *
     * @param remark the remark of this bills sections
     */
    @Override
    public void setRemark(String remark)
    {
        model.setRemark(remark);
    }


    /**
     * Sets the service identifier of this bills sections.
     *
     * @param serviceIdentifier the service identifier of this bills sections
     */
    @Override
    public void setServiceIdentifier(String serviceIdentifier)
    {
        model.setServiceIdentifier(serviceIdentifier);
    }


    /**
     * Sets the service option index of this bills sections.
     *
     * @param serviceOptionIndex the service option index of this bills sections
     */
    @Override
    public void setServiceOptionIndex(int serviceOptionIndex)
    {
        model.setServiceOptionIndex(serviceOptionIndex);
    }


    /**
     * Sets the service transaction index of this bills sections.
     *
     * @param serviceTransactionIndex the service transaction index of this bills sections
     */
    @Override
    public void setServiceTransactionIndex(Long serviceTransactionIndex)
    {
        model.setServiceTransactionIndex(serviceTransactionIndex);
    }


    /**
     * Sets the type of this bills sections.
     *
     * @param type the type of this bills sections
     */
    @Override
    public void setType(int type)
    {
        model.setType(type);
    }


    @Override
    protected BillsSectionsWrapper wrap(BillsSections billsSections)
    {
        return new BillsSectionsWrapper(billsSections);
    }
}