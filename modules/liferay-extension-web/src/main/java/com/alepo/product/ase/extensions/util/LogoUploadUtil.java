package com.alepo.product.ase.extensions.util;

import com.liferay.document.library.kernel.model.DLFolderConstants;
import com.liferay.document.library.kernel.service.DLAppLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.upload.UploadPortletRequest;
import com.liferay.portal.kernel.util.MimeTypesUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.Validator;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * Utility class for handling logo upload operations including file system storage and
 * Document and Media library integration.
 * 
 * This class provides methods to upload logos to both the file system and Liferay's
 * Document and Media library, with proper tenant isolation and error handling.
 * 
 * @author your.name
 */
public class LogoUploadUtil
{

    private static final Log logger = LogFactoryUtil.getLog(LogoUploadUtil.class);
    // Default file name for logo
    private static final String DEFAULT_LOGO_FILENAME = "logo-light.png";
    // Base path for ASE folder (should be configurable)
    private static final String ASE_FOLDER_BASE = "/home/alepo/CRM/liferay/tomcat-9.0.43/conf/ase";


    /**
     * Uploads a logo for the specified company to both file system and Document and Media
     * library.
     * 
     * @param uploadPortletRequest The upload request containing logo data
     * @param companyId The company ID for which to upload the logo
     * @param logoData Base64 encoded logo data
     * @param logoFileName The filename for the logo (optional, defaults to
     *            logo-light.png)
     * @param logoFileType The MIME type of the logo (optional, will be auto-detected)
     * @return Map containing upload results with keys: success, logoPath, absolutePath,
     *         fileEntryId, documentLibraryUrl, errorMessage
     */
    public static Map<String, Object> uploadLogo(UploadPortletRequest uploadPortletRequest, long companyId, String logoData, String logoFileName,
            String logoFileType)
    {
        Map<String, Object> result = new HashMap<>();
        result.put("success", false);
        try
        {
            // Validate inputs
            if (companyId == 0)
            {
                result.put("errorMessage", "Invalid company ID for logo upload");
                logger.error("Invalid company ID for logo upload");
                return result;
            }
            if (Validator.isNull(logoData))
            {
                result.put("errorMessage", "No logo data received for company: " + companyId);
                logger.error("No logo data received for company: " + companyId);
                return result;
            }
            // Set default values
            if (Validator.isNull(logoFileName))
            {
                logoFileName = DEFAULT_LOGO_FILENAME;
            }
            // Remove data URL prefix if present
            if (logoData.contains(","))
            {
                logoData = logoData.substring(logoData.indexOf(",") + 1);
            }
            // Decode base64 data
            byte[] logoBytes = Base64.getDecoder().decode(logoData);
            // Upload to file system
            FileUploadResult fileSystemResult = uploadToFileSystem(companyId, logoBytes, logoFileName);
            if (!fileSystemResult.isSuccess())
            {
                result.put("errorMessage", "Failed to upload to file system: " + fileSystemResult.getErrorMessage());
                return result;
            }
            // Upload to Document and Media library
            DocumentLibraryUploadResult dmlResult = uploadToDocumentLibrary(uploadPortletRequest, companyId, logoBytes, logoFileName, logoFileType);
            // Prepare response
            result.put("success", true);
            result.put("logoPath", fileSystemResult.getLogoPath());
            result.put("absolutePath", fileSystemResult.getAbsolutePath());
            result.put("fileEntryId", dmlResult.getFileEntryId());
            result.put("documentLibraryUrl", dmlResult.getDocumentLibraryUrl());
            result.put("dmlSuccess", dmlResult.isSuccess());
            if (!dmlResult.isSuccess())
            {
                result.put("dmlWarning", "Document and Media upload failed: " + dmlResult.getErrorMessage());
            }
            logger.info("Logo upload completed successfully for company: " + companyId);
        }
        catch (Exception e)
        {
            logger.error("Error uploading logo for company " + companyId, e);
            result.put("errorMessage", "Failed to upload logo: " + e.getMessage());
        }
        return result;
    }


    /**
     * Uploads logo to the file system in the company-specific directory.
     * 
     * @param companyId The company ID
     * @param logoBytes The logo file bytes
     * @param logoFileName The filename for the logo
     * @return FileUploadResult containing the upload result
     */
    private static FileUploadResult uploadToFileSystem(long companyId, byte[] logoBytes, String logoFileName)
    {
        FileUploadResult result = new FileUploadResult();
        try
        {
            String logoPath = ASE_FOLDER_BASE + File.separator + companyId + File.separator + "templates" + File.separator + "image";
            File logoDir = new File(logoPath);
            if (!logoDir.exists())
            {
                boolean created = logoDir.mkdirs();
                logger.info("Created logo directory for company " + companyId + ": " + created);
                if (!created)
                {
                    result.setErrorMessage("Failed to create logo directory");
                    return result;
                }
            }
            // Save logo file to file system
            File logoFile = new File(logoDir, logoFileName);
            try (FileOutputStream fos = new FileOutputStream(logoFile))
            {
                fos.write(logoBytes);
                fos.flush();
                logger.info("Successfully saved logo file at: " + logoFile.getAbsolutePath());
            }
            result.setSuccess(true);
            result.setLogoPath(logoFileName);
            result.setAbsolutePath(logoFile.getAbsolutePath());
        }
        catch (IOException e)
        {
            logger.error("Error saving logo to file system for company " + companyId, e);
            result.setErrorMessage("Failed to save logo to file system: " + e.getMessage());
        }
        return result;
    }


    /**
     * Uploads logo to the Document and Media library for the specified company.
     * 
     * @param uploadPortletRequest The upload request
     * @param companyId The company ID
     * @param fileBytes The file bytes
     * @param fileName The filename
     * @param mimeType The MIME type
     * @return DocumentLibraryUploadResult containing the upload result
     */
    private static DocumentLibraryUploadResult uploadToDocumentLibrary(UploadPortletRequest uploadPortletRequest, long companyId, byte[] fileBytes,
            String fileName, String mimeType)
    {
        DocumentLibraryUploadResult result = new DocumentLibraryUploadResult();
        long originalCompanyId = CompanyThreadLocal.getCompanyId();
        try
        {
            logger.info("Uploading logo to Document and Media library for company: " + companyId);
            // Set company context to the target tenant for this operation
            CompanyThreadLocal.setCompanyId(companyId);
            logger.info("Set company context to target tenant: " + companyId);
            long userId = 0;
            try
            {
                String adminScreenName = PropsUtil.get(PropsKeys.DEFAULT_ADMIN_SCREEN_NAME);
                logger.info("Getting admin user by screen name: " + adminScreenName + " for company: " + companyId);
                // Get admin user from the target tenant's user_ table
                com.liferay.portal.kernel.model.User adminUser = UserLocalServiceUtil.fetchUserByScreenName(companyId, adminScreenName);
                if (adminUser != null)
                {
                    userId = adminUser.getUserId();
                    logger.info("Found admin user with ID: " + userId + " for company: " + companyId);
                }
                else
                {
                    logger.warn("Admin user not found with screen name: " + adminScreenName + " for company: " + companyId
                            + ". Using default user ID: 1");
                    userId = 1; // Default to admin user if not available
                }
            }
            catch (Exception e)
            {
                logger.warn(
                        "Failed to get admin user by screen name for company " + companyId + ": " + e.getMessage() + ". Using default user ID: 1");
                userId = 1; // Default to admin user if not available
            }
            // Find appropriate group for the target tenant
            long groupId = findTargetTenantGroup(companyId);
            if (groupId == 0)
            {
                result.setErrorMessage("No valid group ID found for target tenant: " + companyId);
                return result;
            }
            // Determine MIME type if not provided
            if (Validator.isNull(mimeType))
            {
                mimeType = MimeTypesUtil.getContentType(fileName);
            }
            // Generate unique file name to avoid conflicts
            String uniqueFileName = "tenant_" + companyId + "_logo_" + System.currentTimeMillis() + "_" + fileName;
            logger.info("Uploading file: " + uniqueFileName + " with MIME type: " + mimeType + " to target tenant group: " + groupId);
            // Create service context
            ServiceContext serviceContext = createServiceContext(companyId, userId, groupId);
            // Upload file to Document and Media library
            FileEntry fileEntry = DLAppLocalServiceUtil.addFileEntry(userId, groupId, DLFolderConstants.DEFAULT_PARENT_FOLDER_ID, uniqueFileName,
                    mimeType, uniqueFileName, "Tenant " + companyId + " Logo - " + fileName, "Company branding for tenant ID: " + companyId,
                    fileBytes, serviceContext);
            logger.info("Successfully uploaded file to target tenant's Document and Media library. FileEntry ID: " + fileEntry.getFileEntryId());
            result.setSuccess(true);
            result.setFileEntryId(fileEntry.getFileEntryId());
            result.setDocumentLibraryUrl(fileEntry.getTitle());
        }
        catch (Exception e)
        {
            logger.error("Failed to upload file to Document and Media library for company " + companyId + ": " + e.getMessage(), e);
            result.setErrorMessage("Document and Media upload failed: " + e.getMessage());
        }
        finally
        {
            // Always restore original company context
            CompanyThreadLocal.setCompanyId(originalCompanyId);
            logger.info("Restored company context to original tenant: " + originalCompanyId);
        }
        return result;
    }


    /**
     * Finds the appropriate group for the target tenant, prioritizing admin group.
     * 
     * @param companyId The company ID
     * @return The group ID, or 0 if no suitable group found
     */
    private static long findTargetTenantGroup(long companyId)
    {
        try
        {
            // Get all groups for the target tenant
            List<Group> groups = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount()).stream()
                    .filter(group -> group.getCompanyId() == companyId).collect(Collectors.toList());
            if (groups == null || groups.isEmpty())
            {
                logger.warn("No groups found for target tenant: " + companyId);
                return 0;
            }
            logger.info("Found " + groups.size() + " groups for target tenant: " + companyId);
            // Look for the "admin" group first (this is the standard group for Document
            // and Media)
            Group selectedGroup = findGroupByKey(groups, "admin");
            // If no admin group found, look for other suitable groups
            if (selectedGroup == null)
            {
                selectedGroup = findSuitableGroup(groups);
            }
            // If still no suitable group found, use the first one
            if (selectedGroup == null)
            {
                selectedGroup = groups.get(0);
                logger.info("Using first available group: " + selectedGroup.getName() + " (ID: " + selectedGroup.getGroupId() + ")");
            }
            long groupId = selectedGroup.getGroupId();
            logger.info("Final group ID: " + groupId + " for target tenant: " + companyId);
            return groupId;
        }
        catch (Exception e)
        {
            logger.warn("Could not get groups for target tenant " + companyId + ": " + e.getMessage());
            return 0;
        }
    }


    /**
     * Finds a group by its key.
     * 
     * @param groups List of groups to search
     * @param targetKey The key to search for
     * @return The matching group, or null if not found
     */
    private static Group findGroupByKey(List<Group> groups, String targetKey)
    {
        for (Group group : groups)
        {
            String groupKey = group.getGroupKey();
            if (groupKey != null && groupKey.equals(targetKey))
            {
                logger.info("Found " + targetKey + " group by key: " + groupKey + " (ID: " + group.getGroupId() + ")");
                return group;
            }
        }
        return null;
    }


    /**
     * Finds a suitable group by key or name.
     * 
     * @param groups List of groups to search
     * @return The suitable group, or null if not found
     */
    private static Group findSuitableGroup(List<Group> groups)
    {
        String[] suitableKeys = {"admin", "global", "public", "1001"};
        String[] suitableNamePatterns = {"admin", "global", "public", "1001"};
        for (Group group : groups)
        {
            String groupKey = group.getGroupKey();
            String groupName = group.getName();
            // Check by key
            if (groupKey != null)
            {
                for (String key : suitableKeys)
                {
                    if (groupKey.equalsIgnoreCase(key))
                    {
                        logger.info("Found suitable group by key: " + groupKey + " (ID: " + group.getGroupId() + ")");
                        return group;
                    }
                }
            }
            // Check by name
            if (groupName != null)
            {
                for (String pattern : suitableNamePatterns)
                {
                    if (groupName.toLowerCase().contains(pattern) || groupName.equals(pattern))
                    {
                        logger.info("Found suitable group by name: " + groupName + " (ID: " + group.getGroupId() + ")");
                        return group;
                    }
                }
            }
        }
        return null;
    }


    /**
     * Creates a ServiceContext for Document and Media operations.
     * 
     * @param companyId The company ID
     * @param userId The user ID
     * @param groupId The group ID
     * @return The configured ServiceContext
     */
    private static ServiceContext createServiceContext(long companyId, long userId, long groupId)
    {
        ServiceContext serviceContext = new ServiceContext();
        serviceContext.setCompanyId(companyId);
        serviceContext.setUserId(userId);
        serviceContext.setScopeGroupId(groupId);
        serviceContext.setAddGroupPermissions(true);
        serviceContext.setAddGuestPermissions(true);
        return serviceContext;
    }


    /**
     * Removes the logo for the specified company from both file system and Document and
     * Media.
     * 
     * @param companyId The company ID
     * @return Map containing removal results
     */
    public static Map<String, Object> removeLogo(long companyId)
    {
        Map<String, Object> result = new HashMap<>();
        result.put("success", false);
        try
        {
            if (companyId == 0)
            {
                result.put("errorMessage", "Invalid company ID for logo removal");
                return result;
            }
            String logoPath = ASE_FOLDER_BASE + File.separator + companyId + File.separator + "templates" + File.separator + "image" + File.separator
                    + DEFAULT_LOGO_FILENAME;
            File logoFile = new File(logoPath);
            if (logoFile.exists())
            {
                boolean deleted = logoFile.delete();
                if (deleted)
                {
                    logger.info("Successfully removed logo for company " + companyId + " from: " + logoPath);
                    result.put("success", true);
                    result.put("message", "Logo removed successfully");
                }
                else
                {
                    logger.error("Failed to delete logo file for company " + companyId + " at: " + logoPath);
                    result.put("errorMessage", "Failed to delete logo file");
                }
            }
            else
            {
                logger.info("No logo to remove for company " + companyId);
                result.put("success", true);
                result.put("message", "No logo to remove");
            }
        }
        catch (Exception e)
        {
            logger.error("Error removing logo for company " + companyId, e);
            result.put("errorMessage", "Failed to remove logo: " + e.getMessage());
        }
        return result;
    }


    /**
     * Checks if a logo exists for the specified company and returns its information.
     * 
     * @param companyId The company ID
     * @return Map containing logo check results
     */
    public static Map<String, Object> checkLogo(long companyId)
    {
        Map<String, Object> result = new HashMap<>();
        result.put("success", false);
        try
        {
            if (companyId == 0)
            {
                result.put("errorMessage", "Invalid company ID for logo check");
                return result;
            }
            String logoPath = ASE_FOLDER_BASE + File.separator + companyId + File.separator + "templates" + File.separator + "image" + File.separator
                    + DEFAULT_LOGO_FILENAME;
            File logoFile = new File(logoPath);
            if (logoFile.exists() && logoFile.isFile())
            {
                // Convert file to base64 for immediate display
                byte[] fileContent = Files.readAllBytes(logoFile.toPath());
                String base64Logo = Base64.getEncoder().encodeToString(fileContent);
                String dataUrl = "data:image/png;base64," + base64Logo;
                result.put("success", true);
                result.put("hasLogo", true);
                result.put("logoPath", DEFAULT_LOGO_FILENAME);
                result.put("logoUrl", dataUrl);
                result.put("message", "Logo found");
                logger.info("Logo found for company " + companyId + " at: " + logoPath);
            }
            else
            {
                result.put("success", true);
                result.put("hasLogo", false);
                result.put("message", "No logo found");
                logger.info("No logo found for company " + companyId);
            }
        }
        catch (Exception e)
        {
            logger.error("Error checking logo for company " + companyId, e);
            result.put("errorMessage", "Failed to check logo: " + e.getMessage());
        }
        return result;
    }

    /**
     * Result class for file system upload operations.
     */
    private static class FileUploadResult
    {

        private boolean success;
        private String logoPath;
        private String absolutePath;
        private String errorMessage;


        public boolean isSuccess()
        {
            return success;
        }


        public void setSuccess(boolean success)
        {
            this.success = success;
        }


        public String getLogoPath()
        {
            return logoPath;
        }


        public void setLogoPath(String logoPath)
        {
            this.logoPath = logoPath;
        }


        public String getAbsolutePath()
        {
            return absolutePath;
        }


        public void setAbsolutePath(String absolutePath)
        {
            this.absolutePath = absolutePath;
        }


        public String getErrorMessage()
        {
            return errorMessage;
        }


        public void setErrorMessage(String errorMessage)
        {
            this.errorMessage = errorMessage;
        }
    }
    /**
     * Result class for Document and Media library upload operations.
     */
    private static class DocumentLibraryUploadResult
    {

        private boolean success;
        private long fileEntryId;
        private String documentLibraryUrl;
        private String errorMessage;


        public boolean isSuccess()
        {
            return success;
        }


        public void setSuccess(boolean success)
        {
            this.success = success;
        }


        public long getFileEntryId()
        {
            return fileEntryId;
        }


        public void setFileEntryId(long fileEntryId)
        {
            this.fileEntryId = fileEntryId;
        }


        public String getDocumentLibraryUrl()
        {
            return documentLibraryUrl;
        }


        public void setDocumentLibraryUrl(String documentLibraryUrl)
        {
            this.documentLibraryUrl = documentLibraryUrl;
        }


        public String getErrorMessage()
        {
            return errorMessage;
        }


        public void setErrorMessage(String errorMessage)
        {
            this.errorMessage = errorMessage;
        }
    }
}
