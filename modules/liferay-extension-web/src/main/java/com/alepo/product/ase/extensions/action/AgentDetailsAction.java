/*
 * Alepo Copyright
 */
package com.alepo.product.ase.extensions.action;

import static com.alepo.se.extension.constants.LiferayExtensionErrorKeys.ADD_AGENT_FAILED;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import javax.portlet.ActionRequest;
import javax.portlet.PortletConfig;
import javax.portlet.PortletRequest;
import javax.portlet.PortletSession;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
//import org.apache.struts.Globals;
//import org.apache.struts.action.ActionForm;
//import org.apache.struts.action.ActionForward;
//import org.apache.struts.action.ActionMapping;

import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
//import com.alepo.product.ase.common.utils.OTPIPBindingSettingsVO;
import com.alepo.se.extension.model.RoleMapping;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.RoleMappingLocalServiceUtil;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.AddressCityException;
import com.liferay.portal.kernel.exception.AddressStreetException;
import com.liferay.portal.kernel.exception.AddressZipException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
//import com.liferay.portal.kernel.exception.ContactFirstNameException;
//import com.liferay.portal.kernel.exception.ContactLastNameException;
//import com.liferay.portal.kernel.exception.DuplicateUserEmailAddressException;
//import com.liferay.portal.kernel.exception.DuplicateUserScreenNameException;
import com.liferay.portal.kernel.exception.PhoneNumberException;
import com.liferay.portal.kernel.exception.PortalException;
//import com.liferay.portal.kernel.exception.ReservedUserEmailAddressException;
//import com.liferay.portal.kernel.exception.ReservedUserIdException;
//import com.liferay.portal.kernel.exception.ReservedUserScreenNameException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.exception.UserEmailAddressException;
import com.liferay.portal.kernel.exception.UserIdException;
import com.liferay.portal.kernel.exception.UserPasswordException;
import com.liferay.portal.kernel.exception.UserScreenNameException;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.model.Address;
import com.liferay.portal.kernel.model.CompanyConstants;
import com.liferay.portal.kernel.model.EmailAddress;
import com.liferay.portal.kernel.model.PasswordPolicy;
import com.liferay.portal.kernel.model.Phone;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.UserGroupRole;
import com.liferay.portal.kernel.model.Website;
import com.liferay.portal.kernel.service.PasswordPolicyLocalServiceUtil;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.WebKeys;
//import com.liferay.portlet.admin.util.AdminUtil;
//import com.liferay.announcements.kernel.model.AnnouncementsDelivery;
//import com.liferay.portlet.enterpriseadmin.util.EnterpriseAdminUtil;
//import com.liferay.util.UniqueList;

// TODO: Auto-generated Javadoc
/**
 * The class AgentDetailsAction allows the system administrators and agents to perform action (add, update, delete) on system users.
 */
@Transactional(isolation = Isolation.PORTAL, rollbackFor =
{PortalException.class, SystemException.class})
public class AgentDetailsAction extends GenericCRUDPortlet
{

    /**
     * Processes the specific action request.
     *
     * @param req the req
     * @param url the url
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
     */
    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.action.GenericAction#processSpecific(javax.portlet.ActionRequest, javax.portlet.PortletURL, java.lang.Class)
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        User user = null;
        ThemeDisplay themeDisplay = (ThemeDisplay) req.getAttribute(WebKeys.THEME_DISPLAY);
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        try
        {
            String cmd = ParamUtil.getString(req, "CMD");
            if (cmd.equals("processDelete"))
            {
                return processDeleteUser(req);
            }
            else if (cmd.equals("processOtpAndIPBindingSettings"))
            {
                return processOtpAndIPBindingSettings(req);
            }
            else if (cmd.equals("processChangePassword"))
            {
                return processChangePassword(req);
            }
            else
            {
                Object[] userData = updateUser(req);
                user = (User) userData[0];
                DelegateResponse response = new DelegateResponse();
                response.setStatusKey("addagent", LiferayExtensionErrorKeys.KEY_SUCCESS);
                return new ActionResponseClass(response.getStatusCode(), response.getStatusMessage(), userData[0]);
            }
        }
        catch (Exception ex)
        {
            Throwable e = null;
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
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "the-screen-name-you-requested-is-already-taken"));
            }
            else if (e instanceof ReservedUserScreenNameException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "the-screen-name-you-requested-is-reserved"));
            }
            else if (e instanceof UserScreenNameException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "Please enter a valid User ID."));
            }
            else if (e instanceof DuplicateUserEmailAddressException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "the-email-address-you-requested-is-already-taken"));
            }
            else if (e instanceof ReservedUserEmailAddressException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "the-email-address-you-requested-is-reserved"));
            }
            else if (e instanceof UserEmailAddressException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "please-enter-a-valid-email-address"));
            }
            else if (e instanceof ContactFirstNameException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "please-enter-a-valid-first-name"));
            }
            else if (e instanceof ContactLastNameException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "please-enter-a-valid-last-name"));
            }
            else if (e instanceof UserIdException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "the-user-id-you-requested-is-already-taken"));
            }
            else if (e instanceof ReservedUserIdException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "the-user-id-you-requested-is-reserved"));
            }
            else if (e instanceof UserIdException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "please-enter-a-valid-user-id"));
            }
            else if (e instanceof AddressCityException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e, LanguageUtil.get(PortalUtil.getLocale(request), "please-enter-a-valid-city"));
            }
            else if (e instanceof AddressStreetException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "please-enter-a-valid-street"));
            }
            else if (e instanceof AddressZipException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e, LanguageUtil.get(PortalUtil.getLocale(request), "please-enter-a-valid-zip"));
            }
            else if (e instanceof PhoneNumberException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "please-enter-a-valid-phone-number"));
            }
            else if (e instanceof UserPasswordException)
            {
                UserPasswordException upe = (UserPasswordException) e;
                if (upe.getType() == UserPasswordException.PASSWORD_ALREADY_USED)
                {
                    long userId = ParamUtil.getLong(req, "p_u_i_d");
                    PasswordPolicy passwordPolicy = PasswordPolicyLocalServiceUtil.getPasswordPolicyByUserId(userId);
                    throw new AlepoCustomException(ADD_AGENT_FAILED, LanguageUtil.format(request.getLocale(),
                            "that-password-has-already-been-used-please-enter-in-a-different-password", passwordPolicy.getHistoryCount()), e);
                }
                else if (upe.getType() == UserPasswordException.PASSWORD_CONTAINS_TRIVIAL_WORDS)
                {
                    throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                            LanguageUtil.get(
                                    PortalUtil.getLocale(
                                            request),
                            "that-password-uses-common-words-please-enter-in-a-password-that-is-harder-to-guess-i-e-contains-a-mix-of-numbers-and-letters"));
                }
                if (upe.getType() == UserPasswordException.PASSWORD_INVALID)
                {
                    throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                            LanguageUtil.get(PortalUtil.getLocale(request), "that-password-is-invalid-please-enter-in-a-different-password"));
                }
                else if (upe.getType() == UserPasswordException.PASSWORD_LENGTH)
                {
                    PasswordPolicy passwordPolicy = null;
                    user = PortalUtil.getSelectedUser(req, false);
                    if (user == null)
                    {
                        long passwordPolicyIndex = ParamUtil.getLong(req, "passwordPolicy");
                        passwordPolicy = PasswordPolicyLocalServiceUtil.getPasswordPolicy(passwordPolicyIndex);
                    }
                    else
                    {
                        passwordPolicy = user.getPasswordPolicy();
                    }
                    if (passwordPolicy == null)
                    {
                        passwordPolicy = PasswordPolicyLocalServiceUtil.getDefaultPasswordPolicy(themeDisplay.getCompanyId());
                    }
                    throw new AlepoCustomException("", ADD_AGENT_FAILED, e, LanguageUtil.get(PortalUtil.getLocale(request),
                            "that-password-is-too-short-or-too-long-please-make-sure-your-password-is-between-x-and-512-characters"));
                }
                if (upe.getType() == UserPasswordException.PASSWORD_NOT_CHANGEABLE)
                {
                    throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                            LanguageUtil.get(PortalUtil.getLocale(request), "your-password-cannot-be-changed"));
                }
                else if (upe.getType() == UserPasswordException.PASSWORD_SAME_AS_CURRENT)
                {
                    throw new AlepoCustomException("", ADD_AGENT_FAILED, e, LanguageUtil.get(PortalUtil.getLocale(request),
                            "your-new-password-cannot-be-the-same-as-your-old-password-please-enter-in-a-different-password"));
                }
                if (upe.getType() == UserPasswordException.PASSWORD_TOO_YOUNG)
                {
                    user = PortalUtil.getSelectedUser(req, false);
                    PasswordPolicy passwordPolicy = user.getPasswordPolicy();
                    if (passwordPolicy == null)
                    {
                        passwordPolicy = PasswordPolicyLocalServiceUtil.getDefaultPasswordPolicy(themeDisplay.getCompanyId());
                    }
                    throw new AlepoCustomException(ADD_AGENT_FAILED,
                            LanguageUtil.format(request.getLocale(),
                                    "you-cannot-change-your-password-yet-please-wait-at-least-x-before-changing-your-password-again",
                                    (passwordPolicy.getMinAge() / 60) + " Minutes", false),
                            e);
                }
                else if (upe.getType() == UserPasswordException.PASSWORDS_DO_NOT_MATCH)
                {
                    throw new AlepoCustomException("", ADD_AGENT_FAILED, e, LanguageUtil.get(PortalUtil.getLocale(request),
                            "the-passwords-you-entered-do-not-match-each-other-please-re-enter-your-password"));
                }
            }
            else if (ex instanceof AlepoRollBackException)
            {
            	if (LiferayExtensionErrorKeys.KEY_WRONG_ROLE_ERROR.equals(ex.getMessage()))
            	{
            		throw new AlepoCustomException("", ADD_AGENT_FAILED, e, LanguageUtil.get(PortalUtil.getLocale(request),
                            "You have selected wrong role for the agent"));
            	}
            	throw ex;
            }
            else
            {
                throw ex;
            }
        }
        return null;
    }


    /**
     * Processes the change password action request.
     * 
     * @param req the Action request
     * @return the action response class
     * @throws Exception the exception
     */
    private ActionResponseClass processChangePassword(ActionRequest req) throws Exception
    {	
        long userId = ParamUtil.getLong(req, "p_u_i_d");
        String oldPassword = ParamUtil.getString(req, "oldPassword");
        String password = ParamUtil.getString(req, "password");
        String confirmPassword = ParamUtil.getString(req, "confirmPassword");
        boolean passwordReset = ParamUtil.getBoolean(req, "passwordReset");
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        if(!StringUtils.isEmpty(oldPassword)){
        	User user1 = UserLocalServiceUtil.getUser(userId);
        	long authticatedUserId = UserLocalServiceUtil.authenticateForBasic(PortalUtil.getDefaultCompanyId(), CompanyConstants.AUTH_TYPE_SN, user1.getScreenName(),oldPassword);
        	if(authticatedUserId == 0)
        		throw new AlepoCustomException("", LiferayExtensionErrorKeys.KEY_OLD_PASSWORD_DOESNT_MATCH_ERROR);        	
        }
        User user = UserLocalServiceUtil.updatePassword(userId, password, confirmPassword, passwordReset);
        //KeyCloakUtil.changePassword(user, password, passwordReset);
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey("agentChangePassword", LiferayExtensionErrorKeys.KEY_SUCCESS);
        return new ActionResponseClass(response.getStatusCode(), response.getStatusMessage());
    }


    /**
     * Processes the otp and ip binding settings.
     * 
     * @param req the Action request
     * @return the action response class
     */
    private ActionResponseClass processOtpAndIPBindingSettings(ActionRequest req)
    {
        OTPIPBindingSettingsVO jsonResult = new OTPIPBindingSettingsVO();
        long[] roleIds = getLongArray(req, "roleIds");
        Set<String> otpMethods = new TreeSet<String>();
        Map<String, String> ipBindings = new HashMap<String, String>();
        for (long roleId : roleIds)
        {
            try
            {
                Role role = RoleLocalServiceUtil.getRole(roleId);
                DynamicQuery query = RoleMappingLocalServiceUtil.dynamicQuery();
                query.add(RestrictionsFactoryUtil.eq("childRole", role.getName()));
                List<Object> roleMappingList = RoleMappingLocalServiceUtil.dynamicQuery(query);
                if (roleMappingList.size() > 0)
                {
                    for (Object roleMappingObj : roleMappingList)
                    {
                        RoleMapping roleMapping = (RoleMapping) roleMappingObj;
                        if (roleMapping.getOtpEnabled())
                        {
                            jsonResult.setOtpEnabled(true);
                            otpMethods.add(roleMapping.getOtpMethod());
                        }
                        if (roleMapping.getIpBindingFrom() != 0 || !GetterUtil.getString(roleMapping.getStaticIps()).equals(StringPoolExt.BLANK))
                        {
                            jsonResult.setIpBindingEnabled(true);
                            if (roleMapping.getIpBindingType() != null && roleMapping.getIpBindingType().equals("IPRANGE"))
                            {
                                ipBindings.put(role.getName() + ":" + roleMapping.getIpBindingType(),
                                        String.valueOf(CommonUtils.getInstance().convertIpToString(roleMapping.getIpBindingFrom())) + "-"
                                                + String.valueOf(CommonUtils.getInstance().convertIpToString(roleMapping.getIpBindingTo())));
                            }
                            else
                            {
                                ipBindings.put(role.getName() + ":" + roleMapping.getIpBindingType(),
                                        GetterUtil.getString(roleMapping.getStaticIps()).replaceAll(",", ":"));
                            }
                        }
                    }
                }
                if (otpMethods.contains("BOTH"))
                {
                    jsonResult.setOtpMethods("EMAIL & SMS");
                }
                else if (otpMethods.contains("EMAIL") && otpMethods.contains("SMS"))
                {
                    jsonResult.setOtpMethods("EMAIL & SMS");
                }
                else
                {
                    jsonResult.setOtpMethods(Arrays.toString(otpMethods.toArray(new String[otpMethods.size()])));
                }
                jsonResult.setIpBindingMethods(ipBindings);
            }
            catch (PortalException e)
            {
                logger.error(e);
                logger.debug(e.getMessage());
            }
            catch (SystemException e)
            {
                logger.error(e);
                logger.debug(e.getMessage());
            }
        }
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey("agentOtpBindingSettings", LiferayExtensionErrorKeys.KEY_SUCCESS);
        return new ActionResponseClass(response.getStatusCode(), response.getStatusMessage(), jsonResult);
    }


    /**
     * Processes the delete user action request.
     * 
     * @param req the req
     * @return the action response class
     * @throws Exception the exception
     */
    public ActionResponseClass processDeleteUser(ActionRequest req) throws Exception
    {
        String[] pKeys = req.getParameterValues("deleteItem");
        if ((pKeys != null) && (pKeys.length != 0))
        {
            for (int i = 0; i < pKeys.length; i++)
            {
                User userObj = UserLocalServiceUtil.getUserById(GetterUtil.getLong(pKeys[i]));
                SystemUserExtendedLocalServiceUtil.deleteUser(userObj.getUserId());
                // generateAuditTrails(req, userObj, DELETE);
            }
        }
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey("deleteAgents", LiferayExtensionErrorKeys.KEY_SUCCESS);
        return new ActionResponseClass(response.getStatusCode(), response.getStatusMessage());
    }


    /**
     * Renders the specific action.
     *
     * @param mapping the mapping
     * @param form the form
     * @param config the config
     * @param req the req
     * @param res the res
     * @return the action forward
     */
    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.action.GenericAction#renderSpecific(org.apache.struts.action. ActionMapping, org.apache.struts.action.ActionForm,
     * javax.portlet.PortletConfig, javax.portlet.RenderRequest, javax.portlet.RenderResponse)
     */
    @Override
    public ActionForward renderSpecific(ActionMapping mapping, ActionForm form, PortletConfig config, RenderRequest req, RenderResponse res)
    {
        ThemeDisplay themeDisplayObj = (ThemeDisplay) req.getAttribute(WebKeys.THEME_DISPLAY);
        themeDisplayObj.setIncludeServiceJs(true);
        return super.renderSpecific(mapping, form, config, req, res);
    }


    /**
     * Updates the user.
     * 
     * @param actionRequest the action request
     * @return the object[]
     * @throws Exception the exception
     */
    protected Object[] updateUser(ActionRequest actionRequest) throws Exception
    {
        String cmd = ParamUtil.getString(actionRequest, "CMD");
        ThemeDisplay themeDisplay = (ThemeDisplay) actionRequest.getAttribute(WebKeys.THEME_DISPLAY);
        String password1 = ParamUtil.getString(actionRequest, "password");
        String password2 = ParamUtil.getString(actionRequest, "confirmPassword");
        String reminderQueryQuestion = ParamUtil.getString(actionRequest, "reminderQueryQuestion");
        String reminderQueryAnswer = ParamUtil.getString(actionRequest, "reminderQueryAnswer");
        boolean autoScreenName = ParamUtil.getBoolean(actionRequest, "autoScreenName", false);
        String screenName = ParamUtil.getString(actionRequest, "screenName");
        String emailAddress = ParamUtil.getString(actionRequest, "email");
        String openId = ParamUtil.getString(actionRequest, "openId");
        String languageId = ParamUtil.getString(actionRequest, "language");
        String timeZoneId = themeDisplay.getTimeZone().getID();
        String greeting = ParamUtil.getString(actionRequest, "greeting");
        String firstName = ParamUtil.getString(actionRequest, "firstName");
        String middleName = ParamUtil.getString(actionRequest, "middleName");
        String lastName = ParamUtil.getString(actionRequest, "lastName");
        int prefixId = ParamUtil.getInteger(actionRequest, "prefixId");
        int suffixId = ParamUtil.getInteger(actionRequest, "suffixId");
        boolean male = ParamUtil.getBoolean(actionRequest, "male", true);
        int birthdayMonth = ParamUtil.getInteger(actionRequest, "birthdayMonth", 01);
        int birthdayDay = ParamUtil.getInteger(actionRequest, "birthdayDay", 01);
        int birthdayYear = ParamUtil.getInteger(actionRequest, "birthdayYear", 1970);
        String comments = ParamUtil.getString(actionRequest, "comments");
        String smsSn = ParamUtil.getString(actionRequest, "smsSn");
        String aimSn = ParamUtil.getString(actionRequest, "aimSn");
        String facebookSn = ParamUtil.getString(actionRequest, "facebookSn");
        String icqSn = ParamUtil.getString(actionRequest, "icqSn");
        String jabberSn = ParamUtil.getString(actionRequest, "jabberSn");
        String msnSn = ParamUtil.getString(actionRequest, "msnSn");
        String mySpaceSn = ParamUtil.getString(actionRequest, "mySpaceSn");
        String skypeSn = ParamUtil.getString(actionRequest, "skypeSn");
        String twitterSn = ParamUtil.getString(actionRequest, "twitterSn");
        String ymSn = ParamUtil.getString(actionRequest, "ymSn");
        String jobTitle = ParamUtil.getString(actionRequest, "jobTitle");
        long passwordPolicy = ParamUtil.getLong(actionRequest, "passwordPolicy");
        long groupId = ParamUtil.getLong(actionRequest, "communities");
        long affiliateIndex = ParamUtil.getLong(actionRequest, "affiliateIndex", 0L);
        long groupIds[] = null;
        if (groupId != 0)
        {
            groupIds = new long[]
            {groupId};
        }
        long[] organizationIds = getLongArray(actionRequest, "organizationsSearchContainerPrimaryKeys");
        long[] roleIds = getLongArray(actionRequest, "liferayRoleId");
        List<UserGroupRole> userGroupRoles = getUserGroupRoles(actionRequest);
        long[] userGroupIds = getLongArray(actionRequest, "userGroupsSearchContainerPrimaryKeys");
        boolean sendEmail = true;
        List<Address> addresses = EnterpriseAdminUtil.getAddresses(actionRequest);
        List<EmailAddress> emailAddresses = EnterpriseAdminUtil.getEmailAddresses(actionRequest);
        List<Phone> phones = EnterpriseAdminUtil.getPhones(actionRequest);
        List<Website> websites = EnterpriseAdminUtil.getWebsites(actionRequest);
        List<AnnouncementsDelivery> announcementsDeliveries = getAnnouncementsDeliveries(actionRequest);
        ServiceContext serviceContext = ServiceContextFactory.getInstance(User.class.getName(), actionRequest);
        User user = null;
        String oldScreenName = StringPoolExt.BLANK;
        
        
        
        if (cmd.equals("processCreate"))
        {
            // Add user
            SystemUserExtended extendedUser = (SystemUserExtended) UIHelper.getObject(actionRequest, SystemUserExtendedImpl.class);
            extendedUser.setMobile(ParamUtil.getLong(actionRequest, "phoneNumber3",0));
            User creatorUser = PortalUtil.getUser(actionRequest);
            user = SystemUserExtendedLocalServiceUtil.addUser(creatorUser.getUserId(), themeDisplay.getCompanyId(), false, password1, password2,
                    autoScreenName, screenName, emailAddress, openId, themeDisplay.getLocale(), languageId, timeZoneId, firstName, middleName,
                    lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, jobTitle, groupIds, organizationIds, roleIds,
                    userGroupIds, sendEmail, addresses, emailAddresses, phones, websites, announcementsDeliveries, serviceContext, passwordPolicy,
                    extendedUser);
            // generateAuditTrails(actionRequest, user, ADD);
        }
        else if (cmd.equals("processAccountUpdate"))
        {// Update user
            user = PortalUtil.getSelectedUser(actionRequest, false);
            SystemUserExtended extendedUser = (SystemUserExtended) UIHelper.getObject(actionRequest, SystemUserExtendedImpl.class);
            extendedUser.setUserId(user.getUserId());
            extendedUser.setMobile(ParamUtil.getLong(actionRequest, "phoneNumber3",0));
            try
            {
                SystemUserExtended extendedUserActual = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
                UIHelper.copyBean(extendedUserActual, extendedUser, actionRequest);
                extendedUser = extendedUserActual;
            }
            catch (Exception ex)
            {
            }
            String oldPassword = AdminUtil.getUpdateUserPassword(actionRequest, user.getUserId());
            String tempOldScreenName = user.getScreenName();
            if (user.getPasswordPolicy() != null)
            {
                passwordPolicy = user.getPasswordPolicy().getPasswordPolicyId();
            }
            user = SystemUserExtendedLocalServiceUtil.updateMyAccount(user.getUserId(), oldPassword, password1, password2, false,
                    reminderQueryQuestion, reminderQueryAnswer, screenName, emailAddress, openId, languageId, timeZoneId, greeting, comments,
                    firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, smsSn, aimSn, facebookSn,
                    icqSn, jabberSn, msnSn, mySpaceSn, skypeSn, twitterSn, ymSn, jobTitle, groupIds, organizationIds, roleIds, userGroupRoles,
                    userGroupIds, addresses, emailAddresses, phones, websites, announcementsDeliveries, serviceContext, passwordPolicy, extendedUser);
            // generateAuditTrails(actionRequest, user, UPDATE);
            if (!tempOldScreenName.equals(user.getScreenName()))
            {
                oldScreenName = tempOldScreenName;
            }
            if (user.getUserId() == themeDisplay.getUserId())
            {
                // Reset the locale
                HttpServletRequest request = PortalUtil.getHttpServletRequest(actionRequest);
                HttpSession session = request.getSession();
                session.removeAttribute(Globals.LOCALE_KEY);
                // Clear cached portlet responses
                PortletSession portletSession = actionRequest.getPortletSession();
                InvokerPortletImpl.clearResponses(portletSession);
                // Password
                if (Validator.isNotNull(password1))
                {
                    portletSession.setAttribute(WebKeys.USER_PASSWORD, password1, PortletSession.APPLICATION_SCOPE);
                }
            }
        }
        else
        {
            // Update user
            user = PortalUtil.getSelectedUser(actionRequest, false);
            SystemUserExtended extendedUser = (SystemUserExtended) UIHelper.getObject(actionRequest, SystemUserExtendedImpl.class);
            extendedUser.setUserId(user.getUserId());
            extendedUser.setMobile(ParamUtil.getLong(actionRequest, "phoneNumber3",0));
            try
            {
                SystemUserExtended extendedUserActual = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
                UIHelper.copyBean(extendedUserActual, extendedUser, actionRequest);
                extendedUser = extendedUserActual;
            }
            catch (Exception ex)
            {
            }
            String oldPassword = AdminUtil.getUpdateUserPassword(actionRequest, user.getUserId());
            String tempOldScreenName = user.getScreenName();
            user = SystemUserExtendedLocalServiceUtil.updateUser(user.getUserId(), oldPassword, password1, password2, false, reminderQueryQuestion,
                    reminderQueryAnswer, screenName, emailAddress, openId, languageId, timeZoneId, greeting, comments, firstName, middleName,
                    lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, smsSn, aimSn, facebookSn, icqSn, jabberSn, msnSn,
                    mySpaceSn, skypeSn, twitterSn, ymSn, jobTitle, groupIds, organizationIds, roleIds, userGroupRoles, userGroupIds, addresses,
                    emailAddresses, phones, websites, announcementsDeliveries, serviceContext, passwordPolicy, extendedUser);
            // generateAuditTrails(actionRequest, user, UPDATE);
            if (!tempOldScreenName.equals(user.getScreenName()))
            {
                oldScreenName = tempOldScreenName;
            }
            if (user.getUserId() == themeDisplay.getUserId())
            {
                // Reset the locale
                HttpServletRequest request = PortalUtil.getHttpServletRequest(actionRequest);
                HttpSession session = request.getSession();
                session.removeAttribute(Globals.LOCALE_KEY);
                // Clear cached portlet responses
                PortletSession portletSession = actionRequest.getPortletSession();
                InvokerPortletImpl.clearResponses(portletSession);
                // Password
                if (Validator.isNotNull(password1))
                {
                    portletSession.setAttribute(WebKeys.USER_PASSWORD, password1, PortletSession.APPLICATION_SCOPE);
                }
            }
        }
        boolean userActiveFlag=user.getActive();
        boolean userLockoutFlag=user.getLockout();
        if(!StringUtils.isEmpty(actionRequest.getParameter("userActive"))){
        	userActiveFlag = ParamUtil.getBoolean(actionRequest, "userActive");
        }
        if(!StringUtils.isEmpty(actionRequest.getParameter("userLockout"))){
        	userLockoutFlag = ParamUtil.getBoolean(actionRequest, "userLockout");
        }
        User updateActive = UserLocalServiceUtil.updateActive(user.getUserId(), userActiveFlag);
        UserLocalServiceUtil.updateLockout(updateActive, userLockoutFlag);
        UserLocalServiceUtil.updateAgreedToTermsOfUse(user.getUserId(), true);
        return new Object[]
        {user, oldScreenName};
    }


    /**
     * Returns the long array.
     * 
     * @param portletRequest the portlet request
     * @param name the name
     * @return the long array
     */
    protected long[] getLongArray(PortletRequest portletRequest, String name)
    {
        String value = portletRequest.getParameter(name);
        String values[] = null;
        if (value == null || value.equals(""))
        {
            return new long[]{};
        }
        else
        {
            values = value.split(",", -1);
        }
        return GetterUtil.getLongValues(values);
    }


    /**
     * Returns the announcement deliveries.
     * 
     * @param actionRequest the action request
     * @return the announcements deliveries
     */
    protected List<AnnouncementsDelivery> getAnnouncementsDeliveries(ActionRequest actionRequest)
    {
        List<AnnouncementsDelivery> announcementsDeliveries = new ArrayList<AnnouncementsDelivery>();
        return announcementsDeliveries;
    }


    /**
     * Returns the user group roles.
     * 
     * @param portletRequest the portlet request
     * @return the user group roles
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public static List<UserGroupRole> getUserGroupRoles(PortletRequest portletRequest) throws SystemException, PortalException
    {
        List<UserGroupRole> userGroupRoles = new UniqueList<UserGroupRole>();
        long[] groupRolesRoleIds = StringUtil.split(ParamUtil.getString(portletRequest, "groupRolesRoleIds"), 0L);
        long[] groupRolesGroupIds = StringUtil.split(ParamUtil.getString(portletRequest, "groupRolesGroupIds"), 0L);
        if (groupRolesGroupIds.length != groupRolesRoleIds.length)
        {
            return userGroupRoles;
        }
        User user = PortalUtil.getSelectedUser(portletRequest, false);
        long userId = 0;
        if (user != null)
        {
            userId = user.getUserId();
        }
        for (int i = 0; i < groupRolesGroupIds.length; i++)
        {
            if ((groupRolesGroupIds[i] == 0) || (groupRolesRoleIds[i] == 0))
            {
                continue;
            }
            UserGroupRole userGroupRole = new UserGroupRoleLocal();
            Role entityImpl = RoleLocalServiceUtil.createRole(0L);
            userGroupRole.setUserId(userId);
            userGroupRole.setGroupId(groupRolesGroupIds[i]);
            userGroupRole.setRoleId(groupRolesRoleIds[i]);
            userGroupRoles.add(userGroupRole);
        }
        return userGroupRoles;
    }
}