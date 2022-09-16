package com.alepo.se.hooks.utils;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.pojo.LogWriterVO;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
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
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.UserGroup;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.UserGroupLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.StringUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;


public class UserImportUtil
{

    /** The instance. */
    private static UserImportUtil instance = new UserImportUtil();
    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(UserImportUtil.class);
    /** The name literal. */
    private final String NAME_LITERAL = "name";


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
        boolean sendEmail = true;
        ServiceContext serviceContext = null;
        boolean autoScreenName = false;
        boolean male = true;
        //
        String password1 = getString(dataMap, "password");
        String password2 = password1;
        String screenName = getString(dataMap, "screenName");
        String emailAddress = getString(dataMap, "email");
        String firstName = getString(dataMap, "firstName");
        String middleName = getString(dataMap, "middleName");
        String lastName = getString(dataMap, "lastName");
        int prefixId = getInteger(dataMap, "prefixId");
        int suffixId = getInteger(dataMap, "suffixId");
        int birthdayMonth = getInteger(dataMap, "birthdayMonth", 01);
        int birthdayDay = getInteger(dataMap, "birthdayDay", 01);
        int birthdayYear = getInteger(dataMap, "birthdayYear", 1970);
        String jobTitle = getString(dataMap, "jobTitle");
        long groupIds[] = getCommunitiesIds(dataMap, "communities", companyId);
        long[] roleIds = getRoleIds(dataMap, "rolename");
        if (roleIds == null || roleIds.length == 0)
        {
            throw new AlepoCustomException("", LiferayExtensionErrorKeys.ADD_AGENT_FAILED, "The role is missing in the record");
        }
        long[] organizationIds = getLongArray(dataMap, "organizationsSearchContainerPrimaryKeys");
        long[] userGroupIds = getUserGroupIds(dataMap, "department");
        String source = getSourceString(dataMap, "source");
        // Add user
        User user = UserLocalServiceUtil.addUser(creatorUser, companyId, false, password1, password2, autoScreenName, screenName, emailAddress,
                Locale.getDefault(), firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, jobTitle,
                groupIds, organizationIds, roleIds, userGroupIds, sendEmail, serviceContext);
        boolean userActiveFlag = getBoolean(dataMap, "userActive");
        int status = userActiveFlag ? 0 : 5;
        user.setStatus(status);
        user.getExpandoBridge().setAttribute("source", source);
        UserLocalServiceUtil.updateUser(user);
        UserLocalServiceUtil.updateAgreedToTermsOfUse(user.getUserId(), true);
        return new Object[]{user, StringPool.BLANK};
    }


    private String getSourceString(Map<String, Object> dataMap, String param)
    {
        return GetterUtil.getString(getMapValue(dataMap, param), StringPoolExt.SOURCE_ADMIN);
    }


    /**
     * Returns the role ids.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the role ids
     */
    private long[] getRoleIds(Map<String, Object> dataMap, String param)
    {
        long[] roleIds = {};
        String roleNames = GetterUtil.get(getMapValue(dataMap, param), StringPool.BLANK);;
        if (StringUtils.isNotEmpty(roleNames))
        {
            String[] roleNamesArray = roleNames.split(",");
            List<String> roleIdList = new ArrayList<String>();
            if (roleNamesArray != null)
            {
                for (String roleName : roleNamesArray)
                {
                    try
                    {
                        DynamicQuery query = RoleLocalServiceUtil.dynamicQuery();
                        query.add(RestrictionsFactoryUtil.eq(NAME_LITERAL, roleName));
                        List<Object> roles = RoleLocalServiceUtil.dynamicQuery(query);
                        if (roles != null && roles.size() > 0)
                        {
                            roleIdList.add(String.valueOf(((Role) roles.get(0)).getRoleId()));
                        }
                    }
                    catch (SystemException se)
                    {
                        logger.error(se.getMessage());
                        logger.debug(se);
                    }
                }
                return StringUtil.split(StringUtils.join(roleIdList, ","), 0L);
            }
        }
        return roleIds;
    }


    /**
     * Returns the communities ids.
     * 
     * @param dataMap the data map
     * @param param the param
     * @param companyId the company id
     * @return the communities ids
     */
    private long[] getCommunitiesIds(Map<String, Object> dataMap, String param, long companyId)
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
     * Returns the integer.
     * 
     * @param dataMap the data map
     * @param param the param
     * @param i the i
     * @return the integer
     */
    private int getInteger(Map<String, Object> dataMap, String param, int i)
    {
        return GetterUtil.getInteger(getMapValue(dataMap, param), i);
    }


    /**
     * Returns the integer.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the integer
     */
    private int getInteger(Map<String, Object> dataMap, String param)
    {
        return GetterUtil.getInteger(getMapValue(dataMap, param));
    }


    /**
     * Returns the string.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the string
     */
    private String getString(Map<String, Object> dataMap, String param)
    {
        return GetterUtil.getString(getMapValue(dataMap, param));
    }


    /**
     * Returns the long array.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the long array
     */
    protected long[] getLongArray(Map<String, Object> dataMap, String param)
    {
        return StringUtil.split(GetterUtil.getString(getMapValue(dataMap, param)), 0L);
    }


    /**
     * Returns the user group ids.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the user group ids
     */
    private long[] getUserGroupIds(Map<String, Object> dataMap, String param)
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
     * Returns the boolean.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the boolean
     */
    private boolean getBoolean(Map<String, Object> dataMap, String param)
    {
        return GetterUtil.getBoolean(getMapValue(dataMap, param));
    }


    /**
     * Returns the map value.
     * 
     * @param dataMap the data map
     * @param param the param
     * @return the map value
     */
    private String getMapValue(Map<String, Object> dataMap, String param)
    {
        if (dataMap.containsKey(param))
        {
            return String.valueOf(dataMap.get(param));
        }
        return "";
    }
}
