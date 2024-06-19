package com.alepo.se.hooks.startup;

import com.alepo.se.utils.constants.CustomConstantValues;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.exportimport.kernel.configuration.ExportImportConfigurationSettingsMapFactoryUtil;
import com.liferay.exportimport.kernel.configuration.constants.ExportImportConfigurationConstants;
import com.liferay.exportimport.kernel.lar.PortletDataHandlerKeys;
import com.liferay.exportimport.kernel.model.ExportImportConfiguration;
import com.liferay.exportimport.kernel.service.ExportImportConfigurationLocalServiceUtil;
import com.liferay.exportimport.kernel.service.ExportImportLocalServiceUtil;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.GroupConstants;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.security.auth.PrincipalThreadLocal;
import com.liferay.portal.kernel.security.permission.PermissionChecker;
import com.liferay.portal.kernel.security.permission.PermissionCheckerFactoryUtil;
import com.liferay.portal.kernel.security.permission.PermissionThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.HashMapBuilder;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.util.PropsUtil;
import com.liferay.portal.util.PropsValues;

import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The SiteAndLayoutAction class is responsible for managing site and layout related
 * lifecycle events within a Liferay portal environment. It implements the LifecycleAction
 * interface, allowing it to integrate with Liferay's event system and perform specific
 * actions when certain lifecycle events occur.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"key=application.startup.events", "service.ranking:Integer=1000"}, service = LifecycleAction.class)
public class SiteAndLayoutAction implements LifecycleAction
{

    /**
     * Activates the component. This method is called when the component is being
     * activated (e.g., during server startup or when enabled by configuration). It
     * typically contains initialization logic and resource allocation required for the
     * component to function correctly.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        if (_log.isInfoEnabled())
        {
            _log.info("SiteAndLayoutAction activate");
        }
    }


    /**
     * Processes a lifecycle event in the application. This method is a hook for the
     * application's event system and allows for custom logic to be executed during
     * certain stages of the application's lifecycle, such as startup or shutdown.
     *
     * @param lifecycleEvent The lifecycle event that is being processed.
     * @throws ActionException if there is an error processing the event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
    }


    /**
     * Imports a LAR file into the given group. This private method is typically a helper
     * method called by public import methods to handle the file import process. It
     * performs the actual import of the LAR file, applying the data and configuration
     * contained within the file to the specified group.
     *
     * @param group The group into which the LAR file will be imported.
     *
     * @AIGeneratedComment.
     */
    private void importLarFile(Group group)
    {
        try
        {
            String privateCommunityLar = PropsUtil
                    .get(CustomConstantValues.DEFAULT_GROUP_ + group.getGroupKey() + CustomConstantValues._PRIVATE_LAYOUTS_GROUP);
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
            //
            _log.info("Lar file imported successfully for group " + group);
        }
        catch (PortalException e)
        {
            _log.error("Failed to import Lar file for group :" + group + " with reason" + e.getMessage());
        }
    }


    /**
     * Imports a LAR (Liferay Archive) file into the specified group. This method is used
     * to import site templates, data, and configurations from an archive file, allowing
     * for easy site replication or restoration.
     *
     * @param group The group (site) into which the LAR file will be imported.
     * @throws PortalException if there is an error during the import process.
     *
     * @AIGeneratedComment.
     */
    public void importLarFile2(Group group) throws PortalException
    {
        String privateCommunityLar = PropsUtil
                .get(CustomConstantValues.DEFAULT_GROUP_ + group.getGroupKey() + CustomConstantValues._PRIVATE_LAYOUTS_GROUP);
        File larFile = new File(privateCommunityLar);
        _log.info("Importing lar file:" + larFile);
        User user = UserLocalServiceUtil.getUser(group.getCreatorUserId());
        //
        ExportImportConfiguration exportImportConfiguration2 = ExportImportConfigurationLocalServiceUtil
                .createExportImportConfiguration(CounterLocalServiceUtil.increment(ExportImportConfiguration.class.getName()));
        exportImportConfiguration2.setUserId(user.getUserId());
        exportImportConfiguration2.setGroupId(group.getGroupId());
        exportImportConfiguration2.setType(ExportImportConfigurationConstants.TYPE_IMPORT_LAYOUT);
        exportImportConfiguration2.setSettings(
                "{\"javaClass\":\"java.util.HashMap\",\"map\":{\"timezone\":{\"javaClass\":\"sun.util.calendar.ZoneInfo\",\"serializable\":"
                        + "{\"dstSavings\":0,\"offsets\":[19800000,19270000,23400000,3600000],\"simpleTimeZoneParams\":null,\"rawOffset\":19800000,"
                        + "\"rawOffsetDiff\":0,\"checksum\":-859642511,\"ID\":\"Asia/Calcutta\",\"transitions\":[-9048018124799999,-8272714424320000,"
                        + "-3651917414399950,-3571952025600000,-3533362790399950,-3129937920000000,8660422656000000],\"willGMTOffsetChange\":false}},"
                        + "\"targetGroupId\":" + String.valueOf(group.getGroupId())
                        + ",\"locale\":{\"javaClass\":\"java.util.Locale\",\"locale\":{\"country\":\"US\",\"variant\":\"\",\"language\":\"en\"}},"
                        + "\"privateLayout\":true,\"parameterMap\":{\"javaClass\":\"java.util.HashMap\",\"map\":{\"LAYOUT_SET_SETTINGS\":[\"true\"],"
                        + "\"DELETE_PORTLET_DATA\":[\"false\"],\"PERMISSIONS\":[\"true\"],\"THEME_REFERENCE\":[\"true\"],\"PORTLET_DATA\":[\"true\"],"
                        + "\"groupId\":[\" " + String.valueOf(group.getGroupId())
                        + "\"],\"_page-templates_page-templates\":[\"true\"],\"LOGO\":[\"true\"],\"COMMENTS\":[\"true\"],"
                        + "\"_page-templates_page-template-collections\":[\"false\"],\"PORTLET_DATA_CONTROL_DEFAULT\":[\"true\"],\"privateLayout\":"
                        + "[\"true\"],\"USER_ID_STRATEGY\":[\"CURRENT_USER_ID\"],\"LAYOUT_SET_PROTOTYPE_LINK_ENABLED\":[\"true\"],"
                        + "\"PORTLET_DATA_com_liferay_layout_admin_web_portlet_GroupPagesPortlet\":[\"true\"],\"PORTLET_ARCHIVED_SETUPS_ALL"
                        + "\":[\"true\"],\"PORTLET_CONFIGURATION_ALL\":[\"true\"],\"PORTLET_USER_PREFERENCES_ALL\":[\"true\"],\"RATINGS\":"
                        + "[\"true\"],\"DATA_STRATEGY\":[\"DATA_STRATEGY_MIRROR\"],\"PORTLET_SETUP_ALL\":[\"true\"],\"DELETIONS\":[\"false\"]"
                        + ",\"DELETE_MISSING_LAYOUTS\":[\"false\"],\"LAYOUT_SET_PROTOTYPE_SETTINGS\":[\"true\"]}},\"userId\":"
                        + String.valueOf(user.getUserId()) + "}}");
        ExportImportLocalServiceUtil.importLayouts(exportImportConfiguration2, larFile);
    }


    /**
     * Manages the layout for the specified group. It is responsible for updating or
     * configuring the layout settings of a site group. This may include creating default
     * pages, setting up a theme, or other layout-related configurations.
     *
     * @param group The site group whose layout is to be managed.
     *
     * @AIGeneratedComment.
     */
    private void manageLayout(Group group)
    {
        try
        {
            group.setManualMembership(false);
            group.setType(GroupConstants.TYPE_SITE_PRIVATE);
            GroupLocalServiceUtil.updateGroup(group);
            _log.info("Group update successfully!" + group);
        }
        catch (SystemException e)
        {
            _log.error("Error in managing layout: " + e.getMessage());
        }
    }


    /**
     * Creates a new site group. This method encapsulates the logic required to initialize
     * and configure a new group object that represents a site within the system. This is
     * typically used during the site creation process.
     *
     * @return The newly created Group object representing the site.
     *
     * @AIGeneratedComment.
     */
    private Group createSiteGroup()
    {
        Group group = null;
        try
        {
            List<Group> adminGroupList = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount());
            long adminGroupCount = adminGroupList.stream()
                    .filter(_group -> _group.getGroupKey().equalsIgnoreCase(CustomConstantValues.ALEPO_DEFAULT_GROUP_NAME)).count();
            if (adminGroupCount == 0)
            {
                setPermissionChecker();
                Map<Locale, String> nameMap = new HashMap<Locale, String>();
                nameMap.put(LocaleUtil.getDefault(), CustomConstantValues.ALEPO_DEFAULT_GROUP_NAME);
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


    /**
     * Initializes the permission checker for the current thread. This method is expected
     * to set up the necessary context for permission checking operations that will occur
     * later in the application's workflow. It throws a RuntimeException if the permission
     * checker cannot be set, which typically indicates a severe error in the
     * application's security context.
     *
     * @throws RuntimeException if the permission checker cannot be initialized.
     *
     * @AIGeneratedComment.
     */
    private void setPermissionChecker() throws RuntimeException
    {
        try
        {
            Company company = CompanyLocalServiceUtil.getCompanyByWebId(PropsValues.COMPANY_DEFAULT_WEB_ID);
            CompanyThreadLocal.setCompanyId(company.getCompanyId());
            User user = UserLocalServiceUtil.getUserByScreenName(company.getCompanyId(), PropsValues.DEFAULT_ADMIN_SCREEN_NAME);
            PrincipalThreadLocal.setName(user.getUserId());
            PermissionChecker permissionChecker = PermissionCheckerFactoryUtil.create(user);
            PermissionThreadLocal.setPermissionChecker(permissionChecker);
        }
        catch (Exception exception)
        {
            throw new RuntimeException(exception);
        }
    }

    protected File privateLARFile;
    private static final Log _log = LogFactoryUtil.getLog(SiteAndLayoutAction.class);
}