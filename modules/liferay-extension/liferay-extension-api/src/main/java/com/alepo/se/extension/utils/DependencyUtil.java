package com.alepo.se.extension.utils;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;


/**
 * Utility class for handling dependency waiting operations.
 */
public final class DependencyUtil
{

    private static final Log LOGGER = LogFactoryUtil.getLog(DependencyUtil.class);


    // Make constructor private to prevent instantiation
    private DependencyUtil()
    {
        throw new AssertionError("Utility class should not be instantiated");
    }


    /**
     * Waits for system dependencies to be initialized for the given company.
     * 
     * @param company the company to check
     * @return the company ID if dependencies are ready, 0 otherwise
     */
    public static long waitForDependencies(Company company)
    {
        // Fast path - check if dependencies are already available
        if (company == null)
        {
            LOGGER.error("Cannot check dependencies for null company");
            return 0;
        }
        final String webId = company.getWebId();
        LOGGER.info("Checking dependencies for company: " + webId);
        // Try once without sleeping to handle the common case quickly
        long companyId = tryGetReadyCompanyId(webId);
        if (companyId > 0)
        {
            return companyId;
        }
        // If not ready, enter the retry loop
        return waitWithRetries(webId);
    }


    /**
     * Wait for dependencies with retries
     * 
     * @param webId Company web ID
     * @return Company ID if ready, 0 otherwise
     */
    private static long waitWithRetries(String webId)
    {
        final int retryInterval = 10000; // 10 seconds
        final int maxRetries = 60;       // 10 minutes total
        LOGGER.info("Waiting for dependencies for company: " + webId);
        int retryCount = 0;
        while (retryCount < maxRetries)
        {
            try
            {
                Thread.sleep(retryInterval);
                retryCount++;
                long companyId = tryGetReadyCompanyId(webId);
                if (companyId > 0)
                {
                    return companyId;
                }
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                LOGGER.error("Thread interrupted while waiting for dependencies", e);
                break;
            }
        }
        LOGGER.error("Timeout waiting for dependencies after " + maxRetries + " retries for WebId: " + webId);
        return 0;
    }


    /**
     * Try to get a company ID that has all dependencies ready
     * 
     * @param webId Company web ID
     * @return Company ID if ready, 0 otherwise
     */
    private static long tryGetReadyCompanyId(String webId)
    {
        long companyId = getCompanyId(webId);
        if (companyId > 0)
        {
            long userId = getUserId(companyId);
            if (userId > 0)
            {
                LOGGER.info("Dependencies ready for company: " + webId);
                return companyId;
            }
            LOGGER.debug("Waiting for admin group creation for companyId: " + companyId);
        }
        return 0;
    }


    /**
     * Gets the user ID for the default admin of the given company.
     * 
     * @param companyId the company ID
     * @return the user ID of the default admin, or 0 if not found
     */
    private static long getUserId(long companyId)
    {
        try
        {
            User user = UserLocalServiceUtil.fetchUserByScreenName(companyId, PropsUtil.get(PropsKeys.DEFAULT_ADMIN_SCREEN_NAME));
            return user != null ? user.getUserId() : 0L;
        }
        catch (Exception e)
        {
            LOGGER.debug("Error getting admin user for companyId: " + companyId, e);
            return 0;
        }
    }


    /**
     * Gets the company ID for the given web ID.
     * 
     * @param webId the web ID of the company
     * @return the company ID, or 0 if not found
     */
    private static long getCompanyId(String webId)
    {
        try
        {
            return CompanyLocalServiceUtil.getCompanyByWebId(webId).getCompanyId();
        }
        catch (PortalException e)
        {
            LOGGER.debug("Company not found for webId: " + webId);
            return 0;
        }
    }
}