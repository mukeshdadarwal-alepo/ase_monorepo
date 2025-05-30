package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.DateParserHelper;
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
 * Implements the details of a subscriber within the system. This class contains the
 * business logic and data access methods to manage subscriber details such as affiliate
 * information, parental associations, and user categories.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberDetailImpl extends SubscriberDetailBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.subscriber.model.SubscriberDetail} instead.
     */

    private String _parentUserID;
    private String _affiliateName = "";
    private static Log log = LogFactoryUtil.getLog(SubscriberDetailImpl.class);


    /**
     * Retrieves the affiliate name of the current subscriber. This method gets the name
     * of the affiliate associated with the subscriber, if any.
     *
     * @return The affiliate name as a string, or null if no affiliate name is set.
     *
     * @AIGeneratedComment.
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


    /**
     * Assigns the affiliate name to the current subscriber. This method updates the
     * subscriber's record with the provided affiliate name.
     *
     * @param affiliateName The name of the affiliate to be set for this subscriber.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves the parent user ID associated with the current user. This method returns
     * the ID of the parent user if such a relationship has been established.
     *
     * @return The parent user's ID as a string, or null if no parent user is set.
     *
     * @AIGeneratedComment.
     */
    public String getParentUserID()
    {
        return _parentUserID;
    }


    /**
     * Sets the parent user ID for the current user. This method updates the user's record
     * with the ID of the parent user, establishing a hierarchical relationship.
     *
     * @param parentUserID The string representing the parent user's ID.
     *
     * @AIGeneratedComment.
     */
    public void setParentUserID(String parentUserID)
    {
        this._parentUserID = parentUserID;
    }


    /**
     * Fetches the category name of the user. This method accesses the user's profile data
     * to obtain the category name to which the user belongs.
     *
     * @return A string representing the user's category name.
     * @throws SystemException if a system-level error occurs while retrieving the
     *             category information.
     *
     * @AIGeneratedComment.
     */
    public String getUserCategoryName() throws SystemException
    {
        return SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "UserCategory", this.getUserCategory());
    }


    /**
     * Retrieves the gender name of the user. This method fetches the gender information
     * from the user's profile and translates it into a human-readable format.
     *
     * @return A string representing the user's gender name.
     * @throws SystemException if a system-level error occurs while retrieving the gender
     *             information.
     *
     * @AIGeneratedComment.
     */
    public String getUserGenderName() throws SystemException
    {
        String value = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "UserGender", String.valueOf(this.getGender()));
        if (value == null)
        {
            return "";
        }
        return value;
    }


    /**
     * Determines if the current subscriber is an affiliate subscriber. This method checks
     * specific attributes or states within the system to ascertain affiliate status.
     *
     * @return true if the subscriber is an affiliate, false otherwise.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Determines the type of user account. This method is essential for distinguishing
     * between different levels of access or services provided to the user.
     *
     * @return The type of user account, typically a string representing the category or
     *         level of service.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Provides the creation date of the user's account as a string. This method is useful
     * for record-keeping and tracking the age of the account.
     *
     * @return The account creation date as a string, or an empty string if the creation
     *         date is not set.
     *
     * @AIGeneratedComment.
     */
    public String getCreateDateString()
    {
        DateParserHelper dateParserHelper = DateParserHelper.getInstance();
        return dateParserHelper.getFormattedDateTime(getCreateDate());
    }


    /**
     * Acquires the name of the user's home country. This information can be used for a
     * variety of purposes, such as localization, taxation, and shipping.
     *
     * @return The name of the user's home country, or an empty string if the country name
     *         is not recorded.
     *
     * @AIGeneratedComment.
     */
    public String getCountryName()
    {
        Long sCountry = getCountry();
        if (sCountry == 0)
        {
            return "";
        }
        try
        {
            Country country = CountryServiceUtil.getCountry(sCountry);
            return country.getName();
        }
        catch (Exception e)
        {
            log.error(e);
        }
        return "";
    }


    /**
     * Gets the name of the user's home region. This method is often used for demographic
     * analysis or regional customization of services.
     *
     * @return The name of the user's home region, or an empty string if the region name
     *         is not available.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the name of the country to which items are shipped for the user. This
     * information is important for international commerce and shipping calculations.
     *
     * @return The name of the shipping country, or an empty string if the country is not
     *         specified.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Obtains the name of the shipping region for the user. This information is crucial
     * for determining shipping logistics and costs associated with the user's location.
     *
     * @return The name of the shipping region, or an empty string if the region is not
     *         defined.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the date of birth of the user as a formatted string. This method may be
     * used when the date needs to be displayed or processed in a specific string format.
     *
     * @return The date of birth as a formatted string, or null if the date of birth is
     *         not set.
     *
     * @AIGeneratedComment.
     */
    public String getDateOfBirthString()
    {
        if (super.getDateOfBirth() != null)
        {
            DateParserHelper dateParserHelper = DateParserHelper.getInstance();
            return dateParserHelper.getFormattedDateOnly(super.getDateOfBirth()).split(" ")[0];
        }
        return "";
    }


    /**
     * Checks if the current date is the birthday of the user associated with this object.
     * This method can be used to trigger birthday specific promotions or messages.
     *
     * @return true if today is the user's birthday; false otherwise.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the identifier of the parent member subscriber associated with this
     * object. This identifier is used to link members in a hierarchy or subscription
     * model.
     *
     * @return The parent member subscriber identifier, or null if not applicable.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Returns a string representation of the object which includes all the relevant
     * fields of the class. This method is typically used for logging and debugging
     * purposes, providing a comprehensive overview of the object's data.
     *
     * @return A string representation of the object.
     *
     * @AIGeneratedComment.
     */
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
        sb.append(",taxExemptionCode=");
        sb.append(getTaxExemptionCode());
        sb.append(",paymentGatewayIndex=");
        sb.append(getPaymentGatewayIndex());
        sb.append(",isAutoDebitEnabled=");
        sb.append(getIsAutoDebitEnabled());
        sb.append(",paymentGatewayCustomerId=");
        sb.append(getPaymentGatewayCustomerId());
        sb.append(",paymentGatewayTokenId=");
        sb.append(getPaymentGatewayTokenId());
        sb.append(",paymentTransactionIdentifier=");
        sb.append(getPaymentTransactionIdentifier());
        sb.append("}");
        return sb.toString();
    }
}
