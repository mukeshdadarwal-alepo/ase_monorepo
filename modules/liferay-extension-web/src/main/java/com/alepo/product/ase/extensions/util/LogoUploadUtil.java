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
 * Utility class for handling logo upload operations including file system storage and
 * Document and Media library integration.
 * 
 * @author mukesh.dadarwal
 */
public final class LogoUploadUtil
{

    private static final Log LOGGER = LogFactoryUtil.getLog(LogoUploadUtil.class);
    // Core constants
    private static final String DEFAULT_LOGO_FILENAME = "logo-light.png";
    private static final String IMAGE_FOLDER = "image";
    private static final String BASE64_PREFIX = "base64,";
    private static final String DEFAULT_MIME_TYPE = "image/png";
    private static final long DEFAULT_USER_ID = 1L;
    private static final String ADMIN_GROUP_KEY = "admin";
    // Result keys
    private static final String SUCCESS_KEY = "success";
    private static final String ERROR_MESSAGE_KEY = "errorMessage";
    private static final String LOGO_PATH_KEY = "logoPath";
    private static final String ABSOLUTE_PATH_KEY = "absolutePath";
    private static final String MESSAGE_KEY = "message";
    private static final String HAS_LOGO_KEY = "hasLogo";
    private static final String LOGO_URL_KEY = "logoUrl";

    /**
     * Private constructor to prevent instantiation of utility class.
     */
    private LogoUploadUtil()
    {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }


    /**
     * Uploads a logo for the specified company to both file system and Document and Media
     * library.
     * 
     * @param uploadPortletRequest The upload request containing logo data
     * @param companyId The company ID for which to upload the logo
     * @param logoData Base64 encoded logo data
     * @param logoFileName The filename for the logo
     * @param logoFileType The MIME type of the logo
     * @return Map containing success status and result data
     */
    public static Map<String, Object> uploadLogo(UploadPortletRequest uploadPortletRequest, long companyId, String logoData, String logoFileName,
            String logoFileType)
    {
        if (companyId == 0)
        {
            return createErrorResult("Invalid company ID");
        }
        if (Validator.isNull(logoData))
        {
            return createErrorResult("No logo data received");
        }
        long originalCompanyId = CompanyThreadLocal.getCompanyId();
        try
        {
            CompanyThreadLocal.setCompanyId(companyId);
            byte[] logoBytes = processLogoData(logoData);
            if (logoBytes == null)
            {
                return createErrorResult("Invalid logo data format");
            }
            if (Validator.isNull(logoFileName))
            {
                logoFileName = DEFAULT_LOGO_FILENAME;
            }
            String filePath = uploadToFileSystem(logoBytes, logoFileName);
            if (filePath == null)
            {
                return createErrorResult("Failed to save logo to file system");
            }
            uploadToDocumentLibrary(uploadPortletRequest, logoBytes, logoFileName, logoFileType);
            Map<String, Object> result = new HashMap<>();
            result.put(SUCCESS_KEY, true);
            result.put(LOGO_PATH_KEY, logoFileName);
            result.put(ABSOLUTE_PATH_KEY, filePath);
            LOGGER.info("Successfully uploaded logo for company " + companyId + " - " + logoFileName);
            return result;
        }
        catch (Exception e)
        {
            LOGGER.error("Error uploading logo for company " + companyId, e);
            return createErrorResult("Failed to upload logo: " + e.getMessage());
        }
        finally
        {
            CompanyThreadLocal.setCompanyId(originalCompanyId);
        }
    }


    /**
     * Removes the logo for the specified company from both file system and Document and
     * Media library.
     * 
     * @param companyId The company ID
     * @param logoFileName The filename of the logo to remove
     * @return Map with success status and message
     */
    public static Map<String, Object> removeLogo(long companyId, String logoFileName)
    {
        if (companyId == 0)
        {
            return createErrorResult("Invalid company ID");
        }
        long originalCompanyId = CompanyThreadLocal.getCompanyId();
        try
        {
            CompanyThreadLocal.setCompanyId(companyId);
            boolean fileSystemRemoved = removeFromFileSystem(logoFileName);
            boolean documentLibraryRemoved = removeFromDocumentLibrary(logoFileName);
            Map<String, Object> result = new HashMap<>();
            result.put(SUCCESS_KEY, fileSystemRemoved);
            result.put(MESSAGE_KEY, buildRemovalMessage(fileSystemRemoved, documentLibraryRemoved));
            LOGGER.info("Logo removal completed for company " + companyId + " - " + logoFileName);
            return result;
        }
        catch (Exception e)
        {
            LOGGER.error("Error removing logo for company " + companyId, e);
            return createErrorResult("Failed to remove logo: " + e.getMessage());
        }
        finally
        {
            CompanyThreadLocal.setCompanyId(originalCompanyId);
        }
    }


    /**
     * Checks if a logo exists for the specified company.
     *
     * @param companyId The company ID
     * @param logoFileName The filename of the logo to check
     * @return Map with logo information
     */
    public static Map<String, Object> checkLogo(long companyId, String logoFileName)
    {
        if (companyId == 0)
        {
            return createErrorResult("Invalid company ID");
        }
        long originalCompanyId = CompanyThreadLocal.getCompanyId();
        try
        {
            CompanyThreadLocal.setCompanyId(companyId);
            String logoPath = getLogoFilePath(logoFileName);
            File logoFile = new File(logoPath);
            Map<String, Object> result = new HashMap<>();
            result.put(SUCCESS_KEY, true);
            if (logoFile.exists() && logoFile.isFile())
            {
                String dataUrl = convertFileToDataUrl(logoFile);
                result.put(HAS_LOGO_KEY, true);
                result.put(LOGO_PATH_KEY, logoFileName);
                result.put(LOGO_URL_KEY, dataUrl);
                result.put(MESSAGE_KEY, "Logo found");
            }
            else
            {
                result.put(HAS_LOGO_KEY, false);
                result.put(MESSAGE_KEY, "No logo found");
            }
            return result;
        }
        catch (Exception e)
        {
            LOGGER.error("Error checking logo for company " + companyId, e);
            return createErrorResult("Failed to check logo: " + e.getMessage());
        }
        finally
        {
            CompanyThreadLocal.setCompanyId(originalCompanyId);
        }
    }
    // Private helper methods


    private static Map<String, Object> createErrorResult(String errorMessage)
    {
        Map<String, Object> result = new HashMap<>();
        result.put(SUCCESS_KEY, false);
        result.put(ERROR_MESSAGE_KEY, errorMessage);
        return result;
    }


    private static byte[] processLogoData(String logoData)
    {
        try
        {
            String cleanData = logoData.contains(BASE64_PREFIX)
                    ? logoData.substring(logoData.indexOf(BASE64_PREFIX) + BASE64_PREFIX.length())
                    : logoData;
            return Base64.getDecoder().decode(cleanData);
        }
        catch (Exception e)
        {
            LOGGER.error("Error processing logo data", e);
            return null;
        }
    }


    private static String uploadToFileSystem(byte[] logoBytes, String logoFileName)
    {
        try
        {
            String templatesPath = AdminConstants.getTemplatesFolderPath();
            Path logoDir = Paths.get(templatesPath, IMAGE_FOLDER);
            Files.createDirectories(logoDir);
            Path logoFile = logoDir.resolve(logoFileName);
            Files.write(logoFile, logoBytes);
            LOGGER.info("Successfully saved logo file at: " + logoFile.toAbsolutePath());
            return logoFile.toAbsolutePath().toString();
        }
        catch (IOException e)
        {
            LOGGER.error("Error saving logo to file system", e);
            return null;
        }
    }


    private static void uploadToDocumentLibrary(UploadPortletRequest uploadPortletRequest, byte[] fileBytes, String fileName, String mimeType)
    {
        try
        {
            long userId = getAdminUserId();
            long groupId = findTargetTenantGroup();
            if (groupId == 0)
            {
                LOGGER.warn("No valid group found for target tenant");
                return;
            }
            String finalMimeType = Validator.isNull(mimeType) ? MimeTypesUtil.getContentType(fileName) : mimeType;
            ServiceContext serviceContext = createServiceContext(userId, groupId);
            FileEntry fileEntry = DLAppLocalServiceUtil.addFileEntry(userId, groupId, DLFolderConstants.DEFAULT_PARENT_FOLDER_ID, fileName,
                    finalMimeType, fileName, "Tenant Logo - " + fileName, "Company branding logo", fileBytes, serviceContext);
            LOGGER.info("Successfully uploaded to Document and Media library. FileEntry ID: " + fileEntry.getFileEntryId());
        }
        catch (Exception e)
        {
            LOGGER.error("Failed to upload to Document and Media library: " + e.getMessage());
        }
    }


    private static boolean removeFromFileSystem(String logoFileName)
    {
        try
        {
            String logoPath = getLogoFilePath(logoFileName);
            File logoFile = new File(logoPath);
            if (logoFile.exists())
            {
                boolean deleted = logoFile.delete();
                if (deleted)
                {
                    LOGGER.info("Successfully removed logo from file system: " + logoFileName);
                    return true;
                }
                else
                {
                    LOGGER.warn("Failed to delete logo file from file system: " + logoPath);
                    return false;
                }
            }
            else
            {
                LOGGER.info("No logo file found in file system: " + logoFileName);
                return true;
            }
        }
        catch (Exception e)
        {
            LOGGER.error("Error removing logo from file system", e);
            return false;
        }
    }


    private static boolean removeFromDocumentLibrary(String logoFileName)
    {
        try
        {
            long groupId = findTargetTenantGroup();
            if (groupId == 0)
            {
                LOGGER.warn("No valid group found for target tenant");
                return false;
            }
            FileEntry fileEntry = DLAppLocalServiceUtil.getFileEntry(groupId, DLFolderConstants.DEFAULT_PARENT_FOLDER_ID, logoFileName);
            if (fileEntry != null)
            {
                DLAppLocalServiceUtil.deleteFileEntry(fileEntry.getFileEntryId());
                LOGGER.info("Successfully deleted file entry from Document and Media library: " + fileEntry.getFileEntryId());
                return true;
            }
            else
            {
                LOGGER.info("No matching file entry found in Document and Media library for filename: " + logoFileName);
                return true;
            }
        }
        catch (Exception e)
        {
            LOGGER.error("Error removing logo from Document and Media library: " + e.getMessage());
            return false;
        }
    }


    private static long getAdminUserId()
    {
        try
        {
            String adminScreenName = PropsUtil.get(PropsKeys.DEFAULT_ADMIN_SCREEN_NAME);
            User adminUser = UserLocalServiceUtil.fetchUserByScreenName(CompanyThreadLocal.getCompanyId(), adminScreenName);
            if (adminUser != null)
            {
                return adminUser.getUserId();
            }
        }
        catch (Exception e)
        {
            LOGGER.warn("Failed to get admin user: " + e.getMessage());
        }
        return DEFAULT_USER_ID;
    }


    private static long findTargetTenantGroup()
    {
        try
        {
            long currentCompanyId = CompanyThreadLocal.getCompanyId();
            List<Group> groups = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount()).stream()
                    .filter(group -> group.getCompanyId() == currentCompanyId).collect(Collectors.toList());
            if (groups.isEmpty())
            {
                return 0;
            }
            for (Group group : groups)
            {
                if (ADMIN_GROUP_KEY.equals(group.getGroupKey()))
                {
                    return group.getGroupId();
                }
            }
            return groups.get(0).getGroupId();
        }
        catch (Exception e)
        {
            LOGGER.warn("Could not get groups for target tenant: " + e.getMessage());
            return 0;
        }
    }


    private static ServiceContext createServiceContext(long userId, long groupId)
    {
        ServiceContext serviceContext = new ServiceContext();
        serviceContext.setCompanyId(CompanyThreadLocal.getCompanyId());
        serviceContext.setUserId(userId);
        serviceContext.setScopeGroupId(groupId);
        serviceContext.setAddGroupPermissions(true);
        serviceContext.setAddGuestPermissions(true);
        return serviceContext;
    }


    private static String convertFileToDataUrl(File logoFile) throws IOException
    {
        byte[] fileContent = Files.readAllBytes(logoFile.toPath());
        String base64Logo = Base64.getEncoder().encodeToString(fileContent);
        return "data:" + DEFAULT_MIME_TYPE + ";base64," + base64Logo;
    }


    private static String getLogoFilePath(String logoFileName)
    {
        String templatesPath = AdminConstants.getTemplatesFolderPath();
        return Paths.get(templatesPath, IMAGE_FOLDER, logoFileName).toString();
    }


    private static String buildRemovalMessage(boolean fileSystemRemoved, boolean documentLibraryRemoved)
    {
        if (fileSystemRemoved && documentLibraryRemoved)
        {
            return "Logo removed successfully from both file system and Document and Media library";
        }
        else if (fileSystemRemoved)
        {
            return "Logo removed successfully from file system";
        }
        else
        {
            return "Failed to remove logo";
        }
    }
}
