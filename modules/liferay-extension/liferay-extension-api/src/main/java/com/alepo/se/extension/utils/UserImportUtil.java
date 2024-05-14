package com.alepo.se.extension.utils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.pojo.LogWriterVO;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.OrderByComparatorFactoryUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.workflow.WorkflowConstants;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import com.liferay.portal.kernel.exception.AddressCityException;
import com.liferay.portal.kernel.exception.AddressStreetException;
import com.liferay.portal.kernel.exception.AddressZipException;
import com.liferay.portal.kernel.exception.PhoneNumberException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.exception.UserEmailAddressException;
import com.liferay.portal.kernel.exception.UserIdException;
import com.liferay.portal.kernel.exception.UserPasswordException;
import com.liferay.portal.kernel.exception.UserScreenNameException;


public class UserImportUtil
{

    /** The instance. */
    private static UserImportUtil instance = new UserImportUtil();
    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(UserImportUtil.class);


    /**
     * Instantiates a new user import util.
     */
    private UserImportUtil()
    {
    }


    /**
     * Returns the single instance of user import util.
     * 
     * @return single instance of UserImportUtil
     */
    public static UserImportUtil getInstance()
    {
        logger.debug("UserImportUtil getInstance");
        return instance;
    }


    /**
     * Imports the user based on column, data and creator user.
     * 
     * @param columns the columns
     * @param data the data
     * @param creatorUser the creator user
     * @return the log writer vo
     */
    public LogWriterVO importUser(String[] columns, String[] data, long creatorUser)
    {
        return importUser(columns, data, creatorUser, PortalUtil.getDefaultCompanyId());
    }


    /**
     * Imports the user based on column, data, creator user and company id.
     * 
     * @param columns the columns
     * @param data the data
     * @param creatorUser the creator user
     * @param companyId the company id
     * @return the log writer vo
     */
    public LogWriterVO importUser(String[] columns, String[] data, long creatorUser, long companyId)
    {
        logger.debug("LogWriterVO importUser");
        LogWriterVO logWriterVO = new LogWriterVO();
        try
        {
            // create map here...
            Map<String, Object> dataMap = new TreeMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
            for (int i = 0; i < columns.length; i++)
            {
                dataMap.put(columns[i], data[i]);
            }
            addUser(dataMap, creatorUser, companyId);
            logWriterVO.setErrorCode("0");
            logWriterVO.setErrorMessage("");
            logWriterVO.setColumnList(Arrays.toString(columns));
        }
        catch (PortalException e)
        {
            if (e instanceof UserScreenNameException)
            {
                logWriterVO.setErrorMessage(LanguageUtil.get(LocaleUtil.getDefault(), "please-enter-a-valid-screen-name"));
            }
            else if (e instanceof UserEmailAddressException)
            {
                logWriterVO.setErrorMessage(LanguageUtil.get(LocaleUtil.getDefault(), "please-enter-a-valid-email-address"));
            }
            else if (e instanceof UserIdException)
            {
                logWriterVO.setErrorMessage(LanguageUtil.get(LocaleUtil.getDefault(), "please-enter-a-valid-user-id"));
            }
            else if (e instanceof AddressCityException)
            {
                logWriterVO.setErrorMessage(LanguageUtil.get(LocaleUtil.getDefault(), "please-enter-a-valid-city"));
            }
            else if (e instanceof AddressStreetException)
            {
                logWriterVO.setErrorMessage(LanguageUtil.get(LocaleUtil.getDefault(), "please-enter-a-valid-street"));
            }
            else if (e instanceof AddressZipException)
            {
                logWriterVO.setErrorMessage(LanguageUtil.get(LocaleUtil.getDefault(), "please-enter-a-valid-zip"));
            }
            else if (e instanceof PhoneNumberException)
            {
                logWriterVO.setErrorMessage(LanguageUtil.get(LocaleUtil.getDefault(), "please-enter-a-valid-phone-number"));
            }
            else if (e instanceof UserPasswordException)
            {
                logWriterVO.setErrorMessage(
                        LanguageUtil.get(LocaleUtil.getDefault(), "the-passwords-you-entered-do-not-match-each-other-please-re-enter-your-password"));
            }
            else
            {
                logWriterVO.setErrorMessage(e.getMessage());
            }
            logWriterVO.setErrorCode("9999");
            logWriterVO.setColumnList(Arrays.toString(columns));
        }
        catch (SystemException se)
        {
            logWriterVO.setErrorMessage(se.getMessage());
            logWriterVO.setErrorCode("9999");
            logWriterVO.setColumnList(Arrays.toString(columns));
        }
        catch (AlepoCustomException ace)
        {
            logWriterVO.setErrorMessage(ace.getMessage());
            logWriterVO.setErrorCode("9999");
            logWriterVO.setColumnList(Arrays.toString(columns));
        }
        return logWriterVO;
    }


    /**
     * Adds the user.
     *
     * @param dataMap the data map
     * @param creatorUser the creator user
     * @param companyId the company id
     * @return the object[]
     * @throws SystemException the system exception
     * @throws AlepoCustomException the alepo custom exception
     * @throws PortalException the portal exception
     */
    protected Object[] addUser(Map<String, Object> dataMap, long creatorUser, long companyId)
            throws SystemException, AlepoCustomException, PortalException
    {
        boolean userActiveFlag = SystemUserHelper.getBoolean(dataMap, "userActive");
        User user = SystemUserHelper.addUser(dataMap, creatorUser, companyId, userActiveFlag);
        return new Object[]{user, StringPool.BLANK};
    }


    public void lockOutInactiveUsers()
    {
        int status = 0;// Active users
        int start = 0;// Start Count
        int noOfDays = GetterUtil.getInteger(ConfUtil.get("lockoutafterdays", "90")); // noOfDays
        long companyId = CompanyThreadLocal.getCompanyId();// Company Id
        boolean defaultUser = false; // non-default user
        int end = UserLocalServiceUtil.getUsersCount(companyId, defaultUser, status);
        OrderByComparator<User> orderByComparator = OrderByComparatorFactoryUtil.create("User", "firstName", true);
        List<User> users = UserLocalServiceUtil.getUsers(companyId, defaultUser, status, start, end, orderByComparator);
        //
        for (User user : users)
        {
            try
            {
                Date lastLoginDate = user.getLastLoginDate();
                Date createDate = user.getCreateDate();
                Date compareTo = null;
                if (lastLoginDate != null)
                {
                    compareTo = lastLoginDate;
                }
                else if (createDate != null)
                {
                    compareTo = createDate;
                }
                if (compareTo != null)
                {
                    Date currentDate = new Date();
                    long timeDifference = currentDate.getTime() - compareTo.getTime();
                    long daysDifference = timeDifference / (1000 * 60 * 60 * 24); // Convert
                                                                                  // milliseconds
                                                                                  // to
                                                                                  // days
                    if (daysDifference > noOfDays)
                    {
                        // Lock the user
                        String comments = "Deactivate Reason: User is in-active for more than " + noOfDays + " days";
                        user.setComments(user.getComments() + comments);
                        UserLocalServiceUtil.updateStatus(user.getUserId(), WorkflowConstants.STATUS_INACTIVE, new ServiceContext());
                        UserLocalServiceUtil.updateUser(user);
                        logger.info("User " + user.getScreenName() + " has been de-activated ." + comments);
                    }
                }
            }
            catch (PortalException e)
            {
                logger.info("Failed to deactivate.");
                logger.error("Error occurred in lock out active users: " + e.getMessage());
            }
        }
    }
}
