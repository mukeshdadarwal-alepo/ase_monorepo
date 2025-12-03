package com.alepo.product.ase.extensions.action;

import static com.alepo.se.extension.constants.LiferayExtensionErrorKeys.ADD_AGENT_FAILED;
import static com.alepo.se.extension.constants.LiferayExtensionErrorKeys.KEY_FAILED_TO_UPDATE_PASSWORD;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.alepo.se.extension.model.RoleMapping;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.RoleMappingLocalServiceUtil;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.taglib.util.OTPIPBindingSettingsVO;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.announcements.kernel.model.AnnouncementsDelivery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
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
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.model.Address;
import com.liferay.portal.kernel.model.CompanyConstants;
import com.liferay.portal.kernel.model.EmailAddress;
import com.liferay.portal.kernel.model.PasswordPolicy;
import com.liferay.portal.kernel.model.Phone;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.UserGroupRole;
import com.liferay.portal.kernel.model.Website;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.PasswordPolicyLocalServiceUtil;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.service.UserGroupRoleLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.util.WebKeys;
import com.liferay.portal.kernel.workflow.WorkflowConstants;
import com.liferay.portlet.admin.util.AdminUtil;
import com.liferay.users.admin.kernel.util.UsersAdminUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import javax.portlet.ActionRequest;
import javax.portlet.PortletRequest;
import javax.portlet.PortletSession;
import javax.portlet.PortletURL;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;


/**
 * The AgentDetailsAction class is responsible for handling CRUD (Create, Read, Update,
 * Delete) operations for agent details within a portlet environment. It extends the
 * GenericCRUDPortlet class, leveraging its generic capabilities while providing
 * additional logic specific to agents.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public class AgentDetailsAction extends GenericCRUDPortlet
{

    /**
     * Processes a specific type of action request for a given entity and constructs a
     * response. This method is designed to handle specialized requests that are tailored
     * to the needs of the specific entity class provided.
     *
     * @param req The action request object containing the data pertinent to the specific
     *            action.
     * @param url The PortletURL to which the user may be redirected after the action is
     *            processed.
     * @param entity The Class object representing the type of entity the action is
     *            targeted at.
     * @return An instance of ActionResponseClass containing the response to the action
     *         request.
     * @throws Exception If any error occurs during the processing of the action
     *             request. @AIGeneratedComment.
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
            else if (cmd.equals("import"))
            {
                UsersImportAction usersImportAction = new UsersImportAction();
                return usersImportAction.processSpecific(req, url, entity);
            }else if (cmd.equals("addSystemUser"))
            {
                return super.processSpecific(req, url, entity);
            }else if (cmd.equals("updateSystemUser"))
            {
                return super.processSpecific(req, url, entity);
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
            if (e instanceof UserScreenNameException.MustNotBeDuplicate)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "the-screen-name-you-requested-is-already-taken"));
            }
            else if (e instanceof UserScreenNameException.MustNotBeReserved)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "the-screen-name-you-requested-is-reserved"));
            }
            else if (e instanceof UserScreenNameException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "Please enter a valid User ID."));
            }
            else if (e instanceof UserEmailAddressException.MustNotBeDuplicate)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "the-email-address-you-requested-is-already-taken"));
            }
            else if (e instanceof UserEmailAddressException.MustNotBeReserved)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "the-email-address-you-requested-is-reserved"));
            }
            else if (e instanceof UserEmailAddressException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "please-enter-a-valid-email-address"));
            }
            else if (e.getCause().getMessage().contains("UQ_systemuserextended_mobile"))
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), LiferayExtensionErrorKeys.KEY_MOBILE_NUMBER_ALREADY_EXISTS_ERROR));
            }
            else if (e instanceof ContactNameException.MustHaveFirstName)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "please-enter-a-valid-first-name"));
            }
            else if (e instanceof ContactNameException.MustHaveLastName)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "please-enter-a-valid-last-name"));
            }
            else if (e instanceof UserIdException)
            {
                throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                        LanguageUtil.get(PortalUtil.getLocale(request), "the-user-id-you-requested-is-already-taken"));
            }
            else if (e instanceof UserIdException.MustNotBeReserved)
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
                if (upe instanceof UserPasswordException.MustNotBeRecentlyUsed)
                {
                    long userId = ParamUtil.getLong(req, "p_u_i_d");
                    PasswordPolicy passwordPolicy = PasswordPolicyLocalServiceUtil.getPasswordPolicyByUserId(userId);
                    throw new AlepoCustomException(ADD_AGENT_FAILED, LanguageUtil.format(request.getLocale(),
                            "that-password-has-already-been-used-please-enter-in-a-different-password", passwordPolicy.getHistoryCount()), e);
                }
                else if (upe instanceof UserPasswordException.MustNotBeTrivial)
                {
                    throw new AlepoCustomException("", ADD_AGENT_FAILED, e, LanguageUtil.get(PortalUtil.getLocale(request),
                            "that-password-uses-common-words-please-enter-in-a-password-that-is-harder-to-guess-i-e-contains-a-mix-of-numbers-and-letters"));
                }
                else if (upe instanceof UserPasswordException.MustNotBeNull)
                {
                    throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                            LanguageUtil.get(PortalUtil.getLocale(request), "that-password-is-invalid-please-enter-in-a-different-password"));
                }
                else if (upe instanceof UserPasswordException.MustBeLonger)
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
                if (upe instanceof UserPasswordException.MustNotBeChanged)
                {
                    throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                            LanguageUtil.get(PortalUtil.getLocale(request), "your-password-cannot-be-changed"));
                }
                else if (upe instanceof UserPasswordException.MustNotBeEqualToCurrent)
                {
                    throw new AlepoCustomException("", KEY_FAILED_TO_UPDATE_PASSWORD);
                }
                if (upe instanceof UserPasswordException.MustNotBeChangedYet)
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
                else if (upe instanceof UserPasswordException.MustMatch)
                {
                    throw new AlepoCustomException("", ADD_AGENT_FAILED, e, LanguageUtil.get(PortalUtil.getLocale(request),
                            "the-passwords-you-entered-do-not-match-each-other-please-re-enter-your-password"));
                }
            }
            else if (ex instanceof AlepoRollBackException)
            {
                if (LiferayExtensionErrorKeys.KEY_WRONG_ROLE_ERROR.equals(ex.getMessage()))
                {
                    throw new AlepoCustomException("", ADD_AGENT_FAILED, e,
                            LanguageUtil.get(PortalUtil.getLocale(request), "You have selected wrong role for the agent"));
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
     * Handles the action request to change a user's password. This method includes
     * validation of the current password, enforcement of password policies, and updating
     * the password.
     *
     * @param req The action request object containing the user's current and new password
     *            information.
     * @return An instance of ActionResponseClass indicating the success or failure of the
     *         password change.
     * @throws Exception If an error occurs during the password change
     *             process. @AIGeneratedComment.
     */
    private ActionResponseClass processChangePassword(ActionRequest req) throws Exception
    {
        long userId = ParamUtil.getLong(req, "p_u_i_d");
        String oldPassword = ParamUtil.getString(req, "oldPassword");
        String password = ParamUtil.getString(req, "password");
        String confirmPassword = ParamUtil.getString(req, "confirmPassword");
        boolean passwordReset = ParamUtil.getBoolean(req, "passwordReset");
        if (!StringUtils.isEmpty(oldPassword))
        {
            User user1 = UserLocalServiceUtil.getUser(userId);
            long authticatedUserId = UserLocalServiceUtil.authenticateForBasic(CompanyThreadLocal.getCompanyId(), CompanyConstants.AUTH_TYPE_SN,
                    user1.getScreenName(), oldPassword);
            if (authticatedUserId == 0)
                throw new AlepoCustomException("", LiferayExtensionErrorKeys.KEY_PASSWORDS_DO_NOT_MATCH_ERROR);
        }
        DelegateResponse response = new DelegateResponse();
        try
        {
            UserLocalServiceUtil.updatePassword(userId, password, confirmPassword, passwordReset);
            response.setStatusKey("agentChangePassword", LiferayExtensionErrorKeys.KEY_SUCCESS);
            return new ActionResponseClass(response.getStatusCode(), response.getStatusMessage());
        }
        catch (PortalException ex)
        {
            response.setStatusKey("agentChangePassword", LiferayExtensionErrorKeys.KEY_FAILED);
            return new ActionResponseClass(response.getStatusCode(), ex.getMessage());
        }
    }


    /**
     * Processes the one-time password (OTP) and IP binding settings for a user based on
     * the action request data. This private method is used to update security settings
     * related to OTP and IP restrictions.
     *
     * @param req The action request object containing the OTP and IP binding
     *            configuration data.
     * @return An instance of ActionResponseClass reflecting the result of the
     *         processing. @AIGeneratedComment.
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
     * Initiates the process of deleting a user from the system based on the information
     * provided in the action request. This method encapsulates the business logic for
     * removing a user and handling any associated cleanup tasks.
     *
     * @param req The action request object containing the necessary information to delete
     *            the user.
     * @return An instance of ActionResponseClass indicating the outcome of the delete
     *         operation.
     * @throws Exception If the deletion process encounters any
     *             issues. @AIGeneratedComment.
     */
    public ActionResponseClass processDeleteUser(ActionRequest req) throws Exception
    {
        String[] pKeys = ParamUtil.getStringValues(req, "deleteItem[]");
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
     * Processes the action request to update a user's information in the system. This
     * method handles the logic for updating user details based on the data provided in
     * the actionRequest.
     *
     * @param actionRequest The action request object containing the user's update
     *            information.
     * @return An array of Objects containing the results of the update operation.
     * @throws Exception If an error occurs during the update
     *             process. @AIGeneratedComment.
     */
    @SuppressWarnings("deprecation")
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
        String emailAddress = ParamUtil.getString(actionRequest, "emailAddress");
        if (emailAddress == null || emailAddress.isEmpty()) {
            emailAddress = ParamUtil.getString(actionRequest, "email");
        }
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
            groupIds = new long[]{groupId};
        }
        long[] organizationIds = getLongArray(actionRequest, "organizationsSearchContainerPrimaryKeys");
        long[] roleIds = getLongArray(actionRequest, "liferayRoleId");
        List<UserGroupRole> userGroupRoles = getUserGroupRoles(actionRequest);
        long[] userGroupIds = getLongArray(actionRequest, "userGroupsSearchContainerPrimaryKeys");
        boolean sendEmail = true;
        List<Address> addresses = UsersAdminUtil.getAddresses(actionRequest);
        List<EmailAddress> emailAddresses = UsersAdminUtil.getEmailAddresses(actionRequest);
        List<Phone> phones = UsersAdminUtil.getPhones(actionRequest);
        List<Website> websites = UsersAdminUtil.getWebsites(actionRequest);
        List<AnnouncementsDelivery> announcementsDeliveries = getAnnouncementsDeliveries(actionRequest);
        // Configuring the CustomFields
        String source = ParamUtil.getString(actionRequest, "source");
        ServiceContext serviceContext = ServiceContextFactory.getInstance(User.class.getName(), actionRequest);
        if (!source.isEmpty())
        {
            serviceContext.getExpandoBridgeAttributes().putIfAbsent("source", source);
        }
        User user = null;
        String oldScreenName = StringPoolExt.BLANK;
        if (cmd.equals("processCreate"))
        {
            // Add user
            SystemUserExtended extendedUser = (SystemUserExtended) UIHelper.getObject(actionRequest,
                    UIHelper.returnEntityIMPL(SystemUserExtended.class));
            extendedUser.setMobile(ParamUtil.getLong(actionRequest, "phoneNumber3", 0));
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
            SystemUserExtended extendedUser = (SystemUserExtended) UIHelper.getObject(actionRequest,
                    UIHelper.returnEntityIMPL(SystemUserExtended.class));
            extendedUser.setUserId(user.getUserId());
            extendedUser.setMobile(ParamUtil.getLong(actionRequest, "phoneNumber3", 0));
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
            if (!tempOldScreenName.equals(user.getScreenName()))
            {
                oldScreenName = tempOldScreenName;
            }
            if (user.getUserId() == themeDisplay.getUserId())
            {
                // Reset the locale
                HttpServletRequest request = PortalUtil.getHttpServletRequest(actionRequest);
                HttpSession session = request.getSession();
                // TODO: check for the use of Globals.LOCALE_KEY
                // session.removeAttribute(Globals.LOCALE_KEY);
                // Clear cached portlet responses
                PortletSession portletSession = actionRequest.getPortletSession();
                // TODO:check for the use of InvokerPortletImpl.clearResponses()
                // InvokerPortletImpl.clearResponses(portletSession);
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
            SystemUserExtended extendedUser = (SystemUserExtended) UIHelper.getObject(actionRequest,
                    UIHelper.returnEntityIMPL(SystemUserExtended.class));
            extendedUser.setUserId(user.getUserId());
            extendedUser.setMobile(ParamUtil.getLong(actionRequest, "phoneNumber3", 0));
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
                // TODO:check for the use of Globals.LOCALE_KEY
                // session.removeAttribute(Globals.LOCALE_KEY);
                // Clear cached portlet responses
                PortletSession portletSession = actionRequest.getPortletSession();
                // TODO:check for the use of InvokerPortletImpl.clearResponses()
                // InvokerPortletImpl.clearResponses(portletSession);
                // Password
                if (Validator.isNotNull(password1))
                {
                    portletSession.setAttribute(WebKeys.USER_PASSWORD, password1, PortletSession.APPLICATION_SCOPE);
                }
            }
        }
        boolean userActiveFlag = user.isActive();
        boolean userLockoutFlag = user.getLockout();
        if (!StringUtils.isEmpty(actionRequest.getParameter("userActive")))
        {
            userActiveFlag = ParamUtil.getBoolean(actionRequest, "userActive");
        }
        if (!StringUtils.isEmpty(actionRequest.getParameter("userLockout")))
        {
            userLockoutFlag = ParamUtil.getBoolean(actionRequest, "userLockout");
        }
        int status = userActiveFlag ? WorkflowConstants.STATUS_APPROVED : WorkflowConstants.STATUS_INACTIVE;
        user.setStatus(status);
        UserLocalServiceUtil.updateStatus(user.getUserId(), status, serviceContext);
        UserLocalServiceUtil.updateLockout(user, userLockoutFlag);
        UserLocalServiceUtil.updateAgreedToTermsOfUse(user.getUserId(), true);
        return new Object[]{user, oldScreenName};
    }


    /**
     * Extracts an array of long values from the portlet request parameters. The method
     * looks for a parameter with the given name and attempts to parse it into an array of
     * longs.
     *
     * @param portletRequest The request object representing the client's request to the
     *            portlet.
     * @param name The name of the parameter to retrieve from the request.
     * @return An array of long values parsed from the request
     *         parameter. @AIGeneratedComment.
     */
    @SuppressWarnings("deprecation")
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
     * Obtains a list of AnnouncementsDelivery objects for the user associated with the
     * provided action request. These objects contain information about how announcements
     * are delivered to the user.
     *
     * @param actionRequest The action request object containing data from the client's
     *            request.
     * @return A list of AnnouncementsDelivery objects for the current
     *         user. @AIGeneratedComment.
     */
    protected List<AnnouncementsDelivery> getAnnouncementsDeliveries(ActionRequest actionRequest)
    {
        List<AnnouncementsDelivery> announcementsDeliveries = new ArrayList<AnnouncementsDelivery>();
        return announcementsDeliveries;
    }


    /**
     * Retrieves a list of UserGroupRole objects associated with the user making the
     * portlet request. This method is typically used to determine the roles and
     * permissions of the user within the portal.
     *
     * @param portletRequest The request object representing the client's request to the
     *            portlet.
     * @return A List of UserGroupRole objects representing the roles assigned to the user
     *         of the portlet request.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-level error occurs. @AIGeneratedComment.
     */
    public static List<UserGroupRole> getUserGroupRoles(PortletRequest portletRequest) throws SystemException, PortalException
    {
        List<UserGroupRole> userGroupRoles = UserGroupRoleLocalServiceUtil.getUserGroupRoles(0L);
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
            UserGroupRole userGroupRole = UserGroupRoleLocalServiceUtil.createUserGroupRole(0L);
            userGroupRole.setUserId(userId);
            userGroupRole.setGroupId(groupRolesGroupIds[i]);
            userGroupRole.setRoleId(groupRolesRoleIds[i]);
            userGroupRoles.add(userGroupRole);
        }
        return userGroupRoles;
    }
}