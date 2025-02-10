package com.alepo.se.extension.util;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;


/**
 * The TemplateFilesHandler class manages the copying and organization of template files
 * for different tenants during the onboarding process. Template processing is skipped for
 * the default tenant.
 */
public class TemplateFilesHandler
{

    private static final Log logger = LogFactoryUtil.getLog(TemplateFilesHandler.class);


    /**
     * Process template files for a company/tenant. Skips processing for default tenant.
     * 
     * @param company The company/tenant for which to process templates
     */
    public void processTemplateFiles(Company company)
    {
        boolean isDefaultTenant = company.getWebId().equalsIgnoreCase(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID));
        if (isDefaultTenant)
        {
            logger.info("This is The default Tenant so no need to process the template files");
            return;
        }
        // Source path: {catalina.home}/conf/ase/templates
        String sourceLocation = System.getProperty("catalina.home") + File.separator + "conf" + File.separator + "ase" + File.separator + "templates";
        // Destination path: {catalina.base}/conf/ase/{companyId}/templates/imported
        String destinationLocation = System.getProperty("catalina.base") + File.separator + "conf" + File.separator + "ase" + File.separator
                + company.getCompanyId() + File.separator + "templates" + File.separator + "imported";
        File sourceDir = new File(sourceLocation);
        File importedDir = new File(destinationLocation);
        if (importedDir.exists() && importedDir.isDirectory())
        {
            logger.debug("Templates have already been imported for company with Web ID:" + company.getWebId());
            return;
        }
        if (!sourceDir.exists() || !sourceDir.isDirectory())
        {
            logger.warn("Template source directory does not exist: " + sourceLocation);
            return;
        }
        processDirectory(sourceDir, sourceDir, new File(destinationLocation), company);
    }


    /**
     * Process all files in a directory recursively
     * 
     * @param baseDir The base source directory to calculate relative paths from
     * @param currentDir Current directory being processed
     * @param destinationBaseDir Base destination directory
     * @param company Company/tenant information
     */
    private void processDirectory(File baseDir, File currentDir, File destinationBaseDir, Company company)
    {
        File[] files = currentDir.listFiles();
        if (files == null)
        {
            return;
        }
        for (File file : files)
        {
            if (file.isDirectory())
            {
                // Calculate relative path from base directory
                Path relativePath = Paths.get(baseDir.getAbsolutePath()).relativize(Paths.get(file.getAbsolutePath()));
                // Create corresponding directory in destination
                File destDir = new File(destinationBaseDir, relativePath.toString());
                if (!destDir.exists() && !destDir.mkdirs())
                {
                    logger.error("Failed to create destination directory: " + destDir.getPath());
                    continue;
                }
                // Process the subdirectory
                processDirectory(baseDir, file, destinationBaseDir, company);
            }
            else
            {
                processFile(baseDir, file, destinationBaseDir, company);
            }
        }
    }


    /**
     * Process individual template file
     * 
     * @param baseDir The base source directory to calculate relative paths from
     * @param sourceFile Source template file
     * @param destinationBaseDir Base destination directory
     * @param company Company/tenant information
     */
    private void processFile(File baseDir, File sourceFile, File destinationBaseDir, Company company)
    {
        try
        {
            // Calculate relative path from base directory
            Path relativePath = Paths.get(baseDir.getAbsolutePath()).relativize(Paths.get(sourceFile.getParent()));
            // Create destination directory with preserved structure
            File destinationDir = new File(destinationBaseDir, relativePath.toString());
            if (!destinationDir.exists())
            {
                boolean dirCreated = destinationDir.mkdirs();
                if (!dirCreated)
                {
                    logger.error("Failed to create destination directory: " + destinationDir.getPath());
                    return;
                }
            }
            File destinationFile = new File(destinationDir, sourceFile.getName());
            // Copy files for tenant
            FileUtil.copyFile(sourceFile, destinationFile);
            logger.info("Successfully copied template file to: " + destinationFile.getPath());
        }
        catch (Exception e)
        {
            logger.error("Error processing template file: " + sourceFile.getName(), e);
        }
    }
}