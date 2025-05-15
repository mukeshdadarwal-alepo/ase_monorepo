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
import com.liferay.portal.kernel.model.Company;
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
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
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


/**
 * The SystemUserHelper class, provides utility methods to assist in managing system user
 * data.
 *
 * This class contains static methods to parse and construct user-related objects such as
 * addresses and phone numbers from a data map. It serves as a helper to extract and
 * organize user data that is typically stored in a map structure, simplifying the access
 * and manipulation of this data in the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SystemUserHelper
{

    public static Log logger = LogFactoryUtil.getLog(SystemUserHelper.class);
    private static final String NAME_LITERAL = "name";


    /**
     * Extracts a list of Phone objects from the provided data map. This method parses the
     * data map which contains user-related information and constructs a list of Phone
     * objects. It is typically used to extract all user phone details from a data
     * structure that stores information in a key-value pair format.
     *
     * @param dataMap A map containing user information with keys representing data
     *            fields.
     * @return A list of Phone objects constructed from the data provided in the map.
     *
     * @AIGeneratedComment.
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
     * Constructs a Phone object from the provided data maps and type filters. This method
     * utilizes the data map with user information and a phone type map to create a Phone
     * object that matches the specified phone number and type criteria. It is used to
     * filter and retrieve specific phone information from a complex data structure.
     *
     * @param dataMap A map containing user information with keys representing data
     *            fields.
     * @param phoneTypeMap A map with phone type strings mapping to their respective
     *            integer codes.
     * @param phoneNumberType A string representing the type of phone number to retrieve.
     * @param phoneType A string representing the specific phone type to construct.
     * @return The constructed Phone object, or null if the criteria are not met.
     *
     * @AIGeneratedComment.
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
     * Retrieves a list of Address objects from the provided data map. This method parses
     * the data map which contains user-related information and constructs a list of
     * Address objects. It is typically used to extract user address details from a data
     * structure that stores information in a key-value pair format.
     *
     * @param dataMap A map containing user information with keys representing data
     *            fields.
     * @return A list of Address objects constructed from the data provided in the map.
     *
     * @AIGeneratedComment.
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


    /**
     * Updates the address information for a user based on the data provided in a map.
     * This method processes the data map to extract address-related information and
     * applies the updates to the user's address list. It handles the validation of the
     * data and ensures that the user's address information is consistent with the
     * updates. If an error occurs during the update process, an exception is thrown.
     *
     * @param dataMap The map containing address update information.
     * @param user The user whose addresses are to be updated.
     * @return A list of updated Address objects for the user.
     * @throws AlepoCustomException If an update fails due to custom business logic
     *             constraints.
     * @throws PortalException If an update fails due to system-level constraints.
     *
     * @AIGeneratedComment.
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
     * Retrieves the country identifier based on the provided country name. This method is
     * used to convert a human-readable country name to its corresponding unique
     * identifier used within the system. If the country name is not recognized, a default
     * value of 0 is returned.
     *
     * @param countryName The name of the country whose identifier is to be retrieved.
     * @return The country identifier corresponding to the given country name, or 0 if the
     *         country is not recognized.
     *
     * @AIGeneratedComment.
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
     * Determines the unique identifier for a region based on the provided country
     * identifier and state name. This method is typically used to map human-readable
     * state names to their corresponding region IDs within the context of a specific
     * country. If the state name does not correspond to a valid region within the
     * country, a default value of 0 is returned.
     *
     * @param countryId The identifier of the country.
     * @param stateName The name of the state whose region ID is to be determined.
     * @return The region ID corresponding to the state within the specified country, or 0
     *         if the state is not found.
     *
     * @AIGeneratedComment.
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
     * Retrieves the integer value associated with the specified key in the data map,
     * returning a specified default value if the key is not found. This method provides a
     * way to specify a default return value if the key is absent or if the associated
     * value cannot be converted to an integer.
     *
     * @param dataMap The map containing the data.
     * @param param The key whose associated integer value is to be returned.
     * @param i The default value to return if the key is not found or the value cannot be
     *            converted to an integer.
     * @return The integer value corresponding to the specified key, or the default value
     *         'i' if the key is not found or the value cannot be converted.
     *
     * @AIGeneratedComment.
     */
    public static int getInteger(Map<String, Object> dataMap, String param, int i)
    {
        return GetterUtil.getInteger(getMapValue(dataMap, param), i);
    }


    /**
     * Extracts an integer value from the provided data map associated with the given key
     * (param). If the key does not exist or the value cannot be converted to an integer,
     * 0 is returned. This method is used to safely retrieve integer values without
     * risking exceptions due to non-existent keys or incompatible value types.
     *
     * @param dataMap The map containing the data.
     * @param param The key whose associated integer value is to be returned.
     * @return The integer value corresponding to the specified key, or 0 if the key is
     *         not found or the value cannot be converted to an integer.
     *
     * @AIGeneratedComment.
     */
    public static int getInteger(Map<String, Object> dataMap, String param)
    {
        return GetterUtil.getInteger(getMapValue(dataMap, param));
    }


    /**
     * Retrieves the string value associated with the specified key in the data map. If
     * the key is not found or the associated value is not a string, null is returned.
     * This method is similar to getMapValue but does not attempt any conversion and
     * returns null for non-string values.
     *
     * @param dataMap The map containing the data.
     * @param param The key whose associated string value is to be returned.
     * @return The string value corresponding to the specified key, or null if the key is
     *         not found or the value is not a string.
     *
     * @AIGeneratedComment.
     */
    public static String getString(Map<String, Object> dataMap, String param)
    {
        return getString(dataMap, param, StringPool.BLANK);
    }


    /**
     * Retrieves the string value associated with the specified key in the data map,
     * returning a default value if the key is not found. This method provides a way to
     * specify a default return value if the key is absent or if the associated value is
     * not a string.
     *
     * @param dataMap The map containing the data.
     * @param param The key whose associated string value is to be returned.
     * @param defaultValue The default value to return if the key is not found or the
     *            value is not a string.
     * @return The string value corresponding to the specified key, or the defaultValue if
     *         the key is not found or the value is not a string.
     *
     * @AIGeneratedComment.
     */
    public static String getString(Map<String, Object> dataMap, String param, String defaultValue)
    {
        return GetterUtil.getString(dataMap.getOrDefault(param, defaultValue));
    }


    /**
     * Retrieves an array of long values from the provided data map associated with the
     * given key (param). If the key does not exist or the associated value cannot be
     * converted to a long array, null is returned.
     *
     * @param dataMap The map containing the data.
     * @param param The key whose associated array of long values is to be returned.
     * @return The array of long values corresponding to the specified key, or null if the
     *         key is not found or the value cannot be converted.
     *
     * @AIGeneratedComment.
     */
    protected static long[] getLongArray(Map<String, Object> dataMap, String param)
    {
        return StringUtil.split(GetterUtil.getString(getMapValue(dataMap, param)), 0L);
    }


    /**
     * Extracts a boolean value from the provided data map associated with the given key
     * (param). If the key does not exist or the value cannot be converted to a boolean,
     * false is returned.
     *
     * @param dataMap The map containing the data.
     * @param param The key whose associated boolean value is to be returned.
     * @return The boolean value corresponding to the specified key, or false if the key
     *         is not found or cannot be converted to boolean.
     *
     * @AIGeneratedComment.
     */
    public static boolean getBoolean(Map<String, Object> dataMap, String param)
    {
        return GetterUtil.getBoolean(getMapValue(dataMap, param));
    }


    /**
     * Retrieves the string representation of the object from the provided data map
     * associated with the given key (param). If the key does not exist or the associated
     * value is not a string, null is returned.
     *
     * @param dataMap The map containing the data.
     * @param param The key whose associated value is to be returned.
     * @return The string representation of the object corresponding to the specified key,
     *         or null if the key is not found or the value is not a string.
     *
     * @AIGeneratedComment.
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
     * Retrieves the value associated with a given parameter from the data map, returning
     * a default value if not found. This method provides a safe way to access map
     * entries, avoiding null pointer exceptions by supplying a default value when the key
     * is absent.
     *
     * @param dataMap The map from which to retrieve the value.
     * @param param The key whose associated value is to be returned.
     * @param defaultValue The default value to return if the key is not found in the map.
     * @return The value associated with the key, or the default value if the key is not
     *         present.
     *
     * @AIGeneratedComment.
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
     * Retrieves the extended system user details from the delegate context. This method
     * is typically used to obtain user-related information such as roles, permissions,
     * and personal details within the context of a system operation.
     *
     * @param ctx The delegate context containing the system user's information.
     * @return The SystemUserExtended object with detailed user information.
     *
     * @AIGeneratedComment.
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


    /**
     * Converts a list of role identifiers from the data map into an array of longs. This
     * method facilitates the handling of role IDs when managing user permissions and
     * roles within the Alepo system.
     *
     * @param dataMap The map containing role identifier data.
     * @param param The parameter name used to extract the role identifiers.
     * @return An array of long values representing role IDs, or an empty array if the
     *         parameter is not found.
     *
     * @AIGeneratedComment.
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
     * Retrieves community IDs associated with a specific parameter from the data map.
     * This method is used for associating users with communities within a company based
     * on the community identifiers provided.
     *
     * @param dataMap The map containing the community ID data.
     * @param param The parameter name for the community IDs.
     * @param companyId The company ID for which the community IDs are to be retrieved.
     * @return An array of community IDs, or an empty array if no IDs are associated with
     *         the parameter.
     *
     * @AIGeneratedComment.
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
     * Extracts an array of user group IDs from the data map using the specified
     * parameter. This method is typically used to assign users to one or more groups
     * based on group identifiers stored in the data map.
     *
     * @param dataMap The map containing the user group information.
     * @param param The parameter name used to retrieve the group IDs.
     * @return An array of user group IDs, or an empty array if the parameter is not
     *         found.
     *
     * @AIGeneratedComment.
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
     * Retrieves the password policy IDs from the provided data map based on the specified
     * parameter name. This method is used internally to enforce password policies for
     * users within a company.
     *
     * @param dataMap The map containing the password policy information.
     * @param param The parameter name used to look up the policy IDs.
     * @param companyId The ID of the company for which the policy IDs are applicable.
     * @return The password policy ID associated with the parameter and company, or 0 if
     *         not found.
     *
     * @AIGeneratedComment.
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


    /**
     * Creates and adds a new user to the system using the provided data map and other
     * parameters. The method assigns the user to a company, sets the creator of the user,
     * and specifies if the user should be active upon creation. It is essential for
     * setting up new accounts within the system.
     *
     * @param dataMap A map containing user attributes like name, email, etc., to be used
     *            for creating the user.
     * @param creatorUser The user ID of the person creating the new user.
     * @param companyId The company ID to which the new user will be associated.
     * @param userActiveFlag A flag indicating whether the user should be active.
     * @return The newly created User object.
     *
     * @AIGeneratedComment.
     */
    public static User addUser(Map<String, Object> dataMap, long creatorUser, long companyId, boolean userActiveFlag)
            throws PortalException, AlepoCustomException
    {
        logger.debug("addUser(");
        Company company = CompanyLocalServiceUtil.getCompany(companyId);
        boolean sendEmail = true;
        boolean autoScreenName = false;
        boolean male = true;
        String password1 = getString(dataMap, "password", "password");
        String password2 = password1;
        String screenName = getString(dataMap, "screenName");
        String emailAddress = getString(dataMap, "email").contains("@")
                ? getString(dataMap, "email").substring(0, getString(dataMap, "email").indexOf('@') + 1) + company.getMx()
                : getString(dataMap, "email");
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
            serviceContext = new ServiceContext();
            SystemUserExtendedLocalServiceUtil.updatePhones(user.getUserId(), Contact.class.getName(), user.getContactId(), phones, serviceContext);
        }
        int status = userActiveFlag ? 0 : 5;
        user.setStatus(status);
        UserLocalServiceUtil.updateUser(user);
        return UserLocalServiceUtil.updateAgreedToTermsOfUse(user.getUserId(), true);
    }


    /**
     * Retrieves the string value for a given parameter from the provided data map. This
     * method is typically used for extracting configuration or source information from a
     * map where the keys represent parameter names.
     *
     * @param dataMap The map containing the data to retrieve the string from.
     * @param param The parameter name whose value is to be retrieved.
     * @return The string value associated with the parameter, or null if not found.
     *
     * @AIGeneratedComment.
     */
    private static String getSourceString(Map<String, Object> dataMap, String param)
    {
        return GetterUtil.getString(getMapValue(dataMap, param), StringPoolExt.SOURCE_ADMIN);
    }


    /**
     * Updates system user information based on the provided data map and company
     * identifier. This method may change user details such as email, name, roles, etc. It
     * ensures that all necessary user attributes are updated atomically to maintain data
     * integrity.
     *
     * @param dataMap A map containing user attributes and their corresponding values to
     *            be updated.
     * @param companyId The unique identifier of the company to which the user belongs.
     * @throws PortalException If there is an issue with the portal's data handling.
     * @throws AlepoCustomException If there is a custom exception defined by Alepo
     *             systems.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Determines if the provided phone number string is valid based on specific criteria.
     * The criteria for validation can include checks for format, length, and possibly
     * country code. This method is commonly used in forms where phone numbers are
     * required.
     *
     * @param number The phone number string to validate.
     * @return true if the phone number is valid, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public static boolean isValidPhoneNumber(String number)
    {
        String regex = "[0-9]+";
        return number.matches(regex);
    }
}
