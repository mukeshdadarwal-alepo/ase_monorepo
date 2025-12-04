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
    // Configuration constants
    private static final int RETRY_INTERVAL = 10000; // 10 seconds
    private static final int MAX_RETRIES = 60; // 10 minutes total
    private static final String DEFAULT_ADMIN_SCREEN_NAME = PropsUtil.get(PropsKeys.DEFAULT_ADMIN_SCREEN_NAME);


    // Make constructor private to prevent instantiation
    private DependencyUtil()
    {
        throw new AssertionError("Utility class should not be instantiated");
    }


    /**
     * Waits for a company to be created with the given company ID.
     * 
     * @param companyId the company ID to check
     * @return true if the company exists, false if timeout occurs
     */
    public static boolean waitForCompanyCreation(long companyId)
    {
        return retryCompanyCheck(companyId);
    }


    /**
     * Waits for system dependencies to be initialized for the given company.
     * 
     * @param company the company to check
     * @return the company ID if dependencies are ready, 0 otherwise
     */
    public static long waitForDependencies(Company company)
    {
        if (company == null)
        {
            return 0;
        }
        return retryDependencyCheck(company.getCompanyId());
    }


    /**
     * Retries company existence check
     */
    private static boolean retryCompanyCheck(long companyId)
    {
        int retryCount = 0;
        LOGGER.info("Checking company creation for ID: " + companyId);
        while (retryCount < MAX_RETRIES)
        {
            try
            {
                Company company = CompanyLocalServiceUtil.getCompanyById(companyId);
                if (company != null)
                {
                    return true;
                }
                Thread.sleep(RETRY_INTERVAL);
                retryCount++;
                LOGGER.debug("Retry " + retryCount + " of " + MAX_RETRIES);
            }
            catch (PortalException e)
            {
                // Company not found, continue retrying
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                break;
            }
        }
        LOGGER.error("Timeout waiting for company creation");
        return false;
    }


    /**
     * Retries dependency check for a company
     */
    private static long retryDependencyCheck(long companyId)
    {
        int retryCount = 0;
        LOGGER.info("Checking dependencies for company ID: " + companyId);
        while (retryCount < MAX_RETRIES)
        {
            try
            {
                if (checkCompanyDependencies(companyId))
                {
                    return companyId;
                }
                Thread.sleep(RETRY_INTERVAL);
                retryCount++;
                LOGGER.debug("Retry " + retryCount + " of " + MAX_RETRIES);
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                break;
            }
        }
        LOGGER.error("Timeout waiting for dependencies");
        return 0;
    }


    /**
     * Checks if a company has all required dependencies ready
     */
    private static boolean checkCompanyDependencies(long companyId)
    {
        try
        {
            Company company = CompanyLocalServiceUtil.getCompanyById(companyId);
            if (company != null)
            {
                long userId = getUserId(companyId);
                return userId > 0;
            }
        }
        catch (PortalException e)
        {
            // Company not found, continue retrying
        }
        return false;
    }


    /**
     * Gets the user ID for the default admin of the given company.
     */
    private static long getUserId(long companyId)
    {
        try
        {
            User user = UserLocalServiceUtil.fetchUserByScreenName(companyId, DEFAULT_ADMIN_SCREEN_NAME);
            return user != null ? user.getUserId() : 0L;
        }
        catch (Exception e)
        {
            return 0;
        }
    }
}