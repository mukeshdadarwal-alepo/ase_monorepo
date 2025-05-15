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
 * This class is a wrapper for {@link CreditTransferLimits}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferLimits
 * @generated
 */
public class CreditTransferLimitsWrapper extends BaseModelWrapper<CreditTransferLimits>
        implements
            CreditTransferLimits,
            ModelWrapper<CreditTransferLimits>
{

    public CreditTransferLimitsWrapper(CreditTransferLimits creditTransferLimits)
    {
        super(creditTransferLimits);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("creditTransferLimitIndex", getCreditTransferLimitIndex());
        attributes.put("creditTransferPolicyIndex", getCreditTransferPolicyIndex());
        attributes.put("bankTypeIndex", getBankTypeIndex());
        attributes.put("limitType", getLimitType());
        attributes.put("minTransactionValue", getMinTransactionValue());
        attributes.put("maxTransactionValue", getMaxTransactionValue());
        attributes.put("offerId", getOfferId());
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
        Long creditTransferLimitIndex = (Long) attributes.get("creditTransferLimitIndex");
        if (creditTransferLimitIndex != null)
        {
            setCreditTransferLimitIndex(creditTransferLimitIndex);
        }
        Long creditTransferPolicyIndex = (Long) attributes.get("creditTransferPolicyIndex");
        if (creditTransferPolicyIndex != null)
        {
            setCreditTransferPolicyIndex(creditTransferPolicyIndex);
        }
        Long bankTypeIndex = (Long) attributes.get("bankTypeIndex");
        if (bankTypeIndex != null)
        {
            setBankTypeIndex(bankTypeIndex);
        }
        Integer limitType = (Integer) attributes.get("limitType");
        if (limitType != null)
        {
            setLimitType(limitType);
        }
        Float minTransactionValue = (Float) attributes.get("minTransactionValue");
        if (minTransactionValue != null)
        {
            setMinTransactionValue(minTransactionValue);
        }
        Float maxTransactionValue = (Float) attributes.get("maxTransactionValue");
        if (maxTransactionValue != null)
        {
            setMaxTransactionValue(maxTransactionValue);
        }
        String offerId = (String) attributes.get("offerId");
        if (offerId != null)
        {
            setOfferId(offerId);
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
     * Returns the bank type index of this credit transfer limits.
     *
     * @return the bank type index of this credit transfer limits
     */
    @Override
    public Long getBankTypeIndex()
    {
        return model.getBankTypeIndex();
    }


    /**
     * Returns the company ID of this credit transfer limits.
     *
     * @return the company ID of this credit transfer limits
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the credit transfer limit index of this credit transfer limits.
     *
     * @return the credit transfer limit index of this credit transfer limits
     */
    @Override
    public long getCreditTransferLimitIndex()
    {
        return model.getCreditTransferLimitIndex();
    }


    /**
     * Returns the credit transfer policy index of this credit transfer limits.
     *
     * @return the credit transfer policy index of this credit transfer limits
     */
    @Override
    public Long getCreditTransferPolicyIndex()
    {
        return model.getCreditTransferPolicyIndex();
    }


    /**
     * Returns the custom date1 of this credit transfer limits.
     *
     * @return the custom date1 of this credit transfer limits
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this credit transfer limits.
     *
     * @return the custom date2 of this credit transfer limits
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom date3 of this credit transfer limits.
     *
     * @return the custom date3 of this credit transfer limits
     */
    @Override
    public Date getCustomDate3()
    {
        return model.getCustomDate3();
    }


    /**
     * Returns the custom date4 of this credit transfer limits.
     *
     * @return the custom date4 of this credit transfer limits
     */
    @Override
    public Date getCustomDate4()
    {
        return model.getCustomDate4();
    }


    /**
     * Returns the custom date5 of this credit transfer limits.
     *
     * @return the custom date5 of this credit transfer limits
     */
    @Override
    public Date getCustomDate5()
    {
        return model.getCustomDate5();
    }


    /**
     * Returns the custom field1 of this credit transfer limits.
     *
     * @return the custom field1 of this credit transfer limits
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this credit transfer limits.
     *
     * @return the custom field2 of this credit transfer limits
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this credit transfer limits.
     *
     * @return the custom field3 of this credit transfer limits
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this credit transfer limits.
     *
     * @return the custom field4 of this credit transfer limits
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this credit transfer limits.
     *
     * @return the custom field5 of this credit transfer limits
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom num field1 of this credit transfer limits.
     *
     * @return the custom num field1 of this credit transfer limits
     */
    @Override
    public double getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this credit transfer limits.
     *
     * @return the custom num field2 of this credit transfer limits
     */
    @Override
    public double getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this credit transfer limits.
     *
     * @return the custom num field3 of this credit transfer limits
     */
    @Override
    public double getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this credit transfer limits.
     *
     * @return the custom num field4 of this credit transfer limits
     */
    @Override
    public double getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this credit transfer limits.
     *
     * @return the custom num field5 of this credit transfer limits
     */
    @Override
    public double getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the limit type of this credit transfer limits.
     *
     * @return the limit type of this credit transfer limits
     */
    @Override
    public Integer getLimitType()
    {
        return model.getLimitType();
    }


    /**
     * Returns the max transaction value of this credit transfer limits.
     *
     * @return the max transaction value of this credit transfer limits
     */
    @Override
    public float getMaxTransactionValue()
    {
        return model.getMaxTransactionValue();
    }


    /**
     * Returns the min transaction value of this credit transfer limits.
     *
     * @return the min transaction value of this credit transfer limits
     */
    @Override
    public float getMinTransactionValue()
    {
        return model.getMinTransactionValue();
    }


    /**
     * Returns the offer ID of this credit transfer limits.
     *
     * @return the offer ID of this credit transfer limits
     */
    @Override
    public String getOfferId()
    {
        return model.getOfferId();
    }


    /**
     * Returns the primary key of this credit transfer limits.
     *
     * @return the primary key of this credit transfer limits
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bank type index of this credit transfer limits.
     *
     * @param bankTypeIndex the bank type index of this credit transfer limits
     */
    @Override
    public void setBankTypeIndex(Long bankTypeIndex)
    {
        model.setBankTypeIndex(bankTypeIndex);
    }


    /**
     * Sets the company ID of this credit transfer limits.
     *
     * @param companyId the company ID of this credit transfer limits
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the credit transfer limit index of this credit transfer limits.
     *
     * @param creditTransferLimitIndex the credit transfer limit index of this credit
     *            transfer limits
     */
    @Override
    public void setCreditTransferLimitIndex(long creditTransferLimitIndex)
    {
        model.setCreditTransferLimitIndex(creditTransferLimitIndex);
    }


    /**
     * Sets the credit transfer policy index of this credit transfer limits.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index of this credit
     *            transfer limits
     */
    @Override
    public void setCreditTransferPolicyIndex(Long creditTransferPolicyIndex)
    {
        model.setCreditTransferPolicyIndex(creditTransferPolicyIndex);
    }


    /**
     * Sets the custom date1 of this credit transfer limits.
     *
     * @param customDate1 the custom date1 of this credit transfer limits
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this credit transfer limits.
     *
     * @param customDate2 the custom date2 of this credit transfer limits
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the custom date3 of this credit transfer limits.
     *
     * @param customDate3 the custom date3 of this credit transfer limits
     */
    @Override
    public void setCustomDate3(Date customDate3)
    {
        model.setCustomDate3(customDate3);
    }


    /**
     * Sets the custom date4 of this credit transfer limits.
     *
     * @param customDate4 the custom date4 of this credit transfer limits
     */
    @Override
    public void setCustomDate4(Date customDate4)
    {
        model.setCustomDate4(customDate4);
    }


    /**
     * Sets the custom date5 of this credit transfer limits.
     *
     * @param customDate5 the custom date5 of this credit transfer limits
     */
    @Override
    public void setCustomDate5(Date customDate5)
    {
        model.setCustomDate5(customDate5);
    }


    /**
     * Sets the custom field1 of this credit transfer limits.
     *
     * @param customField1 the custom field1 of this credit transfer limits
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this credit transfer limits.
     *
     * @param customField2 the custom field2 of this credit transfer limits
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this credit transfer limits.
     *
     * @param customField3 the custom field3 of this credit transfer limits
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this credit transfer limits.
     *
     * @param customField4 the custom field4 of this credit transfer limits
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this credit transfer limits.
     *
     * @param customField5 the custom field5 of this credit transfer limits
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom num field1 of this credit transfer limits.
     *
     * @param customNumField1 the custom num field1 of this credit transfer limits
     */
    @Override
    public void setCustomNumField1(double customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this credit transfer limits.
     *
     * @param customNumField2 the custom num field2 of this credit transfer limits
     */
    @Override
    public void setCustomNumField2(double customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this credit transfer limits.
     *
     * @param customNumField3 the custom num field3 of this credit transfer limits
     */
    @Override
    public void setCustomNumField3(double customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this credit transfer limits.
     *
     * @param customNumField4 the custom num field4 of this credit transfer limits
     */
    @Override
    public void setCustomNumField4(double customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this credit transfer limits.
     *
     * @param customNumField5 the custom num field5 of this credit transfer limits
     */
    @Override
    public void setCustomNumField5(double customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the limit type of this credit transfer limits.
     *
     * @param limitType the limit type of this credit transfer limits
     */
    @Override
    public void setLimitType(Integer limitType)
    {
        model.setLimitType(limitType);
    }


    /**
     * Sets the max transaction value of this credit transfer limits.
     *
     * @param maxTransactionValue the max transaction value of this credit transfer limits
     */
    @Override
    public void setMaxTransactionValue(float maxTransactionValue)
    {
        model.setMaxTransactionValue(maxTransactionValue);
    }


    /**
     * Sets the min transaction value of this credit transfer limits.
     *
     * @param minTransactionValue the min transaction value of this credit transfer limits
     */
    @Override
    public void setMinTransactionValue(float minTransactionValue)
    {
        model.setMinTransactionValue(minTransactionValue);
    }


    /**
     * Sets the offer ID of this credit transfer limits.
     *
     * @param offerId the offer ID of this credit transfer limits
     */
    @Override
    public void setOfferId(String offerId)
    {
        model.setOfferId(offerId);
    }


    /**
     * Sets the primary key of this credit transfer limits.
     *
     * @param primaryKey the primary key of this credit transfer limits
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected CreditTransferLimitsWrapper wrap(CreditTransferLimits creditTransferLimits)
    {
        return new CreditTransferLimitsWrapper(creditTransferLimits);
    }
}