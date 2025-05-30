package com.alepo.se.extension.util;

import com.alepo.se.utils.constants.AdminConstants;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.File;
import java.io.IOException;


/**
 * The TemplateFilesHandler class manages the copying and organization of template files
 * for different tenants during the onboarding process. Template processing is skipped for
 * the default tenant.
 */
public class TenantArtifactHandler
{

    private static final Log logger = LogFactoryUtil.getLog(TenantArtifactHandler.class);


    /**
     * Process template files for a company/tenant. Skips processing for default tenant.
     * 
     * @param company The company/tenant for which to process templates
     */
    public void copyTenantArtifacts(Company company)
    {
        boolean isDefaultTenant = company.getWebId().equalsIgnoreCase(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID));
        if (isDefaultTenant)
        {
            logger.info("This is The default Tenant so no need to process the template files");
            return;
        }
        String sourceDirectory = AdminConstants.ASE_FOLDER + File.separator + "tenant";
        String destinationDirectory = AdminConstants.ASE_FOLDER + File.separator + company.getCompanyId();
        String templateLocation = destinationDirectory + File.separator + "menu" + File.separator + "imported";
        File sourceDir = new File(sourceDirectory);
        File importedDir = new File(templateLocation);
        if (importedDir.exists() && importedDir.isDirectory())
        {
            logger.debug("Templates have already been imported for company with Web ID:" + company.getWebId());
            return;
        }
        if (!sourceDir.exists() || !sourceDir.isDirectory())
        {
            logger.warn("Template source directory does not exist: " + sourceDirectory);
            return;
        }
        try
        {
            FileUtil.copyDirectory(sourceDirectory, destinationDirectory);
        }
        catch (IOException e)
        {
            logger.error("Failed to copy files : " + e.getMessage());
        }
    }
}