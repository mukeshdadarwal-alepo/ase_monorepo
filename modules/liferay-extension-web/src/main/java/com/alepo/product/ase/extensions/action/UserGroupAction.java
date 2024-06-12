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
 * The UserGroupAction class extends the GenericCRUDPortlet to provide CRUD (Create, Read,
 * Update, Delete) operations for user groups within the system. It acts as a controller
 * to handle requests related to user group management, including adding new groups,
 * updating group details, retrieving group information, and deleting groups. This class
 * may also include additional features such as user group role assignments and
 * permissions handling.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public class UserGroupAction extends GenericCRUDPortlet
{

    private static Log logger = LogFactoryUtil.getLog(UserGroupAction.class);


    /**
     * Processes a specific action request for a given entity and constructs a response
     * with a URL for redirection. This method handles custom logic based on the type of
     * entity and the details of the request. It creates a response that includes a URL,
     * which may be used by the client to navigate to the next step in the process.
     *
     * @param req The action request containing the details of the operation to be
     *            performed.
     * @param url The portlet URL to which the client should be redirected after
     *            processing.
     * @param entity The class of the entity for which the action is being processed.
     * @return An instance of ActionResponseClass containing the result of the processing
     *         and the redirection URL.
     * @throws Exception If any error occurs during the processing of the action
     *             request. @AIGeneratedComment.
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
     * Adds members to a user group based on the information provided in the request. This
     * method takes an action request and assigns the indicated members to the user group.
     * It returns a response object that reflects the success or failure of the member
     * addition process.
     *
     * @param req The action request containing the user group details and the members to
     *            add.
     * @return An instance of ActionResponseClass indicating the outcome of the member
     *         assignment.
     * @throws Exception If an error occurs during the process of adding
     *             members. @AIGeneratedComment.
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
     * Assigns ownership of a user group to one or more users as indicated in the request.
     * This method processes the request and associates the specified users as owners of
     * the user group. It returns a response object that indicates the success or failure
     * of the assignment.
     *
     * @param req The action request containing the details of the user group and the new
     *            owners.
     * @return An instance of ActionResponseClass representing the result of the ownership
     *         assignment.
     * @throws Exception If any issue arises during the assignment
     *             process. @AIGeneratedComment.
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
     * Deletes members from a user group as specified in the request. This method takes an
     * action request and removes the indicated members from the user group. It returns a
     * response object that signifies the success or failure of the member deletion.
     *
     * @param req The action request containing the information of the user group members
     *            to delete.
     * @return An instance of ActionResponseClass reflecting the outcome of the deletion
     *         process.
     * @throws Exception If a problem occurs while removing the
     *             members. @AIGeneratedComment.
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
     * Removes the ownership of one or more user groups from the owners specified in the
     * request. This method modifies the user group data to disassociate the current
     * owners. It returns a response object that indicates the success or failure of the
     * removal operation.
     *
     * @param req The action request containing the details of the user group ownership to
     *            remove.
     * @return An instance of ActionResponseClass indicating the result of the ownership
     *         removal.
     * @throws Exception If an error occurs during the removal
     *             process. @AIGeneratedComment.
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
     * Deletes one or more user groups based on the identifiers provided in the request.
     * This method processes the request to remove the specified user groups from the
     * system. It returns a response object that indicates whether the deletion was
     * successful.
     *
     * @param req The action request containing the identifiers of the user groups to
     *            delete.
     * @return An instance of ActionResponseClass reflecting the outcome of the deletion
     *         operation.
     * @throws Exception If an error occurs while attempting to delete the user
     *             groups. @AIGeneratedComment.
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


    /**
     * Extracts an array of key strings from the provided action request. This method
     * parses the request and retrieves a set of key values that may be used for further
     * processing.
     *
     * @param req The action request containing the keys to extract.
     * @return An array of strings representing the keys found in the
     *         request. @AIGeneratedComment.
     */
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
     * Creates a new user group with the details provided in the request. This method
     * takes an action request containing the necessary data to create a new user group.
     * It returns a response object that represents the outcome of the creation process.
     *
     * @param req The action request containing the data for the new user group.
     * @return An instance of ActionResponseClass indicating the success or failure of the
     *         creation process.
     * @throws Exception If an error occurs during the creation of the user
     *             group. @AIGeneratedComment.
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
     * Updates the details of an existing user group based on the information provided in
     * the request. This method takes an action request containing the updated user group
     * data and applies the changes. It returns a response object that indicates the
     * success or failure of the update operation.
     *
     * @param req The action request containing the user group's updated information.
     * @return An instance of ActionResponseClass indicating the result of the update
     *         operation.
     * @throws Exception If an error occurs while updating the user
     *             group. @AIGeneratedComment.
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
     * Retrieves a list of user group objects based on the provided group name. This
     * method searches for user groups that match the specified name and returns a list of
     * matching groups. If no groups are found with the given name, an empty list is
     * returned.
     *
     * @param name The name of the user groups to retrieve.
     * @return A list of user group objects with the specified name, or an empty list if
     *         none found.
     * @throws Exception If any error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    private List<Object> getUserGroupsWithName(String name) throws Exception
    {
        DynamicQuery query = UserGroupLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.eq("name", name));
        return UserGroupLocalServiceUtil.dynamicQuery(query);
    }
}