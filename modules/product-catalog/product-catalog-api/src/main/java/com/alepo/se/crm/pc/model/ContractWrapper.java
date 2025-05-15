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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link Contract}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Contract
 * @generated
 */
public class ContractWrapper extends BaseModelWrapper<Contract> implements Contract, ModelWrapper<Contract>
{

    public ContractWrapper(Contract contract)
    {
        super(contract);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("contractIndex", getContractIndex());
        attributes.put("name", getName());
        attributes.put("description", getDescription());
        attributes.put("tenure", getTenure());
        attributes.put("availableFrom", getAvailableFrom());
        attributes.put("withdrawOn", getWithdrawOn());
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
        attributes.put("customNumField6", getCustomNumField6());
        attributes.put("customNumField7", getCustomNumField7());
        attributes.put("customNumField8", getCustomNumField8());
        attributes.put("customNumField9", getCustomNumField9());
        attributes.put("customNumField10", getCustomNumField10());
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
        Long contractIndex = (Long) attributes.get("contractIndex");
        if (contractIndex != null)
        {
            setContractIndex(contractIndex);
        }
        String name = (String) attributes.get("name");
        if (name != null)
        {
            setName(name);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Integer tenure = (Integer) attributes.get("tenure");
        if (tenure != null)
        {
            setTenure(tenure);
        }
        Date availableFrom = (Date) attributes.get("availableFrom");
        if (availableFrom != null)
        {
            setAvailableFrom(availableFrom);
        }
        Date withdrawOn = (Date) attributes.get("withdrawOn");
        if (withdrawOn != null)
        {
            setWithdrawOn(withdrawOn);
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
        Long customNumField6 = (Long) attributes.get("customNumField6");
        if (customNumField6 != null)
        {
            setCustomNumField6(customNumField6);
        }
        Long customNumField7 = (Long) attributes.get("customNumField7");
        if (customNumField7 != null)
        {
            setCustomNumField7(customNumField7);
        }
        Long customNumField8 = (Long) attributes.get("customNumField8");
        if (customNumField8 != null)
        {
            setCustomNumField8(customNumField8);
        }
        Long customNumField9 = (Long) attributes.get("customNumField9");
        if (customNumField9 != null)
        {
            setCustomNumField9(customNumField9);
        }
        Long customNumField10 = (Long) attributes.get("customNumField10");
        if (customNumField10 != null)
        {
            setCustomNumField10(customNumField10);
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
     * Returns the available from of this contract.
     *
     * @return the available from of this contract
     */
    @Override
    public Date getAvailableFrom()
    {
        return model.getAvailableFrom();
    }


    /**
     * Returns the company ID of this contract.
     *
     * @return the company ID of this contract
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the contract index of this contract.
     *
     * @return the contract index of this contract
     */
    @Override
    public long getContractIndex()
    {
        return model.getContractIndex();
    }


    /**
     * Returns the custom date1 of this contract.
     *
     * @return the custom date1 of this contract
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this contract.
     *
     * @return the custom date2 of this contract
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom date3 of this contract.
     *
     * @return the custom date3 of this contract
     */
    @Override
    public Date getCustomDate3()
    {
        return model.getCustomDate3();
    }


    /**
     * Returns the custom date4 of this contract.
     *
     * @return the custom date4 of this contract
     */
    @Override
    public Date getCustomDate4()
    {
        return model.getCustomDate4();
    }


    /**
     * Returns the custom date5 of this contract.
     *
     * @return the custom date5 of this contract
     */
    @Override
    public Date getCustomDate5()
    {
        return model.getCustomDate5();
    }


    /**
     * Returns the custom field1 of this contract.
     *
     * @return the custom field1 of this contract
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this contract.
     *
     * @return the custom field2 of this contract
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this contract.
     *
     * @return the custom field3 of this contract
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this contract.
     *
     * @return the custom field4 of this contract
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this contract.
     *
     * @return the custom field5 of this contract
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom num field1 of this contract.
     *
     * @return the custom num field1 of this contract
     */
    @Override
    public double getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field10 of this contract.
     *
     * @return the custom num field10 of this contract
     */
    @Override
    public long getCustomNumField10()
    {
        return model.getCustomNumField10();
    }


    /**
     * Returns the custom num field2 of this contract.
     *
     * @return the custom num field2 of this contract
     */
    @Override
    public double getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this contract.
     *
     * @return the custom num field3 of this contract
     */
    @Override
    public double getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this contract.
     *
     * @return the custom num field4 of this contract
     */
    @Override
    public double getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this contract.
     *
     * @return the custom num field5 of this contract
     */
    @Override
    public double getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the custom num field6 of this contract.
     *
     * @return the custom num field6 of this contract
     */
    @Override
    public long getCustomNumField6()
    {
        return model.getCustomNumField6();
    }


    /**
     * Returns the custom num field7 of this contract.
     *
     * @return the custom num field7 of this contract
     */
    @Override
    public long getCustomNumField7()
    {
        return model.getCustomNumField7();
    }


    /**
     * Returns the custom num field8 of this contract.
     *
     * @return the custom num field8 of this contract
     */
    @Override
    public long getCustomNumField8()
    {
        return model.getCustomNumField8();
    }


    /**
     * Returns the custom num field9 of this contract.
     *
     * @return the custom num field9 of this contract
     */
    @Override
    public long getCustomNumField9()
    {
        return model.getCustomNumField9();
    }


    /**
     * Returns the description of this contract.
     *
     * @return the description of this contract
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the name of this contract.
     *
     * @return the name of this contract
     */
    @Override
    public String getName()
    {
        return model.getName();
    }


    /**
     * Returns the primary key of this contract.
     *
     * @return the primary key of this contract
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the tenure of this contract.
     *
     * @return the tenure of this contract
     */
    @Override
    public int getTenure()
    {
        return model.getTenure();
    }


    /**
     * Returns the withdraw on of this contract.
     *
     * @return the withdraw on of this contract
     */
    @Override
    public Date getWithdrawOn()
    {
        return model.getWithdrawOn();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the available from of this contract.
     *
     * @param availableFrom the available from of this contract
     */
    @Override
    public void setAvailableFrom(Date availableFrom)
    {
        model.setAvailableFrom(availableFrom);
    }


    /**
     * Sets the company ID of this contract.
     *
     * @param companyId the company ID of this contract
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the contract index of this contract.
     *
     * @param contractIndex the contract index of this contract
     */
    @Override
    public void setContractIndex(long contractIndex)
    {
        model.setContractIndex(contractIndex);
    }


    /**
     * Sets the custom date1 of this contract.
     *
     * @param customDate1 the custom date1 of this contract
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this contract.
     *
     * @param customDate2 the custom date2 of this contract
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the custom date3 of this contract.
     *
     * @param customDate3 the custom date3 of this contract
     */
    @Override
    public void setCustomDate3(Date customDate3)
    {
        model.setCustomDate3(customDate3);
    }


    /**
     * Sets the custom date4 of this contract.
     *
     * @param customDate4 the custom date4 of this contract
     */
    @Override
    public void setCustomDate4(Date customDate4)
    {
        model.setCustomDate4(customDate4);
    }


    /**
     * Sets the custom date5 of this contract.
     *
     * @param customDate5 the custom date5 of this contract
     */
    @Override
    public void setCustomDate5(Date customDate5)
    {
        model.setCustomDate5(customDate5);
    }


    /**
     * Sets the custom field1 of this contract.
     *
     * @param customField1 the custom field1 of this contract
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this contract.
     *
     * @param customField2 the custom field2 of this contract
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this contract.
     *
     * @param customField3 the custom field3 of this contract
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this contract.
     *
     * @param customField4 the custom field4 of this contract
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this contract.
     *
     * @param customField5 the custom field5 of this contract
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom num field1 of this contract.
     *
     * @param customNumField1 the custom num field1 of this contract
     */
    @Override
    public void setCustomNumField1(double customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field10 of this contract.
     *
     * @param customNumField10 the custom num field10 of this contract
     */
    @Override
    public void setCustomNumField10(long customNumField10)
    {
        model.setCustomNumField10(customNumField10);
    }


    /**
     * Sets the custom num field2 of this contract.
     *
     * @param customNumField2 the custom num field2 of this contract
     */
    @Override
    public void setCustomNumField2(double customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this contract.
     *
     * @param customNumField3 the custom num field3 of this contract
     */
    @Override
    public void setCustomNumField3(double customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this contract.
     *
     * @param customNumField4 the custom num field4 of this contract
     */
    @Override
    public void setCustomNumField4(double customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this contract.
     *
     * @param customNumField5 the custom num field5 of this contract
     */
    @Override
    public void setCustomNumField5(double customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the custom num field6 of this contract.
     *
     * @param customNumField6 the custom num field6 of this contract
     */
    @Override
    public void setCustomNumField6(long customNumField6)
    {
        model.setCustomNumField6(customNumField6);
    }


    /**
     * Sets the custom num field7 of this contract.
     *
     * @param customNumField7 the custom num field7 of this contract
     */
    @Override
    public void setCustomNumField7(long customNumField7)
    {
        model.setCustomNumField7(customNumField7);
    }


    /**
     * Sets the custom num field8 of this contract.
     *
     * @param customNumField8 the custom num field8 of this contract
     */
    @Override
    public void setCustomNumField8(long customNumField8)
    {
        model.setCustomNumField8(customNumField8);
    }


    /**
     * Sets the custom num field9 of this contract.
     *
     * @param customNumField9 the custom num field9 of this contract
     */
    @Override
    public void setCustomNumField9(long customNumField9)
    {
        model.setCustomNumField9(customNumField9);
    }


    /**
     * Sets the description of this contract.
     *
     * @param description the description of this contract
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the name of this contract.
     *
     * @param name the name of this contract
     */
    @Override
    public void setName(String name)
    {
        model.setName(name);
    }


    /**
     * Sets the primary key of this contract.
     *
     * @param primaryKey the primary key of this contract
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the tenure of this contract.
     *
     * @param tenure the tenure of this contract
     */
    @Override
    public void setTenure(int tenure)
    {
        model.setTenure(tenure);
    }


    /**
     * Sets the withdraw on of this contract.
     *
     * @param withdrawOn the withdraw on of this contract
     */
    @Override
    public void setWithdrawOn(Date withdrawOn)
    {
        model.setWithdrawOn(withdrawOn);
    }


    @Override
    protected ContractWrapper wrap(Contract contract)
    {
        return new ContractWrapper(contract);
    }
}