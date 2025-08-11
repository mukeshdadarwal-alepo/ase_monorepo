package com.alepo.product.ase.extensions.util;

import com.alepo.se.utils.constants.AdminConstants;
import com.liferay.document.library.kernel.model.DLFolderConstants;
import com.liferay.document.library.kernel.service.DLAppLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.upload.UploadPortletRequest;
import com.liferay.portal.kernel.util.MimeTypesUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.Validator;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * Utility class for handling logo upload operations.
 * 
 * @author your.name
 */
public final class LogoUploadUtil
{

    private static final Log logger = LogFactoryUtil.getLog(LogoUploadUtil.class);
    private static final String DEFAULT_LOGO_FILENAME = "logo-light.png";
    private static final String IMAGE_FOLDER = "image";


    /**
     * Private constructor to prevent instantiation.
     */
    private LogoUploadUtil()
    {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }


    /**
     * Uploads a logo for the specified company.
     * 
     * @param uploadPortletRequest The upload request
     * @param companyId The company ID
     * @param logoData Base64 encoded logo data
     * @param logoFileName The filename
     * @param logoFileType The MIME type
     * @return Map with success status and optional error message
     */
    public static Map<String, Object> uploadLogo(UploadPortletRequest uploadPortletRequest, long companyId, String logoData, String logoFileName,
            String logoFileType)
    {
        Map<String, Object> result = new HashMap<>();
        try
        {
            // Validate inputs
            if (companyId == 0)
            {
                result.put("success", false);
                result.put("errorMessage", "Invalid company ID");
                return result;
            }
            if (Validator.isNull(logoData))
            {
                result.put("success", false);
                result.put("errorMessage", "No logo data received");
                return result;
            }
            // Process logo data
            String cleanData = logoData.contains(",") ? logoData.substring(logoData.indexOf(",") + 1) : logoData;
            byte[] logoBytes = Base64.getDecoder().decode(cleanData);
            // Set default filename if not provided
            if (Validator.isNull(logoFileName))
            {
                logoFileName = DEFAULT_LOGO_FILENAME;
            }
            // Upload to file system
            String filePath = uploadToFileSystem(companyId, logoBytes, logoFileName);
            if (filePath == null)
            {
                result.put("success", false);
                result.put("errorMessage", "Failed to save logo to file system");
                return result;
            }
            // Upload to Document and Media library
            uploadToDocumentLibrary(uploadPortletRequest, companyId, logoBytes, logoFileName, logoFileType);
            result.put("success", true);
            result.put("logoPath", logoFileName);
            result.put("absolutePath", filePath);
        }
        catch (Exception e)
        {
            logger.error("Error uploading logo for company " + companyId, e);
            result.put("success", false);
            result.put("errorMessage", "Failed to upload logo: " + e.getMessage());
        }
        return result;
    }


    /**
     * Removes the logo for the specified company.
     * 
     * @param companyId The company ID
     * @return Map with success status and message
     */
    public static Map<String, Object> removeLogo(long companyId)
    {
        Map<String, Object> result = new HashMap<>();
        try
        {
            if (companyId == 0)
            {
                result.put("success", false);
                result.put("errorMessage", "Invalid company ID");
                return result;
            }
            String logoPath = getLogoFilePath(companyId);
            File logoFile = new File(logoPath);
            if (logoFile.exists())
            {
                boolean deleted = logoFile.delete();
                if (deleted)
                {
                    logger.info("Successfully removed logo for company " + companyId);
                    result.put("success", true);
                    result.put("message", "Logo removed successfully");
                }
                else
                {
                    result.put("success", false);
                    result.put("errorMessage", "Failed to delete logo file");
                }
            }
            else
            {
                result.put("success", true);
                result.put("message", "No logo to remove");
            }
        }
        catch (Exception e)
        {
            logger.error("Error removing logo for company " + companyId, e);
            result.put("success", false);
            result.put("errorMessage", "Failed to remove logo: " + e.getMessage());
        }
        return result;
    }


    /**
     * Checks if a logo exists for the specified company.
     * 
     * @param companyId The company ID
     * @return Map with logo information
     */
    public static Map<String, Object> checkLogo(long companyId)
    {
        Map<String, Object> result = new HashMap<>();
        try
        {
            if (companyId == 0)
            {
                result.put("success", false);
                result.put("errorMessage", "Invalid company ID");
                return result;
            }
            String logoPath = getLogoFilePath(companyId);
            File logoFile = new File(logoPath);
            if (logoFile.exists() && logoFile.isFile())
            {
                // Convert file to base64 for display
                byte[] fileContent = Files.readAllBytes(logoFile.toPath());
                String base64Logo = Base64.getEncoder().encodeToString(fileContent);
                String dataUrl = "data:image/png;base64," + base64Logo;
                result.put("success", true);
                result.put("hasLogo", true);
                result.put("logoPath", DEFAULT_LOGO_FILENAME);
                result.put("logoUrl", dataUrl);
                result.put("message", "Logo found");
            }
            else
            {
                result.put("success", true);
                result.put("hasLogo", false);
                result.put("message", "No logo found");
            }
        }
        catch (Exception e)
        {
            logger.error("Error checking logo for company " + companyId, e);
            result.put("success", false);
            result.put("errorMessage", "Failed to check logo: " + e.getMessage());
        }
        return result;
    }


    /**
     * Uploads logo to file system.
     */
    private static String uploadToFileSystem(long companyId, byte[] logoBytes, String logoFileName)
    {
        try
        {
            long originalCompanyId = CompanyThreadLocal.getCompanyId();
            try
            {
                CompanyThreadLocal.setCompanyId(companyId);
                String templatesPath = AdminConstants.getTemplatesFolderPath();
                Path logoDir = Paths.get(templatesPath, IMAGE_FOLDER);
                Files.createDirectories(logoDir);
                Path logoFile = logoDir.resolve(logoFileName);
                Files.write(logoFile, logoBytes);
                logger.info("Successfully saved logo file at: " + logoFile.toAbsolutePath());
                return logoFile.toAbsolutePath().toString();
            }
            finally
            {
                CompanyThreadLocal.setCompanyId(originalCompanyId);
            }
        }
        catch (IOException e)
        {
            logger.error("Error saving logo to file system for company " + companyId, e);
            return null;
        }
    }


    /**
     * Uploads logo to Document and Media library.
     */
    private static void uploadToDocumentLibrary(UploadPortletRequest uploadPortletRequest, long companyId, byte[] fileBytes, String fileName,
            String mimeType)
    {
        long originalCompanyId = CompanyThreadLocal.getCompanyId();
        try
        {
            CompanyThreadLocal.setCompanyId(companyId);
            // Get admin user ID
            long userId = getAdminUserId(companyId);
            // Find group for the target tenant
            long groupId = findTargetTenantGroup(companyId);
            if (groupId == 0)
            {
                logger.warn("No valid group found for target tenant: " + companyId);
                return;
            }
            // Determine MIME type
            String finalMimeType = Validator.isNull(mimeType) ? MimeTypesUtil.getContentType(fileName) : mimeType;
            // Generate unique filename
            String uniqueFileName = "tenant_" + companyId + "_logo_" + System.currentTimeMillis() + "_" + fileName;
            // Create service context
            ServiceContext serviceContext = new ServiceContext();
            serviceContext.setCompanyId(companyId);
            serviceContext.setUserId(userId);
            serviceContext.setScopeGroupId(groupId);
            serviceContext.setAddGroupPermissions(true);
            serviceContext.setAddGuestPermissions(true);
            // Upload to Document and Media library
            FileEntry fileEntry = DLAppLocalServiceUtil.addFileEntry(userId, groupId, DLFolderConstants.DEFAULT_PARENT_FOLDER_ID, uniqueFileName,
                    finalMimeType, uniqueFileName, "Tenant " + companyId + " Logo - " + fileName, "Company branding for tenant ID: " + companyId,
                    fileBytes, serviceContext);
            logger.info("Successfully uploaded to Document and Media library. FileEntry ID: " + fileEntry.getFileEntryId());
        }
        catch (Exception e)
        {
            logger.error("Failed to upload to Document and Media library for company " + companyId + ": " + e.getMessage());
            // Don't fail the entire operation if D&M upload fails
        }
        finally
        {
            CompanyThreadLocal.setCompanyId(originalCompanyId);
        }
    }


    /**
     * Gets admin user ID for the specified company.
     */
    private static long getAdminUserId(long companyId)
    {
        try
        {
            String adminScreenName = PropsUtil.get(PropsKeys.DEFAULT_ADMIN_SCREEN_NAME);
            User adminUser = UserLocalServiceUtil.fetchUserByScreenName(companyId, adminScreenName);
            if (adminUser != null)
            {
                return adminUser.getUserId();
            }
        }
        catch (Exception e)
        {
            logger.warn("Failed to get admin user for company " + companyId + ": " + e.getMessage());
        }
        return 1L; // Default fallback
    }


    /**
     * Finds target tenant group, prioritizing admin group.
     */
    private static long findTargetTenantGroup(long companyId)
    {
        try
        {
            List<Group> groups = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount()).stream()
                    .filter(group -> group.getCompanyId() == companyId).collect(Collectors.toList());
            if (groups.isEmpty())
            {
                return 0;
            }
            // Look for admin group first
            for (Group group : groups)
            {
                if ("admin".equals(group.getGroupKey()))
                {
                    return group.getGroupId();
                }
            }
            // Use first group if admin not found
            return groups.get(0).getGroupId();
        }
        catch (Exception e)
        {
            logger.warn("Could not get groups for target tenant " + companyId + ": " + e.getMessage());
            return 0;
        }
    }


    /**
     * Gets the logo file path for the specified company.
     */
    private static String getLogoFilePath(long companyId)
    {
        long originalCompanyId = CompanyThreadLocal.getCompanyId();
        try
        {
            CompanyThreadLocal.setCompanyId(companyId);
            String templatesPath = AdminConstants.getTemplatesFolderPath();
            return Paths.get(templatesPath, IMAGE_FOLDER, DEFAULT_LOGO_FILENAME).toString();
        }
        finally
        {
            CompanyThreadLocal.setCompanyId(originalCompanyId);
        }
    }
}
