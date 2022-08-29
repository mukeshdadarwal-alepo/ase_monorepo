package com.alepo.se.extension.larimport;

import com.liferay.exportimport.kernel.configuration.ExportImportConfigurationSettingsMapFactoryUtil;
import com.liferay.exportimport.kernel.configuration.constants.ExportImportConfigurationConstants;
import com.liferay.exportimport.kernel.lar.PortletDataHandlerKeys;
import com.liferay.exportimport.kernel.model.ExportImportConfiguration;
import com.liferay.exportimport.kernel.service.ExportImportConfigurationLocalServiceUtil;
import com.liferay.exportimport.kernel.service.ExportImportLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.GroupConstants;
import com.liferay.portal.kernel.model.Layout;
import com.liferay.portal.kernel.model.LayoutSet;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.LayoutLocalServiceUtil;
import com.liferay.portal.kernel.service.LayoutSetLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.HashMapBuilder;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.File;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class LarImporterThread implements Runnable
{

    private static final Log _log = LogFactoryUtil.getLog(LarImporterThread.class);


    public LarImporterThread()
    {
    }


    @Override
    public void run()
    {
        String systemGroups = GetterUtil.getString(PropsUtil.get("system.groups"), StringPool.BLANK);
        String[] systemGroupsArray = systemGroups.split(",");
        for (String systemGroup : systemGroupsArray)
        {
            importLarForgroup(systemGroup);
        }
    }


    private void importLarForgroup(String groupName)
    {
        List<Group> groupList = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount()).stream()
                .filter(grp -> groupName.equalsIgnoreCase(grp.getGroupKey())).collect(Collectors.toList());
        if (groupList.size() > 0)
        {
            Group group = groupList.get(0);
            try
            {
                String privateCommunityLar = PropsUtil.get("default.group." + group.getGroupKey() + ".private.layouts.lar");
                List<Layout> layoutList = LayoutLocalServiceUtil.getLayouts(group.getGroupId(), true);
                if (layoutList.size() == 0)
                {
                    _log.warn(layoutList.size()
                            + " layout records found , system will attempt to auto import lar, please have patience , the status will be updated on completion!");
                    _log.info("Waiting for 5 seconds before lar import!");
                    Thread.sleep(5000);
                    _log.info("Resuming lar import after waiting for 5 seconds !");
                    importLarFile(group, privateCommunityLar);
                }
                else
                {
                    _log.warn(layoutList.size()
                            + " layout records found , will not attempt to auto import lar, please import lar manually if required !");
                }
            }
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }


    private void importLarFile(Group group, String privateCommunityLar)
    {
        try
        {
            File larFile = new File(privateCommunityLar);
            _log.info("Importing lar file:" + larFile);
            User user = UserLocalServiceUtil.getUser(group.getCreatorUserId());
            Map<String, Serializable> importLayoutSettingsMap = ExportImportConfigurationSettingsMapFactoryUtil.buildImportLayoutSettingsMap(user,
                    group.getGroupId(), true, null,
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
                    user.getUserId(), ExportImportConfigurationConstants.TYPE_IMPORT_LAYOUT, importLayoutSettingsMap);
            ExportImportLocalServiceUtil.importLayouts(exportImportConfiguration, larFile);
            _log.info("Lar file imported successfully for group " + group);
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
            _log.error("Failed to import Lar file for group :" + group + " with reason" + e.getMessage());
        }
    }
}
