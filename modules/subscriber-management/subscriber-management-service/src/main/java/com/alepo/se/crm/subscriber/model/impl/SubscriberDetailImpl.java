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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Country;
import com.liferay.portal.kernel.model.Region;
import com.liferay.portal.kernel.service.CountryServiceUtil;
import com.liferay.portal.kernel.service.RegionServiceUtil;

import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import org.apache.commons.lang.StringUtils;


/**
 * The extended model implementation for the SubscriberDetail service. Represents a row in
 * the &quot;userdetails&quot; database table, with each column mapped to a property of
 * this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.model.SubscriberDetail</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class SubscriberDetailImpl extends SubscriberDetailBaseImpl
{

    /** The _parent user id. */
    private String _parentUserID;
    /** The _affiliate name. */
    private String _affiliateName = "";
    private static Log log = LogFactoryUtil.getLog(SubscriberDetailImpl.class);


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.SubscriberDetail#getAffiliateName()
     */
    public String getAffiliateName()
    {
        if (StringUtils.isBlank(_affiliateName))
        {
            if (getAffiliateIndex() != 0)
            {
                try
                {
                    return AffiliatesLocalServiceUtil.getAffiliates((long) getAffiliateIndex()).getAffiliateName();
                }
                catch (Exception e)
                {
                    log.error(e.getMessage());
                    return _affiliateName;
                }
            }
        }
        return _affiliateName;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.SubscriberDetail#setAffiliateName(java.lang.
     * String)
     */
    public void setAffiliateName(String affiliateName)
    {
        this._affiliateName = affiliateName;
        if (!StringUtils.isBlank(_affiliateName))
        {
            if (getAffiliateIndex() != 0)
            {
                try
                {
                    Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(this._affiliateName);
                    if (affiliate != null)
                    {
                        this.setAffiliateIndex((int) affiliate.getAffiliateIndex());
                    }
                }
                catch (Exception e)
                {
                    log.error(e.getMessage());
                }
            }
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.SubscriberDetail#getParentUserID()
     */
    public String getParentUserID()
    {
        return _parentUserID;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.SubscriberDetail#setParentUserID(java.lang.
     * String)
     */
    public void setParentUserID(String parentUserID)
    {
        this._parentUserID = parentUserID;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.SubscriberDetail#getUserCategoryName()
     */
    public String getUserCategoryName() throws SystemException
    {
        return SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "UserCategory", this.getUserCategory());
    }


    public String getUserGenderName() throws SystemException
    {
        String value = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "UserGender", String.valueOf(this.getGender()));
        if (value == null)
        {
            return "";
        }
        return value;
    }


    public boolean isAffiliateSubscriber() throws PortalException, SystemException
    {
        if (getAffiliateIndex() != 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    public String getUserAccountType()
    {
        Locale locale = CommonUtils.getUserLocale();
        String statusMessage = "";
        if (getIsMbr())
        {
            return statusMessage = LanguageUtil.get(locale, "ACCOUNT_TYPE_ROOT");
        }
        else
        {
            if (getMbrUserIndex() == 0)
            {
                return statusMessage = LanguageUtil.get(locale, "INDIVIDUAL_ACCOUNT");
            }
            else
            {
                return SubscriberDetailLocalServiceUtil.getUserAccountType(getUserIndex());
            }
        }
    }


    public String getCreateDateString()
    {
        return AjaxHelper.formatDate(getCreateDate());
    }


    public String getCountryName()
    {
        String sCountry = getCountry();
        if (StringUtils.isEmpty(sCountry) || sCountry.equals("0"))
        {
            return "";
        }
        try
        {
            long countryIndex = Long.parseLong(sCountry);
            Country country = CountryServiceUtil.getCountry(countryIndex);
            return country.getName();
        }
        catch (Exception e)
        {
            log.error(e);
        }
        return "";
    }


    public String getRegionName()
    {
        String sRegionIndex = getState();
        if (StringUtils.isEmpty(sRegionIndex) || sRegionIndex.equals("0"))
        {
            return "";
        }
        try
        {
            long regionIndex = Long.parseLong(sRegionIndex);
            Region region = RegionServiceUtil.getRegion(regionIndex);
            return region.getName();
        }
        catch (Exception ex)
        {
            log.error(ex);
        }
        return "";
    }


    public String getShippingCountryName()
    {
        String sCountry = getShippingcountry();
        if (StringUtils.isEmpty(sCountry) || sCountry.equals("0"))
        {
            return "";
        }
        try
        {
            long countryIndex = Long.parseLong(sCountry);
            Country country = CountryServiceUtil.getCountry(countryIndex);
            return country.getName();
        }
        catch (Exception e)
        {
            log.error(e);
        }
        return "";
    }


    public String getShippingRegionName()
    {
        String sRegionIndex = getShippingstate();
        if (StringUtils.isEmpty(sRegionIndex) || sRegionIndex.equals("0"))
        {
            return "";
        }
        try
        {
            long regionIndex = Long.parseLong(sRegionIndex);
            Region region = RegionServiceUtil.getRegion(regionIndex);
            return region.getName();
        }
        catch (Exception ex)
        {
            log.error(ex);
        }
        return "";
    }


    public String getDateOfBirthString()
    {
        if (super.getDateOfBirth() != null)
        {
            return AjaxHelper.formatDate(super.getDateOfBirth()).split(" ")[0];
        }
        return "";
    }


    public boolean getIsBirthDay()
    {
        if (super.getDateOfBirth() != null)
        {
            Date dob = super.getDateOfBirth();
            Date today = new Date();
            Calendar cal1 = Calendar.getInstance();
            Calendar cal2 = Calendar.getInstance();
            cal1.setTime(dob);
            cal2.setTime(today);
            boolean sameDay = cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH)
                    && cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR);
            return sameDay;
        }
        return false;
    }


    public String getParentMbrSubscriberId()
    {
        if (getMbrUserIndex() <= 0)
        {
            return "";
        }
        try
        {
            Subscriber s = SubscriberLocalServiceUtil.getSubscriber((long) getMbrUserIndex());
            return s.getSubscriberId();
        }
        catch (Exception ex)
        {
            log.error(ex);
        }
        return "";
    }


    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("{userIndex=");
        sb.append(getUserIndex());
        sb.append(", firstName=");
        sb.append(getFirstName());
        sb.append(", middleName=");
        sb.append(getMiddleName());
        sb.append(", lastName=");
        sb.append(getLastName());
        sb.append(", company=");
        sb.append(getCompany());
        sb.append(", address1=");
        sb.append(getAddress1());
        sb.append(", address2=");
        sb.append(getAddress2());
        sb.append(", city=");
        sb.append(getCity());
        sb.append(", state=");
        sb.append(getState());
        sb.append(", country=");
        sb.append(getCountry());
        sb.append(", zip=");
        sb.append(getZip());
        sb.append(", phoneHome=");
        sb.append(getPhoneHome());
        sb.append(", phoneWork=");
        sb.append(getPhoneWork());
        sb.append(", phoneFax=");
        sb.append(getPhoneFax());
        sb.append(", email=");
        sb.append(getEmail());
        sb.append(", createDate=");
        sb.append(getCreateDate());
        sb.append(", lastModify=");
        sb.append(getLastModify());
        sb.append(", newUser=");
        sb.append(getNewUser());
        sb.append(", taxType=");
        sb.append(getTaxType());
        sb.append(", creditCardType=");
        sb.append(getCreditCardType());
        sb.append(", encryptedCreditCardNumber=");
        sb.append(getEncryptedCreditCardNumber());
        sb.append(", ccEncryptionMethod=");
        sb.append(getCcEncryptionMethod());
        sb.append(", creditExpiration=");
        sb.append(getCreditExpiration());
        sb.append(", creditHolderName=");
        sb.append(getCreditHolderName());
        sb.append(", creditHolderAddress=");
        sb.append(getCreditHolderAddress());
        sb.append(", creditHolderCity=");
        sb.append(getCreditHolderCity());
        sb.append(", creditHolderState=");
        sb.append(getCreditHolderState());
        sb.append(", creditHolderCountry=");
        sb.append(getCreditHolderCountry());
        sb.append(", creditHolderCityZip=");
        sb.append(getCreditHolderCityZip());
        sb.append(", customInfo1=");
        sb.append(getCustomInfo1());
        sb.append(", customInfo2=");
        sb.append(getCustomInfo2());
        sb.append(", customInfo3=");
        sb.append(getCustomInfo3());
        sb.append(", customInfo4=");
        sb.append(getCustomInfo4());
        sb.append(", customInfo5=");
        sb.append(getCustomInfo5());
        sb.append(", customInfo6=");
        sb.append(getCustomInfo6());
        sb.append(", customInfo7=");
        sb.append(getCustomInfo7());
        sb.append(", customInfo8=");
        sb.append(getCustomInfo8());
        sb.append(", customInfo9=");
        sb.append(getCustomInfo9());
        sb.append(", customInfo10=");
        sb.append(getCustomInfo10());
        sb.append(", customInfo11=");
        sb.append(getCustomInfo11());
        sb.append(", customInfo12=");
        sb.append(getCustomInfo12());
        sb.append(", customInfo13=");
        sb.append(getCustomInfo13());
        sb.append(", customInfo14=");
        sb.append(getCustomInfo14());
        sb.append(", customInfo15=");
        sb.append(getCustomInfo15());
        sb.append(", customInfo16=");
        sb.append(getCustomInfo16());
        sb.append(", customInfo17=");
        sb.append(getCustomInfo17());
        sb.append(", customInfo18=");
        sb.append(getCustomInfo18());
        sb.append(", customInfo19=");
        sb.append(getCustomInfo19());
        sb.append(", customInfo20=");
        sb.append(getCustomInfo20());
        sb.append(", customInfo21=");
        sb.append(getCustomInfo21());
        sb.append(", customInfo22=");
        sb.append(getCustomInfo22());
        sb.append(", customInfo23=");
        sb.append(getCustomInfo23());
        sb.append(", customInfo24=");
        sb.append(getCustomInfo24());
        sb.append(", customInfo25=");
        sb.append(getCustomInfo25());
        sb.append(", customInfo26=");
        sb.append(getCustomInfo26());
        sb.append(", customInfo27=");
        sb.append(getCustomInfo27());
        sb.append(", customInfo28=");
        sb.append(getCustomInfo28());
        sb.append(", customInfo29=");
        sb.append(getCustomInfo29());
        sb.append(", customInfo30=");
        sb.append(getCustomInfo30());
        sb.append(", comments=");
        sb.append(getComments());
        sb.append(", onExpireAction=");
        sb.append(getOnExpireAction());
        sb.append(", newUserBill=");
        sb.append(getNewUserBill());
        sb.append(", mbrUserIndex=");
        sb.append(getMbrUserIndex());
        sb.append(", isMbr=");
        sb.append(getIsMbr());
        sb.append(", affiliateIndex=");
        sb.append(getAffiliateIndex());
        sb.append(", paymentMethod=");
        sb.append(getPaymentMethod());
        sb.append(", bankName=");
        sb.append(getBankName());
        sb.append(", bankAddress=");
        sb.append(getBankAddress());
        sb.append(", bankAccountName=");
        sb.append(getBankAccountName());
        sb.append(", bankAccountNumber=");
        sb.append(getBankAccountNumber());
        sb.append(", transferCurrencyType=");
        sb.append(getTransferCurrencyType());
        sb.append(", newPlanIndex=");
        sb.append(getNewPlanIndex());
        sb.append(", language=");
        sb.append(getLanguage());
        sb.append(", preferredCurrency=");
        sb.append(getPreferredCurrency());
        sb.append(", userCategory=");
        sb.append(getUserCategory());
        sb.append(", userIdentificationNo=");
        sb.append(getUserIdentificationNo());
        sb.append(", mobile=");
        sb.append(getMobile());
        sb.append(", securityQuestion=");
        sb.append(getSecurityQuestion());
        sb.append(", securityAnswer=");
        sb.append(getSecurityAnswer());
        sb.append(", faxHome=");
        sb.append(getFaxHome());
        sb.append(", salutation=");
        sb.append(getSalutation());
        sb.append(", dateOfBirth=");
        sb.append(getDateOfBirth());
        sb.append(", gender=");
        sb.append(getGender());
        sb.append(", userFieldsUpdateFor=");
        sb.append(getUserFieldsUpdateFor());
        sb.append(", lastselfcarelogin=");
        sb.append(getLastselfcarelogin());
        sb.append(", paymentResponsible=");
        sb.append(getPaymentResponsible());
        sb.append(", lastRenewalDate=");
        sb.append(getLastRenewalDate());
        sb.append(", customDate1=");
        sb.append(getCustomDate1());
        sb.append(", customDate2=");
        sb.append(getCustomDate2());
        sb.append(", customDate3=");
        sb.append(getCustomDate3());
        sb.append(", customDate4=");
        sb.append(getCustomDate4());
        sb.append(", customDate5=");
        sb.append(getCustomDate5());
        sb.append(", invoicePreference=");
        sb.append(getInvoicePreference());
        sb.append(", affiliateName=");
        sb.append(getAffiliateName());
        sb.append(",userSubCategory=");
        sb.append(getUserSubCategory());
        sb.append("}");
        return sb.toString();
    }
}
