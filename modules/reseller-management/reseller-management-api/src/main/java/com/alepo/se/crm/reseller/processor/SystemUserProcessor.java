package com.alepo.se.crm.reseller.processor;

import com.alepo.keycloak.authentication.KeyCloakUtil;
import com.alepo.product.ase.model.impl.SystemUserExtendedImpl;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.reseller.constants.AffiliateState;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.alepo.se.extension.exception.NoSuchSystemUserExtendedException;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.announcements.kernel.model.AnnouncementsDelivery;
import com.liferay.portal.ContactFirstNameException;
import com.liferay.portal.ContactLastNameException;
import com.liferay.portal.DuplicateUserEmailAddressException;
import com.liferay.portal.DuplicateUserScreenNameException;
import com.liferay.portal.ReservedUserEmailAddressException;
import com.liferay.portal.ReservedUserIdException;
import com.liferay.portal.ReservedUserScreenNameException;
import com.liferay.portal.kernel.exception.AddressCityException;
import com.liferay.portal.kernel.exception.AddressStreetException;
import com.liferay.portal.kernel.exception.AddressZipException;
import com.liferay.portal.kernel.exception.PhoneNumberException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.exception.UserEmailAddressException;
import com.liferay.portal.kernel.exception.UserIdException;
import com.liferay.portal.kernel.exception.UserPasswordException;
import com.liferay.portal.kernel.exception.UserScreenNameException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.UserGroupRole;
import com.liferay.portal.kernel.model.Website;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.PasswordPolicyLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.TimeZoneUtil;
import com.liferay.portal.model.impl.UserImpl;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.commons.lang.math.NumberUtils;


/**
 * SystemUserProcessor does add update of affiliate users.
 * 
 * @author Hussain Rana & ratnesh.sachan
 */
public class SystemUserProcessor extends RequestProcessor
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
            if (cmd.equals("ADD"))
            {
                return addSystemUser(ctx);
            }
            else if (cmd.equals("UPDATE"))
            {
                return updateSystemUser(ctx);
            }
            else if (cmd.equals("SETPIN"))
            {
                return setSystemUserPIN(ctx);
            }
            else if (cmd.equals("AUTHPIN"))
            {
                return authenticatePIN(ctx);
            }
        }
        catch (Exception ex)
        {
            Throwable e = null;
            String errorMessageKey = ex.getMessage();
            if (ex instanceof SystemException)
            {
                e = ex.getCause();
            }
            if (e == null)
            {
                e = ex;
            }
            if (e instanceof DuplicateUserScreenNameException)
            {
                errorMessageKey = "the-screen-name-you-requested-is-already-taken";
            }
            else if (e instanceof ReservedUserScreenNameException)
            {
                errorMessageKey = "the-screen-name-you-requested-is-reserved";
            }
            else if (e instanceof UserScreenNameException)
            {
                errorMessageKey = "Please enter a valid User ID.";
            }
            else if (e instanceof DuplicateUserEmailAddressException)
            {
                errorMessageKey = "the-email-address-you-requested-is-already-taken";
            }
            else if (e instanceof ReservedUserEmailAddressException)
            {
                errorMessageKey = "the-email-address-you-requested-is-reserved";
            }
            else if (e instanceof UserEmailAddressException)
            {
                errorMessageKey = "please-enter-a-valid-email-address";
            }
            else if (e instanceof ContactFirstNameException)
            {
                errorMessageKey = "please-enter-a-valid-first-name";
            }
            else if (e instanceof ContactLastNameException)
            {
                errorMessageKey = "please-enter-a-valid-last-name";
            }
            else if (e instanceof UserIdException)
            {
                errorMessageKey = "the-user-id-you-requested-is-already-taken";
            }
            else if (e instanceof ReservedUserIdException)
            {
                errorMessageKey = "the-user-id-you-requested-is-reserved";
            }
            else if (e instanceof UserIdException)
            {
                errorMessageKey = "please-enter-a-valid-user-id";
            }
            else if (e instanceof AddressCityException)
            {
                errorMessageKey = "please-enter-a-valid-city";
            }
            else if (e instanceof AddressStreetException)
            {
                errorMessageKey = "please-enter-a-valid-street";
            }
            else if (e instanceof AddressZipException)
            {
                errorMessageKey = "please-enter-a-valid-zip";
            }
            else if (e instanceof NumberFormatException)
            {
            	errorMessageKey = "please-enter-a-valid-phone-number";
            }
			else if (e.getCause() instanceof com.liferay.portal.kernel.dao.orm.ORMException
					&& e.getMessage().contains("Duplicate entry")
					&& e.getMessage().contains("UQ_systemuserextended_mobile")) 
			{
				if (cmd.equals("ADD")) 
				{
					SystemUserExtended systemUserExtendedObj = (SystemUserExtended) ctx.getValue("systemUserExtendedObj");
					User userObj = (User) ctx.getValue("userObj");
					userObj.setUserId(systemUserExtendedObj.getUserId());
					logger_.info("Deleting the User Created at KC");
					KeyCloakUtil.deleteUser(userObj, systemUserExtendedObj);
				}
				errorMessageKey = LiferayExtensionErrorKeys.KEY_MOBILE_NUMBER_ALREADY_EXISTS_ERROR;
			}
            else if (e instanceof PhoneNumberException)
            {
                errorMessageKey = "please-enter-a-valid-phone-number";
            }
            else if (e instanceof UserPasswordException)
            {
                UserPasswordException upe = (UserPasswordException) e;
                if (upe.getType() == UserPasswordException.PASSWORD_ALREADY_USED)
                {
                    errorMessageKey = "that-password-has-already-been-used-please-enter-in-a-different-password";
                }
                else if (upe.getType() == UserPasswordException.PASSWORD_CONTAINS_TRIVIAL_WORDS)
                {
                    errorMessageKey = "that-password-uses-common-words-please-enter-in-a-password-that-is-harder-to-guess-i-e-contains-a-mix-of-numbers-and-letters";
                }
                if (upe.getType() == UserPasswordException.PASSWORD_INVALID)
                {
                    errorMessageKey = "that-password-is-invalid-please-enter-in-a-different-password";
                }
                else if (upe.getType() == UserPasswordException.PASSWORD_LENGTH)
                {
                    errorMessageKey = "that-password-is-too-short-or-too-long-please-make-sure-your-password-is-between-x-and-512-characters";
                }
                if (upe.getType() == UserPasswordException.PASSWORD_NOT_CHANGEABLE)
                {
                    errorMessageKey = "your-password-cannot-be-changed";
                }
                else if (upe.getType() == UserPasswordException.PASSWORD_SAME_AS_CURRENT)
                {
                    errorMessageKey = "your-new-password-cannot-be-the-same-as-your-old-password-please-enter-in-a-different-password";
                }
                if (upe.getType() == UserPasswordException.PASSWORD_TOO_YOUNG)
                {
                    errorMessageKey = "you-cannot-change-your-password-yet-please-wait-at-least-x-before-changing-your-password-again";
                }
                else if (upe.getType() == UserPasswordException.PASSWORDS_DO_NOT_MATCH)
                {
                    errorMessageKey = "the-passwords-you-entered-do-not-match-each-other-please-re-enter-your-password";
                }
            }
            response.setStatusKey(ctx.getOperationCode(), LanguageUtil.get(CommonUtils.getUserLocale(), errorMessageKey));
        }
        return response;
    }


    /*
     * Adds the affiliate system user .
     * 
     * @param DelegateContext the DelegateContext
     * 
     * @returns DelegateResponse the DelegateResponse
     */
    private DelegateResponse addSystemUser(DelegateContext ctx) throws Exception
    {
        DelegateResponse response = new DelegateResponse();
        String password1 = ctx.getValue("password", "password").toString();
        String password2 = password1;
        boolean autoScreenName = GetterUtil.getBoolean(ctx.getStringValue("autoScreenName"), false);
        String screenName = GetterUtil.getString(ctx.getStringValue("screenName"), StringPool.BLANK);
        String emailAddress = GetterUtil.getString(ctx.getStringValue("emailAddress"), StringPool.BLANK);
        String openId = GetterUtil.getString(ctx.getStringValue("openId"), StringPool.BLANK);
        String languageId = LocaleUtil.toLanguageId(LocaleUtil.getDefault());
        // check
        String timeZoneId = TimeZoneUtil.getDefault().getID();
        String firstName = GetterUtil.getString(ctx.getStringValue("firstName"), StringPool.BLANK);
        String middleName = GetterUtil.getString(ctx.getStringValue("middleName"), StringPool.BLANK);
        String lastName = GetterUtil.getString(ctx.getStringValue("lastName"), StringPool.BLANK);
        int prefixId = GetterUtil.getInteger(ctx.getStringValue("prefixId"), 0);
        int suffixId = GetterUtil.getInteger(ctx.getStringValue("suffixId"), 0);
        boolean male = GetterUtil.getBoolean(ctx.getStringValue("male"), true);
        int birthdayMonth = Calendar.JANUARY;
        int birthdayDay = 1;
        int birthdayYear = 1970;
        String jobTitle = GetterUtil.getString(ctx.getStringValue("jobTitle"), StringPool.BLANK);
        Company company = CompanyLocalServiceUtil.getCompanyByWebId(PropsUtil.get("company.default.web.id"));
        long passwordPolicy = PasswordPolicyLocalServiceUtil.getDefaultPasswordPolicy(company.getCompanyId()).getPrimaryKey();
        long groupIds[] = null;
        long[] organizationIds = null;
        long[] roleIds = null;
        long[] userGroupIds = null;
        roleIds = SystemUserHelper.getRolesLongArray(ctx);
        boolean sendEmail = true;
        List<Address> addresses = SystemUserHelper.getAddresses(ctx);
        List<Phone> phones = SystemUserHelper.getPhones(ctx);
        List<Website> websites = new ArrayList<Website>();
        List<AnnouncementsDelivery> announcementsDeliveries = new ArrayList<AnnouncementsDelivery>();
        List<EmailAddress> emailAddresses = new ArrayList<EmailAddress>();
        ServiceContext serviceContext = new ServiceContext();
        SystemUserExtended extendedUser = (SystemUserExtended) UIHelper.getObjectByType(ctx.getKeyparamMap(), SystemUserExtendedImpl.class);
        SystemUserExtended extendedUserActual = SystemUserExtendedLocalServiceUtil.createSystemUserExtended(0l);
        UIHelper.copyBean(extendedUserActual, extendedUser, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
        long affiliateIndex = 0l;
        boolean userInActiveFlag = false;
        if (ctx.containsKey("affiliateId"))
        {
            Affiliates aff = AffiliatesLocalServiceUtil.getAffiliates(ctx.getStringValue("affiliateId"));
            affiliateIndex = aff.getAffiliateIndex();
            if (aff.getAccountStatus() != AffiliateState.Active.getIntValue())
            {
                userInActiveFlag = true;
            }
        }
        extendedUserActual.setAffiliateIndex(affiliateIndex);
        extendedUserActual.setMobile(Long.parseLong((ctx.getStringValue("userMobile"))));
        
        User user = (User) UIHelper.getObjectByType(ctx.getKeyparamMap(), UserImpl.class);
        ctx.setValue("userObj", user);
        ctx.setValue("systemUserExtendedObj", extendedUserActual);
      
        User createdUser = SystemUserExtendedLocalServiceUtil.addUser(0, company.getCompanyId(), false, password1, password2, autoScreenName,
                screenName, emailAddress, openId, LocaleUtil.getDefault(), languageId, timeZoneId, firstName, middleName, lastName, prefixId,
                suffixId, male, birthdayMonth, birthdayDay, birthdayYear, jobTitle, groupIds, organizationIds, roleIds, userGroupIds, sendEmail,
                addresses, emailAddresses, phones, websites, announcementsDeliveries, serviceContext, passwordPolicy, extendedUserActual);
        logger_.info("System User Added: " + createdUser);
        if (userInActiveFlag)
        {
            UserLocalServiceUtil.updateActive(createdUser.getUserId(), false);
        }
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
    private DelegateResponse updateSystemUser(DelegateContext ctx) throws Exception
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
        addresses.add(SystemUserHelper.updateAddresses(ctx, user));
        List<Phone> phones = SystemUserHelper.getPhones(ctx);
        SystemUserExtended extendedUserActual = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
        long[] roleIds = SystemUserHelper.getRolesLongArray(ctx);
        SystemUserExtended extendedUser = (SystemUserExtended) UIHelper.getObjectByType(ctx.getKeyparamMap(), SystemUserExtendedImpl.class);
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
        boolean userActiveFlag = user.getActive();
        boolean userLockoutFlag = user.getLockout();
        if (!StringUtils.isEmpty(ctx.getStringValue("userActive")))
        {
            userActiveFlag = GetterUtil.getBoolean((String) ctx.getValue("userActive"));
        }
        if (!StringUtils.isEmpty(ctx.getStringValue("userLockout")))
        {
            userLockoutFlag = GetterUtil.getBoolean((String) ctx.getValue("userLockout"));
        }
        User updateActive = UserLocalServiceUtil.updateActive(user.getUserId(), userActiveFlag);
        UserLocalServiceUtil.updateLockout(updateActive, userLockoutFlag);
        UserLocalServiceUtil.updateAgreedToTermsOfUse(user.getUserId(), true);
        if (ctx.containsKey("password"))
        {
            logger_.info("requested to change password...");
            SystemUserHelper.processChangePassword(ctx, user);
        }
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
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "deviceToken / email / systemUserId / mobileNumber");
            return response;
        }
        if ((ctx.containsKey("deviceToken") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("deviceToken")))
                || (ctx.containsKey("email") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("email")))
                || (ctx.containsKey("systemUserId") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("systemUserId")))
                || (ctx.containsKey("mobileNumber") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("mobileNumber"))))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED, "deviceToken / email / systemUserId / mobileNumber");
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
        ctx.setOperationCode("fetchSystemUserByAttribute");
        response = DelegateHandler.getInstance().process(ctx);
        return response;
    }
}
