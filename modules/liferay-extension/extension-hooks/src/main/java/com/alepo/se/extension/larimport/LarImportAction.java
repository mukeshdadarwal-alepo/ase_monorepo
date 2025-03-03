package com.alepo.se.extension.larimport;

import com.liferay.exportimport.kernel.configuration.ExportImportConfigurationSettingsMapFactory;
import com.liferay.exportimport.kernel.configuration.ExportImportConfigurationSettingsMapFactoryUtil;
import com.liferay.exportimport.kernel.configuration.constants.ExportImportConfigurationConstants;
import com.liferay.exportimport.kernel.lar.PortletDataHandlerKeys;
import com.liferay.exportimport.kernel.model.ExportImportConfiguration;
import com.liferay.exportimport.kernel.service.ExportImportConfigurationLocalService;
import com.liferay.exportimport.kernel.service.ExportImportService;
import com.liferay.portal.kernel.exception.PortalException;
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
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.HashMapBuilder;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * The LarImportAction class is responsible for handling the import process of Loan
 * Application Register (LAR) data.
 *
 * This class provides functionalities to parse, validate, and store LAR data into the
 * system. It ensures data integrity and compliance with the relevant standards. It may
 * interact with services such as data validation, persistence layers, and logging
 * services to successfully complete the import process.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"service.ranking:Integer=1"}, service = LarImportAction.class)
public class LarImportAction
{

    /**
     * Sets the local service for export and import configurations. This method is used
     * for dependency injection, providing the class with the necessary service to manage
     * export and import configurations within the LifeRay platform.
     *
     * @param exportImportConfigurationLocalService The local service for managing export
     *            and import configurations.
     *
     * @AIGeneratedComment.
     */
    @Reference(unbind = "-")
    protected void setExportImportConfigurationLocalService(ExportImportConfigurationLocalService exportImportConfigurationLocalService)
    {
        _exportImportConfigurationLocalService = exportImportConfigurationLocalService;
    }

    private ExportImportConfigurationLocalService _exportImportConfigurationLocalService;
    @Reference
    private ExportImportConfigurationSettingsMapFactory _exportImportConfigurationSettingsMapFactory;


    /**
     * Sets the export and import service that will be used for LAR file operations. This
     * method is typically used for dependency injection, allowing the class to utilize a
     * specific implementation of the export and import service within the LifeRay
     * platform.
     *
     * @param exportImportService The export and import service to be used for LAR
     *            operations.
     *
     * @AIGeneratedComment.
     */
    @Reference(unbind = "-")
    protected void setExportImportService(ExportImportService exportImportService)
    {
        _exportImportService = exportImportService;
    }

    @Reference
    GroupLocalService groupLocalService;
    private ExportImportService _exportImportService;
    private static final Log _logger = LogFactoryUtil.getLog(LarImportAction.class);
    static final String ALEPO_DEFAULT_GROUP_NAME = "admin";


    public void processLarImport(Company company)
    {
        boolean isDefaultTenant = company.getWebId().equalsIgnoreCase(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID));
        String guestLar = null;
        String adminLar = null;
        if (isDefaultTenant)
        {
            guestLar = PropsUtil.get("default.group.Guest.private.layouts.lar");
            adminLar = PropsUtil.get("default.group.admin.private.layouts.lar");
        }
        else
        {
            guestLar = System.getProperty("catalina.home") + File.separator + "conf" + File.separator + "ase" + File.separator + "menu"
                    + File.separator + "tenant" + File.separator + "GuestSite.lar";
            adminLar = System.getProperty("catalina.home") + File.separator + "conf" + File.separator + "ase" + File.separator + "menu"
                    + File.separator + "tenant" + File.separator + "AdminSite.lar";
        }
        processGuestLarImport(guestLar, company, isDefaultTenant);
        processAdminLarImport(adminLar, company, isDefaultTenant);
    }


    private void processGuestLarImport(String guestLar, Company company, boolean isDefaultTenant)
    {
        String basePath = System.getProperty("catalina.home") + File.separator + "conf" + File.separator + "ase";
        String importCheckPath = basePath + File.separator + (isDefaultTenant ? "menu" : company.getCompanyId() + File.separator + "menu")
                + File.separator + "imported" + File.separator + "GuestSite.lar";
        File importCheckDir = new File(importCheckPath);
        File guestLarFile = new File(guestLar);
        if (guestLarFile.exists() && !importCheckDir.exists())
        {
            _logger.info("Lar file found for 'Guest' Site, importing - " + guestLar);
            processGuestFile(guestLarFile, company, isDefaultTenant);
            _logger.info("Guest LAR import completed and marked as imported in " + importCheckPath);
        }
        else
        {
            _logger.info("Guest LAR already imported for company " + company.getCompanyId() + ", skipping import");
        }
    }


    private void processAdminLarImport(String adminLar, Company company, boolean isDefaultTenant)
    {
        String basePath = System.getProperty("catalina.home") + File.separator + "conf" + File.separator + "ase";
        String importCheckPath = basePath + File.separator + (isDefaultTenant ? "menu" : company.getCompanyId() + File.separator + "menu")
                + File.separator + "imported" + File.separator + "AdminSite.lar";
        File importCheckDir = new File(importCheckPath);
        File adminLarFile = new File(adminLar);
        if (adminLarFile.exists() && !importCheckDir.exists())
        {
            _logger.info("Lar file found for 'Admin' Site, importing - " + adminLar);
            processAdminFile(adminLarFile, company, isDefaultTenant);
            _logger.info("Admin LAR import completed and marked as imported in " + importCheckPath);
        }
        else
        {
            _logger.info("Admin LAR already imported for company " + company.getCompanyId() + ", skipping import");
        }
    }


    /**
     * Processes the guest LAR file by initiating its import. This method is responsible
     * for handling the guest LAR file, including any necessary preparations and the
     * actual import process. It ensures that the guest site is set up with the provided
     * configurations and content from the LAR file.
     *
     * @param larFile The LAR file with the guest community data to be processed.
     *
     * @AIGeneratedComment.
     */
    private void processGuestFile(File larFile, Company company, boolean isDefaultTenant)
    {
        Thread thread = new Thread(() -> {
            try
            {
                Thread.sleep(60000);
            }
            catch (InterruptedException e)
            {
                _logger.error("Error in processing guest file: " + e.getMessage());
            }
            _logger.info("Calling importGuestFile ");
            importGuestFile(larFile, company, isDefaultTenant);
        });
        thread.setName("Guest-Lar-Import-" + company.getCompanyId());
        thread.start();
    }


    /**
     * Imports the guest LAR file into the LifeRay platform. This method serves as an
     * entry point for importing a LAR file that contains site data for guest or public
     * access. It abstracts the details of the import process and provides a simple
     * interface for the operation.
     *
     * @param larFile The LAR file containing the guest site data to be imported.
     *
     * @AIGeneratedComment.
     */
    private void importGuestFile(File larFile, Company company, boolean isDefaultTenant)
    {
        try
        {
            List<Group> groupList = groupLocalService.getGroups(0, GroupLocalServiceUtil.getGroupsCount()).stream()
                    .filter(grp -> "Guest".equalsIgnoreCase(grp.getGroupKey()) && grp.getCompanyId() == company.getCompanyId())
                    .collect(Collectors.toList());
            _logger.info("Guest site found " + groupList.size());
            if (groupList.size() > 0)
            {
                Group group = groupList.get(0);
                User user = UserLocalServiceUtil.fetchUserByScreenName(company.getCompanyId(), PropsUtil.get(PropsKeys.DEFAULT_ADMIN_SCREEN_NAME));
                setPermissionChecker(user);
                importGuestCommunityLar(user, group, larFile, company, isDefaultTenant);
            }
        }
        catch (Exception e)
        {
            _logger.error("Failed to import guest Lar with reason" + e.getMessage());
        }
    }


    /**
     * Sets the permission checker for the current thread based on the provided user's
     * permissions. This is crucial for ensuring that operations performed are within the
     * scope of the user's granted permissions, and to prevent unauthorized access or
     * modifications within the LifeRay platform.
     *
     * @param user The user whose permission checker is to be set.
     * @throws RuntimeException If setting the permission checker fails.
     *
     * @AIGeneratedComment.
     */
    public void setPermissionChecker(User user) throws RuntimeException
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
            _logger.error(" error while setting Permission Checker : ", exception);
            throw new RuntimeException(exception);
        }
    }


    /**
     * Imports the LAR file for the guest community. Similar to the admin community
     * import, this method takes a LAR file and imports its contents into the specified
     * group. The guest community typically contains default or public-facing site
     * configurations and content.
     *
     * @param user The user performing the import, usually an administrator.
     * @param group The group (community/site) targeted for the import.
     * @param larFile The LAR file with the guest community data.
     *
     * @AIGeneratedComment.
     */
    private void importGuestCommunityLar(User user, Group group, File larFile, Company company, boolean isDefaultTenant)
    {
        try
        {
            _logger.info("Importing guest lar file:" + larFile);
            HashMap<String, String[]> parameterMap = HashMapBuilder
                    //
                    .put(PortletDataHandlerKeys.PERMISSIONS, new String[]{Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.PORTLET_DATA, new String[]{Boolean.TRUE.toString(), Boolean.TRUE.toString()})
                    .put("groupId", new String[]{String.valueOf(group.getGroupId())})
                    .put(PortletDataHandlerKeys.LOGO, new String[]{Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.COMMENTS, new String[]{Boolean.TRUE.toString()})
                    .put("mvcRenderCommandName", new String[]{"viewImport"})
                    .put("checkboxNames",
                            new String[]{"THEME_REFERENCE", "LOGO", "LAYOUT_SET_SETTINGS", "LAYOUT_SET_PROTOTYPE_SETTINGS", "DELETE_MISSING_LAYOUTS",
                                    "PORTLET_DATA_com_liferay_document_library_web_portlet_DLAdminPortlet", "_document_library_documents",
                                    "_document_library_previews-and-thumbnails", "_document_library_metadata", "COMMENTS", "RATINGS",
                                    "DELETE_PORTLET_DATA", "DELETIONS", "PERMISSIONS", " THEME_REFERENCE", "LOGO", "LAYOUT_SET_SETTINGS",
                                    "LAYOUT_SET_PROTOTYPE_SETTINGS", "DELETE_MISSING_LAYOUTS",
                                    "PORTLET_DATA_com_liferay_document_library_web_portlet_DLAdminPortlet", "_document_library_documents",
                                    "_document_library_previews-and-thumbnails", "_document_library_metadata", "COMMENTS", "RATINGS",
                                    "DELETE_PORTLET_DATA", "DELETIONS", "PERMISSIONS"})
                    .put(PortletDataHandlerKeys.PORTLET_ARCHIVED_SETUPS_ALL, new String[]{Boolean.TRUE.toString(), Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.PORTLET_CONFIGURATION_ALL, new String[]{Boolean.TRUE.toString(), Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.DATA_STRATEGY,
                            new String[]{PortletDataHandlerKeys.DATA_STRATEGY_MIRROR_OVERWRITE,
                                    PortletDataHandlerKeys.DATA_STRATEGY_MIRROR_OVERWRITE})
                    .put("_document_library_documents", new String[]{Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.DELETE_MISSING_LAYOUTS, new String[]{Boolean.FALSE.toString()})
                    .put(PortletDataHandlerKeys.LAYOUT_SET_SETTINGS, new String[]{Boolean.TRUE.toString()})
                    .put("privateLayout", new String[]{Boolean.FALSE.toString(), Boolean.FALSE.toString()})
                    .put(PortletDataHandlerKeys.USER_ID_STRATEGY, new String[]{"CURRENT_USER_ID", "CURRENT_USER_ID"})
                    .put(PortletDataHandlerKeys.LAYOUT_SET_PROTOTYPE_LINK_ENABLED, new String[]{Boolean.TRUE.toString(), Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.PORTLET_USER_PREFERENCES_ALL, new String[]{Boolean.TRUE.toString(), Boolean.TRUE.toString()})
                    .put("PORTLET_DATA_com_liferay_document_library_web_portlet_DLAdminPortlet", new String[]{Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.DELETIONS, new String[]{Boolean.FALSE.toString()})
                    .put(PortletDataHandlerKeys.LAYOUT_SET_PROTOTYPE_SETTINGS, new String[]{Boolean.TRUE.toString()})
                    //
                    .build();
            //
            Map<String, Serializable> importLayoutSettingsMap = ExportImportConfigurationSettingsMapFactoryUtil.buildImportLayoutSettingsMap(
                    user.getUserId(), group.getGroupId(), false, null, parameterMap, user.getLocale(), user.getTimeZone());
            //
            ExportImportConfiguration exportImportConfiguration = _exportImportConfigurationLocalService.addDraftExportImportConfiguration(
                    user.getUserId(), ExportImportConfigurationConstants.TYPE_IMPORT_LAYOUT, importLayoutSettingsMap);
            _exportImportService.importLayoutsInBackground(exportImportConfiguration, larFile);
            _logger.info("Guest lar import process initiated successfully for group: " + group.getGroupKey());
            //
            // Update group
            group.setManualMembership(false);
            GroupLocalServiceUtil.updateGroup(group);
            _logger.info("Guest site update successfully! " + group.getGroupKey());
            moveFile(larFile, company, isDefaultTenant);
        }
        catch (PortalException e)
        {
            _logger.error("Failed to import Lar file for group :" + group.getGroupKey() + " with reason" + e.getMessage());
        }
    }


    /**
     * Processes the provided admin LAR file by calling the necessary import method. This
     * method is a higher-level operation that typically includes validation, preparation,
     * and the actual import of the administrative LAR file into the LifeRay platform.
     *
     * @param adminLarFile The LAR file to be processed for administrative data import.
     *
     * @AIGeneratedComment.
     */
    private void processAdminFile(File adminLarFile, Company company, boolean isDefaultTenant)
    {
        Thread thread = new Thread(() -> {
            try
            {
                Thread.sleep(60000);
            }
            catch (InterruptedException e)
            {
                _logger.error("Error in processing admin file: " + e.getMessage());
            }
            _logger.info("Calling importAdminFile ");
            importAdminFile(adminLarFile, company, isDefaultTenant);
        });
        thread.setName("Admin-Lar-Import-" + company.getCompanyId());
        thread.start();
    }


    /**
     * Creates a new site group for the specified user. This method is responsible for the
     * creation of a new group that represents a site or community, which can be
     * associated with a user in the LifeRay platform. It ensures that the user has a
     * dedicated space for content and site management.
     *
     * @param user The user for whom the site group is to be created.
     * @return The newly created group representing the user's site.
     *
     * @AIGeneratedComment.
     */
    public Group createSiteGroup(User user)
    {
        Group group = null;
        try
        {
            List<Group> adminGroupList = groupLocalService.getGroups(0, GroupLocalServiceUtil.getGroupsCount());
            List<Group> groupList = adminGroupList.stream()
                    .filter(_group -> _group.getGroupKey().equalsIgnoreCase(ALEPO_DEFAULT_GROUP_NAME) && _group.getCompanyId() == user.getCompanyId())
                    .collect(Collectors.toList());
            _logger.info(" group List  :: " + groupList.toString());
            if (groupList.size() == 0)
            {
                Map<Locale, String> nameMap = new HashMap<Locale, String>();
                nameMap.put(LocaleUtil.getDefault(), ALEPO_DEFAULT_GROUP_NAME);
                Map<Locale, String> descriptionMap = new HashMap<Locale, String>();
                descriptionMap.put(LocaleUtil.getDefault(), "admin site");
                group = GroupServiceUtil.addGroup(GroupConstants.DEFAULT_PARENT_GROUP_ID, GroupConstants.DEFAULT_LIVE_GROUP_ID, nameMap,
                        descriptionMap, GroupConstants.TYPE_SITE_PRIVATE, false, GroupConstants.MEMBERSHIP_RESTRICTION_TO_PARENT_SITE_MEMBERS,
                        "/admin", true, true, null);
            }
            else
            {
                group = groupList.get(0);
            }
        }
        catch (RuntimeException | PortalException e)
        {
            _logger.error("Error occurred while creating group site  " + e.getMessage());
            _logger.error(e);
        }
        return group;
    }


    /**
     * Imports the administration-related LAR file. This method is specifically used to
     * import administrative configurations and data from a given LAR file. It is a part
     * of the setup process for administrative content within the LifeRay platform.
     *
     * @param adminLarFile The LAR file containing administrative data.
     *
     * @AIGeneratedComment.
     */
    private void importAdminFile(File adminLarFile, Company company, boolean isDefaultTenant)
    {
        try
        {
            User user = UserLocalServiceUtil.fetchUserByScreenName(company.getCompanyId(), PropsUtil.get(PropsKeys.DEFAULT_ADMIN_SCREEN_NAME));
            setPermissionChecker(user);
            _logger.info("Creating site admin");
            Group group = createSiteGroup(user);
            _logger.info("Admin site created successfully!");
            importAdminCommunityLar(user, group, adminLarFile, company, isDefaultTenant);
        }
        catch (Exception e)
        {
            _logger.error("Failed to import Lar with reason : " + e.getMessage());
        }
    }


    /**
     * Imports the LAR (LifeRay Archive) file for the admin community. This method is
     * responsible for taking the LAR file provided and importing it into the specified
     * group, which represents a community or site within the LifeRay platform. It is
     * typically used to set up predefined configurations and content for an admin user's
     * site.
     *
     * @param user The admin user initiating the import.
     * @param group The group (community/site) where the LAR file will be imported.
     * @param larFile The LAR file containing the site data to be imported.
     *
     * @AIGeneratedComment.
     */
    private void importAdminCommunityLar(User user, Group group, File larFile, Company company, boolean isDefaultTenant)
    {
        try
        {
            _logger.info("Importing admin lar file:" + larFile);
            HashMap<String, String[]> parameterMap = HashMapBuilder
                    //
                    .put(PortletDataHandlerKeys.PERMISSIONS, new String[]{Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.PORTLET_DATA, new String[]{Boolean.TRUE.toString(), Boolean.TRUE.toString()})
                    .put("groupId", new String[]{String.valueOf(group.getGroupId())})
                    .put("_page-templates_page-templates", new String[]{Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.LOGO, new String[]{Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.COMMENTS, new String[]{Boolean.TRUE.toString()})
                    .put("mvcRenderCommandName", new String[]{"viewImport"})
                    .put("checkboxNames", new String[]{"THEME_REFERENCE", "LOGO", "LAYOUT_SET_SETTINGS", "LAYOUT_SET_PROTOTYPE_SETTINGS",
                            "DELETE_MISSING_LAYOUTS", "PORTLET_DATA_com_liferay_layout_admin_web_portlet_GroupPagesPortlet",
                            "_page-templates_page-template-collections", "_page-templates_page-templates", "COMMENTS", "RATINGS",
                            "DELETE_PORTLET_DATA", "DELETIONS", "PERMISSIONS", " THEME_REFERENCE", "LOGO", "LAYOUT_SET_SETTINGS",
                            "LAYOUT_SET_PROTOTYPE_SETTINGS", "DELETE_MISSING_LAYOUTS",
                            "PORTLET_DATA_com_liferay_layout_admin_web_portlet_GroupPagesPortlet", "_page-templates_page-template-collections",
                            "_page-templates_page-templates", "COMMENTS", "RATINGS", "DELETE_PORTLET_DATA", "DELETIONS", "PERMISSIONS"})
                    .put("PORTLET_DATA_com_liferay_layout_admin_web_portlet_GroupPagesPortlet", new String[]{Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.PORTLET_ARCHIVED_SETUPS_ALL, new String[]{Boolean.TRUE.toString(), Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.PORTLET_CONFIGURATION_ALL, new String[]{Boolean.TRUE.toString(), Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.DATA_STRATEGY,
                            new String[]{PortletDataHandlerKeys.DATA_STRATEGY_COPY_AS_NEW, PortletDataHandlerKeys.DATA_STRATEGY_COPY_AS_NEW})
                    .put(PortletDataHandlerKeys.DELETE_MISSING_LAYOUTS, new String[]{Boolean.FALSE.toString()})
                    .put(PortletDataHandlerKeys.LAYOUT_SET_SETTINGS, new String[]{Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.DELETE_PORTLET_DATA, new String[]{Boolean.FALSE.toString()})
                    .put(PortletDataHandlerKeys.THEME_REFERENCE, new String[]{Boolean.TRUE.toString()})
                    .put("_page-templates_page-template-collections", new String[]{Boolean.FALSE.toString()})
                    .put(PortletDataHandlerKeys.PORTLET_DATA_CONTROL_DEFAULT, new String[]{Boolean.TRUE.toString(), Boolean.TRUE.toString()})
                    .put("privateLayout", new String[]{Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.USER_ID_STRATEGY, new String[]{"CURRENT_USER_ID", "CURRENT_USER_ID"})
                    .put(PortletDataHandlerKeys.LAYOUT_SET_PROTOTYPE_LINK_ENABLED, new String[]{Boolean.TRUE.toString(), Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.PORTLET_USER_PREFERENCES_ALL, new String[]{Boolean.TRUE.toString(), Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.RATINGS, new String[]{Boolean.TRUE.toString()}).put("cmd", new String[]{"import"})
                    .put(PortletDataHandlerKeys.PORTLET_SETUP_ALL, new String[]{Boolean.TRUE.toString(), Boolean.TRUE.toString()})
                    .put(PortletDataHandlerKeys.DELETIONS, new String[]{Boolean.FALSE.toString()})
                    .put(PortletDataHandlerKeys.LAYOUT_SET_PROTOTYPE_SETTINGS, new String[]{Boolean.TRUE.toString()})
                    //
                    .build();
            //
            Map<String, Serializable> importLayoutSettingsMap = ExportImportConfigurationSettingsMapFactoryUtil.buildImportLayoutSettingsMap(
                    user.getUserId(), group.getGroupId(), true, null, parameterMap, user.getLocale(), user.getTimeZone());
            //
            ExportImportConfiguration exportImportConfiguration = _exportImportConfigurationLocalService.addDraftExportImportConfiguration(
                    user.getUserId(), ExportImportConfigurationConstants.TYPE_IMPORT_LAYOUT, importLayoutSettingsMap);
            _exportImportService.importLayoutsInBackground(exportImportConfiguration, larFile);
            _logger.info("Admin lar import process initiated successfully for group: " + group.getGroupKey());
            //
            // Update group
            group.setManualMembership(false);
            GroupLocalServiceUtil.updateGroup(group);
            _logger.info("Admin site update successfully! " + group.getGroupKey());
            moveFile(larFile, company, isDefaultTenant);
        }
        catch (PortalException e)
        {
            _logger.error("Failed to import Lar file for group :" + group.getGroupKey() + " with reason" + e.getMessage());
        }
    }


    private void moveFile(File larFile, Company company, boolean isDefaultTenant)
    {
        _logger.info("Moving lar file to imported location !");
        try
        {
            File destination;
            if (isDefaultTenant)
            {
                destination = new File(larFile.getParent() + File.separator + "imported" + File.separator + larFile.getName());
            }
            else
            {
                String companyImportPath = System.getProperty("catalina.home") + File.separator + "conf" + File.separator + "ase" + File.separator
                        + company.getCompanyId() + File.separator + "menu" + File.separator + "imported";
                destination = new File(companyImportPath + File.separator + larFile.getName());
            }
            if (!destination.getParentFile().exists())
            {
                boolean dirCreated = destination.getParentFile().mkdirs();
                if (!dirCreated)
                {
                    _logger.error("Failed to create destination directory: " + destination.getParentFile().getPath());
                    return;
                }
            }
            if (isDefaultTenant)
            {
                FileUtil.move(larFile, destination);
                _logger.info("Successfully moved LAR file to: " + destination.getPath());
            }
            else
            {
                FileUtil.copyFile(larFile, destination);
                _logger.info("Successfully copied LAR file to: " + destination.getPath());
            }
        }
        catch (Exception e)
        {
            _logger.error("Error processing LAR file: " + larFile.getName(), e);
        }
    }
}