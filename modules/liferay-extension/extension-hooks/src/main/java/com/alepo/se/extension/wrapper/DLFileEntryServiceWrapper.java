package com.alepo.se.extension.wrapper;

import com.alepo.se.utils.constants.AdminConstants;
import com.liferay.document.library.kernel.model.DLFileEntry;
import com.liferay.document.library.kernel.service.DLFileEntryLocalService;
import com.liferay.document.library.kernel.service.DLFileEntryLocalServiceWrapper;
import com.liferay.dynamic.data.mapping.kernel.DDMFormValues;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.FileUtil;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Date;
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Service wrapper for Document and Media (DLFileEntry) operations.
 * 
 * <p>
 * This implementation extends the standard Document and Media functionality to intercept
 * logo.png file uploads and store a copy of them in a custom location while still
 * allowing the standard Liferay processing to continue. This ensures that logo.png files
 * are available for custom UI components while maintaining standard document management.
 * </p>
 * 
 * <p>
 * The wrapper only processes logo.png files and ignores all other file types. When a
 * logo.png file is detected, it copies the file to a company-specific templates/image
 * directory defined by the AdminConstants.ASE_FOLDER base path.
 * </p>
 * 
 * @author mukesh.dadarwal
 */
@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class DLFileEntryServiceWrapper extends DLFileEntryLocalServiceWrapper
{

    private static final Log _log = LogFactoryUtil.getLog(DLFileEntryServiceWrapper.class);
    private static final String LOGO_FILENAME = "logo.png";
    private static final String TEMPLATES_IMAGE_PATH = "templates" + File.separator + "image";


    /**
     * Constructs the path to store the logo file based on company ID
     * 
     * @param companyId The company ID
     * @return The complete file path
     */
    private static String getLogoStoragePath(long companyId)
    {
        return AdminConstants.ASE_FOLDER + File.separator + companyId + File.separator + TEMPLATES_IMAGE_PATH;
    }


    /**
     * Default constructor required by OSGi. The service will be injected through the
     * serviceSetter method.
     */
    public DLFileEntryServiceWrapper()
    {
        super(null);
    }


    /**
     * Service setter method called by OSGi to inject the DLFileEntryLocalService.
     * 
     * @param dlFileEntryLocalService The document library file entry service to wrap
     */
    @Reference(unbind = "-")
    private void serviceSetter(DLFileEntryLocalService dlFileEntryLocalService)
    {
        _log.debug("Setting DLFileEntryLocalService in wrapper");
        setWrappedService(dlFileEntryLocalService);
    }


    /**
     * Overrides the addFileEntry method to intercept file uploads and process logo.png
     * files.
     */
    @Override
    public DLFileEntry addFileEntry(String externalReferenceCode, long userId, long groupId, long repositoryId, long folderId, String sourceFileName,
            String mimeType, String title, String description, String changeLog, long fileEntryTypeId, Map<String, DDMFormValues> ddmFormValuesMap,
            File file, InputStream inputStream, long size, Date expirationDate, Date reviewDate, ServiceContext serviceContext) throws PortalException
    {
        _log.info("Processing file upload for: " + sourceFileName);
        DLFileEntry fileEntry = super.addFileEntry(externalReferenceCode, userId, groupId, repositoryId, folderId, sourceFileName, mimeType, title,
                description, changeLog, fileEntryTypeId, ddmFormValuesMap, file, inputStream, size, expirationDate, reviewDate, serviceContext);
        if (isLogoFile(sourceFileName, title))
        {
            try
            {
                _log.info("Detected logo.png file upload: " + sourceFileName);
                String filePath = getLogoStoragePath(CompanyThreadLocal.getCompanyId());
                _log.info("Storing logo.png at custom location: " + filePath);
                storeLogoFileAtCustomLocation(fileEntry.getFileEntryId(), filePath);
            }
            catch (Exception e)
            {
                _log.error("Error storing logo.png at custom location: " + e.getMessage(), e);
            }
        }
        else
        {
            _log.debug("File is not logo.png, proceeding with standard flow: " + sourceFileName);
        }
        return fileEntry;
    }


    /**
     * Stores a copy of the logo.png file at a custom location on the filesystem.
     * 
     * @param fileEntryId The ID of the DLFileEntry to copy
     * @param customPath The custom path where the file should be stored
     * @return true if the file was successfully stored, false otherwise
     * @throws Exception If an error occurs during file copying
     */
    protected boolean storeLogoFileAtCustomLocation(long fileEntryId, String customPath) throws Exception
    {
        DLFileEntry fileEntry = getFileEntry(fileEntryId);
        File tempFile = null;
        try
        {
            try (InputStream inputStream = fileEntry.getContentStream())
            {
                tempFile = FileUtil.createTempFile(fileEntry.getExtension());
                FileUtil.write(tempFile, inputStream);
            }
            Path targetDir = Paths.get(customPath);
            if (!Files.exists(targetDir))
            {
                _log.info("Creating target directory structure: " + targetDir);
                Files.createDirectories(targetDir);
            }
            Path targetPath = targetDir.resolve(LOGO_FILENAME);
            Files.copy(tempFile.toPath(), targetPath, StandardCopyOption.REPLACE_EXISTING);
            _log.info("Successfully stored logo.png at custom location: " + targetPath);
            return true;
        }
        catch (Exception e)
        {
            _log.error("Error storing logo.png at custom location: " + e.getMessage(), e);
            throw e;
        }
        finally
        {
            if (tempFile != null && tempFile.exists())
            {
                tempFile.delete();
            }
        }
    }


    /**
     * Determines if a file is the logo.png file based on filename or title.
     * 
     * @param sourceFileName The source filename of the uploaded file
     * @param title The title assigned to the file in Document and Media
     * @return true if the file is identified as logo.png, false otherwise
     */
    protected boolean isLogoFile(String sourceFileName, String title)
    {
        return (sourceFileName != null && sourceFileName.equalsIgnoreCase(LOGO_FILENAME)) || (title != null && title.equalsIgnoreCase(LOGO_FILENAME));
    }
}