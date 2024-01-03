package com.alepo.se.crm.reseller.processor;

import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.taglib.util.RoleBasedAccessUtility;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Address;
import com.liferay.portal.kernel.model.Contact;
import com.liferay.portal.kernel.model.Country;
import com.liferay.portal.kernel.model.ListType;
import com.liferay.portal.kernel.model.Phone;
import com.liferay.portal.kernel.model.Region;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.AddressLocalServiceUtil;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.CountryServiceUtil;
import com.liferay.portal.kernel.service.ListTypeServiceUtil;
import com.liferay.portal.kernel.service.RegionServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.model.impl.AddressImpl;
import com.liferay.portal.model.impl.ListTypeImpl;
import com.liferay.portal.model.impl.PhoneImpl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


public class SystemUserHelper
{

    private static Log _logger = LogFactoryUtil.getLog(SystemUserHelper.class);


    /*
     * creates the list of phones .
     * 
     * @param DelegateContext the DelegateContext
     * 
     * @returns List<Phone> the List<Phone>
     */
    protected static List<Phone> getPhones(DelegateContext ctx) throws SystemException
    {
        Map<String, Integer> phoneTypeMap = new HashMap<String, Integer>();
        List<ListType> phoneTypes = ListTypeServiceUtil.getListTypes("com.liferay.portal.kernel.model.Contact.phone");
        //Constant PHONE is removed from com.liferay.portal.model.impl.ListTypeImpl so direct value has been used here.
        //List<ListType> phoneTypes = ListTypeServiceUtil.getListTypes(Contact.class.getName() + ListTypeImpl.PHONE);
        
        for (ListType phType : phoneTypes)
        {
            phoneTypeMap.put(phType.getName(), (int) phType.getListTypeId());
        }
        List<Phone> phones = new ArrayList<Phone>();
        if (ctx.containsKey("userMobile"))
        {
            phones.add(createPhone(phoneTypeMap.get("Mobile"), ctx.getValue("userMobile", "").toString()));
        }
        if (ctx.containsKey("homeMobile"))
        {
            phones.add(createPhone(phoneTypeMap.get("Personal"), ctx.getValue("homeMobile", "").toString()));
        }
        if (ctx.containsKey("businessMobile"))
        {
            phones.add(createPhone(phoneTypeMap.get("Business"), ctx.getValue("businessMobile", "").toString()));
        }
        return phones;
    }


    protected static Phone createPhone(Integer typeId, String Number)
    {
        Phone phone = new PhoneImpl();
        phone.setPhoneId(0);
        phone.setNumber(Number);
        phone.setExtension("0");
        phone.setTypeId(typeId);
        phone.setPrimary(false);
        return phone;
    }


    /*
     * creates the list of Addresses .
     * 
     * @param DelegateContext the DelegateContext
     * 
     * @returns List<Address> the List<Address>
     */
    protected static List<Address> getAddresses(DelegateContext ctx) throws PortalException, SystemException
    {
        List<Address> address = new ArrayList<Address>();
        address.add(createAddresses(ctx));
        return address;
    }


    protected static Address createAddresses(DelegateContext ctx) throws PortalException, SystemException
    {
    	Address address = new AddressImpl();
        //List<ListType> addressTypes = ListTypeServiceUtil.getListTypes(Contact.class.getName() + ListTypeImpl.ADDRESS);
    	//Constant ADDRESS is removed from com.liferay.portal.model.impl.ListTypeImpl so direct value has been used here.
        List<ListType> addressTypes = ListTypeServiceUtil.getListTypes("com.liferay.portal.kernel.model.Contact.address");
        for (ListType suffix : addressTypes)
        {
            if (suffix.getName().equalsIgnoreCase("Business"))
            {
                address.setTypeId(suffix.getListTypeId());
            }
        }
        address.setAddressId(0);
        address.setStreet1(ctx.getValue("address1", "").toString());
        address.setStreet2(ctx.getValue("address2", "").toString());
        address.setStreet3("");
        address.setCity(ctx.getValue("city", "").toString());
        address.setZip(ctx.getValue("zip", "").toString());
        address.setRegionId(0);
        address.setCountryId(0);
        address.setMailing(true);
        address.setPrimary(true);
        if (ctx.containsKey("country"))
        {
            String countryName = ctx.getStringValue("country");
            Country country = CountryServiceUtil.getCountryByName(countryName);
            address.setCountryId(country.getCountryId());
            if (ctx.containsKey("state"))
            {
                String stateName = ctx.getStringValue("state");
                List<Region> regions = RegionServiceUtil.getRegions(country.getCountryId(), true);
                for (Region region : regions)
                {
                    if (region.getName().equalsIgnoreCase(stateName))
                    {
                        address.setRegionId(region.getRegionId());
                        break;
                    }
                }
            }
        }
        return address;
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
    protected static Address updateAddresses(DelegateContext ctx, User user) throws Exception
    {
        Address newAddress = new AddressImpl();
        List<Address> addresses = AddressLocalServiceUtil.getAddresses(user.getCompanyId(), Contact.class.getName(), user.getContactId());
        if (addresses.size() > 0)
        {
            newAddress = addresses.get(0);
        }
        Address oldAddress = (Address) UIHelper.getObjectByType(ctx.getKeyparamMap(), AddressImpl.class);
        UIHelper.copyBean(newAddress, oldAddress, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
        if (ctx.containsKey("country"))
        {
            String countryName = ctx.getStringValue("country");
            Country country = CountryServiceUtil.getCountryByName(countryName);
            newAddress.setCountryId(country.getCountryId());
            if (ctx.containsKey("state"))
            {
                String stateName = ctx.getStringValue("state");
                List<Region> regions = RegionServiceUtil.getRegions(country.getCountryId(), true);
                for (Region region : regions)
                {
                    if (region.getName().equalsIgnoreCase(stateName))
                    {
                        newAddress.setRegionId(region.getRegionId());
                        break;
                    }
                }
            }
        }
        return newAddress;
    }


    /*
     * creates an array of roleIds from roles given in the context.
     * 
     * @param DelegateContext the DelegateContext
     * 
     * 
     * @returns long[] the array of role ids
     */
    protected static long[] getRolesLongArray(DelegateContext ctx) throws Exception
    {
        RoleBasedAccessUtility rbaInstance = RoleBasedAccessUtility.getInstance();
        Map<String, Long> affiliateTypeRoles_ = rbaInstance.getSystemRoles();
        String roles = ctx.getStringValue("role");
        String roleArr[] = roles.split(",", -1);
        String longArrString = StringPool.BLANK;
        for (String role : roleArr)
        {
            if (affiliateTypeRoles_.containsKey(role))
            {
                longArrString = longArrString + "," + affiliateTypeRoles_.get(role);
            }
        }
        if (StringUtils.isEmpty(longArrString))
        {
            return new long[]{};
        }
        _logger.info("getRolesLongArray:" + longArrString);
        return GetterUtil.getLongValues(longArrString.replaceFirst(",", "").split(",", -1));
    }


    /**
     * Processes the change password .
     * 
     * @param ctx the DelegateContext
     * @param user the User
     * @throws Exception the exception
     */
    protected static void processChangePassword(DelegateContext ctx, User user) throws Exception
    {
        String password = ctx.getValue("password", "").toString();
        String confirmPassword = password;
        User user1 = user;
        boolean passwordReset = GetterUtil.getBoolean((String) ctx.getValue("passwordReset"));
        user1 = UserLocalServiceUtil.updatePassword(user1.getUserId(), password, confirmPassword, passwordReset);
        //TODO: resolve after liferay module migration 
        //KeycloakUtil.changePassword(user1, confirmPassword, passwordReset, SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user1.getUserId()));
    }


    /**
     * this method is used to get systemUserextended based on email,screenName or
     * deviceToken
     * 
     * @param DelegateContext
     * @return SystemUserExtended
     */
    protected static SystemUserExtended getSystemUser(DelegateContext ctx)
    {
        User user = null;
        SystemUserExtended sysUser = null;
        try
        {
            long compId = CompanyLocalServiceUtil.getCompanyByWebId(PropsUtil.get("company.default.web.id")).getCompanyId();
            if (ctx.containsKey("email"))
            {
                user = UserLocalServiceUtil.getUserByEmailAddress(compId, ctx.getStringValue("email"));
            }
            else if (ctx.containsKey("systemUserId"))
            {
                user = UserLocalServiceUtil.getUserByScreenName(compId, ctx.getStringValue("systemUserId"));
            }
            else if (ctx.containsKey("deviceToken"))
            {
                sysUser = SystemUserExtendedLocalServiceUtil.getSystemUserExtendedByDeviceToken(ctx.getStringValue("deviceToken"));
            }
            else if (ctx.containsKey("mobileNumber"))
            {
            	sysUser = SystemUserExtendedLocalServiceUtil.getSystemUserExtendedByMobileNumber(Long.valueOf(ctx.getStringValue("mobileNumber")));
            }
            if (null != user && null == sysUser)
            {
                sysUser = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
            }
        }
        catch (Exception e)
        {
            _logger.info("Unable fetch System user Details for given params");
            e.printStackTrace();
        }
        return sysUser;
    }
}
