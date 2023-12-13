package com.alepo.se.extension.service.wrapper;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.service.GroupLocalServiceWrapper;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class GroupServiceWrapper extends GroupLocalServiceWrapper
{

    /** The _logger. */
    public Log _logger = LogFactoryUtil.getLog(this.getClass());


    @Reference(unbind = "-")
    private void serviceSetter(GroupLocalService groupLocalService)
    {
        setWrappedService(groupLocalService);
    }


    public GroupServiceWrapper()
    {
        super(null);
    }


    @Override
    public Group addGroup(long userId, long parentGroupId, String className, long classPK, long liveGroupId, Map<Locale, String> nameMap,
            Map<Locale, String> descriptionMap, int type, boolean manualMembership, int membershipRestriction, String friendlyURL, boolean site,
            boolean active, ServiceContext serviceContext) throws PortalException
    {
        _logger.info(" GroupServiceWrapper 1 ");
        return super.addGroup(userId, parentGroupId, className, classPK, liveGroupId, nameMap, descriptionMap, type, manualMembership,
                membershipRestriction, friendlyURL, site, active, serviceContext);
    }


    @Override
    public Group addGroup(Group group)
    {
        _logger.info(" GroupServiceWrapper 2 ");
        return super.addGroup(group);
    }


    @Override
    public Group addGroup(long userId, long parentGroupId, String className, long classPK, long liveGroupId, Map<Locale, String> nameMap,
            Map<Locale, String> descriptionMap, int type, boolean manualMembership, int membershipRestriction, String friendlyURL, boolean site,
            boolean inheritContent, boolean active, ServiceContext serviceContext) throws PortalException
    {
        _logger.info(" GroupServiceWrapper 3 ");
        Group group = super.addGroup(userId, parentGroupId, className, classPK, liveGroupId, nameMap, descriptionMap, type, manualMembership,
                membershipRestriction, friendlyURL, site, inheritContent, active, serviceContext);
        if (group.isSite() == true && Arrays.asList(PropsUtil.getArray("admin.default.group.names")).contains(group.getGroupKey()))
        {
            long groupId = group.getGroupId();
            List<User> users = UserLocalServiceUtil.getUsers(0, UserLocalServiceUtil.getUsersCount());
            _logger.info("users : " + users.size());
            for (int index = 0; index < users.size(); index++)
            {
                User user = (User) users.get(index);
                _logger.info("user : " + user.getScreenName());
                long[] newGroupIds = new long[1];
                newGroupIds[0] = groupId;
                try
                {
                    UserLocalServiceUtil.updateGroups(user.getUserId(), newGroupIds, new ServiceContext());
                }
                catch (Exception e)
                {
                    _logger.error(" Error Occurred !" + e.getMessage() + " for user " + user.getScreenName());
                }
            }
        }
        return group;
    }
}
