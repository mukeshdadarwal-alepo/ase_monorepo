package com.alepo.se.extension.larimport;

import com.liferay.exportimport.kernel.configuration.ExportImportConfigurationSettingsMapFactoryUtil;
import com.liferay.exportimport.kernel.configuration.constants.ExportImportConfigurationConstants;
import com.liferay.exportimport.kernel.lar.PortletDataHandlerKeys;
import com.liferay.exportimport.kernel.model.ExportImportConfiguration;
import com.liferay.exportimport.kernel.service.ExportImportConfigurationLocalServiceUtil;
import com.liferay.exportimport.kernel.service.ExportImportLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.GroupConstants;
import com.liferay.portal.kernel.model.Layout;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.LayoutLocalServiceUtil;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.HashMapBuilder;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.File;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;


public class LarImporterThread implements Runnable
{

    private static final Log _log = LogFactoryUtil.getLog(LarImporterThread.class);
    User user;
    HttpServletResponse response;


    public LarImporterThread()
    {
    }


    public LarImporterThread(User user, HttpServletResponse response)
    {
        this.user = user;
        this.response = response;
    }


    @Override
    public void run()
    {
        String communityLar = PropsUtil.get("default.group.admin.private.layouts.lar");
        File larFile = new File(communityLar);
        if (larFile.exists())
        {
            importAdminPrivateLar(larFile);
        }
        //
        /*
         * String guestLar = PropsUtil.get("default.group.Guest.private.layouts.lar");
         * File guestLarFile = new File(guestLar); if (guestLarFile.exists()) {
         * importGuestPublicLar(guestLarFile); }
         */
    }


    public void importAdminPrivateLar(File larFile)
    {
        List<Group> groupList = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount()).stream()
                .filter(grp -> LarImportHelper.ALEPO_DEFAULT_GROUP_NAME.equalsIgnoreCase(grp.getGroupKey())).collect(Collectors.toList());
        if (groupList.size() > 0)
        {
            Group group = groupList.get(0);
            try
            {
                List<Layout> layoutList = LayoutLocalServiceUtil.getLayouts(group.getGroupId(), true);
                _log.warn(layoutList.size()
                        + " layout records found , system will attempt to auto import lar, please have patience , the status will be updated on completion!");
                _log.info("Waiting for a second before lar import!");
                Thread.sleep(1000);
                _log.info("Resuming lar import after waiting for 5 seconds !");
                importPrivateCommunityLar(group, larFile);
            }
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }


    private void importPrivateCommunityLar(Group group, File larFile)
    {
        try
        {
            _log.info("Importing lar file:" + larFile);
            Map<String, Serializable> importLayoutSettingsMap = ExportImportConfigurationSettingsMapFactoryUtil.buildImportLayoutSettingsMap(
                    this.user, group.getGroupId(), true, null,
                    HashMapBuilder.put(PortletDataHandlerKeys.PERMISSIONS, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.PORTLET_DATA, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.LOGO, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.COMMENTS, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.PORTLET_ARCHIVED_SETUPS_ALL, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.PORTLET_CONFIGURATION_ALL, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.DATA_STRATEGY, new String[]{PortletDataHandlerKeys.DATA_STRATEGY_COPY_AS_NEW})
                            .put(PortletDataHandlerKeys.DELETE_MISSING_LAYOUTS, new String[]{Boolean.FALSE.toString()})
                            .put(PortletDataHandlerKeys.LAYOUT_SET_SETTINGS, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.DELETE_PORTLET_DATA, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.THEME_REFERENCE, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.PORTLET_DATA_CONTROL_DEFAULT, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.LAYOUT_SET_PROTOTYPE_LINK_ENABLED, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.PORTLET_USER_PREFERENCES_ALL, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.RATINGS, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.PORTLET_SETUP_ALL, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.DELETIONS, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.LAYOUT_SET_PROTOTYPE_SETTINGS, new String[]{Boolean.TRUE.toString()})
                            // .put(PortletDataHandlerKeys.USER_ID_STRATEGY, new
                            // String[]{"ALWAYS_CURRENT_USER_ID"})
                            .put("groupId", new String[]{String.valueOf(group.getGroupId())})
                            .put("_page-templates_page-templates", new String[]{Boolean.TRUE.toString()})
                            // .put("mvcRenderCommandName", new
                            // String[]{"viewImport"})
                            .put("PORTLET_DATA_com_liferay_layout_admin_web_portlet_GroupPagesPortlet", new String[]{Boolean.TRUE.toString()})
                            .put("privateLayout", new String[]{Boolean.TRUE.toString()}).build());
            ExportImportConfiguration exportImportConfiguration = ExportImportConfigurationLocalServiceUtil.addDraftExportImportConfiguration(
                    this.user.getUserId(), ExportImportConfigurationConstants.TYPE_IMPORT_LAYOUT, importLayoutSettingsMap);
            ExportImportLocalServiceUtil.importLayouts(exportImportConfiguration, larFile);
            _log.info("Lar file imported successfully for group " + group.getGroupKey());
            //
            // Update group
            group.setManualMembership(false);
            group.setType(GroupConstants.TYPE_SITE_PRIVATE);
            GroupLocalServiceUtil.updateGroup(group);
            _log.info("Group update successfully!" + group);
            _log.info("Moving lar file to imported location !");
            File destination = new File(larFile.getParent() + File.separator + "imported" + File.separator + larFile.getName());
            FileUtil.move(larFile, destination);
        }
        catch (PortalException e)
        {
            _log.error("Failed to import Lar file for group :" + group.getGroupKey() + " with reason" + e.getMessage());
        }
    }


    public void importGuestPublicLar(File larFile)
    {
        List<Group> groupList = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount()).stream()
                .filter(grp -> "Guest".equalsIgnoreCase(grp.getGroupKey())).collect(Collectors.toList());
        if (groupList.size() > 0)
        {
            Group group = groupList.get(0);
            try
            {
                List<Layout> layoutList = LayoutLocalServiceUtil.getLayouts(group.getGroupId(), false);
                _log.warn(layoutList.size() + " layout records found for guest site  !");
                _log.info("Waiting for a second before lar import!");
                Thread.sleep(1000);
                _log.info("Resuming lar import after waiting for 5 seconds !");
                importGuestCommunityLar(group, larFile);
            }
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }


    private void importGuestCommunityLar(Group group, File larFile)
    {
        try
        {
            _log.info("Importing lar file:" + larFile);
            Map<String, Serializable> importLayoutSettingsMap = ExportImportConfigurationSettingsMapFactoryUtil.buildImportLayoutSettingsMap(
                    this.user, group.getGroupId(), true, null,
                    HashMapBuilder.put(PortletDataHandlerKeys.PERMISSIONS, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.PORTLET_DATA, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.LOGO, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.COMMENTS, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.PORTLET_ARCHIVED_SETUPS_ALL, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.PORTLET_CONFIGURATION_ALL, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.DATA_STRATEGY, new String[]{PortletDataHandlerKeys.DATA_STRATEGY_MIRROR_OVERWRITE})
                            .put(PortletDataHandlerKeys.DELETE_MISSING_LAYOUTS, new String[]{Boolean.FALSE.toString()})
                            .put(PortletDataHandlerKeys.LAYOUT_SET_SETTINGS, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.DELETE_PORTLET_DATA, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.THEME_REFERENCE, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.PORTLET_DATA_CONTROL_DEFAULT, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.LAYOUT_SET_PROTOTYPE_LINK_ENABLED, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.PORTLET_USER_PREFERENCES_ALL, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.RATINGS, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.PORTLET_SETUP_ALL, new String[]{Boolean.TRUE.toString()})
                            .put(PortletDataHandlerKeys.DELETIONS, new String[]{Boolean.FALSE.toString()})
                            .put(PortletDataHandlerKeys.LAYOUT_SET_PROTOTYPE_SETTINGS, new String[]{Boolean.TRUE.toString()})
                            .put("groupId", new String[]{String.valueOf(group.getGroupId())})
                            .put("_page-templates_page-templates", new String[]{Boolean.TRUE.toString()})
                            .put("PORTLET_DATA_com_liferay_layout_admin_web_portlet_GroupPagesPortlet", new String[]{Boolean.TRUE.toString()})
                            .put("privateLayout", new String[]{Boolean.FALSE.toString()})
                            //
                            .build());
            ExportImportConfiguration exportImportConfiguration = ExportImportConfigurationLocalServiceUtil.addDraftExportImportConfiguration(
                    this.user.getUserId(), ExportImportConfigurationConstants.TYPE_IMPORT_LAYOUT, importLayoutSettingsMap);
            ExportImportLocalServiceUtil.importLayouts(exportImportConfiguration, larFile);
            _log.info("Lar file imported successfully for group " + group.getGroupKey());
            //
            // Update group
            group.setManualMembership(false);
            // group.setType(GroupConstants.TYPE_SITE_PRIVATE);
            GroupLocalServiceUtil.updateGroup(group);
            _log.info("Group update successfully!" + group);
            _log.info("Moving lar file to imported location !");
            File destination = new File(larFile.getParent() + File.separator + "imported" + File.separator + larFile.getName());
            FileUtil.move(larFile, destination);
        }
        catch (PortalException e)
        {
            _log.error("Failed to import Lar file for group :" + group.getGroupKey() + " with reason" + e.getMessage());
        }
    }
}
