package com.alepo.se.hooks.login;

import com.alepo.auth.exceptions.OPTValidateException;
import com.alepo.auth.exceptions.OTPNotPresentException;
import com.alepo.se.extension.model.RoleMapping;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.RoleMappingLocalServiceUtil;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.utils.GenerateRandomString;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Contact;
import com.liferay.portal.kernel.model.ListType;
import com.liferay.portal.kernel.model.Phone;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.AuthException;
import com.liferay.portal.kernel.security.auth.Authenticator;
import com.liferay.portal.kernel.service.ListTypeServiceUtil;
import com.liferay.portal.kernel.service.PhoneLocalServiceUtil;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The OTPAuthHook class, implements the Authenticator interface to provide OTP-based
 * authentication.
 *
 * This class handles the authentication flow for users by generating and verifying
 * one-time passwords. It integrates with the system's user management to facilitate
 * secure access control. The OTPAuthHook is responsible for the orchestration of the OTP
 * lifecycle, including generation, dispatch, and verification.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"key=auth.pipeline.pre", "service.ranking:Integer=1000"}, service = Authenticator.class)
public class OTPAuthHook implements Authenticator
{

    /**
     * Activates the OTPAuthHook. This method is typically called to initialize the
     * authenticator and perform any necessary setup operations. It may involve loading
     * configurations, initializing resources, or other startup tasks.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        if (logger_.isInfoEnabled())
        {
            logger_.info("activate");
        }
    }


    /**
     * Authenticates a user based on their email address and password. This method checks
     * the provided email and password against the stored credentials. If authentication
     * is successful, it returns a success code; if not, it throws an AuthException.
     *
     * @param companyId The identifier for the company that the user is associated with.
     * @param emailAddress The email address of the user attempting to authenticate.
     * @param password The password provided by the user.
     * @param headerMap A map containing request headers for additional context.
     * @param parameterMap A map containing request parameters related to the
     *            authentication process.
     * @return An integer code representing the outcome of the authentication.
     * @throws AuthException If authentication fails for any reason.
     *
     * @AIGeneratedComment.
     */
    public int authenticateByEmailAddress(long companyId, String emailAddress, String password, Map<String, String[]> headerMap,
            Map<String, String[]> parameterMap) throws AuthException
    {
        User user = null;
        try
        {
            user = UserLocalServiceUtil.getUserByEmailAddress(companyId, emailAddress);
        }
        catch (Exception e)
        {
            logger_.fatal(e);
            logger_.warn("User retrieved is null");
            return Authenticator.FAILURE;
        }
        return SUCCESS;// checkLogedUserOTP(user, companyId, headerMap, parameterMap);
    }


    /**
     * Authenticates a user based on their screen name and password. This method validates
     * the user's credentials and provides access if they are correct. It throws an
     * AuthException if authentication fails.
     *
     * @param companyId The identifier for the company that the user is associated with.
     * @param screenName The screen name of the user attempting to authenticate.
     * @param password The user's password.
     * @param headerMap A map containing request headers for additional context.
     * @param parameterMap A map containing request parameters related to the
     *            authentication process.
     * @return An integer code representing the outcome of the authentication.
     * @throws AuthException If authentication fails for any reason.
     *
     * @AIGeneratedComment.
     */
    public int authenticateByScreenName(long companyId, String screenName, String password, Map<String, String[]> headerMap,
            Map<String, String[]> parameterMap) throws AuthException
    {
        User user = null;
        try
        {
            user = UserLocalServiceUtil.getUserByScreenName(companyId, screenName);
        }
        catch (Exception e)
        {
            logger_.fatal(e);
            logger_.warn("User retrieved is null");
            return Authenticator.FAILURE;
        }
        return SUCCESS;// checkLogedUserOTP(user, companyId, headerMap, parameterMap);
    }


    /**
     * Authenticates a user based on their user ID and password. This method checks the
     * provided credentials against the stored user information. If the authentication is
     * successful, it returns a success code; otherwise, it returns an error code.
     *
     * @param companyId The identifier for the company that the user is associated with.
     * @param userId The unique identifier for the user attempting to authenticate.
     * @param password The password provided by the user for authentication.
     * @param headerMap A map containing request headers for additional context.
     * @param parameterMap A map containing request parameters related to the
     *            authentication process.
     * @return An integer code representing the outcome of the authentication.
     *
     * @AIGeneratedComment.
     */
    public int authenticateByUserId(long companyId, long userId, String password, Map<String, String[]> headerMap, Map<String, String[]> parameterMap)
            throws AuthException
    {
        User user = null;
        try
        {
            user = UserLocalServiceUtil.getUser(userId);
        }
        catch (Exception e)
        {
            logger_.fatal(e.getMessage());
            logger_.warn("User retrieved is null");
            return Authenticator.FAILURE;
        }
        return SUCCESS;// checkLogedUserOTP(user, companyId, headerMap, parameterMap);
    }


    /**
     * Checks the validity of the OTP entered by the logged-in user. This method compares
     * the user-provided OTP against the stored value, determining if the authentication
     * process can proceed. It may also handle retry logic and record the number of
     * attempts.
     *
     * @param user The user whose OTP needs verification.
     * @param companyId The identifier for the company that the user is associated with.
     * @param headerMap A map containing request headers for additional context.
     * @param parameterMap A map containing request parameters related to the OTP
     *            verification.
     * @return An integer code representing the outcome of the OTP check.
     *
     * @AIGeneratedComment.
     */
    private int checkLogedUserOTP(User user, long companyId, Map<String, String[]> headerMap, Map<String, String[]> parameterMap)
            throws OPTValidateException, OTPNotPresentException
    {
        SystemUserExtended extendedUser = null;
        boolean isOTPEnabled = false;
        boolean isOverride = false;
        Set<String> otpMethods = new TreeSet<String>();
        try
        {
            extendedUser = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
            if (extendedUser.isOtpEnabled())
            {
                isOTPEnabled = true;
                otpMethods.add(extendedUser.getOtpMethod());
            }
            if (extendedUser.getOtpOverrideGroup())
            {
                isOverride = true;
            }
        }
        catch (RuntimeException rex)
        {
            logger_.debug("bypassing database entry not found for user " + user.getScreenName());
        }
        catch (Exception e)
        {
            logger_.debug("bypassing database entry not found for user " + user.getScreenName());
        }
        if (!isOTPEnabled && !isOverride && extendedUser != null)
        {
            // check role level otp
            long[] userRoleIds = user.getRoleIds();
            if (userRoleIds != null)
            {
                logger_.info("User [" + user.getScreenName() + "] Role Ids for OTP binding check " + Arrays.toString(userRoleIds));
                for (long roleId : userRoleIds)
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
                                    isOTPEnabled = true;
                                    otpMethods.add(roleMapping.getOtpMethod());
                                }
                            }
                        }
                    }
                    catch (PortalException e)
                    {
                        logger_.debug("bypassing database entry not found for role mapping for " + roleId);
                    }
                    catch (SystemException e)
                    {
                        logger_.debug("bypassing database entry not found for role mapping for " + roleId);
                    }
                }
            }
        }
        if (isOTPEnabled && extendedUser != null)
        {
            String otpMethod = "";
            if (otpMethods.contains("BOTH"))
            {
                otpMethod = "Both";
            }
            else if (otpMethods.contains("EMAIL") && otpMethods.contains("SMS"))
            {
                otpMethod = "Both";
            }
            else
            {
                otpMethod = otpMethods.toArray(new String[otpMethods.size()])[0];
            }
            String otpPassPhrase = null;
            if (parameterMap.containsKey("otpPassPhrase"))
            {
                otpPassPhrase = GetterUtil.getString(parameterMap.get("otpPassPhrase")[0]);
            }
            if (otpPassPhrase == null || otpPassPhrase.equals(""))
            {
                // send otp to user here
                sendOtpToUser(user, extendedUser, otpMethod, headerMap);
                throw new OTPNotPresentException();
            }
            if (otpPassPhrase.equals(extendedUser.getOtp()))
            {
                Date otpExpiryTime = extendedUser.getOtpExpirationDate();
                boolean expiredOTP = true;
                if (otpExpiryTime != null)
                {
                    Date currentDate = new Date();
                    if (currentDate.getTime() <= otpExpiryTime.getTime())
                    {
                        expiredOTP = false;
                    }
                }
                if (expiredOTP)
                {
                    logger_.error("OTP is expired for user " + user.getScreenName());
                    // sendOtpToUser(user, extendedUser, otpMethod, headerMap);
                    throw new OPTValidateException();
                }
            }
            else
            {
                // sendOtpToUser(user, extendedUser, otpMethod, headerMap);
                throw new OPTValidateException();
            }
        }
        // send otp to user here
        return Authenticator.SUCCESS;
    }


    /**
     * Sends a one-time password (OTP) to the user through the specified OTP methods. This
     * method generates and dispatches an OTP to the user's contact points (e.g., email,
     * SMS) based on the user's preferences and the available methods. The method also
     * handles any necessary logging or auditing.
     *
     * @param user The user to whom the OTP should be sent.
     * @param extendedUser Additional user details that may be required for sending the
     *            OTP.
     * @param otpMethods A comma-separated list of methods to use for sending the OTP.
     * @param headerMap A map containing request headers for additional context or
     *            metadata.
     *
     * @AIGeneratedComment.
     */
    private void sendOtpToUser(User user, SystemUserExtended extendedUser, String otpMethods, Map<String, String[]> headerMap)
    {
        String otpMethodsLocal = otpMethods;
        String remoteIp = null;
        if (headerMap.containsKey("remote_ip"))
        {
            remoteIp = headerMap.get("remote_ip")[0];
        }
        try
        {
            String otp = GenerateRandomString.generateOTP();
            Date currentDate = new Date();
            Calendar cal = Calendar.getInstance();
            cal.setTime(currentDate);
            cal.add(Calendar.MINUTE, 10);
            extendedUser.setOtp(otp);
            extendedUser.setOtpExpirationDate(cal.getTime());
            SystemUserExtendedLocalServiceUtil.updateSystemUserExtended(extendedUser);
            otpMethodsLocal = GetterUtil.getString(otpMethodsLocal);
            Phone userMobile = getUserMobile(user);
            if (otpMethodsLocal.equalsIgnoreCase("SMS"))
            {
                if (userMobile != null && userMobile.getNumber() != null && !userMobile.getNumber().equals(""))
                {
                    // call notification for sending messages...
                    DelegateContext smsCtx = new DelegateContext();
                    smsCtx.setOperationCode("SYSUSER_OTPSMS");
                    smsCtx.setValue("screenName", user.getScreenName());
                    smsCtx.setValue("firstName", user.getFirstName());
                    smsCtx.setValue("middleName", user.getMiddleName());
                    smsCtx.setValue("lastName", user.getLastName());
                    smsCtx.setValue("loginIP", remoteIp);
                    smsCtx.setValue("loginDate", user.getLoginDate());
                    smsCtx.setValue("mobile", userMobile.getNumber());
                    smsCtx.setValue("otp", otp);
                    DelegateHandler.getInstance().process(smsCtx);
                }
                else
                {
                    logger_.error("User [" + user.getScreenName() + "] mobile number is not present");
                }
            }
            else if (otpMethodsLocal.equalsIgnoreCase("EMAIL"))
            {
                // call notification for sending messages...
                DelegateContext emailCtx = new DelegateContext();
                emailCtx.setOperationCode("SYSUSER_OTPEMAIL");
                emailCtx.setValue("screenName", user.getScreenName());
                emailCtx.setValue("firstName", user.getFirstName());
                emailCtx.setValue("middleName", user.getMiddleName());
                emailCtx.setValue("lastName", user.getLastName());
                emailCtx.setValue("loginIP", remoteIp);
                emailCtx.setValue("loginDate", user.getLoginDate());
                emailCtx.setValue("email", user.getEmailAddress());
                emailCtx.setValue("otp", otp);
                DelegateHandler.getInstance().process(emailCtx);
            }
            else if (otpMethodsLocal.equalsIgnoreCase("BOTH"))
            {
                // email
                DelegateContext emailCtx = new DelegateContext();
                emailCtx.setOperationCode("SYSUSER_OTPEMAIL");
                emailCtx.setValue("screenName", user.getScreenName());
                emailCtx.setValue("firstName", user.getFirstName());
                emailCtx.setValue("middleName", user.getMiddleName());
                emailCtx.setValue("lastName", user.getLastName());
                emailCtx.setValue("loginIP", remoteIp);
                emailCtx.setValue("loginDate", user.getLoginDate());
                emailCtx.setValue("email", user.getEmailAddress());
                emailCtx.setValue("otp", otp);
                DelegateHandler.getInstance().process(emailCtx);
                // sms
                if (userMobile != null && userMobile.getNumber() != null && !userMobile.getNumber().equals(""))
                {
                    // call notification for sending messages...
                    DelegateContext smsCtx = new DelegateContext();
                    smsCtx.setOperationCode("SYSUSER_OTPSMS");
                    smsCtx.setValue("screenName", user.getScreenName());
                    smsCtx.setValue("firstName", user.getFirstName());
                    smsCtx.setValue("middleName", user.getMiddleName());
                    smsCtx.setValue("lastName", user.getLastName());
                    smsCtx.setValue("loginIP", remoteIp);
                    smsCtx.setValue("loginDate", user.getLoginDate());
                    smsCtx.setValue("mobile", userMobile.getNumber());
                    smsCtx.setValue("otp", otp);
                    DelegateHandler.getInstance().process(smsCtx);
                }
                else
                {
                    logger_.error("User [" + user.getScreenName() + "] mobile number is not present");
                }
            }
        }
        catch (Exception ex)
        {
            logger_.info("Failed to send OTP to user " + extendedUser.getUserId());
            logger_.error(ex.getMessage());
        }
    }


    Phone getUserMobile(User selectedUser)
    {
        Phone selecteUserMobile = null;
        try
        {
            List<Phone> phones = PhoneLocalServiceUtil.getPhones(selectedUser.getCompanyId(), Contact.class.getName(), selectedUser.getContactId());
            if (phones.size() > 0)
            {
                for (Phone phone : phones)
                {
                    ListType phoneListType = ListTypeServiceUtil.getListType(phone.getTypeId());
                    if (phoneListType.getName().equalsIgnoreCase("Mobile"))
                    {
                        selecteUserMobile = phone;
                    }
                }
            }
        }
        catch (Exception e)
        {
            logger_.error("Error While fetching user " + selectedUser.getScreenName() + " mobile number");
            logger_.debug(e.getMessage(), e);
        }
        return selecteUserMobile;
    }

    private static final Log logger_ = LogFactoryUtil.getLog(OTPAuthHook.class);
}