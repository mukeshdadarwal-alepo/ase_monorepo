package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.reseller.constants.AffiliateState;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.alepo.se.extension.exception.NoSuchSystemUserExtendedException;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.extension.utils.SystemUserHelper;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.announcements.kernel.model.AnnouncementsDelivery;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Address;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.Contact;
import com.liferay.portal.kernel.model.Country;
import com.liferay.portal.kernel.model.EmailAddress;
import com.liferay.portal.kernel.model.Phone;
import com.liferay.portal.kernel.model.Region;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.UserGroupRole;
import com.liferay.portal.kernel.model.Website;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.AddressLocalServiceUtil;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.CountryServiceUtil;
import com.liferay.portal.kernel.service.RegionServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.model.impl.AddressImpl;
import com.liferay.portal.model.impl.UserImpl;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.osgi.service.component.annotations.Component;

import com.liferay.portal.kernel.exception.AddressCityException;
import com.liferay.portal.kernel.exception.AddressStreetException;
import com.liferay.portal.kernel.exception.AddressZipException;
import com.liferay.portal.kernel.exception.ContactNameException;
import com.liferay.portal.kernel.exception.PhoneNumberException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.exception.UserEmailAddressException;
import com.liferay.portal.kernel.exception.UserIdException;
import com.liferay.portal.kernel.exception.UserPasswordException;
import com.liferay.portal.kernel.exception.UserScreenNameException;


/**
 * SystemUserProcessor does add update of affiliate users.
 * 
 * @author Hussain Rana & ratnesh.sachan
 */
@Component(service = RequestProcessorAbstract.class)
public class SystemUserProcessor extends RequestProcessorAbstract
{

    private static Log _logger = LogFactoryUtil.getLog(SystemUserProcessor.class);


    /**
     * Instantiates a new SystemUserProcessor.
     * 
     * @throws Exception the exception
     */
    public SystemUserProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Instantiates a new default value processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public SystemUserProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        String cmd = getConfigurationParamName();
        try
        {
            switch (cmd)
            {
                case "ADD" :
                    return addSystemUser(ctx);
                case "UPDATE" :
                    return updateSystemUser(ctx);
                case "SETPIN" :
                    return setSystemUserPIN(ctx);
                case "AUTHPIN" :
                    return authenticatePIN(ctx);
                default :
                    throw new IllegalArgumentException("Invalid command: " + cmd);
            }
        }
        catch (PortalException | SystemException ex)
        {
            setErrorMessageKey(response, ctx, ex);
        }
        catch (RuntimeException e)
        {
            String errorMessageKey = e.getMessage();
            if (e.getCause().getMessage().contains("UQ_systemuserextended_mobile"))
            {
                errorMessageKey = LiferayExtensionErrorKeys.KEY_MOBILE_NUMBER_ALREADY_EXISTS_ERROR;
            }
            response.setStatusKey(ctx.getOperationCode(), LanguageUtil.get(CommonUtils.getUserLocale(), errorMessageKey));
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    private void setErrorMessageKey(DelegateResponse response, DelegateContext ctx, Exception e)
    {
        String errorMessageKey = e.getMessage();
        //
        if (e.getCause() instanceof UserScreenNameException.MustNotBeDuplicate)
        {
            errorMessageKey = "the-screen-name-you-requested-is-already-taken";
        }
        else if (e.getCause() instanceof UserScreenNameException.MustNotBeReserved)
        {
            errorMessageKey = "the-screen-name-you-requested-is-reserved";
        }
        else if (e.getCause() instanceof UserScreenNameException.MustValidate)
        {
            errorMessageKey = "Please enter a valid User ID.";
        }
        else if (e.getCause() instanceof UserScreenNameException)
        {
            errorMessageKey = "Please enter a valid User ID.";
        }
        else if (e.getCause() instanceof UserEmailAddressException.MustNotBeDuplicate)
        {
            errorMessageKey = "the-email-address-you-requested-is-already-taken";
        }
        else if (e.getCause() instanceof UserEmailAddressException.MustNotBeReserved)
        {
            errorMessageKey = "the-email-address-you-requested-is-reserved";
        }
        else if (e.getCause() instanceof UserEmailAddressException)
        {
            errorMessageKey = "please-enter-a-valid-email-address";
        }
        else if (e.getCause() instanceof ContactNameException.MustHaveFirstName)
        {
            errorMessageKey = "please-enter-a-valid-first-name";
        }
        else if (e.getCause() instanceof ContactNameException.MustHaveLastName)
        {
            errorMessageKey = "please-enter-a-valid-last-name";
        }
        else if (e.getCause() instanceof UserIdException.MustNotBeReserved)
        {
            errorMessageKey = "the-user-id-you-requested-is-reserved";
        }
        else if (e.getCause() instanceof UserIdException.MustNotBeNull)
        {
            errorMessageKey = "please-enter-a-valid-user-id";
        }
        else if (e.getCause() instanceof AddressCityException)
        {
            errorMessageKey = "please-enter-a-valid-city";
        }
        else if (e.getCause() instanceof AddressStreetException)
        {
            errorMessageKey = "please-enter-a-valid-street";
        }
        else if (e.getCause() instanceof AddressZipException)
        {
            errorMessageKey = "please-enter-a-valid-zip";
        }
        else if (e.getCause() instanceof NumberFormatException)
        {
            errorMessageKey = "please-enter-a-valid-phone-number";
        }
        else if (e.getCause() instanceof PhoneNumberException)
        {
            errorMessageKey = "please-enter-a-valid-phone-number";
        }
        if (e.getCause() instanceof UserPasswordException.MustNotBeRecentlyUsed)
        {
            errorMessageKey = "that-password-has-already-been-used-please-enter-in-a-different-password";
        }
        else if (e.getCause() instanceof UserPasswordException.MustNotBeTrivial)
        {
            errorMessageKey = "that-password-uses-common-words-please-enter-in-a-password-that-is-harder-to-guess-i-e-contains-a-mix-of-numbers-and-letters";
        }
        else if (e.getCause() instanceof UserPasswordException.MustBeLonger)
        {
            errorMessageKey = "that-password-is-too-short-or-too-long-please-make-sure-your-password-is-between-x-and-512-characters";
        }
        else if (e.getCause() instanceof UserPasswordException.MustNotBeChanged)
        {
            errorMessageKey = "your-password-cannot-be-changed";
        }
        else if (e.getCause() instanceof UserPasswordException.MustNotBeEqualToCurrent)
        {
            errorMessageKey = "your-new-password-cannot-be-the-same-as-your-old-password-please-enter-in-a-different-password";
        }
        if (e.getCause() instanceof UserPasswordException.MustNotBeChangedYet)
        {
            errorMessageKey = "you-cannot-change-your-password-yet-please-wait-at-least-x-before-changing-your-password-again";
        }
        else if (e.getCause() instanceof UserPasswordException.MustMatch)
        {
            errorMessageKey = "the-passwords-you-entered-do-not-match-each-other-please-re-enter-your-password";
        }
        else if (e.getCause() instanceof UserPasswordException)
        {
            errorMessageKey = "that-password-is-invalid-please-enter-in-a-different-password";
        }
        //
        response.setStatusKey(ctx.getOperationCode(), LanguageUtil.get(CommonUtils.getUserLocale(), errorMessageKey));
    }


    /*
     * Adds the affiliate system user .
     * 
     * @param DelegateContext the DelegateContext
     * 
     * @returns DelegateResponse the DelegateResponse
     */
    private DelegateResponse addSystemUser(DelegateContext ctx) throws AlepoCustomException, PortalException
    {
        DelegateResponse response = new DelegateResponse();
        long affiliateIndex = 0l;
        boolean userActiveFlag = false;
        if (ctx.containsKey("affiliateId"))
        {
            try
            {
                String affiliateId = ctx.getStringValue("affiliateId");
                Affiliates aff = AffiliatesLocalServiceUtil.getAffiliates(affiliateId);
                if (aff == null)
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND, affiliateId);
                }
                affiliateIndex = aff.getAffiliateIndex();
                userActiveFlag = (aff.getAccountStatus() == AffiliateState.Active.getIntValue());
            }
            catch (SystemException e)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND,
                        "Error while getting affiliate: " + e.getMessage());
            }
        }
        ctx.setValue("affiliateIndex", affiliateIndex);
        SystemUserHelper.addUser(ctx.getKeyparamMap(), UserObjectThreadLocal.getObject().getUser().getUserId(), CompanyThreadLocal.getCompanyId(),
                userActiveFlag);
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        response.setValue("status", BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /*
     * Updates the affiliate system user .
     * 
     * @param DelegateContext the DelegateContext
     * 
     * @returns DelegateResponse the DelegateResponse
     */
    private DelegateResponse updateSystemUser(DelegateContext ctx) throws PortalException, AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        String password1 = StringPool.BLANK;
        String smsSn = GetterUtil.getString(ctx.getStringValue("smsSn"), StringPool.BLANK);
        String aimSn = GetterUtil.getString(ctx.getStringValue("aimSn"), StringPool.BLANK);
        String facebookSn = GetterUtil.getString(ctx.getStringValue("facebookSn"), StringPool.BLANK);
        String icqSn = GetterUtil.getString(ctx.getStringValue("icqSn"), StringPool.BLANK);
        String jabberSn = GetterUtil.getString(ctx.getStringValue("jabberSn"), StringPool.BLANK);
        String msnSn = GetterUtil.getString(ctx.getStringValue("msnSn"), StringPool.BLANK);
        String mySpaceSn = GetterUtil.getString(ctx.getStringValue("mySpaceSn"), StringPool.BLANK);
        String skypeSn = GetterUtil.getString(ctx.getStringValue("skypeSn"), StringPool.BLANK);
        String twitterSn = GetterUtil.getString(ctx.getStringValue("twitterSn"), StringPool.BLANK);
        String ymSn = GetterUtil.getString(ctx.getStringValue("ymSn"), StringPool.BLANK);
        String reminderQueryQuestion = GetterUtil.getString(ctx.getStringValue("reminderQueryQuestion"), StringPool.BLANK);
        String reminderQueryAnswer = GetterUtil.getString(ctx.getStringValue("reminderQueryAnswer"), StringPool.BLANK);
        int prefixId = GetterUtil.getInteger(ctx.getStringValue("prefixId"), 0);
        int suffixId = GetterUtil.getInteger(ctx.getStringValue("suffixId"), 0);
        List<UserGroupRole> userGroupRoles = new ArrayList<UserGroupRole>();
        List<Website> websites = new ArrayList<Website>();
        List<AnnouncementsDelivery> announcementsDeliveries = new ArrayList<AnnouncementsDelivery>();
        List<EmailAddress> emailAddresses = new ArrayList<EmailAddress>();
        ServiceContext serviceContext = new ServiceContext();
        int birthdayMonth = Calendar.JANUARY;
        int birthdayDay = 1;
        int birthdayYear = 1970;
        Company company = CompanyLocalServiceUtil.getCompanyByWebId(PropsUtil.get("company.default.web.id"));
        User actualUser = UserLocalServiceUtil.getUserByScreenName(company.getCompanyId(), ctx.getStringValue("screenName"));
        User user = (User) UIHelper.getObjectByType(ctx.getKeyparamMap(), UserImpl.class);
        UIHelper.copyBean(actualUser, user, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
        user = actualUser;
        List<Address> addresses = new ArrayList<Address>();
        addresses.add(updateAddresses(ctx, user));
        List<Phone> phones = SystemUserHelper.getPhones(ctx.getKeyparamMap());
        SystemUserExtended extendedUserActual = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
        long[] roleIds = SystemUserHelper.getAlepoRolesLongArray(ctx.getKeyparamMap(), "");
        SystemUserExtended extendedUser = (SystemUserExtended) UIHelper.getObjectByType(ctx.getKeyparamMap(), SystemUserExtended.class);
        UIHelper.copyBean(extendedUserActual, extendedUser, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
        if (roleIds.length < 1)
        {
            roleIds = user.getRoleIds();
        }
        if (ctx.containsKey("userMobile"))
        {
            extendedUserActual.setMobile(Long.parseLong((ctx.getStringValue("userMobile"))));
        }
        user = SystemUserExtendedLocalServiceUtil.updateUser(user.getUserId(), user.getPassword(), password1, password1, false, reminderQueryQuestion,
                reminderQueryAnswer, user.getScreenName(), user.getEmailAddress(), user.getOpenId(), user.getLanguageId(), user.getTimeZoneId(),
                user.getGreeting(), user.getComments(), user.getFirstName(), user.getMiddleName(), user.getLastName(), prefixId, suffixId,
                user.getMale(), birthdayMonth, birthdayDay, birthdayYear, smsSn, aimSn, facebookSn, icqSn, jabberSn, msnSn, mySpaceSn, skypeSn,
                twitterSn, ymSn, user.getJobTitle(), user.getGroupIds(), user.getOrganizationIds(), roleIds, userGroupRoles, user.getUserGroupIds(),
                addresses, emailAddresses, phones, websites, announcementsDeliveries, serviceContext, user.getPasswordPolicy().getPrimaryKey(),
                extendedUserActual);
        logger_.info("Updated System User: " + user);
        boolean userActiveFlag = user.getStatus() == 0 ? true : false;
        boolean userLockoutFlag = user.getLockout();
        if (!StringUtils.isEmpty(ctx.getStringValue("userActive")))
        {
            userActiveFlag = GetterUtil.getBoolean((String) ctx.getValue("userActive"));
        }
        if (!StringUtils.isEmpty(ctx.getStringValue("userLockout")))
        {
            userLockoutFlag = GetterUtil.getBoolean((String) ctx.getValue("userLockout"));
        }
        int status = userActiveFlag ? 0 : 5;
        user.setStatus(status);
        UserLocalServiceUtil.updateLockout(user, userLockoutFlag);
        UserLocalServiceUtil.updateUser(user);
        UserLocalServiceUtil.updateAgreedToTermsOfUse(user.getUserId(), true);
        // TODO: To be checked and remove this comment after testing. The keycloak
        // password update is removed from here.
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        response.setValue("status", BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * this method will find the user linked to email id and then will set pin & device
     * token for that user.
     * 
     * @param ctx
     * @return
     */
    private DelegateResponse setSystemUserPIN(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        SystemUserExtended sysUser = null;
        _logger.info("set PIN request Invoked..");
        response = checkMandatoryParams(response, ctx);
        if (response.getStatusCode() != 0)
        {
            _logger.info("getting error on mandatory check processor......");
            return response;
        }
        sysUser = SystemUserHelper.getSystemUser(ctx);
        if (null == sysUser)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND, "User Not Found");
            return response;
        }
        sysUser.setPin(encryptPIN(ctx.getStringValue("PIN")));
        sysUser.setDeviceToken(ctx.getStringValue("deviceToken"));
        try
        {
            SystemUserExtendedLocalServiceUtil.updateSystemUserExtended(sysUser);
            response.setValue("status", "SUCCESS");
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (SystemException e)
        {
            response.setStatusKey(ctx.getOperationCode(), "Unable to set PIN", e.getMessage());
            e.printStackTrace();
        }
        return response;
    }


    /**
     * this method is used to check mandatory params and do validations
     * 
     * @param DelegateContext,DelegateResponse
     * @param ctx
     * @return DelegateResponse
     */
    private DelegateResponse checkMandatoryParams(DelegateResponse response, DelegateContext ctx)
    {
        String cmd = getConfigurationParamName();
        if (!ctx.containsKey("deviceToken") && !ctx.containsKey("email") && !ctx.containsKey("systemUserId") && !ctx.containsKey("mobileNumber"))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING,
                    "deviceToken / email / systemUserId / mobileNumber");
            return response;
        }
        if ((ctx.containsKey("deviceToken") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("deviceToken")))
                || (ctx.containsKey("email") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("email")))
                || (ctx.containsKey("systemUserId") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("systemUserId")))
                || (ctx.containsKey("mobileNumber") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("mobileNumber"))))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED,
                    "deviceToken / email / systemUserId / mobileNumber");
            return response;
        }
        String pinLength = null;
        try
        {
            pinLength = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "SystemUserPINLength");
        }
        catch (SystemException e)
        {
            e.printStackTrace();
        }
        if (!NumberUtils.isDigits(String.valueOf(ctx.getValue("PIN"))))
        {
            response.setStatusKey(cmd, LiferayExtensionErrorKeys.KEY_INVALID_PIN);
            return response;
        }
        if (String.valueOf(ctx.getValue("PIN")).length() < GetterUtil.getInteger(pinLength))
        {
            response.setStatusKey(cmd, LiferayExtensionErrorKeys.KEY_PIN_LENGTH_ERROR, pinLength);
            return response;
        }
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    private String encryptPIN(String pin)
    {
        EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
        try
        {
            return algo.encrypt(pin);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return null;
    }


    /**
     * This method will authenticate PIN linked to device token.
     * 
     * @param ctx
     * @return
     * @throws Exception
     */
    private DelegateResponse authenticatePIN(DelegateContext ctx) throws NoSuchSystemUserExtendedException
    {
        DelegateResponse response = new DelegateResponse();
        response = checkMandatoryParams(response, ctx);
        if (response.getStatusCode() != 0)
        {
            return response;
        }
        SystemUserExtended sysUser;
        sysUser = SystemUserHelper.getSystemUser(ctx);
        if (null == sysUser)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_AUTHENTICATION_FAILURE, "User Not Found");
            return response;
        }
        if (!(sysUser.getPin()).equalsIgnoreCase(encryptPIN(ctx.getStringValue("PIN"))))
        {
            response.setStatusKey(ctx.getOperationCode(), LiferayExtensionErrorKeys.KEY_INVALID_PIN);
            response.setValue("status", LiferayExtensionErrorKeys.KEY_INVALID_PIN);
            return response;
        }
        ctx.setValue("deviceToken", sysUser.getDeviceToken().toString());
        return DelegateHandler.getInstance().process(ctx, "fetchSystemUserByAttribute");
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
    private static Address updateAddresses(DelegateContext ctx, User user) throws AlepoCustomException, PortalException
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
            Country country = CountryServiceUtil.getCountryByName(CompanyThreadLocal.getCompanyId(), countryName);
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
}
