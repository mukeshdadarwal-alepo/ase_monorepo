package com.alepo.se.extension;

import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailAsyncDBWriterThread;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadObject;
import com.alepo.se.workflow.helper.MDCHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.UserGroupRole;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.UserLocalService;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceWrapper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class UserServiceWrapper extends UserLocalServiceWrapper
{

    /** The _logger. */
    public Log _logger = LogFactoryUtil.getLog(this.getClass());


    @Reference(unbind = "-")
    private void serviceSetter(UserLocalService userLocalService)
    {
        setWrappedService(userLocalService);
    }


    public UserServiceWrapper()
    {
        super(null);
    }


    @Override
    public User addUser(long creatorUserId, long companyId, boolean autoPassword, String password1, String password2, boolean autoScreenName,
            String screenName, String emailAddress, Locale locale, String firstName, String middleName, String lastName, long prefixId, long suffixId,
            boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String jobTitle, long[] groupIds, long[] organizationIds,
            long[] roleIds, long[] userGroupIds, boolean sendEmail, ServiceContext serviceContext) throws PortalException
    {
        try
        {
            _logger.trace("UserServiceWrapper.addUser() 1");
            User user = super.addUser(creatorUserId, companyId, autoPassword, password1, password2, autoScreenName, screenName, emailAddress, locale,
                    firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, jobTitle, groupIds,
                    organizationIds, roleIds, userGroupIds, sendEmail, serviceContext);
            //
            SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil.createSystemUserExtended(user.getUserId());
            SystemUserExtendedLocalServiceUtil.addSystemUserExtended(extendedUser);
            //
            KeycloakUtil.getInstance().addKeycloakUser(user, password1, extendedUser);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(1, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "addUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList);
            executor.execute(thread);
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @SuppressWarnings("deprecation")
    @Override
    public User addUser(long creatorUserId, long companyId, boolean autoPassword, String password1, String password2, boolean autoScreenName,
            String screenName, String emailAddress, long facebookId, String openId, Locale locale, String firstName, String middleName,
            String lastName, long prefixId, long suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String jobTitle,
            long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds, boolean sendEmail, ServiceContext serviceContext)
            throws PortalException
    {
        try
        {
            _logger.trace("UserServiceWrapper.addUser() 2");
            User user = super.addUser(creatorUserId, companyId, autoPassword, password1, password2, autoScreenName, screenName, emailAddress,
                    facebookId, openId, locale, firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear,
                    jobTitle, groupIds, organizationIds, roleIds, userGroupIds, sendEmail, serviceContext);
            //
            SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil.createSystemUserExtended(user.getUserId());
            SystemUserExtendedLocalServiceUtil.addSystemUserExtended(extendedUser);
            //
            KeycloakUtil.getInstance().addKeycloakUser(user, password1, extendedUser);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(1, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "addUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList);
            executor.execute(thread);
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @Override
    public User addUser(User user)
    {
        try
        {
            _logger.trace("UserServiceWrapper.addUser() 3");
            user = super.addUser(user);
            //
            SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil.createSystemUserExtended(user.getUserId());
            SystemUserExtendedLocalServiceUtil.addSystemUserExtended(extendedUser);
            //
            KeycloakUtil.getInstance().addKeycloakUser(user, user.getPassword(), extendedUser);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(1, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "addUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList);
            executor.execute(thread);
            return user;
        }
        catch (RuntimeException e)
        {
            throw e;
        }
    }


    @Override
    public User addUserWithWorkflow(long creatorUserId, long companyId, boolean autoPassword, String password1, String password2,
            boolean autoScreenName, String screenName, String emailAddress, java.util.Locale locale, String firstName, String middleName,
            String lastName, long prefixId, long suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String jobTitle,
            long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds, boolean sendEmail, ServiceContext serviceContext)
            throws PortalException
    {
        try
        {
            _logger.trace("UserServiceWrapper.addUserWithWorkflow() 4");
            User user = super.addUserWithWorkflow(creatorUserId, companyId, autoPassword, password1, password2, autoScreenName, screenName,
                    emailAddress, locale, firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear,
                    jobTitle, groupIds, organizationIds, roleIds, userGroupIds, sendEmail, serviceContext);
            //
            SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil.createSystemUserExtended(user.getUserId());
            SystemUserExtendedLocalServiceUtil.addSystemUserExtended(extendedUser);
            //
            KeycloakUtil.getInstance().addKeycloakUser(user, user.getPassword(), extendedUser);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(1, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "addUserWithWorkflow", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList);
            executor.execute(thread);
            return user;
        }
        catch (RuntimeException e)
        {
            throw e;
        }
    }


    @Override
    public User updateUser(long userId, String oldPassword, String newPassword1, String newPassword2, boolean passwordReset,
            String reminderQueryQuestion, String reminderQueryAnswer, String screenName, String emailAddress, boolean hasPortrait,
            byte[] portraitBytes, String languageId, String timeZoneId, String greeting, String comments, String firstName, String middleName,
            String lastName, long prefixId, long suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String smsSn,
            String facebookSn, String jabberSn, String skypeSn, String twitterSn, String jobTitle, long[] groupIds, long[] organizationIds,
            long[] roleIds, List<UserGroupRole> userGroupRoles, long[] userGroupIds, ServiceContext serviceContext) throws PortalException
    {
        try
        {
            _logger.trace("UserServiceWrapper.updateUser() 1" + serviceContext.getExpandoBridgeAttributes());
            User user = super.updateUser(userId, oldPassword, newPassword1, newPassword2, passwordReset, reminderQueryQuestion, reminderQueryAnswer,
                    screenName, emailAddress, hasPortrait, portraitBytes, languageId, timeZoneId, greeting, comments, firstName, middleName, lastName,
                    prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, smsSn, facebookSn, jabberSn, skypeSn, twitterSn, jobTitle,
                    groupIds, organizationIds, roleIds, userGroupRoles, userGroupIds, serviceContext);
            //
            SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
            KeycloakUtil.getInstance().updateKeycloakUser(user, extendedUser);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(2, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "updateUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList);
            executor.execute(thread);
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @SuppressWarnings("deprecation")
    @Override
    public User updateUser(long userId, String oldPassword, String newPassword1, String newPassword2, boolean passwordReset,
            String reminderQueryQuestion, String reminderQueryAnswer, String screenName, String emailAddress, long facebookId, String openId,
            boolean hasPortrait, byte[] portraitBytes, String languageId, String timeZoneId, String greeting, String comments, String firstName,
            String middleName, String lastName, long prefixId, long suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear,
            String smsSn, String facebookSn, String jabberSn, String skypeSn, String twitterSn, String jobTitle, long[] groupIds,
            long[] organizationIds, long[] roleIds, List<UserGroupRole> userGroupRoles, long[] userGroupIds, ServiceContext serviceContext)
            throws PortalException
    {
        try
        {
            _logger.trace("UserServiceWrapper.updateUser() 2" + serviceContext.getExpandoBridgeAttributes());
            User user = super.updateUser(userId, oldPassword, newPassword1, newPassword2, passwordReset, reminderQueryQuestion, reminderQueryAnswer,
                    screenName, emailAddress, facebookId, openId, hasPortrait, portraitBytes, languageId, timeZoneId, greeting, comments, firstName,
                    middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, smsSn, facebookSn, jabberSn, skypeSn,
                    twitterSn, jobTitle, groupIds, organizationIds, roleIds, userGroupRoles, userGroupIds, serviceContext);
            //
            SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
            KeycloakUtil.getInstance().updateKeycloakUser(user, extendedUser);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(2, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "updateUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList);
            executor.execute(thread);
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @Override
    public User updatePassword(long userId, String password1, String password2, boolean passwordReset)
            throws com.liferay.portal.kernel.exception.PortalException {
        try {
            _logger.trace("UserServiceWrapper.updatePassword ");
            User user = UserLocalServiceUtil.getUser(userId);
            
            boolean keycloakPasswordChanged = false;
            try {
                KeycloakUtil.getInstance().changePassword(user, password1, false);
                keycloakPasswordChanged = true;
            } catch (Exception e) {
                _logger.error("Failed to change password in Keycloak", e);
                throw new PortalException("Failed to change password in Keycloak: " + e.getMessage());
            }
            
            if (keycloakPasswordChanged) {
                user = super.updatePassword(userId, password1, password2, passwordReset);
            }
            
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(2, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "updatePassword", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList);
            executor.execute(thread);
            
            return user;
        } catch (PortalException e) {
            throw e;
        }
    }

    @Override
    public User deleteUser(long userId) throws com.liferay.portal.kernel.exception.PortalException
    {
        try
        {
            _logger.trace("UserServiceWrapper.deleteUser ");
            User user = super.deleteUser(userId);
            KeycloakUtil.getInstance().deleteUser(user);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(3, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "deleteUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList);
            executor.execute(thread);
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @Override
    public User deleteUser(User user) throws com.liferay.portal.kernel.exception.PortalException
    {
        try
        {
            _logger.trace("UserServiceWrapper.deleteUser ");
            user = super.deleteUser(user);
            KeycloakUtil.getInstance().deleteUser(user);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(3, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "deleteUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList);
            executor.execute(thread);
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @Override
    public User updateStatus(long userId, int status, ServiceContext serviceContext) throws com.liferay.portal.kernel.exception.PortalException
    {
        try
        {
            User user = super.updateStatus(userId, status, serviceContext);
            boolean isActive = status == 0 ? true : false;
            KeycloakUtil.getInstance().updateUserStatus(user, isActive);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(2, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "updateStatus", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList);
            executor.execute(thread);
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }

    private static class AsyncThreadFactory implements ThreadFactory
    {

        /** The integer. */
        private final AtomicInteger integer = new AtomicInteger(1);


        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "SystemUser-AuditTrail-Thread-" + integer.getAndIncrement());
        }
    }

    private static ExecutorService executor = Executors.newFixedThreadPool(5, new AsyncThreadFactory());
}