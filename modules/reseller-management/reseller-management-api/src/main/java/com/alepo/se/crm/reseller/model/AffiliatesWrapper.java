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
package com.alepo.se.crm.reseller.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link Affiliates}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Affiliates
 * @generated
 */
public class AffiliatesWrapper extends BaseModelWrapper<Affiliates> implements Affiliates, ModelWrapper<Affiliates>
{

    public AffiliatesWrapper(Affiliates affiliates)
    {
        super(affiliates);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("affiliateName", getAffiliateName());
        attributes.put("address", getAddress());
        attributes.put("city", getCity());
        attributes.put("phone", getPhone());
        attributes.put("affiliateCommission", getAffiliateCommission());
        attributes.put("userIndex", getUserIndex());
        attributes.put("partnerType", getPartnerType());
        attributes.put("partnerSubType", getPartnerSubType());
        attributes.put("zip", getZip());
        attributes.put("state", getState());
        attributes.put("country", getCountry());
        attributes.put("email", getEmail());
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
        attributes.put("policyIndex", getPolicyIndex());
        attributes.put("accountStatus", getAccountStatus());
        attributes.put("serviceIdentifier", getServiceIdentifier());
        attributes.put("airtimeReversalPolicyIndex", getAirtimeReversalPolicyIndex());
        attributes.put("userPaymentBalance", getUserPaymentBalance());
        attributes.put("creditLimit", getCreditLimit());
        attributes.put("creationDate", getCreationDate());
        attributes.put("lastUpdateDate", getLastUpdateDate());
        attributes.put("assignTicketOnEscalationTo", getAssignTicketOnEscalationTo());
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
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        String affiliateName = (String) attributes.get("affiliateName");
        if (affiliateName != null)
        {
            setAffiliateName(affiliateName);
        }
        String address = (String) attributes.get("address");
        if (address != null)
        {
            setAddress(address);
        }
        String city = (String) attributes.get("city");
        if (city != null)
        {
            setCity(city);
        }
        String phone = (String) attributes.get("phone");
        if (phone != null)
        {
            setPhone(phone);
        }
        Float affiliateCommission = (Float) attributes.get("affiliateCommission");
        if (affiliateCommission != null)
        {
            setAffiliateCommission(affiliateCommission);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Integer partnerType = (Integer) attributes.get("partnerType");
        if (partnerType != null)
        {
            setPartnerType(partnerType);
        }
        String partnerSubType = (String) attributes.get("partnerSubType");
        if (partnerSubType != null)
        {
            setPartnerSubType(partnerSubType);
        }
        String zip = (String) attributes.get("zip");
        if (zip != null)
        {
            setZip(zip);
        }
        String state = (String) attributes.get("state");
        if (state != null)
        {
            setState(state);
        }
        Long country = (Long) attributes.get("country");
        if (country != null)
        {
            setCountry(country);
        }
        String email = (String) attributes.get("email");
        if (email != null)
        {
            setEmail(email);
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
        Long policyIndex = (Long) attributes.get("policyIndex");
        if (policyIndex != null)
        {
            setPolicyIndex(policyIndex);
        }
        Integer accountStatus = (Integer) attributes.get("accountStatus");
        if (accountStatus != null)
        {
            setAccountStatus(accountStatus);
        }
        String serviceIdentifier = (String) attributes.get("serviceIdentifier");
        if (serviceIdentifier != null)
        {
            setServiceIdentifier(serviceIdentifier);
        }
        Long airtimeReversalPolicyIndex = (Long) attributes.get("airtimeReversalPolicyIndex");
        if (airtimeReversalPolicyIndex != null)
        {
            setAirtimeReversalPolicyIndex(airtimeReversalPolicyIndex);
        }
        Double userPaymentBalance = (Double) attributes.get("userPaymentBalance");
        if (userPaymentBalance != null)
        {
            setUserPaymentBalance(userPaymentBalance);
        }
        Double creditLimit = (Double) attributes.get("creditLimit");
        if (creditLimit != null)
        {
            setCreditLimit(creditLimit);
        }
        Date creationDate = (Date) attributes.get("creationDate");
        if (creationDate != null)
        {
            setCreationDate(creationDate);
        }
        Date lastUpdateDate = (Date) attributes.get("lastUpdateDate");
        if (lastUpdateDate != null)
        {
            setLastUpdateDate(lastUpdateDate);
        }
        Long assignTicketOnEscalationTo = (Long) attributes.get("assignTicketOnEscalationTo");
        if (assignTicketOnEscalationTo != null)
        {
            setAssignTicketOnEscalationTo(assignTicketOnEscalationTo);
        }
    }


    /**
     * Retrieves a list of affiliate allowances for all banks. This method fetches
     * allowances data associated with various banking affiliates.
     *
     * @return A list of AffiliateAllowances objects representing the allowances for each
     *         bank.
     * @throws PortalException if there is an issue with the portal's internal logic.
     * @throws SystemException if there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public java.util.List<AffiliateAllowances> affiliateAllBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.affiliateAllBanks();
    }


    /**
     * Calculates the balance of an account considering the maximum allowed debt. This
     * method ensures that the balance does not exceed the predefined debt limit.
     *
     * @return The calculated balance after considering the maximum debt.
     * @throws PortalException if there is an issue with the portal's internal logic.
     * @throws SystemException if there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public double balanceWithMaxDebt() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.balanceWithMaxDebt();
    }


    /**
     * Fetches a list of affiliate allowances from all wallet banks. This method is
     * responsible for gathering the allowances from wallet-linked banks.
     *
     * @return A list of AffiliateAllowances objects that represent the allowances from
     *         wallet banks.
     * @throws PortalException if there is an issue with the portal's internal logic.
     * @throws SystemException if there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public java.util.List<AffiliateAllowances> fetchAllWalletBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchAllWalletBanks();
    }


    /**
     * Returns the account status of this affiliates.
     *
     * @return the account status of this affiliates
     */
    @Override
    public int getAccountStatus()
    {
        return model.getAccountStatus();
    }


    /**
     * Returns the address of this affiliates.
     *
     * @return the address of this affiliates
     */
    @Override
    public String getAddress()
    {
        return model.getAddress();
    }


    /**
     * Returns the affiliate commission of this affiliates.
     *
     * @return the affiliate commission of this affiliates
     */
    @Override
    public float getAffiliateCommission()
    {
        return model.getAffiliateCommission();
    }


    /**
     * Returns the affiliate index of this affiliates.
     *
     * @return the affiliate index of this affiliates
     */
    @Override
    public long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the affiliate name of this affiliates.
     *
     * @return the affiliate name of this affiliates
     */
    @Override
    public String getAffiliateName()
    {
        return model.getAffiliateName();
    }


    /**
     * Returns the airtime reversal policy index of this affiliates.
     *
     * @return the airtime reversal policy index of this affiliates
     */
    @Override
    public Long getAirtimeReversalPolicyIndex()
    {
        return model.getAirtimeReversalPolicyIndex();
    }


    /**
     * Returns the assign ticket on escalation to of this affiliates.
     *
     * @return the assign ticket on escalation to of this affiliates
     */
    @Override
    public long getAssignTicketOnEscalationTo()
    {
        return model.getAssignTicketOnEscalationTo();
    }


    /**
     * Returns the city of this affiliates.
     *
     * @return the city of this affiliates
     */
    @Override
    public String getCity()
    {
        return model.getCity();
    }


    /**
     * Returns the company ID of this affiliates.
     *
     * @return the company ID of this affiliates
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the country of this affiliates.
     *
     * @return the country of this affiliates
     */
    @Override
    public long getCountry()
    {
        return model.getCountry();
    }


    /**
     * Returns the creation date of this affiliates.
     *
     * @return the creation date of this affiliates
     */
    @Override
    public Date getCreationDate()
    {
        return model.getCreationDate();
    }


    /**
     * Returns the credit limit of this affiliates.
     *
     * @return the credit limit of this affiliates
     */
    @Override
    public double getCreditLimit()
    {
        return model.getCreditLimit();
    }


    /**
     * Returns the custom date1 of this affiliates.
     *
     * @return the custom date1 of this affiliates
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this affiliates.
     *
     * @return the custom date2 of this affiliates
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom date3 of this affiliates.
     *
     * @return the custom date3 of this affiliates
     */
    @Override
    public Date getCustomDate3()
    {
        return model.getCustomDate3();
    }


    /**
     * Returns the custom date4 of this affiliates.
     *
     * @return the custom date4 of this affiliates
     */
    @Override
    public Date getCustomDate4()
    {
        return model.getCustomDate4();
    }


    /**
     * Returns the custom date5 of this affiliates.
     *
     * @return the custom date5 of this affiliates
     */
    @Override
    public Date getCustomDate5()
    {
        return model.getCustomDate5();
    }


    /**
     * Returns the custom field1 of this affiliates.
     *
     * @return the custom field1 of this affiliates
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this affiliates.
     *
     * @return the custom field2 of this affiliates
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this affiliates.
     *
     * @return the custom field3 of this affiliates
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this affiliates.
     *
     * @return the custom field4 of this affiliates
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this affiliates.
     *
     * @return the custom field5 of this affiliates
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom num field1 of this affiliates.
     *
     * @return the custom num field1 of this affiliates
     */
    @Override
    public Long getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this affiliates.
     *
     * @return the custom num field2 of this affiliates
     */
    @Override
    public Long getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this affiliates.
     *
     * @return the custom num field3 of this affiliates
     */
    @Override
    public Long getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this affiliates.
     *
     * @return the custom num field4 of this affiliates
     */
    @Override
    public Long getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this affiliates.
     *
     * @return the custom num field5 of this affiliates
     */
    @Override
    public Long getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the email of this affiliates.
     *
     * @return the email of this affiliates
     */
    @Override
    public String getEmail()
    {
        return model.getEmail();
    }


    /**
     * Returns the last update date of this affiliates.
     *
     * @return the last update date of this affiliates
     */
    @Override
    public Date getLastUpdateDate()
    {
        return model.getLastUpdateDate();
    }


    /**
     * Returns the partner sub type of this affiliates.
     *
     * @return the partner sub type of this affiliates
     */
    @Override
    public String getPartnerSubType()
    {
        return model.getPartnerSubType();
    }


    /**
     * Returns the partner type of this affiliates.
     *
     * @return the partner type of this affiliates
     */
    @Override
    public int getPartnerType()
    {
        return model.getPartnerType();
    }


    /**
     * Returns the phone of this affiliates.
     *
     * @return the phone of this affiliates
     */
    @Override
    public String getPhone()
    {
        return model.getPhone();
    }


    /**
     * Returns the policy index of this affiliates.
     *
     * @return the policy index of this affiliates
     */
    @Override
    public Long getPolicyIndex()
    {
        return model.getPolicyIndex();
    }


    /**
     * Returns the primary key of this affiliates.
     *
     * @return the primary key of this affiliates
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the service identifier of this affiliates.
     *
     * @return the service identifier of this affiliates
     */
    @Override
    public String getServiceIdentifier()
    {
        return model.getServiceIdentifier();
    }


    /**
     * Returns the state of this affiliates.
     *
     * @return the state of this affiliates
     */
    @Override
    public String getState()
    {
        return model.getState();
    }


    /**
     * Returns the user index of this affiliates.
     *
     * @return the user index of this affiliates
     */
    @Override
    public Long getUserIndex()
    {
        return model.getUserIndex();
    }


    /**
     * Returns the user payment balance of this affiliates.
     *
     * @return the user payment balance of this affiliates
     */
    @Override
    public double getUserPaymentBalance()
    {
        return model.getUserPaymentBalance();
    }


    /**
     * Returns the zip of this affiliates.
     *
     * @return the zip of this affiliates
     */
    @Override
    public String getZip()
    {
        return model.getZip();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the account status of this affiliates.
     *
     * @param accountStatus the account status of this affiliates
     */
    @Override
    public void setAccountStatus(int accountStatus)
    {
        model.setAccountStatus(accountStatus);
    }


    /**
     * Sets the address of this affiliates.
     *
     * @param address the address of this affiliates
     */
    @Override
    public void setAddress(String address)
    {
        model.setAddress(address);
    }


    /**
     * Sets the affiliate commission of this affiliates.
     *
     * @param affiliateCommission the affiliate commission of this affiliates
     */
    @Override
    public void setAffiliateCommission(float affiliateCommission)
    {
        model.setAffiliateCommission(affiliateCommission);
    }


    /**
     * Sets the affiliate index of this affiliates.
     *
     * @param affiliateIndex the affiliate index of this affiliates
     */
    @Override
    public void setAffiliateIndex(long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the affiliate name of this affiliates.
     *
     * @param affiliateName the affiliate name of this affiliates
     */
    @Override
    public void setAffiliateName(String affiliateName)
    {
        model.setAffiliateName(affiliateName);
    }


    /**
     * Sets the airtime reversal policy index of this affiliates.
     *
     * @param airtimeReversalPolicyIndex the airtime reversal policy index of this
     *            affiliates
     */
    @Override
    public void setAirtimeReversalPolicyIndex(Long airtimeReversalPolicyIndex)
    {
        model.setAirtimeReversalPolicyIndex(airtimeReversalPolicyIndex);
    }


    /**
     * Sets the assign ticket on escalation to of this affiliates.
     *
     * @param assignTicketOnEscalationTo the assign ticket on escalation to of this
     *            affiliates
     */
    @Override
    public void setAssignTicketOnEscalationTo(long assignTicketOnEscalationTo)
    {
        model.setAssignTicketOnEscalationTo(assignTicketOnEscalationTo);
    }


    /**
     * Sets the city of this affiliates.
     *
     * @param city the city of this affiliates
     */
    @Override
    public void setCity(String city)
    {
        model.setCity(city);
    }


    /**
     * Sets the company ID of this affiliates.
     *
     * @param companyId the company ID of this affiliates
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the country of this affiliates.
     *
     * @param country the country of this affiliates
     */
    @Override
    public void setCountry(long country)
    {
        model.setCountry(country);
    }


    /**
     * Sets the creation date of this affiliates.
     *
     * @param creationDate the creation date of this affiliates
     */
    @Override
    public void setCreationDate(Date creationDate)
    {
        model.setCreationDate(creationDate);
    }


    /**
     * Sets the credit limit of this affiliates.
     *
     * @param creditLimit the credit limit of this affiliates
     */
    @Override
    public void setCreditLimit(double creditLimit)
    {
        model.setCreditLimit(creditLimit);
    }


    /**
     * Sets the custom date1 of this affiliates.
     *
     * @param customDate1 the custom date1 of this affiliates
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this affiliates.
     *
     * @param customDate2 the custom date2 of this affiliates
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the custom date3 of this affiliates.
     *
     * @param customDate3 the custom date3 of this affiliates
     */
    @Override
    public void setCustomDate3(Date customDate3)
    {
        model.setCustomDate3(customDate3);
    }


    /**
     * Sets the custom date4 of this affiliates.
     *
     * @param customDate4 the custom date4 of this affiliates
     */
    @Override
    public void setCustomDate4(Date customDate4)
    {
        model.setCustomDate4(customDate4);
    }


    /**
     * Sets the custom date5 of this affiliates.
     *
     * @param customDate5 the custom date5 of this affiliates
     */
    @Override
    public void setCustomDate5(Date customDate5)
    {
        model.setCustomDate5(customDate5);
    }


    /**
     * Sets the custom field1 of this affiliates.
     *
     * @param customField1 the custom field1 of this affiliates
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this affiliates.
     *
     * @param customField2 the custom field2 of this affiliates
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this affiliates.
     *
     * @param customField3 the custom field3 of this affiliates
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this affiliates.
     *
     * @param customField4 the custom field4 of this affiliates
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this affiliates.
     *
     * @param customField5 the custom field5 of this affiliates
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom num field1 of this affiliates.
     *
     * @param customNumField1 the custom num field1 of this affiliates
     */
    @Override
    public void setCustomNumField1(Long customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this affiliates.
     *
     * @param customNumField2 the custom num field2 of this affiliates
     */
    @Override
    public void setCustomNumField2(Long customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this affiliates.
     *
     * @param customNumField3 the custom num field3 of this affiliates
     */
    @Override
    public void setCustomNumField3(Long customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this affiliates.
     *
     * @param customNumField4 the custom num field4 of this affiliates
     */
    @Override
    public void setCustomNumField4(Long customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this affiliates.
     *
     * @param customNumField5 the custom num field5 of this affiliates
     */
    @Override
    public void setCustomNumField5(Long customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the email of this affiliates.
     *
     * @param email the email of this affiliates
     */
    @Override
    public void setEmail(String email)
    {
        model.setEmail(email);
    }


    /**
     * Sets the last update date of this affiliates.
     *
     * @param lastUpdateDate the last update date of this affiliates
     */
    @Override
    public void setLastUpdateDate(Date lastUpdateDate)
    {
        model.setLastUpdateDate(lastUpdateDate);
    }


    /**
     * Sets the partner sub type of this affiliates.
     *
     * @param partnerSubType the partner sub type of this affiliates
     */
    @Override
    public void setPartnerSubType(String partnerSubType)
    {
        model.setPartnerSubType(partnerSubType);
    }


    /**
     * Sets the partner type of this affiliates.
     *
     * @param partnerType the partner type of this affiliates
     */
    @Override
    public void setPartnerType(int partnerType)
    {
        model.setPartnerType(partnerType);
    }


    /**
     * Sets the phone of this affiliates.
     *
     * @param phone the phone of this affiliates
     */
    @Override
    public void setPhone(String phone)
    {
        model.setPhone(phone);
    }


    /**
     * Sets the policy index of this affiliates.
     *
     * @param policyIndex the policy index of this affiliates
     */
    @Override
    public void setPolicyIndex(Long policyIndex)
    {
        model.setPolicyIndex(policyIndex);
    }


    /**
     * Sets the primary key of this affiliates.
     *
     * @param primaryKey the primary key of this affiliates
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the service identifier of this affiliates.
     *
     * @param serviceIdentifier the service identifier of this affiliates
     */
    @Override
    public void setServiceIdentifier(String serviceIdentifier)
    {
        model.setServiceIdentifier(serviceIdentifier);
    }


    /**
     * Sets the state of this affiliates.
     *
     * @param state the state of this affiliates
     */
    @Override
    public void setState(String state)
    {
        model.setState(state);
    }


    /**
     * Sets the user index of this affiliates.
     *
     * @param userIndex the user index of this affiliates
     */
    @Override
    public void setUserIndex(Long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    /**
     * Sets the user payment balance of this affiliates.
     *
     * @param userPaymentBalance the user payment balance of this affiliates
     */
    @Override
    public void setUserPaymentBalance(double userPaymentBalance)
    {
        model.setUserPaymentBalance(userPaymentBalance);
    }


    /**
     * Sets the zip of this affiliates.
     *
     * @param zip the zip of this affiliates
     */
    @Override
    public void setZip(String zip)
    {
        model.setZip(zip);
    }


    @Override
    protected AffiliatesWrapper wrap(Affiliates affiliates)
    {
        return new AffiliatesWrapper(affiliates);
    }
}