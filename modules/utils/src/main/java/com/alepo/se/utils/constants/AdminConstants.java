package com.alepo.se.utils.constants;

import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.io.File;


public class AdminConstants
{

    public static final String ASE_FOLDER = System.getProperty("catalina.home") + File.separator + "conf" + File.separator + "ase";


    /**
     * Returns the absolute path to the templates folder for the current company.
     *
     * @return the templates folder path for the current company
     */
    public static String getTemplatesFolderPath()
    {
        return ASE_FOLDER + File.separator + CompanyThreadLocal.getCompanyId() + File.separator + "templates" + File.separator;
    }


    /**
     * Returns the absolute path to the provisioning script folder for the current
     * company.
     *
     * @return the provisioning script folder path for the current company
     */
    public static String getProvisioningScriptFolderPath()
    {
        return getTemplatesFolderPath() + "provisioning_script";
    }
}
