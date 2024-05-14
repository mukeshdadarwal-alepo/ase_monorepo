package com.alepo.se.extension.utils;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.taglib.util.RoleBasedAccessUtility;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.announcements.kernel.model.AnnouncementsDelivery;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Address;
import com.liferay.portal.kernel.model.Contact;
import com.liferay.portal.kernel.model.Country;
import com.liferay.portal.kernel.model.EmailAddress;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.ListType;
import com.liferay.portal.kernel.model.PasswordPolicy;
import com.liferay.portal.kernel.model.Phone;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.UserGroup;
import com.liferay.portal.kernel.model.UserGroupRole;
import com.liferay.portal.kernel.model.Website;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.AddressLocalServiceUtil;
import com.liferay.portal.kernel.service.CountryServiceUtil;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.ListTypeServiceUtil;
import com.liferay.portal.kernel.service.PasswordPolicyLocalServiceUtil;
import com.liferay.portal.kernel.service.RegionServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserGroupLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.TimeZoneUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.model.impl.AddressImpl;
import com.liferay.portal.model.impl.PhoneImpl;
import com.liferay.portal.model.impl.RegionImpl;
import com.liferay.portal.model.impl.UserImpl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.liferay.portal.kernel.exception.PhoneNumberException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


public class SystemUserHelper
{

    public static Log logger = LogFactoryUtil.getLog(SystemUserHelper.class);
    /** The name literal. */
    private static final String NAME_LITERAL = "name";


    /**
     * Returns the phone number.
     * 
     * @param dataMap the data map
     * @return the phones
     */
    public static List<Phone> getPhones(Map<String, Object> dataMap)
    {
        List<Phone> phones = new ArrayList<>();
        try
        {
            Map<String, Integer> phoneTypeMap = new HashMap<>();
            List<ListType> phoneTypes = ListTypeServiceUtil.getListTypes(Contact.class.getName() + ".phone");
            for (ListType phType : phoneTypes)
            {
                phoneTypeMap.put(phType.getName(), (int) phType.getListTypeId());
            }
            Phone phoneMobiles = getPhone(dataMap, phoneTypeMap, "mobile", "mobile-phone");
            if (phoneMobiles != null)
            {
                phones.add(phoneMobiles);
            }
            Phone phoneHomes = getPhone(dataMap, phoneTypeMap, "phonehome", "personal");
            if (phoneHomes != null)
            {
                phones.add(phoneHomes);
            }
            Phone phoneWork = getPhone(dataMap, phoneTypeMap, "phonework", "business");
            if (phoneWork != null)
            {
                phones.add(phoneWork);
            }
        }
        catch (SystemException e)
        {
            logger.error(e.getMessage());
        }
        return phones;
    }


    /**
     * Returns the phone number.
     *
     * @param dataMap the data map
     * @param phoneTypeMap the phone type map
     * @param phoneNumberType the phone number type
     * @param phoneType the phone type
     * @return the phone
     */
    public static Phone getPhone(Map<String, Object> dataMap, Map<String, Integer> phoneTypeMap, String phoneNumberType, String phoneType)
    {
        Phone phone = null;
        String number = getString(dataMap, phoneNumberType);
        String extension = "0";
        try
        {
            if (!Validator.isNull(number) && !Validator.isNull(extension))
            {
                int typeId = phoneTypeMap.getOrDefault(phoneType, 0);
                boolean primary = true;
                phone = new PhoneImpl();
                phone.setNumber(number);
                phone.setExtension(extension);
                phone.setTypeId(typeId);
                phone.setPrimary(primary);
            }
        }
        catch (NullPointerException npe)
        {
            logger.debug(npe.getMessage());
        }
        catch (RuntimeException nte)
        {
            logger.debug(nte.getMessage());
        }
        return phone;
    }


    /**
     * Returns the addresses.
     * 
     * @param dataMap the data map
     * @return the addresses
     */
    public static List<Address> getAddresses(Map<String, Object> dataMap)
    {
        List<Address> addresses = new ArrayList<>();
        try
        {
            String street1 = getString(dataMap, "address1");
            String street2 = getString(dataMap, "address2");
            String city = getString(dataMap, "city");
            String zip = getString(dataMap, "zip");
            if (!Validator.isNull(street1) || !Validator.isNull(street2) || !Validator.isNull(city) || !Validator.isNull(zip))
            {
                long countryId = getContryId(getString(dataMap, "country"));
                long regionId = getRegionId(countryId, getString(dataMap, "state"));
                long typeId = ListTypeServiceUtil.getListTypes(Contact.class.getName() + ".address").stream()
                        .filter(suffix -> "Business".equalsIgnoreCase(suffix.getName())).findFirst().map(ListType::getListTypeId).orElse(0L);
                Address address = new AddressImpl();
                address.setStreet1(street1);
                address.setStreet2(street2);
                address.setCity(city);
                address.setZip(zip);
                address.setRegionId(regionId);
                address.setCountryId(countryId);
                address.setTypeId(typeId);
                address.setMailing(true);
                address.setPrimary(true);
                addresses.add(address);
            }
        }
        catch (SystemException e)
        {
            logger.error("Error getting addresses: ", e);
        }
        return addresses;
    }


    /*
     * updates the address of given user .
     * 
     * @param DelegateContext the DelegateContext
     * 
     * @param User the user
     * 
     * @returns Address the Address
     */
    private static List<Address> updateAddresses(Map<String, Object> dataMap, User user) throws AlepoCustomException, PortalException
    {
        List<Address> addressesList = new ArrayList<Address>();
        String street1 = getString(dataMap, "address1");
        String street2 = getString(dataMap, "address2");
        dataMap.put("street1", street1);
        dataMap.put("street2", street2);
        String city = getString(dataMap, "city");
        String zip = getString(dataMap, "zip");
        if (!Validator.isNull(street1) || !Validator.isNull(street2) || !Validator.isNull(city) || !Validator.isNull(zip))
        {
            Address newAddress = new AddressImpl();
            List<Address> addresses = AddressLocalServiceUtil.getAddresses(user.getCompanyId(), Contact.class.getName(), user.getContactId());
            if (addresses.size() > 0)
            {
                newAddress = addresses.get(0);
            }
            Address oldAddress = (Address) UIHelper.getObjectByType(dataMap, AddressImpl.class);
            UIHelper.copyBean(newAddress, oldAddress, dataMap.keySet().toArray(new String[]{}));
            long countryId = getContryId(getString(dataMap, "country"));
            newAddress.setCountryId(countryId == 0 ? newAddress.getCountryId() : countryId);
            newAddress.setRegionId(getRegionId(countryId, getString(dataMap, "state")));
            addressesList.add(newAddress);
        }
        return addressesList;
    }


    /**
     * Returns the country id.
     * 
     * @param countryName the country name
     * @return the contry id
     */
    public static long getContryId(String countryName)
    {
        try
        {
            Country country = CountryServiceUtil.getCountryByName(CompanyThreadLocal.getCompanyId(), countryName);
            return country.getCountryId();
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Error getting countryId: " + e.getMessage());
            return 0;
        }
        catch (NullPointerException e)
        {
            logger.warn("Country with the given name does not exist ");
            return 0;
        }
    }


    /**
     * Returns the region id.
     * 
     * @param countryId the country id
     * @param stateName the state name
     * @return the region id
     */
    public static long getRegionId(long countryId, String stateName)
    {
        try
        {
            long regionId = RegionServiceUtil.getRegions(countryId, true).stream().filter(region -> region.getName().equalsIgnoreCase(stateName))
                    .findFirst().orElse(new RegionImpl()).getRegionId();
            return regionId;
        }
        catch (SystemException | NullPointerException e)
        {
            logger.error("Error getting regionId: ", e);
            return 0;
        }
    }


    /**
     * Returns the integer.
     * 
     * @param dataMap the data map
     * @param param the param
     * @param i the i
     * @return the integer
     */
    public static int getInteger(Map<String, Object> dataMap, String param, int i)
    {
        return GetterUtil.getInteger(getMapValue(dataMap, param), i);
    }


    /**
     * Returns the integer.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the integer
     */
    public static int getInteger(Map<String, Object> dataMap, String param)
    {
        return GetterUtil.getInteger(getMapValue(dataMap, param));
    }


    /**
     * Returns the string.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the string
     */
    public static String getString(Map<String, Object> dataMap, String param)
    {
        return getString(dataMap, param, StringPool.BLANK);
    }


    /**
     * Returns the string.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the string
     */
    public static String getString(Map<String, Object> dataMap, String param, String defaultValue)
    {
        return GetterUtil.getString(dataMap.getOrDefault(param, defaultValue));
    }


    /**
     * Returns the long array.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the long array
     */
    protected static long[] getLongArray(Map<String, Object> dataMap, String param)
    {
        return StringUtil.split(GetterUtil.getString(getMapValue(dataMap, param)), 0L);
    }


    /**
     * Returns the boolean.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the boolean
     */
    public static boolean getBoolean(Map<String, Object> dataMap, String param)
    {
        return GetterUtil.getBoolean(getMapValue(dataMap, param));
    }


    /**
     * Returns the map value.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the map value
     */
    public static String getMapValue(Map<String, Object> dataMap, String param)
    {
        if (dataMap.containsKey(param))
        {
            return String.valueOf(dataMap.get(param));
        }
        return StringPool.BLANK;
    }


    /**
     * Returns the map value.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the map value
     */
    public static String getMapValue(Map<String, Object> dataMap, String param, String defaultValue)
    {
        if (dataMap.containsKey(param))
        {
            return String.valueOf(dataMap.get(param));
        }
        return defaultValue;
    }


    /**
     * this method is used to get systemUserextended based on email,screenName or
     * deviceToken
     * 
     * @param DelegateContext
     * @return SystemUserExtended
     */
    public static SystemUserExtended getSystemUser(DelegateContext ctx)
    {
        try
        {
            long companyId = CompanyThreadLocal.getCompanyId();
            User user = null;
            if (ctx.containsKey("email"))
            {
                user = UserLocalServiceUtil.getUserByEmailAddress(companyId, ctx.getStringValue("email"));
            }
            else if (ctx.containsKey("systemUserId"))
            {
                user = UserLocalServiceUtil.getUserByScreenName(companyId, ctx.getStringValue("systemUserId"));
            }
            if (user != null)
            {
                return SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
            }
            else if (ctx.containsKey("deviceToken"))
            {
                return SystemUserExtendedLocalServiceUtil.getSystemUserExtendedByDeviceToken(ctx.getStringValue("deviceToken"));
            }
            else if (ctx.containsKey("mobileNumber"))
            {
                return SystemUserExtendedLocalServiceUtil.getSystemUserExtendedByMobileNumber(Long.parseLong(ctx.getStringValue("mobileNumber")));
            }
        }
        catch (PortalException e)
        {
            logger.warn("Unable to fetch SystemUserExtended: ", e);
        }
        return null;
    }


    /*
     * creates an array of roleIds from roles given in the context.
     * 
     * @param DelegateContext the DelegateContext
     * 
     * 
     * @returns long[] the array of role ids
     */
    public static long[] getAlepoRolesLongArray(Map<String, Object> dataMap, String param)
    {
        long[] roleIds = {};
        String roleNames = GetterUtil.get(getMapValue(dataMap, param), StringPool.BLANK);
        if (StringUtils.isNotEmpty(roleNames))
        {
            RoleBasedAccessUtility rbaInstance = RoleBasedAccessUtility.getInstance();
            Map<String, Long> affiliateTypeRoles_ = rbaInstance.getSystemRoles();
            String roleArr[] = roleNames.split(StringPool.COMMA, -1);
            String longArrString = StringPool.BLANK;
            for (String role : roleArr)
            {
                if (affiliateTypeRoles_.containsKey(role))
                {
                    longArrString = longArrString + StringPool.COMMA + affiliateTypeRoles_.get(role);
                }
            }
            logger.info("getRolesLongArray:" + longArrString);
            roleIds = StringUtils.isEmpty(longArrString)
                    ? new long[]{}
                    : GetterUtil.getLongValues(longArrString.replaceFirst(StringPool.COMMA, StringPool.BLANK).split(StringPool.COMMA, -1));
        }
        return roleIds;
    }


    /**
     * Returns the communities ids.
     * 
     * @param dataMap the data map
     * @param param the param
     * @param companyId the company id
     * @return the communities ids
     */
    private static long[] getCommunitiesIds(Map<String, Object> dataMap, String param, long companyId)
    {
        long[] communitiesIds = {};
        try
        {
            String groupName = GetterUtil.getString(getMapValue(dataMap, param), StringPool.BLANK);
            if (StringUtils.isNotBlank(groupName))
            {
                DynamicQuery query = GroupLocalServiceUtil.dynamicQuery();
                query.add(RestrictionsFactoryUtil.eq(NAME_LITERAL, groupName));
                List<Object> groups = GroupLocalServiceUtil.dynamicQuery(query);
                if (groups != null && groups.size() > 0)
                {
                    return new long[]{((Group) groups.get(0)).getGroupId()};
                }
            }
            // check for admin community....
            groupName = "admin";
            DynamicQuery query = GroupLocalServiceUtil.dynamicQuery();
            query.add(RestrictionsFactoryUtil.eq(NAME_LITERAL, groupName));
            List<Object> groups = GroupLocalServiceUtil.dynamicQuery(query);
            if (groups != null && groups.size() > 0)
            {
                return new long[]{((Group) groups.get(0)).getGroupId()};
            }
            // get all communities and return first
            LinkedHashMap<String, Object> groupParams = new LinkedHashMap<>();
            List<Group> allGroups = GroupLocalServiceUtil.search(companyId, null, null, groupParams, 0, 1000, null);
            for (Group group : allGroups)
            {
                if (!group.getName().equalsIgnoreCase("Guest"))
                {
                    long[] groupId = {group.getGroupId()};
                    return groupId;
                }
            }
        }
        catch (SystemException e)
        {
            logger.error(e.getMessage());
            logger.debug(e);
        }
        return communitiesIds;
    }


    /**
     * Returns the user group ids.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the user group ids
     */
    private static long[] getUserGroupIds(Map<String, Object> dataMap, String param)
    {
        long[] userGroupIds = {};
        String deptNames = GetterUtil.get(getMapValue(dataMap, param), StringPool.BLANK);
        if (StringUtils.isNotEmpty(deptNames))
        {
            String[] deptNamesArray = deptNames.split(",");
            List<String> deptIdList = new ArrayList<String>();
            if (deptNamesArray != null)
            {
                for (String deptName : deptNamesArray)
                {
                    try
                    {
                        DynamicQuery query = UserGroupLocalServiceUtil.dynamicQuery();
                        query.add(RestrictionsFactoryUtil.eq(NAME_LITERAL, deptName));
                        List<Object> depts = UserGroupLocalServiceUtil.dynamicQuery(query);
                        if (depts != null && depts.size() > 0)
                        {
                            deptIdList.add(String.valueOf(((UserGroup) depts.get(0)).getUserGroupId()));
                        }
                    }
                    catch (SystemException ex)
                    {
                        logger.error(ex.getMessage());
                        logger.trace(ex);
                    }
                }
                return StringUtil.split(StringUtils.join(deptIdList, ","), 0L);
            }
        }
        return userGroupIds;
    }


    /**
     * Returns the password policy ids.
     * 
     * @param dataMap the data map
     * @param param the param
     * @param companyId the company id
     * @return the passwor policy ids
     */
    private static long getPassworPolicyIds(Map<String, Object> dataMap, String param, long companyId)
    {
        try
        {
            String passwordPolicyName = GetterUtil.getString(getMapValue(dataMap, param), StringPool.BLANK);
            if (StringUtils.isNotBlank(passwordPolicyName))
            {
                DynamicQuery query = PasswordPolicyLocalServiceUtil.dynamicQuery();
                query.add(RestrictionsFactoryUtil.eq(NAME_LITERAL, passwordPolicyName));
                List<Object> passwordPolicies = PasswordPolicyLocalServiceUtil.dynamicQuery(query);
                if (passwordPolicies != null && passwordPolicies.size() > 0)
                {
                    return ((PasswordPolicy) passwordPolicies.get(0)).getPasswordPolicyId();
                }
            }
            else
            {
                return PasswordPolicyLocalServiceUtil.getDefaultPasswordPolicy(companyId).getPasswordPolicyId();
            }
        }
        catch (SystemException e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
        }
        catch (PortalException e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
        }
        return 0;
    }


    public static User addUser(Map<String, Object> dataMap, long creatorUser, long companyId, boolean userActiveFlag)
            throws PortalException, AlepoCustomException
    {
        logger.debug("addUser(");
        boolean sendEmail = true;
        boolean autoScreenName = false;
        boolean male = true;
        //
        String password1 = getString(dataMap, "password", "password");
        String password2 = password1;
        String screenName = getString(dataMap, "screenName");
        String emailAddress = getString(dataMap, "email");
        String languageId = getString(dataMap, "language");
        String timeZoneId = TimeZoneUtil.getDefault().getID();
        String firstName = getString(dataMap, "firstName");
        String middleName = getString(dataMap, "middleName");
        String lastName = getString(dataMap, "lastName");
        int prefixId = getInteger(dataMap, "prefixId");
        int suffixId = getInteger(dataMap, "suffixId");
        int birthdayMonth = getInteger(dataMap, "birthdayMonth", 01);
        int birthdayDay = getInteger(dataMap, "birthdayDay", 01);
        int birthdayYear = getInteger(dataMap, "birthdayYear", 1970);
        String jobTitle = getString(dataMap, "jobTitle");
        long passwordPolicy = getPassworPolicyIds(dataMap, "passwordPolicy", companyId);
        long groupIds[] = getCommunitiesIds(dataMap, "communities", companyId);
        long[] roleIds = getAlepoRolesLongArray(dataMap, "rolename");
        if (roleIds == null || roleIds.length == 0)
        {
            throw new AlepoCustomException("", LiferayExtensionErrorKeys.ADD_AGENT_FAILED, "The role is missing in the record");
        }
        long[] organizationIds = getLongArray(dataMap, "organizationsSearchContainerPrimaryKeys");
        long[] userGroupIds = getUserGroupIds(dataMap, "department");
        String openId = getString(dataMap, "openId");
        String source = getSourceString(dataMap, "source");
        List<Address> addresses = getAddresses(dataMap);
        List<EmailAddress> emailAddresses = new ArrayList<EmailAddress>();
        List<Phone> phones = getPhones(dataMap);
        for (Phone phone : phones)
        {
            String number = phone.getNumber();
            if (!isValidPhoneNumber(number))
            {
                throw new AlepoCustomException("", LiferayExtensionErrorKeys.KEY_VALIDATE_PHONE_NUMBER, "Please enter a valid phone number.");
            }
        }
        List<Website> websites = new ArrayList<Website>();
        List<AnnouncementsDelivery> announcementsDeliveries = new ArrayList<AnnouncementsDelivery>();
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        // Add user
        SystemUserExtended extendedUser = null;
        try
        {
            extendedUser = (SystemUserExtended) UIHelper.getObject(dataMap, UIHelper.returnEntityIMPL(SystemUserExtended.class));
            logger.debug("extendedUser  : " + extendedUser);
        }
        catch (ClassNotFoundException e)
        {
        }
        User user = null;
        logger.debug("serviceContext : " + serviceContext);
        if (serviceContext != null)
        {
            user = SystemUserExtendedLocalServiceUtil.addUser(creatorUser, companyId, false, password1, password2, autoScreenName, screenName,
                    emailAddress, openId, LocaleUtil.getDefault(), languageId, timeZoneId, firstName, middleName, lastName, prefixId, suffixId, male,
                    birthdayMonth, birthdayDay, birthdayYear, jobTitle, groupIds, organizationIds, roleIds, userGroupIds, sendEmail, addresses,
                    emailAddresses, phones, websites, announcementsDeliveries, serviceContext, passwordPolicy, extendedUser);
            try
            {
                user.getExpandoBridge().setAttribute("source", source);
            }
            catch (RuntimeException e)
            {
                logger.warn("Failed to set customfield " + e.getMessage());
            }
        }
        else
        {
            user = UserLocalServiceUtil.addUser(creatorUser, companyId, false, password1, password2, autoScreenName, screenName, emailAddress,
                    Locale.getDefault(), firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear,
                    jobTitle, groupIds, organizationIds, roleIds, userGroupIds, sendEmail, null);
            extendedUser.setUserId(user.getUserId());
            SystemUserExtendedLocalServiceUtil.updateSystemUserExtended(extendedUser);
        }
        int status = userActiveFlag ? 0 : 5;
        user.setStatus(status);
        UserLocalServiceUtil.updateUser(user);
        return UserLocalServiceUtil.updateAgreedToTermsOfUse(user.getUserId(), true);
    }


    private static String getSourceString(Map<String, Object> dataMap, String param)
    {
        return GetterUtil.getString(getMapValue(dataMap, param), StringPoolExt.SOURCE_ADMIN);
    }


    public static void updateSystemUser(Map<String, Object> dataMap, long companyId) throws PortalException, AlepoCustomException
    {
        try
        {
            String screenName = getString(dataMap, "screenName");
            String smsSn = getString(dataMap, "smsSn");
            String aimSn = getString(dataMap, "aimSn");
            String facebookSn = getString(dataMap, "facebookSn");
            String icqSn = getString(dataMap, "icqSn");
            String jabberSn = getString(dataMap, "jabberSn");
            String msnSn = getString(dataMap, "msnSn");
            String mySpaceSn = getString(dataMap, "mySpaceSn");
            String skypeSn = getString(dataMap, "skypeSn");
            String twitterSn = getString(dataMap, "twitterSn");
            String ymSn = getString(dataMap, "ymSn");
            String reminderQueryQuestion = getString(dataMap, "reminderQueryQuestion");
            String reminderQueryAnswer = getString(dataMap, "reminderQueryAnswer");
            int prefixId = getInteger(dataMap, "prefixId", 0);
            int suffixId = getInteger(dataMap, "suffixId", 0);
            List<UserGroupRole> userGroupRoles = new ArrayList<UserGroupRole>();
            List<Website> websites = new ArrayList<Website>();
            List<AnnouncementsDelivery> announcementsDeliveries = new ArrayList<AnnouncementsDelivery>();
            List<EmailAddress> emailAddresses = new ArrayList<EmailAddress>();
            ServiceContext serviceContext = new ServiceContext();
            int birthdayMonth = getInteger(dataMap, "birthdayMonth", 01);
            int birthdayDay = getInteger(dataMap, "birthdayDay", 01);
            int birthdayYear = getInteger(dataMap, "birthdayYear", 1970);
            User actualUser = UserLocalServiceUtil.getUserByScreenName(companyId, screenName);
            User user = (User) UIHelper.getObjectByType(dataMap, UserImpl.class);
            UIHelper.copyBean(actualUser, user, dataMap.keySet().toArray(new String[]{}));
            user = actualUser;
            List<Address> addresses = updateAddresses(dataMap, user);
            List<Phone> phones = getPhones(dataMap);
            for (Phone phone : phones)
            {
                String number = phone.getNumber();
                if (!isValidPhoneNumber(number))
                {
                    throw new AlepoCustomException("", LiferayExtensionErrorKeys.KEY_VALIDATE_PHONE_NUMBER, "Please enter a valid phone number.");
                }
            }
            SystemUserExtended extendedUserActual = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
            long[] roleIds = getAlepoRolesLongArray(dataMap, "rolename");
            SystemUserExtended extendedUser = (SystemUserExtended) UIHelper.getObjectByType(dataMap,
                    UIHelper.returnEntityIMPL(SystemUserExtended.class));
            UIHelper.copyBean(extendedUserActual, extendedUser, dataMap.keySet().toArray(new String[]{}));
            if (roleIds.length < 1)
            {
                roleIds = user.getRoleIds();
            }
            user = SystemUserExtendedLocalServiceUtil.updateUser(user.getUserId(), user.getPassword(), StringPool.BLANK, StringPool.BLANK, false,
                    reminderQueryQuestion, reminderQueryAnswer, user.getScreenName(), user.getEmailAddress(), user.getOpenId(), user.getLanguageId(),
                    user.getTimeZoneId(), user.getGreeting(), user.getComments(), user.getFirstName(), user.getMiddleName(), user.getLastName(),
                    prefixId, suffixId, user.getMale(), birthdayMonth, birthdayDay, birthdayYear, smsSn, aimSn, facebookSn, icqSn, jabberSn, msnSn,
                    mySpaceSn, skypeSn, twitterSn, ymSn, user.getJobTitle(), user.getGroupIds(), user.getOrganizationIds(), roleIds, userGroupRoles,
                    user.getUserGroupIds(), addresses, emailAddresses, phones, websites, announcementsDeliveries, serviceContext,
                    user.getPasswordPolicy().getPrimaryKey(), extendedUserActual);
            logger.info("Updated System User: " + user);
            boolean userLockoutFlag = GetterUtil.getBoolean((String) dataMap.get("userLockout"), user.getLockout());
            boolean userActiveFlag = GetterUtil.getBoolean((String) dataMap.get("userActive"), (user.getStatus() == 0 ? true : false));
            int status = userActiveFlag ? 0 : 5;
            user.setStatus(status);
            UserLocalServiceUtil.updateLockout(user, userLockoutFlag);
            UserLocalServiceUtil.updateUser(user);
            UserLocalServiceUtil.updateAgreedToTermsOfUse(user.getUserId(), true);
        }
        catch (ClassNotFoundException e)
        {
            throw new AlepoCustomException("updateSystemUser", LiferayExtensionErrorKeys.KEY_FAILED, "Invalid entity");
        }
    }


    public static boolean isValidPhoneNumber(String number)
    {
        String regex = "[0-9]+";
        return number.matches(regex);
    }
}
