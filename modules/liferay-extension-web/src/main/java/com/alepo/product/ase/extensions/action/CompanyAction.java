package com.alepo.product.ase.extensions.action;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.SubSystems;
import com.alepo.se.administrator.model.SystemConfigurations;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SubSystemsLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.persistence.SystemConfigurationsPK;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;


/**
 * The CompanyAction class extends the GenericCRUDPortlet to provide CRUD (Create, Read,
 * Update, Delete) operations for tenant companies within the system. It acts as a
 * controller to handle requests related to company management, including adding new
 * companies, updating company details, retrieving company information, and deleting
 * companies.
 *
 * @author your.name
 */
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public class CompanyAction extends GenericCRUDPortlet
{

    private static final Log logger = LogFactoryUtil.getLog(CompanyAction.class);
    private static final String ADMIN_SUBSYSTEM_ID = "admin";
    private static final String DATE_FORMAT_KEY = "admin.date.format";
    private static final String TIME_FORMAT_KEY = "admin.time.format";
    private static final String CURRENCY_FORMAT_KEY = "currencyFormat";
    private static final String MISC_GROUP = "Misc";
    private static final String CONSTANTS_GROUP = "Constants";


    /**
     * Processes a specific action request for a given entity and constructs a response
     * with a URL for redirection. This method handles custom logic based on the type of
     * entity and the details of the request.
     *
     * @param req The action request containing the details of the operation to be
     *            performed.
     * @param url The portlet URL to which the client should be redirected after
     *            processing.
     * @param entity The class of the entity for which the action is being processed.
     * @return An instance of ActionResponseClass containing the result of the processing
     *         and the redirection URL.
     * @throws Exception If any error occurs during the processing of the action request.
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = ParamUtil.getString(req, "CMD", "");
        try
        {
            if (cmd.equalsIgnoreCase("AddTenant"))
            {
                return createCompany(req);
            }
            else if (cmd.equalsIgnoreCase("editTenant"))
            {
                return updateCompany(req);
            }
        }
        catch (Exception ex)
        {
            logger.error("Error processing company action: " + ex.getMessage(), ex);
            throw new AlepoCustomException("", LiferayExtensionErrorKeys.KEY_USER_GROUP_OPERATION_FAILED,
                    LanguageUtil.get(PortalUtil.getUser(req).getLocale(), "company-operation-failed"));
        }
        return null;
    }


    /**
     * Creates a new company with the details provided in the request.
     *
     * @param req The action request containing the data for the new company.
     * @return An instance of ActionResponseClass indicating the success or failure of the
     *         creation process.
     * @throws Exception If an error occurs during the creation of the company.
     */
    private ActionResponseClass createCompany(ActionRequest req) throws Exception
    {
        String webId = ParamUtil.getString(req, "webId");
        try
        {
            Company existingCompany = getCompanyByWebId(webId);
            if (existingCompany != null)
            {
                throw new AlepoCustomException("addTenant", LiferayExtensionErrorKeys.KEY_FAILED_TO_ADD_TENANT, webId);
            }
            Company company = CompanyLocalServiceUtil.addCompany(
                    GetterUtil.getLong(PropsUtil.get("alepo.counter.initial.value.com.liferay.portal.kernel.model.Company"), 0)
                            + CounterLocalServiceUtil.increment(Company.class.getName()),
                    webId, ParamUtil.getString(req, "virtualHost"), ParamUtil.getString(req, "mx"), false, ParamUtil.getInteger(req, "maxUsers"),
                    ParamUtil.getBoolean(req, "active_"));
            logger.info("Successfully created new company: " + webId);
            return new ActionResponseClass(0, "Tenant Added Successfully", company);
        }
        catch (Exception ex)
        {
            logger.error("Failed to create company: " + ex.getMessage(), ex);
            throw ex;
        }
    }


    /**
     * Updates the details of an existing company based on the information provided in the
     * request.
     *
     * @param req The action request containing the company's updated information.
     * @return An instance of ActionResponseClass indicating the result of the update
     *         operation.
     * @throws Exception If an error occurs while updating the company.
     */
    private ActionResponseClass updateCompany(ActionRequest req) throws Exception
    {
        long companyId = ParamUtil.getLong(req, "companyId");
        String webId = ParamUtil.getString(req, "webId");
        try
        {
            String mx = ParamUtil.getString(req, "mx");
            String virtualHost = ParamUtil.getString(req, "virtualHost");
            int maxUsers = ParamUtil.getInteger(req, "maxUsers");
            boolean active = ParamUtil.getBoolean(req, "active_");
            String dateFormat = ParamUtil.getString(req, "dateFormat");
            String timeFormat = ParamUtil.getString(req, "timeFormat");
            String currencyFormat = ParamUtil.getString(req, "currencyFormat");
            Company company = CompanyLocalServiceUtil.getCompany(companyId);
            boolean companyChanged = updateCompanyProperties(company, virtualHost, mx, maxUsers, active);
            boolean formatChanged = checkAndUpdateFormatSettings(companyId, dateFormat, timeFormat, currencyFormat);
            if (companyChanged || formatChanged)
            {
                return new ActionResponseClass(0, "Tenant Updated Successfully", company);
            }
            else
            {
                logger.info("No changes detected for company: " + company.getWebId());
                return new ActionResponseClass(0, "No changes made to tenant", company);
            }
        }
        catch (Exception ex)
        {
            logger.error("Failed to update company: " + ex.getMessage(), ex);
            throw new AlepoCustomException("updateTenant", LiferayExtensionErrorKeys.KEY_FAILED_TO_UPDATE_TENANT, webId);
        }
    }


    /**
     * Updates company properties if they have changed.
     * 
     * @param company The company object to update
     * @param virtualHost The new virtual host
     * @param mx The new mail domain
     * @param maxUsers The new max users value
     * @param active The new active status
     * @return true if any property was updated, false otherwise
     * @throws Exception If an error occurs during the update
     */
    private boolean updateCompanyProperties(Company company, String virtualHost, String mx, int maxUsers, boolean active) throws Exception
    {
        boolean hasChanges = false;
        if (!company.getVirtualHostname().equals(virtualHost))
        {
            company.setVirtualHostname(virtualHost);
            hasChanges = true;
        }
        if (!company.getMx().equals(mx))
        {
            company.setMx(mx);
            hasChanges = true;
        }
        if (company.getMaxUsers() != maxUsers)
        {
            company.setMaxUsers(maxUsers);
            hasChanges = true;
        }
        if (company.isActive() != active)
        {
            company.setActive(active);
            hasChanges = true;
        }
        if (hasChanges)
        {
            CompanyLocalServiceUtil.updateCompany(company);
            logger.info("Successfully updated company: " + company.getWebId());
        }
        return hasChanges;
    }


    /**
     * Checks if there are changes in the format settings and updates them in the database
     * if needed.
     *
     * @param companyId The ID of the company to update.
     * @param newDateFormat The new date format.
     * @param newTimeFormat The new time format.
     * @param newCurrencyFormat The new currency format.
     * @return true if any format settings were updated, false otherwise.
     */
    private boolean checkAndUpdateFormatSettings(long companyId, String newDateFormat, String newTimeFormat, String newCurrencyFormat)
    {
        if (Validator.isNull(newDateFormat) || Validator.isNull(newTimeFormat) || Validator.isNull(newCurrencyFormat))
        {
            logger.warn("Skipping format update - one or more format values is null or empty");
            return false;
        }
        long originalCompanyId = CompanyThreadLocal.getCompanyId();
        try
        {
            Map<String, String> currentFormats = getCurrentFormatSettings(companyId);
            CompanyThreadLocal.setCompanyId(companyId);
            boolean hasChanges = false;
            String currentDateFormat = currentFormats.getOrDefault("dateFormat", "");
            if (!newDateFormat.equals(currentDateFormat))
            {
                updateSystemConfiguration(MISC_GROUP, DATE_FORMAT_KEY, newDateFormat);
                hasChanges = true;
            }
            String currentTimeFormat = currentFormats.getOrDefault("timeFormat", "");
            if (!newTimeFormat.equals(currentTimeFormat))
            {
                updateSystemConfiguration(MISC_GROUP, TIME_FORMAT_KEY, newTimeFormat);
                hasChanges = true;
            }
            String currentCurrencyFormat = currentFormats.getOrDefault("currencyFormat", "");
            if (!newCurrencyFormat.equals(currentCurrencyFormat))
            {
                updateSystemConfiguration(CONSTANTS_GROUP, CURRENCY_FORMAT_KEY, newCurrencyFormat);
                hasChanges = true;
            }
            return hasChanges;
        }
        catch (Exception ex)
        {
            logger.error("Error checking/updating format settings: " + ex.getMessage(), ex);
            return false;
        }
        finally
        {
            CompanyThreadLocal.setCompanyId(originalCompanyId);
        }
    }


    /**
     * Gets the current format settings for a company from the database.
     *
     * @param companyId The ID of the company.
     * @return A map containing the current format settings.
     */
    private Map<String, String> getCurrentFormatSettings(long companyId)
    {
        Map<String, String> formatSettings = new HashMap<>();
        try
        {
            String queryStr = SqlQueriesUtil.getInstance().getQuery("TENANT_FORMAT_SETTINGS");
            queryStr = queryStr.replace("WHERE_CLAUSE", "companyId=" + companyId);
            List<Object> results = CustomQueryLocalServiceUtil.queryResultSet(queryStr, null, null, null);
            if (results != null && results.size() >= 3)
            {
                formatSettings.put("dateFormat", convertToString(results.get(0)));
                formatSettings.put("timeFormat", convertToString(results.get(1)));
                formatSettings.put("currencyFormat", convertToString(results.get(2)));
            }
            else
            {
                logger.warn("Format settings query returned unexpected results for company " + companyId);
            }
        }
        catch (Exception ex)
        {
            logger.error("Error retrieving format settings for company " + companyId + ": " + ex.getMessage(), ex);
        }
        return formatSettings;
    }


    /**
     * Safely converts an object to string, handling null values.
     * 
     * @param obj The object to convert
     * @return The string value of the object, or empty string if null
     */
    private String convertToString(Object obj)
    {
        return obj != null ? obj.toString() : "";
    }


    /**
     * Updates a system configuration setting in the database.
     *
     * @param group The configuration group
     * @param key The configuration key
     * @param value The new value to set
     * @throws PortalException If an error occurs during the update
     */
    private void updateSystemConfiguration(String group, String key, String value) throws PortalException
    {
        try
        {
            long subSystemIndex = getAdminSubsystemIndex();
            SystemConfigurationsPK configPK = new SystemConfigurationsPK();
            configPK.setConfigGroup(group);
            configPK.setConfigKey(key);
            configPK.setSubSystemIndex(subSystemIndex);
            SystemConfigurations systemConfig = SystemConfigurationsLocalServiceUtil.getSystemConfigurations(configPK);
            if (!value.equals(systemConfig.getConfigValue()))
            {
                systemConfig.setConfigValue(value);
                SystemConfigurationsLocalServiceUtil.updateSystemConfigurations(systemConfig);
                if (logger.isDebugEnabled())
                {
                    logger.debug("Updated system configuration: group=" + group + ", key=" + key + ", value=" + value);
                }
            }
        }
        catch (Exception e)
        {
            logger.error("Failed to update system configuration (" + group + "." + key + "): " + e.getMessage(), e);
            throw e;
        }
    }


    /**
     * Gets the admin subsystem index, using a cached value if available.
     * 
     * @return The admin subsystem index
     * @throws PortalException If the admin subsystem cannot be found
     */
    private long getAdminSubsystemIndex() throws PortalException
    {
        try
        {
            List<SubSystems> subsystems = SubSystemsLocalServiceUtil.getSubSystemses(0, SubSystemsLocalServiceUtil.getSubSystemsesCount());
            Optional<SubSystems> adminSubsystem = subsystems.stream().filter(subsys -> ADMIN_SUBSYSTEM_ID.equalsIgnoreCase(subsys.getSubSystemId()))
                    .findFirst();
            if (adminSubsystem.isPresent())
            {
                return adminSubsystem.get().getSubSystemIndex();
            }
            else
            {
                throw new PortalException("Admin subsystem not found");
            }
        }
        catch (Exception e)
        {
            logger.error("Failed to get admin subsystem index: " + e.getMessage(), e);
            throw new PortalException("Error getting admin subsystem index", e);
        }
    }


    /**
     * Retrieves the company objects based on the provided webId.
     *
     * @param webId The webId of the companies to retrieve.
     * @return The objects with the specified webId.
     * @throws Exception If any error occurs during the retrieval process.
     */
    private Company getCompanyByWebId(String webId)
    {
        try
        {
            return CompanyLocalServiceUtil.getCompanyByWebId(webId);
        }
        catch (PortalException e)
        {
            return null;
        }
    }
}