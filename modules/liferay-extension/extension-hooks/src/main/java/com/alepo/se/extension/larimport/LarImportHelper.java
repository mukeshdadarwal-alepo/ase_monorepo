package com.alepo.se.extension.larimport;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.GroupConstants;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.security.auth.PrincipalThreadLocal;
import com.liferay.portal.kernel.security.permission.PermissionChecker;
import com.liferay.portal.kernel.security.permission.PermissionCheckerFactoryUtil;
import com.liferay.portal.kernel.security.permission.PermissionThreadLocal;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupServiceUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class LarImportHelper
{

    private static final Log _log = LogFactoryUtil.getLog(LarImportHelper.class);
    private static final String ALEPO_DEFAULT_GROUP_NAME = "admin";
    private ExecutorService executor = Executors.newSingleThreadExecutor();
    public static LarImportHelper instance = null;


    public static LarImportHelper getInstance()
    {
        if (instance == null)
        {
            synchronized (LarImportHelper.class)
            {
                if (instance == null)
                {
                    instance = new LarImportHelper();
                }
            }
        }
        return instance;
    }


    public void runImportAction(HttpServletRequest request, HttpServletResponse response)
    {
        try
        {
            User user = PortalUtil.getUser(request);
            _log.info("Please wait while the menu lar is being imported, it might take some time. Initiated by:" + user.getScreenName());
            String communityLar = PropsUtil.get("default.group.admin.private.layouts.lar");
            File larFile = new File(communityLar);
            if (larFile.exists())
            {
                importLar(user, larFile, response);
            }
        }
        catch (RuntimeException | PortalException ex)
        {
            _log.error("Failed to import lar on login event :" + ex.getClass().getName() + " : " + ex.getMessage());
        }
    }


    public void importLar(User user, File larFile, HttpServletResponse response)
    {
        Thread thread = new Thread(() -> {
            try
            {
                Thread.sleep(1000);
            }
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
            Future<?> future = startImportTask(user, larFile, response);
            while (!future.isDone())
            {
                _log.info("Import lar is in progress, please do not stop the server, next update in 5 seconds...");
                try
                {
                    Thread.sleep(5000);
                }
                catch (InterruptedException e)
                {
                    e.printStackTrace();
                }
            }
            if (future.isDone())
            {
                _log.warn("Lar import task seems to be completed, this does not mean the lar is imported successfully !");
            }
        });
        thread.start();
    }


    public Group createSiteGroup(User user)
    {
        Group group = null;
        try
        {
            setPermissionChecker(user);
            List<Group> adminGroupList = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount());
            long adminGroupCount = adminGroupList.stream().filter(_group -> _group.getGroupKey().equalsIgnoreCase(ALEPO_DEFAULT_GROUP_NAME)).count();
            if (adminGroupCount == 0)
            {
                Map<Locale, String> nameMap = new HashMap<Locale, String>();
                nameMap.put(LocaleUtil.getDefault(), ALEPO_DEFAULT_GROUP_NAME);
                Map<Locale, String> descriptionMap = new HashMap<Locale, String>();
                descriptionMap.put(LocaleUtil.getDefault(), "admin site");
                group = GroupServiceUtil.addGroup(GroupConstants.DEFAULT_PARENT_GROUP_ID, GroupConstants.DEFAULT_LIVE_GROUP_ID, nameMap,
                        descriptionMap, GroupConstants.TYPE_SITE_PRIVATE, false, GroupConstants.MEMBERSHIP_RESTRICTION_TO_PARENT_SITE_MEMBERS,
                        "/admin", true, true, null);
            }
        }
        catch (RuntimeException | PortalException e)
        {
            _log.error("Error occurred while creating group site  " + e.getMessage());
            _log.error(e);
        }
        return group;
    }


    private void setPermissionChecker(User user) throws RuntimeException
    {
        try
        {
            CompanyThreadLocal.setCompanyId(user.getCompanyId());
            PrincipalThreadLocal.setName(user.getUserId());
            PermissionChecker permissionChecker = PermissionCheckerFactoryUtil.create(user);
            PermissionThreadLocal.setPermissionChecker(permissionChecker);
        }
        catch (Exception exception)
        {
            throw new RuntimeException(exception);
        }
    }


    public Future<?> startImportTask(User user, File larFile, HttpServletResponse response)
    {
        createSiteGroup(user);
        Runnable task = new Thread(new LarImporterThread(user, larFile, response));
        return executor.submit(task);
    }
}
