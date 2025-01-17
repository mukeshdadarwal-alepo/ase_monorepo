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

import com.liferay.portal.kernel.search.Indexer;
import com.liferay.portal.kernel.search.IndexerRegistryUtil;

/**
 * The UserImportUtil class, provides utilities for importing user data into the system.
 *
 * This class offers methods for importing users individually or in bulk, locking out
 * inactive users, and managing user-related data imports. It follows the singleton design
 * pattern to ensure that all import operations are centralized and managed by a single
 * instance of this utility class.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class UserImportUtil
{

    /**
     * The static instance of UserImportUtil, initialized as part of the singleton
     * pattern. This static member holds the single instance of UserImportUtil that is
     * accessed by the getInstance method. It is initialized inline with the class
     * definition to ensure immediate availability.
     *
     * @AIGeneratedComment.
     */
    private static UserImportUtil instance = new UserImportUtil();
    private static Log logger = LogFactoryUtil.getLog(UserImportUtil.class);


    /**
     * The constructor for UserImportUtil, is private to prevent instantiation from
     * outside the class. This is a part of the singleton pattern to ensure that only one
     * instance of UserImportUtil is created. Initialization of any resources required by
     * the instance can be done within this constructor.
     *
     * @AIGeneratedComment.
     */
    private UserImportUtil()
    {
    }


    /**
     * The method getInstance, provides a global point of access to the UserImportUtil
     * singleton instance. This method ensures that only one instance of UserImportUtil is
     * created and provides access to it. If the instance does not exist, it is created
     * within the method and returned to the caller.
     *
     * @return The singleton instance of UserImportUtil.
     *
     * @AIGeneratedComment.
     */
    public static UserImportUtil getInstance()
    {
        logger.debug("UserImportUtil getInstance");
        return instance;
    }


    /**
     * The method importUser, imports a user with specified attributes and values into the
     * system. Similar to the overloaded version of the method, it takes an array of
     * column names and data, but only the ID of the user performing the import. It is
     * assumed that the company ID is already known or default. It returns a LogWriterVO
     * object with the results of the import operation.
     *
     * @param columns The array of column names for user attributes.
     * @param data The array of data values for the user attributes.
     * @param creatorUser The user ID of the creator.
     * @return LogWriterVO object representing the outcome of the user import.
     *
     * @AIGeneratedComment.
     */
    public LogWriterVO importUser(String[] columns, String[] data, long creatorUser)
    {
        return importUser(columns, data, creatorUser, PortalUtil.getDefaultCompanyId());
    }


    /**
     * The method importUser, imports a user into the system from provided column names
     * and corresponding data values. This method is used to bulk import users from an
     * external source, such as a CSV file. It takes arrays of columns and data, the ID of
     * the user performing the import, and the company ID. It returns a LogWriterVO object
     * that contains details about the import operation, including success, failure, and
     * any error messages.
     *
     * @param columns The array of column names corresponding to user attributes.
     * @param data The array of data values corresponding to the user attributes.
     * @param creatorUser The user ID of the creator.
     * @param companyId The ID of the company to associate the imported user with.
     * @return LogWriterVO object containing details of the import operation.
     *
     * @AIGeneratedComment.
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
     * The method addUser, adds a new user to the system with the provided details. It
     * takes a map of user attributes, the ID of the user creating the new user, and the
     * company ID to which the user will be associated. The method returns an array of
     * objects that includes status of the operation and any generated identifiers for the
     * new user.
     *
     * @param dataMap The map containing user attributes and values.
     * @param creatorUser The user ID of the creator.
     * @param companyId The ID of the company to associate the new user with.
     * @return An array of objects containing operation status and new user identifiers.
     *
     * @AIGeneratedComment.
     */
    protected Object[] addUser(Map<String, Object> dataMap, long creatorUser, long companyId)
            throws SystemException, AlepoCustomException, PortalException
    {
        /*
         * Temporarily unregister the User indexer to prevent indexing during user creation.
         * This is necessary to avoid Elasticsearch connectivity issues while creating system users.
         * The indexer will be re-registered in the finally block to ensure normal indexing 
         * resumes after user creation.
         * * @AIGeneratedComment.
         */
        final Indexer<?> indexer = IndexerRegistryUtil.getIndexer(User.class);
        try {
            // Unregister the indexer for User. 
            if (indexer != null) {
                IndexerRegistryUtil.unregister(User.class.getName());
            }
            boolean userActiveFlag = SystemUserHelper.getBoolean(dataMap, "userActive");
            User user = SystemUserHelper.addUser(dataMap, creatorUser, companyId, userActiveFlag);
            return new Object[]{user, StringPool.BLANK};
        } finally {
            // Re-register the indexer if it was previously registered
            if (indexer != null) {
                IndexerRegistryUtil.register(indexer);
            }
        }
    }


    /**
     * The method lockOutInactiveUsers, locks out users who have been inactive for a
     * predefined period of time. This method is typically scheduled to run periodically
     * and will check the last active date of users against the current date. If the
     * period of inactivity exceeds a certain threshold, the user's account is locked.
     *
     * @AIGeneratedComment.
     */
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
