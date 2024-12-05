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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link BillTestUsers}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillTestUsers
 * @generated
 */
public class BillTestUsersWrapper extends BaseModelWrapper<BillTestUsers> implements BillTestUsers, ModelWrapper<BillTestUsers>
{

    public BillTestUsersWrapper(BillTestUsers billTestUsers)
    {
        super(billTestUsers);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("id", getId());
        attributes.put("billTestTargetIndex", getBillTestTargetIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("customfield1", getCustomfield1());
        attributes.put("customfield2", getCustomfield2());
        attributes.put("customfield3", getCustomfield3());
        attributes.put("customfield4", getCustomfield4());
        attributes.put("customfield5", getCustomfield5());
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
        Long id = (Long) attributes.get("id");
        if (id != null)
        {
            setId(id);
        }
        Long billTestTargetIndex = (Long) attributes.get("billTestTargetIndex");
        if (billTestTargetIndex != null)
        {
            setBillTestTargetIndex(billTestTargetIndex);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        String customfield1 = (String) attributes.get("customfield1");
        if (customfield1 != null)
        {
            setCustomfield1(customfield1);
        }
        String customfield2 = (String) attributes.get("customfield2");
        if (customfield2 != null)
        {
            setCustomfield2(customfield2);
        }
        String customfield3 = (String) attributes.get("customfield3");
        if (customfield3 != null)
        {
            setCustomfield3(customfield3);
        }
        String customfield4 = (String) attributes.get("customfield4");
        if (customfield4 != null)
        {
            setCustomfield4(customfield4);
        }
        String customfield5 = (String) attributes.get("customfield5");
        if (customfield5 != null)
        {
            setCustomfield5(customfield5);
        }
        Long customNumField1 = (Long) attributes.get("customNumField1");
        if (customNumField1 != null)
        {
            setCustomNumField1(customNumField1);
        }
        Long customNumField2 = (Long) attributes.get("customNumField2");
        if (customNumField2 != null)
        {
            setCustomNumField2(customNumField2);
        }
        Long customNumField3 = (Long) attributes.get("customNumField3");
        if (customNumField3 != null)
        {
            setCustomNumField3(customNumField3);
        }
        Long customNumField4 = (Long) attributes.get("customNumField4");
        if (customNumField4 != null)
        {
            setCustomNumField4(customNumField4);
        }
        Long customNumField5 = (Long) attributes.get("customNumField5");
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
     * Returns the bill test target index of this bill test users.
     *
     * @return the bill test target index of this bill test users
     */
    @Override
    public long getBillTestTargetIndex()
    {
        return model.getBillTestTargetIndex();
    }


    /**
     * Returns the company ID of this bill test users.
     *
     * @return the company ID of this bill test users
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the custom date1 of this bill test users.
     *
     * @return the custom date1 of this bill test users
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this bill test users.
     *
     * @return the custom date2 of this bill test users
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom date3 of this bill test users.
     *
     * @return the custom date3 of this bill test users
     */
    @Override
    public Date getCustomDate3()
    {
        return model.getCustomDate3();
    }


    /**
     * Returns the custom date4 of this bill test users.
     *
     * @return the custom date4 of this bill test users
     */
    @Override
    public Date getCustomDate4()
    {
        return model.getCustomDate4();
    }


    /**
     * Returns the custom date5 of this bill test users.
     *
     * @return the custom date5 of this bill test users
     */
    @Override
    public Date getCustomDate5()
    {
        return model.getCustomDate5();
    }


    /**
     * Returns the customfield1 of this bill test users.
     *
     * @return the customfield1 of this bill test users
     */
    @Override
    public String getCustomfield1()
    {
        return model.getCustomfield1();
    }


    /**
     * Returns the customfield2 of this bill test users.
     *
     * @return the customfield2 of this bill test users
     */
    @Override
    public String getCustomfield2()
    {
        return model.getCustomfield2();
    }


    /**
     * Returns the customfield3 of this bill test users.
     *
     * @return the customfield3 of this bill test users
     */
    @Override
    public String getCustomfield3()
    {
        return model.getCustomfield3();
    }


    /**
     * Returns the customfield4 of this bill test users.
     *
     * @return the customfield4 of this bill test users
     */
    @Override
    public String getCustomfield4()
    {
        return model.getCustomfield4();
    }


    /**
     * Returns the customfield5 of this bill test users.
     *
     * @return the customfield5 of this bill test users
     */
    @Override
    public String getCustomfield5()
    {
        return model.getCustomfield5();
    }


    /**
     * Returns the custom num field1 of this bill test users.
     *
     * @return the custom num field1 of this bill test users
     */
    @Override
    public long getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this bill test users.
     *
     * @return the custom num field2 of this bill test users
     */
    @Override
    public long getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this bill test users.
     *
     * @return the custom num field3 of this bill test users
     */
    @Override
    public long getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this bill test users.
     *
     * @return the custom num field4 of this bill test users
     */
    @Override
    public long getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this bill test users.
     *
     * @return the custom num field5 of this bill test users
     */
    @Override
    public long getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the ID of this bill test users.
     *
     * @return the ID of this bill test users
     */
    @Override
    public long getId()
    {
        return model.getId();
    }


    /**
     * Returns the primary key of this bill test users.
     *
     * @return the primary key of this bill test users
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the user index of this bill test users.
     *
     * @return the user index of this bill test users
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
     * Sets the bill test target index of this bill test users.
     *
     * @param billTestTargetIndex the bill test target index of this bill test users
     */
    @Override
    public void setBillTestTargetIndex(long billTestTargetIndex)
    {
        model.setBillTestTargetIndex(billTestTargetIndex);
    }


    /**
     * Sets the company ID of this bill test users.
     *
     * @param companyId the company ID of this bill test users
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the custom date1 of this bill test users.
     *
     * @param customDate1 the custom date1 of this bill test users
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this bill test users.
     *
     * @param customDate2 the custom date2 of this bill test users
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the custom date3 of this bill test users.
     *
     * @param customDate3 the custom date3 of this bill test users
     */
    @Override
    public void setCustomDate3(Date customDate3)
    {
        model.setCustomDate3(customDate3);
    }


    /**
     * Sets the custom date4 of this bill test users.
     *
     * @param customDate4 the custom date4 of this bill test users
     */
    @Override
    public void setCustomDate4(Date customDate4)
    {
        model.setCustomDate4(customDate4);
    }


    /**
     * Sets the custom date5 of this bill test users.
     *
     * @param customDate5 the custom date5 of this bill test users
     */
    @Override
    public void setCustomDate5(Date customDate5)
    {
        model.setCustomDate5(customDate5);
    }


    /**
     * Sets the customfield1 of this bill test users.
     *
     * @param customfield1 the customfield1 of this bill test users
     */
    @Override
    public void setCustomfield1(String customfield1)
    {
        model.setCustomfield1(customfield1);
    }


    /**
     * Sets the customfield2 of this bill test users.
     *
     * @param customfield2 the customfield2 of this bill test users
     */
    @Override
    public void setCustomfield2(String customfield2)
    {
        model.setCustomfield2(customfield2);
    }


    /**
     * Sets the customfield3 of this bill test users.
     *
     * @param customfield3 the customfield3 of this bill test users
     */
    @Override
    public void setCustomfield3(String customfield3)
    {
        model.setCustomfield3(customfield3);
    }


    /**
     * Sets the customfield4 of this bill test users.
     *
     * @param customfield4 the customfield4 of this bill test users
     */
    @Override
    public void setCustomfield4(String customfield4)
    {
        model.setCustomfield4(customfield4);
    }


    /**
     * Sets the customfield5 of this bill test users.
     *
     * @param customfield5 the customfield5 of this bill test users
     */
    @Override
    public void setCustomfield5(String customfield5)
    {
        model.setCustomfield5(customfield5);
    }


    /**
     * Sets the custom num field1 of this bill test users.
     *
     * @param customNumField1 the custom num field1 of this bill test users
     */
    @Override
    public void setCustomNumField1(long customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this bill test users.
     *
     * @param customNumField2 the custom num field2 of this bill test users
     */
    @Override
    public void setCustomNumField2(long customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this bill test users.
     *
     * @param customNumField3 the custom num field3 of this bill test users
     */
    @Override
    public void setCustomNumField3(long customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this bill test users.
     *
     * @param customNumField4 the custom num field4 of this bill test users
     */
    @Override
    public void setCustomNumField4(long customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this bill test users.
     *
     * @param customNumField5 the custom num field5 of this bill test users
     */
    @Override
    public void setCustomNumField5(long customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the ID of this bill test users.
     *
     * @param id the ID of this bill test users
     */
    @Override
    public void setId(long id)
    {
        model.setId(id);
    }


    /**
     * Sets the primary key of this bill test users.
     *
     * @param primaryKey the primary key of this bill test users
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the user index of this bill test users.
     *
     * @param userIndex the user index of this bill test users
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected BillTestUsersWrapper wrap(BillTestUsers billTestUsers)
    {
        return new BillTestUsersWrapper(billTestUsers);
    }
}