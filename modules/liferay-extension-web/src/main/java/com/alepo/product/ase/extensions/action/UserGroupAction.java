/*
 * Alepo Copyright
 */
package com.alepo.product.ase.extensions.action;

import java.util.List;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;

import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.alepo.se.extension.model.UserGroupExtended;
import com.alepo.se.extension.model.UserGroupOwner;
import com.alepo.se.extension.service.UserGroupExtendedLocalServiceUtil;
import com.alepo.se.extension.service.UserGroupOwnerLocalServiceUtil;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.DuplicateUserGroupException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.RequiredUserGroupException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.exception.UserGroupNameException;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.model.UserGroup;
import com.liferay.portal.kernel.service.UserGroupLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.liferay.portal.kernel.service.ServiceContext;


/**
 * The class UserGroupAction allows to perform an action (add, update, delete) on the user
 * group.
 */
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public class UserGroupAction extends GenericCRUDPortlet
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(UserGroupAction.class);


    /*
     * Processes the specific action request.
     * 
     * @see com.alepo.action.GenericAction#processSpecific(javax.portlet.ActionRequest,
     * javax.portlet.PortletURL, java.lang.Class)
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = ParamUtil.getString(req, "CMD", "");
        try
        {
            if (cmd.equalsIgnoreCase("processUserGroup"))
            {
                return createUserGroup(req);
            }
            else if (cmd.equalsIgnoreCase("editUserGroup"))
            {
                return updateUserGroup(req);
            }
            else if (cmd.equalsIgnoreCase("deleteUserGroups"))
            {
                return deleteUserGroups(req);
            }
            else if (cmd.equalsIgnoreCase("deleteUserGroupOwners"))
            {
                return deleteUserGroupOwners(req);
            }
            else if (cmd.equalsIgnoreCase("deleteUserGroupMembers"))
            {
                return deleteUserGroupMembers(req);
            }
            else if (cmd.equalsIgnoreCase("assignUserGroupOwners"))
            {
                return assignUserGroupOwners(req);
            }
            else if (cmd.equalsIgnoreCase("assignUserGroupMembers"))
            {
                return assignUserGroupMembers(req);
            }
        }
        catch (UserGroupNameException ex)
        {
            throw new AlepoCustomException("", LiferayExtensionErrorKeys.KEY_USER_GROUP_OPERATION_FAILED,
                    LanguageUtil.get(PortalUtil.getUser(req).getLocale(), "please-enter-a-valid-name"));
        }
        catch (RequiredUserGroupException ex)
        {
            throw new AlepoCustomException("", LiferayExtensionErrorKeys.KEY_USER_GROUP_OPERATION_FAILED,
                    LanguageUtil.get(PortalUtil.getUser(req).getLocale(), "this-is-a-required-user-group"));
        }
        catch (DuplicateUserGroupException ex)
        {
            throw new AlepoCustomException("", LiferayExtensionErrorKeys.KEY_USER_GROUP_OPERATION_FAILED,
                    LanguageUtil.get(PortalUtil.getUser(req).getLocale(), "please-enter-a-unique-name"));
        }
        return null;
    }


    /**
     * Assigns the members to user group.
     *
     * @param req the req
     * @return the action response class
     * @throws Exception the exception
     */
    private ActionResponseClass assignUserGroupMembers(ActionRequest req) throws Exception
    {
        String[] pKeys = ParamUtil.getStringValues(req, "deleteItem[]");
        if ((pKeys != null) && (pKeys.length != 0))
        {
            long userGroupId = ParamUtil.getLong(req, "recId");
            long[] userIds = GetterUtil.getLongValues(pKeys);
            UserLocalServiceUtil.addUserGroupUsers(userGroupId, userIds);
        }
        return new ActionResponseClass(0, "User(s) Assigned to Department Successfully");
    }


    /**
     * Assigns the owners to user group.
     *
     * @param req the req
     * @return the action response class
     * @throws Exception the exception
     */
    private ActionResponseClass assignUserGroupOwners(ActionRequest req) throws Exception
    {
        String[] pKeys = req.getParameterValues("deleteItem");
        int count = 0;
        if ((pKeys != null) && (pKeys.length != 0))
        {
            long userGroupId = ParamUtil.getLong(req, "recId");
            for (int i = 0; i < pKeys.length; i++)
            {
                DynamicQuery query = UserGroupOwnerLocalServiceUtil.dynamicQuery();
                query.add(RestrictionsFactoryUtil.eq("userGroupId", userGroupId));
                query.add(RestrictionsFactoryUtil.eq("userId", GetterUtil.getLong(pKeys[i])));
                List<Object> dynamicQuery = UserGroupOwnerLocalServiceUtil.dynamicQuery(query);
                if (dynamicQuery.size() <= 0)
                {
                    UserGroupOwner userGroupOwner = UserGroupOwnerLocalServiceUtil.createUserGroupOwner(CounterLocalServiceUtil.increment());
                    userGroupOwner.setUserGroupId(userGroupId);
                    userGroupOwner.setUserId(GetterUtil.getLong(pKeys[i]));
                    UserGroupOwnerLocalServiceUtil.addUserGroupOwner(userGroupOwner);
                    count++;
                }
                else
                {
                    logger.debug("User already present in group owner");
                }
            }
        }
        return new ActionResponseClass(0, String.format("%d users are assigned as department owners", count));
    }


    /**
     * Deletes the members from user group.
     *
     * @param req the req
     * @return the action response class
     * @throws Exception the exception
     */
    private ActionResponseClass deleteUserGroupMembers(ActionRequest req) throws Exception
    {
        String[] pKeys = ParamUtil.getStringValues(req, "deleteItem[]");
        if ((pKeys != null) && (pKeys.length != 0))
        {
            long userGroupId = ParamUtil.getLong(req, "recId");
            long[] userIds = GetterUtil.getLongValues(pKeys);
            UserLocalServiceUtil.unsetUserGroupUsers(userGroupId, userIds);
        }
        return new ActionResponseClass(0, "User(s) Deleted from Department Successfully");
    }


    /**
     * Deletes the owners from user group.
     *
     * @param req the req
     * @return the action response class
     * @throws Exception the exception
     */
    private ActionResponseClass deleteUserGroupOwners(ActionRequest req) throws Exception
    {
        String[] pKeys = req.getParameterValues("deleteItem");
        if ((pKeys != null) && (pKeys.length != 0))
        {
            long userGroupId = ParamUtil.getLong(req, "recId");
            for (int i = 0; i < pKeys.length; i++)
            {
                DynamicQuery query = UserGroupOwnerLocalServiceUtil.dynamicQuery();
                query.add(RestrictionsFactoryUtil.eq("userGroupId", userGroupId));
                query.add(RestrictionsFactoryUtil.eq("userId", GetterUtil.getLong(pKeys[i])));
                List<Object> OwnerObj = UserGroupOwnerLocalServiceUtil.dynamicQuery(query);
                if (OwnerObj.size() > 0)
                {
                    for (Object obj : OwnerObj)
                    {
                        UserGroupOwnerLocalServiceUtil.deleteUserGroupOwner((UserGroupOwner) obj);
                    }
                }
            }
        }
        return new ActionResponseClass(0, "User(s) Deleted from Department Successfully");
    }


    /**
     * Deletes the user group.
     *
     * @param req the req
     * @return the action response class
     * @throws Exception the exception
     */
    private ActionResponseClass deleteUserGroups(ActionRequest req) throws Exception
    {
        String[] pKeys = getKeys(req);
        UserThreadObject userThreadObject = UserObjectThreadLocal.getObject();
        if ((pKeys != null) && (pKeys.length != 0))
        {
            for (int i = 0; i < pKeys.length; i++)
            {
                UserGroup actualImplObj = UserGroupLocalServiceUtil.getUserGroup(GetterUtil.getLong(pKeys[i]));
                UserGroupLocalServiceUtil.deleteUserGroup(GetterUtil.getLong(pKeys[i]));
                try
                {
                    UserGroupExtended userGroupExtended = UserGroupExtendedLocalServiceUtil.getUserGroupExtended(GetterUtil.getLong(pKeys[i]));
                    UserGroupExtendedLocalServiceUtil.deleteUserGroupExtended(GetterUtil.getLong(pKeys[i]));
                    ActionLogLocalServiceUtil.addActionLog(userThreadObject.getUser().getScreenName(), 3, (Object) userGroupExtended);
                }
                catch (SystemException ex)
                {
                    logger.debug("Extended Department not present");
                }
                // clear owners here
                try
                {
                    DynamicQuery query = UserGroupOwnerLocalServiceUtil.dynamicQuery()
                            .add(RestrictionsFactoryUtil.eq("userGroupId", GetterUtil.getLong(pKeys[i])));
                    List<Object> ownerList = UserGroupOwnerLocalServiceUtil.dynamicQuery(query);
                    for (Object ownerObj : ownerList)
                    {
                        UserGroupOwner owner = (UserGroupOwner) ownerObj;
                        UserGroupOwnerLocalServiceUtil.deleteUserGroupOwner(owner.getPrimaryKey());
                        ActionLogLocalServiceUtil.addActionLog(userThreadObject.getUser().getScreenName(), 3, (Object) owner);
                    }
                }
                catch (SystemException ex)
                {
                    logger.debug("Failed to delete Department owners " + actualImplObj.getName());
                }
            }
        }
        return new ActionResponseClass(0, "Record(s) Deleted Successfully");
    }


    private String[] getKeys(ActionRequest req)
    {
        String[] pKeys = null;
        if (req.getParameterMap().containsKey("deleteItem[]"))
        {
            pKeys = ParamUtil.getStringValues(req, "deleteItem[]");
        }
        else if (req.getParameterMap().containsKey(StringPoolExt.DELETEITEM))
        {
            pKeys = ParamUtil.getStringValues(req, StringPoolExt.DELETEITEM);
        }
        return pKeys;
    }


    /**
     * Creates the user group.
     *
     * @param req the req
     * @return the action response class
     * @throws Exception the exception
     */
    private ActionResponseClass createUserGroup(ActionRequest req) throws Exception
    {
        String groupName = ParamUtil.getString(req, "name");
        String description = ParamUtil.getString(req, "description");
        ServiceContext serviceContext = new ServiceContext();
        UserGroupLocalServiceUtil.addUserGroup(PortalUtil.getUser(req).getUserId(), PortalUtil.getUser(req).getCompanyId(), groupName, description,
                serviceContext);
        UserGroup group = (UserGroup) getUserGroupsWithName(groupName).get(0);
        try
        {
            UserGroupExtended groupExtended = (UserGroupExtended) UIHelper.getObject(req, UIHelper.returnEntityIMPL(UserGroupExtended.class));
            groupExtended.setUserGroupId(group.getUserGroupId());
            UserGroupExtendedLocalServiceUtil.addUserGroupExtended(groupExtended);
            // assign creator into group owner..
            UserGroupOwner owner = UserGroupOwnerLocalServiceUtil.createUserGroupOwner(CounterLocalServiceUtil.increment());
            owner.setUserId(PortalUtil.getUser(req).getUserId());
            owner.setUserGroupId(group.getUserGroupId());
            UserGroupOwnerLocalServiceUtil.addUserGroupOwner(owner);
        }
        catch (Exception ex)
        {
            try
            {
                UserGroupLocalServiceUtil.deleteUserGroup(group);
            }
            catch (Exception ex1)
            {
            }
            throw ex;
        }
        return new ActionResponseClass(0, "Department Added Successfully", group);
    }


    /**
     * Updates the user group.
     *
     * @param req the req
     * @return the action response class
     * @throws Exception the exception
     */
    private ActionResponseClass updateUserGroup(ActionRequest req) throws Exception
    {
        String groupName = ParamUtil.getString(req, "name");
        String description = ParamUtil.getString(req, "description");
        ServiceContext serviceContext = new ServiceContext();
        UserGroup group = UserGroupLocalServiceUtil.updateUserGroup(PortalUtil.getUser(req).getCompanyId(), ParamUtil.getLong(req, "userGroupId"),
                groupName, description, serviceContext);
        UserGroupExtended groupExtended = (UserGroupExtended) UIHelper.getObject(req, UIHelper.returnEntityIMPL(UserGroupExtended.class));
        try
        {
            UserGroupExtended actualUserGroupExtended = UserGroupExtendedLocalServiceUtil.getUserGroupExtended(ParamUtil.getLong(req, "userGroupId"));
            UIHelper.copyBean(actualUserGroupExtended, groupExtended, req);
            groupExtended = actualUserGroupExtended;
        }
        catch (Exception ex)
        {
        }
        groupExtended.setUserGroupId(ParamUtil.getLong(req, "userGroupId"));
        UserGroupExtendedLocalServiceUtil.updateUserGroupExtended(groupExtended);
        return new ActionResponseClass(0, "Department Updated Successfully", group);
    }


    /**
     * Returns the user group containing name.
     *
     * @param name the name
     * @return the user groups with name
     * @throws Exception the exception
     */
    private List<Object> getUserGroupsWithName(String name) throws Exception
    {
        DynamicQuery query = UserGroupLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.eq("name", name));
        return UserGroupLocalServiceUtil.dynamicQuery(query);
    }
}