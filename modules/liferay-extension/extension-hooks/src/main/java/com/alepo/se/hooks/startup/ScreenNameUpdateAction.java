/**
 * Copyright 2000-present Liferay, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 * file except in compliance with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under
 * the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */
package com.alepo.se.hooks.startup;

import com.liferay.exportimport.kernel.configuration.ExportImportConfigurationSettingsMapFactoryUtil;
import com.liferay.exportimport.kernel.configuration.constants.ExportImportConfigurationConstants;
import com.liferay.exportimport.kernel.lar.PortletDataHandlerKeys;
import com.liferay.exportimport.kernel.model.ExportImportConfiguration;
import com.liferay.exportimport.kernel.service.ExportImportConfigurationLocalServiceUtil;
import com.liferay.exportimport.kernel.service.ExportImportLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.GroupConstants;
import com.liferay.portal.kernel.model.Layout;
import com.liferay.portal.kernel.model.LayoutConstants;
import com.liferay.portal.kernel.model.LayoutSet;
import com.liferay.portal.kernel.model.LayoutTemplate;
import com.liferay.portal.kernel.model.LayoutTypePortlet;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.security.auth.PrincipalThreadLocal;
import com.liferay.portal.kernel.security.permission.PermissionChecker;
import com.liferay.portal.kernel.security.permission.PermissionCheckerFactoryUtil;
import com.liferay.portal.kernel.security.permission.PermissionThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupServiceUtil;
import com.liferay.portal.kernel.service.LayoutLocalServiceUtil;
import com.liferay.portal.kernel.service.LayoutSetLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.HashMapBuilder;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.util.PropsUtil;
import com.liferay.portal.util.PropsValues;

import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


@Component(immediate = true, property = {"key=application.startup.events", "service.ranking:Integer=1000"}, service = LifecycleAction.class)
public class ScreenNameUpdateAction implements LifecycleAction
{

    @Activate
    public void activate()
    {
        if (_log.isInfoEnabled())
        {
            _log.info("activate");
        }
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        // updateScreenName();
        // findSiteGroupAndImportLar();
    }


    private Group findSiteGroupAndImportLar()
    {
        Group addedGroup = null;
        try
        {
            List<Group> adminGroupList = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount());
            Optional<Group> firstMatch = adminGroupList.stream().filter(group -> group.getGroupKey().equalsIgnoreCase("admin")).findFirst();
            if (firstMatch.isPresent())
            {
                Group group = firstMatch.get();
                importLarFile(group);
            }
        }
        catch (RuntimeException e)
        {
            _log.error("Error occurred while creating group site  " + e.getMessage());
            _log.error(e);
        }
        return addedGroup;
    }


    private void importLarFile(Group group)
    {
        try
        {
            String privateCommunityLar = PropsUtil.get("default.group." + group.getGroupKey() + ".private.layouts.lar");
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
                            .put(PortletDataHandlerKeys.DATA_STRATEGY, new String[]{PortletDataHandlerKeys.DATA_STRATEGY_MIRROR})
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
                            .put("groupId", new String[]{String.valueOf(group.getGroupId())})
                            .put("_page-templates_page-templates", new String[]{Boolean.TRUE.toString()})
                            // .put("mvcRenderCommandName", new String[]{"viewImport"})
                            .put("PORTLET_DATA_com_liferay_layout_admin_web_portlet_GroupPagesPortlet", new String[]{Boolean.TRUE.toString()})
                            .put("privateLayout", new String[]{Boolean.TRUE.toString()}).build());
            ExportImportConfiguration exportImportConfiguration = ExportImportConfigurationLocalServiceUtil.addDraftExportImportConfiguration(
                    user.getUserId(), ExportImportConfigurationConstants.TYPE_IMPORT_LAYOUT, importLayoutSettingsMap);
            exportImportConfiguration.setGroupId(group.getGroupId());
            ExportImportLocalServiceUtil.importLayouts(exportImportConfiguration, larFile);
            _log.info("Lar file imported successfully for group " + group);
            //
            // Update group
            group.setManualMembership(false);
            group.setType(GroupConstants.TYPE_SITE_PRIVATE);
            GroupLocalServiceUtil.updateGroup(group);
            _log.info("Group update successfully!" + group);
        }
        catch (PortalException e)
        {
            _log.error("Failed to import Lar file for group :" + group + " with reason" + e.getMessage());
        }
    }


    private void manageLayout(Group createdGroup)
    {
        try
        {
            LayoutSet layoutsets = LayoutSetLocalServiceUtil.getLayoutSet(createdGroup.getGroupId(), false);
            _log.info("LayoutSet : " + layoutsets);
        }
        catch (PortalException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }


    private Group createSiteGroup()
    {
        Group addedGroup = null;
        try
        {
            List<Group> adminGroupList = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount());
            long adminGroupCount = adminGroupList.stream().filter(group -> group.getName().equalsIgnoreCase("admin")).count();
            if (adminGroupCount == 0)
            {
                setPermissionChecker();
                Map<Locale, String> nameMap = new HashMap<Locale, String>();
                nameMap.put(LocaleUtil.getDefault(), "admin");
                Map<Locale, String> descriptionMap = new HashMap<Locale, String>();
                descriptionMap.put(LocaleUtil.getDefault(), "admin site");
                addedGroup = GroupServiceUtil.addGroup(GroupConstants.DEFAULT_PARENT_GROUP_ID, GroupConstants.DEFAULT_LIVE_GROUP_ID, nameMap,
                        descriptionMap, GroupConstants.TYPE_SITE_PRIVATE, false, GroupConstants.MEMBERSHIP_RESTRICTION_TO_PARENT_SITE_MEMBERS,
                        "/admin", true, true, null);
            }
        }
        catch (RuntimeException | PortalException e)
        {
            _log.error("Error occurred while creating group site  " + e.getMessage());
            _log.error(e);
        }
        return addedGroup;
    }


    private void setPermissionChecker() throws RuntimeException
    {
        try
        {
            Company company = CompanyLocalServiceUtil.getCompanyByWebId(PropsValues.COMPANY_DEFAULT_WEB_ID);
            User user = UserLocalServiceUtil.getUserByScreenName(company.getCompanyId(), "master");
            PrincipalThreadLocal.setName(user.getUserId());
            PermissionChecker permissionChecker = PermissionCheckerFactoryUtil.create(user);
            PermissionThreadLocal.setPermissionChecker(permissionChecker);
        }
        catch (Exception exception)
        {
            throw new RuntimeException(exception);
        }
    }


    private void updateScreenName()
    {
        _log.info("processLifecycleEvent");
        try
        {
            User user = UserLocalServiceUtil.getDefaultUser(CompanyThreadLocal.getCompanyId());
            if (!PropsUtil.get("default.user.screen.name").equals(user.getScreenName()))
            {
                user.setScreenName(PropsUtil.get("default.user.screen.name"));
                UserLocalServiceUtil.updateUser(user);
            }
        }
        catch (PortalException e)
        {
            _log.warn(e.getMessage());
        }
        _log.info("ScreenNameUpdater executed");
    }


    private void _initImportLARFiles()
    {
        try
        {
            LayoutSet layoutsets = LayoutSetLocalServiceUtil.getLayoutSet(42050, true);
            System.out.println("layoutsets:" + layoutsets);
        }
        catch (PortalException e)
        {
            e.printStackTrace();
        }
        String privateLARFileName = PropsValues.DEFAULT_USER_PRIVATE_LAYOUTS_LAR;
        if (_log.isDebugEnabled())
        {
            _log.debug("Reading private LAR file " + privateLARFileName);
        }
        if (Validator.isNotNull(privateLARFileName))
        {
            privateLARFile = new File(privateLARFileName);
            if (!privateLARFile.exists())
            {
                _log.error("Private LAR file " + privateLARFile + " does not exist");
                privateLARFile = null;
            }
            else
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug("Using private LAR file " + privateLARFileName);
                }
            }
        }
    }


    private void _addDefaultUserPrivateLayouts(User user) throws Exception
    {
        Group group = user.getGroup();
        if (privateLARFile != null)
        {
            _addDefaultLayoutsByLAR(user.getUserId(), group.getGroupId(), true, privateLARFile);
        }
    }


    private void _addDefaultLayoutsByLAR(long userId, long groupId, boolean privateLayout, File larFile) throws Exception
    {
        User user = UserLocalServiceUtil.getUser(userId);
        Map<String, Serializable> importLayoutSettingsMap = ExportImportConfigurationSettingsMapFactoryUtil.buildImportLayoutSettingsMap(user,
                groupId, privateLayout, null,
                HashMapBuilder.put(PortletDataHandlerKeys.PERMISSIONS, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_ARCHIVED_SETUPS_ALL, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_CONFIGURATION, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_CONFIGURATION_ALL, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_DATA, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_DATA_ALL, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_DATA_CONTROL_DEFAULT, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_SETUP_ALL, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_USER_PREFERENCES_ALL, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.THEME_REFERENCE, new String[]{Boolean.TRUE.toString()}).build());
        ExportImportConfiguration exportImportConfiguration = ExportImportConfigurationLocalServiceUtil
                .addDraftExportImportConfiguration(user.getUserId(), ExportImportConfigurationConstants.TYPE_IMPORT_LAYOUT, importLayoutSettingsMap);
        ExportImportLocalServiceUtil.importLayouts(exportImportConfiguration, larFile);
    }


    private void _addDefaultLayoutsByLARJit()
    {
        try
        {
            List<Group> adminGroupList = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount());
            Optional<Group> findFirst = adminGroupList.stream().filter(group -> group.getName().equalsIgnoreCase("admin")).findFirst();
            if (findFirst.isPresent())
            {
                Group group = findFirst.get();
                File larFile = new File("D:/LIFERAY/7_4_GA2/ase/bundles/tomcat-9.0.43/conf/ase/menu/AdminSiteWithPageTemplate.lar");
                System.out.println("larFile:" + larFile);
                Company company = CompanyLocalServiceUtil.getCompanyByWebId(PropsValues.COMPANY_DEFAULT_WEB_ID);
                User user = UserLocalServiceUtil.getUserByScreenName(company.getCompanyId(), "master");
                Map<String, Serializable> importLayoutSettingsMap = ExportImportConfigurationSettingsMapFactoryUtil.buildImportLayoutSettingsMap(user,
                        group.getGroupId(), true, null,
                        HashMapBuilder.put(PortletDataHandlerKeys.PERMISSIONS, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_ARCHIVED_SETUPS_ALL, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_CONFIGURATION, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_CONFIGURATION_ALL, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_DATA, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_DATA_ALL, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_DATA_CONTROL_DEFAULT, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_SETUP_ALL, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_USER_PREFERENCES_ALL, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.THEME_REFERENCE, new String[]{Boolean.TRUE.toString()}).build());
                ExportImportConfiguration exportImportConfiguration = ExportImportConfigurationLocalServiceUtil.addDraftExportImportConfiguration(
                        user.getUserId(), ExportImportConfigurationConstants.TYPE_IMPORT_LAYOUT, importLayoutSettingsMap);
                ExportImportLocalServiceUtil.importLayouts(exportImportConfiguration, larFile);
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }


    private void _addDefaultUserPrivateLayoutByProperties(long userId, long groupId) throws Exception
    {
        String friendlyURL = "/admin";
        Layout layout = LayoutLocalServiceUtil.addLayout(userId, groupId, true, LayoutConstants.DEFAULT_PARENT_LAYOUT_ID,
                PropsValues.DEFAULT_USER_PRIVATE_LAYOUT_NAME, StringPool.BLANK, StringPool.BLANK, LayoutConstants.TYPE_PORTLET, false, friendlyURL,
                new ServiceContext());
        LayoutTypePortlet layoutTypePortlet = (LayoutTypePortlet) layout.getLayoutType();
        layoutTypePortlet.setLayoutTemplateId(0, PropsValues.DEFAULT_USER_PRIVATE_LAYOUT_TEMPLATE_ID, false);
        LayoutTemplate layoutTemplate = layoutTypePortlet.getLayoutTemplate();
        for (String columnId : layoutTemplate.getColumns())
        {
            String keyPrefix = PropsKeys.DEFAULT_USER_PRIVATE_LAYOUT_PREFIX;
            String portletIds = PropsUtil.get(keyPrefix.concat(columnId));
            layoutTypePortlet.addPortletIds(0, StringUtil.split(portletIds), columnId, false);
        }
        LayoutLocalServiceUtil.updateLayout(layout.getGroupId(), layout.isPrivateLayout(), layout.getLayoutId(), layout.getTypeSettings());
        boolean updateLayoutSet = false;
        LayoutSet layoutSet = layout.getLayoutSet();
        if (Validator.isNotNull(PropsValues.DEFAULT_USER_PRIVATE_LAYOUT_REGULAR_THEME_ID))
        {
            layoutSet.setThemeId(PropsValues.DEFAULT_USER_PRIVATE_LAYOUT_REGULAR_THEME_ID);
            updateLayoutSet = true;
        }
        if (Validator.isNotNull(PropsValues.DEFAULT_USER_PRIVATE_LAYOUT_REGULAR_COLOR_SCHEME_ID))
        {
            layoutSet.setColorSchemeId(PropsValues.DEFAULT_USER_PRIVATE_LAYOUT_REGULAR_COLOR_SCHEME_ID);
            updateLayoutSet = true;
        }
        if (updateLayoutSet)
        {
            LayoutSetLocalServiceUtil.updateLayoutSet(layoutSet);
        }
    }

    protected File privateLARFile;
    private static final Log _log = LogFactoryUtil.getLog(ScreenNameUpdateAction.class);
}