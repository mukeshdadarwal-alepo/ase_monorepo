package com.alepo.product.ase.extensions.action;

import com.alepo.se.administrator.conf.ConfUtil;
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
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.expando.kernel.model.ExpandoBridge;
import com.liferay.expando.kernel.model.ExpandoColumnConstants;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.Organization;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.OrganizationLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Base64;

import com.alepo.se.utils.constants.AdminConstants;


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
    private static final long ADMIN_SUBSYSTEM_IDx = 1;
    private static final String DATE_FORMAT_KEY = "admin.date.format";
    private static final String TIME_FORMAT_KEY = "admin.time.format";
    private static final String JAVASCRIPT_DATE_FORMAT_KEY = "admin.javascript.dateformat";
    private static final String CURRENCY_FORMAT_KEY = "currencyFormat";
    private static final String CURRENCY_NAME = "CurrencyName";
    private static final String CURRENCY_SYMBOL = "CurrencySymbol";
    private static final String MISC_GROUP = "Misc";
    private static final String CONSTANTS_GROUP = "Constants";
    private static final List<String> CUSTOM_FIELDS = Arrays.asList("primaryEmail", "contactName", "addressLine1", "addressLine2", "city", "zipCode",
            "countryId", "regionId", "phone", "timeZone");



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
            // Handle logo-specific operations
            if (cmd.equalsIgnoreCase("uploadLogo"))
            {
                return uploadLogo(req);
            }
            else if (cmd.equalsIgnoreCase("removeLogo"))
            {
                return removeLogo(req);
            }
            else if (cmd.equalsIgnoreCase("checkLogo"))
            {
                return checkLogo(req);
            }
            // Handle tenant operations
            else if (cmd.equalsIgnoreCase("addTenant"))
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
     * Uploads a logo for the company. This method processes the base64-encoded logo data
     * and saves it to the company-specific location.
     *
     * @param req The action request containing the logo data
     * @return ActionResponseClass with the result of the operation
     * @throws Exception If an error occurs during logo upload
     */
    private ActionResponseClass uploadLogo(ActionRequest req) throws Exception
    {
        try
        {
            long companyId = ParamUtil.getLong(req, "companyId", 0);
            String logoData = ParamUtil.getString(req, "logoData", "");
            String logoFileName = ParamUtil.getString(req, "logoFileName", "logo-light.png");
            String logoFileType = ParamUtil.getString(req, "logoFileType", "image/png");
            
            logger.info("Processing logo upload action for company " + companyId + " - fileName: " + logoFileName);
            
            if (companyId == 0)
            {
                logger.error("Invalid company ID for logo upload");
                throw new AlepoCustomException("uploadLogo", LiferayExtensionErrorKeys.KEY_USER_GROUP_OPERATION_FAILED,
                        "Invalid company ID");
            }
            
            if (Validator.isNull(logoData))
            {
                logger.error("No logo data received for company: " + companyId);
                throw new AlepoCustomException("uploadLogo", LiferayExtensionErrorKeys.KEY_USER_GROUP_OPERATION_FAILED,
                        "No logo data received");
            }
            
            // Remove data URL prefix if present
            if (logoData.contains(","))
            {
                logoData = logoData.substring(logoData.indexOf(",") + 1);
            }
            
            // Decode base64 data
            byte[] logoBytes = Base64.getDecoder().decode(logoData);
            
            // Create directory structure
            String logoPath = AdminConstants.ASE_FOLDER + File.separator + companyId + 
                             File.separator + "templates" + File.separator + "image";
            File logoDir = new File(logoPath);
            
            if (!logoDir.exists())
            {
                boolean created = logoDir.mkdirs();
                logger.info("Created logo directory for company " + companyId + ": " + created);
            }
            
            // Save logo file
            File logoFile = new File(logoDir, "logo-light.png");
            try (FileOutputStream fos = new FileOutputStream(logoFile))
            {
                fos.write(logoBytes);
                fos.flush();
                logger.info("Successfully saved logo file at: " + logoFile.getAbsolutePath());
            }
            
            Map<String, Object> responseData = new HashMap<>();
            responseData.put("logoPath", "logo-light.png");
            responseData.put("absolutePath", logoFile.getAbsolutePath());
            
            return new ActionResponseClass(0, "Logo uploaded successfully", responseData);
        }
        catch (Exception e)
        {
            logger.error("Error uploading logo", e);
            throw new AlepoCustomException("uploadLogo", LiferayExtensionErrorKeys.KEY_USER_GROUP_OPERATION_FAILED,
                    "Failed to upload logo: " + e.getMessage());
        }
    }
    
    /**
     * Removes the logo for the specified company.
     *
     * @param req The action request containing the company ID
     * @return ActionResponseClass with the result of the operation
     * @throws Exception If an error occurs during logo removal
     */
    private ActionResponseClass removeLogo(ActionRequest req) throws Exception
    {
        try
        {
            long companyId = ParamUtil.getLong(req, "companyId", 0);
            
            if (companyId == 0)
            {
                logger.error("Invalid company ID for logo removal");
                throw new AlepoCustomException("removeLogo", LiferayExtensionErrorKeys.KEY_USER_GROUP_OPERATION_FAILED,
                        "Invalid company ID");
            }
            
            String logoPath = AdminConstants.ASE_FOLDER + File.separator + companyId + 
                             File.separator + "templates" + File.separator + "image" + 
                             File.separator + "logo-light.png";
            File logoFile = new File(logoPath);
            
            if (logoFile.exists())
            {
                boolean deleted = logoFile.delete();
                if (deleted)
                {
                    logger.info("Successfully removed logo for company " + companyId + " from: " + logoPath);
                    return new ActionResponseClass(0, "Logo removed successfully", null);
                }
                else
                {
                    logger.error("Failed to delete logo file for company " + companyId + " at: " + logoPath);
                    return new ActionResponseClass(1, "Failed to delete logo file", null);
                }
            }
            else
            {
                logger.info("No logo to remove for company " + companyId);
                return new ActionResponseClass(0, "No logo to remove", null);
            }
        }
        catch (Exception e)
        {
            logger.error("Error removing logo", e);
            throw new AlepoCustomException("removeLogo", LiferayExtensionErrorKeys.KEY_USER_GROUP_OPERATION_FAILED,
                    "Failed to remove logo: " + e.getMessage());
        }
    }
    
    /**
     * Checks if a logo exists for the specified company and returns its information.
     *
     * @param req The action request containing the company ID
     * @return ActionResponseClass with the result of the operation
     * @throws Exception If an error occurs during logo check
     */
    private ActionResponseClass checkLogo(ActionRequest req) throws Exception
    {
        try
        {
            long companyId = ParamUtil.getLong(req, "companyId", 0);
            
            if (companyId == 0)
            {
                logger.error("Invalid company ID for logo check");
                throw new AlepoCustomException("checkLogo", LiferayExtensionErrorKeys.KEY_USER_GROUP_OPERATION_FAILED,
                        "Invalid company ID");
            }
            
            String logoPath = AdminConstants.ASE_FOLDER + File.separator + companyId + 
                             File.separator + "templates" + File.separator + "image" + 
                             File.separator + "logo-light.png";
            File logoFile = new File(logoPath);
            
            Map<String, Object> responseData = new HashMap<>();
            
            if (logoFile.exists() && logoFile.isFile())
            {
                // Convert file to base64 for immediate display
                byte[] fileContent = Files.readAllBytes(logoFile.toPath());
                String base64Logo = Base64.getEncoder().encodeToString(fileContent);
                String dataUrl = "data:image/png;base64," + base64Logo;
                
                responseData.put("hasLogo", true);
                responseData.put("logoPath", "logo-light.png");
                responseData.put("logoUrl", dataUrl);
                
                logger.info("Logo found for company " + companyId + " at: " + logoPath);
                return new ActionResponseClass(0, "Logo found", responseData);
            }
            else
            {
                responseData.put("hasLogo", false);
                logger.info("No logo found for company " + companyId);
                return new ActionResponseClass(0, "No logo found", responseData);
            }
        }
        catch (Exception e)
        {
            logger.error("Error checking logo", e);
            throw new AlepoCustomException("checkLogo", LiferayExtensionErrorKeys.KEY_USER_GROUP_OPERATION_FAILED,
                    "Failed to check logo: " + e.getMessage());
        }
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
            String dateFormat = ParamUtil.getString(req, "dateFormat");
            String timeFormat = ParamUtil.getString(req, "timeFormat");
            String currency = ParamUtil.getString(req, "selectedCurrency");
            String currencyFormat = ParamUtil.getString(req, "currencyFormat");
            updateSystemConfigurationSettings(company.getCompanyId(), dateFormat, timeFormat, currencyFormat, currency);
            addCustomFields(company, req);
            updateLanguageAndTimeZone(company.getCompanyId(), ParamUtil.getString(req, "selectedLanguage", "en_US"),
                    ParamUtil.getString(req, "timeZone", "UTC"));
            sendTenantCreationNotification(company, req);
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
            String currency = ParamUtil.getString(req, "selectedCurrency");
            String currencyFormat = ParamUtil.getString(req, "currencyFormat");
            Company company = CompanyLocalServiceUtil.getCompany(companyId);
            updateCompanyProperties(company, virtualHost, mx, maxUsers, active);
            updateSystemConfigurationSettings(companyId, dateFormat, timeFormat, currencyFormat, currency);
            updateCustomFields(company, req);
            updateLanguageAndTimeZone(companyId, ParamUtil.getString(req, "selectedLanguage", "en_US"), ParamUtil.getString(req, "timeZone", "UTC"));
            return new ActionResponseClass(0, "Tenant Updated Successfully", company);
        }
        catch (Exception ex)
        {
            logger.error("Failed to update company: " + ex.getMessage(), ex);
            throw new AlepoCustomException("updateTenant", LiferayExtensionErrorKeys.KEY_FAILED_TO_UPDATE_TENANT, webId);
        }
    }


    private void updateLanguageAndTimeZone(long companyId, String languageId, String timeZoneId)
    {
        try
        {
            User adminUser = UserLocalServiceUtil.getUserByScreenName(companyId,
                    GetterUtil.getString(PropsUtil.get("default.admin.screen.name"), StringPool.BLANK));
            adminUser.setLanguageId(languageId);
            adminUser.setTimeZoneId(timeZoneId);
            UserLocalServiceUtil.updateUser(adminUser);
            User defaultUser = UserLocalServiceUtil.getDefaultUser(companyId);
            defaultUser.setLanguageId(languageId);
            defaultUser.setTimeZoneId(timeZoneId);
            UserLocalServiceUtil.updateUser(defaultUser);
            logger.info("Successfully updated language and timezone settings for both admin and default users in company: " + companyId);
        }
        catch (PortalException e)
        {
            logger.error("Error occurred while setting the language and timezone: " + e.getMessage());
        }
    }


    public void sendTenantCreationNotification(Company company, ActionRequest req)
    {
        long loggedInUserId = LiferayExtensionHelper.getLoggedInUserId();
        new Thread(() -> {
            try
            {
                logger.info("Initiate send Tenant Creation Notification ");
                CompanyThreadLocal
                        .setCompanyId(CompanyLocalServiceUtil.getCompanyByWebId(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID)).getCompanyId());
                DelegateContext ctx = new DelegateContext();
                ctx.setValue("UserName", ParamUtil.getString(req, "contactName", ""));
                ctx.setValue("TenantName", company.getWebId());
                ctx.setValue("Email", ParamUtil.getString(req, "primaryEmail", ""));
                ctx.setValue("LoginLink", company.getVirtualHostname() + StringPool.COLON + PortalUtil.getPortalServerPort(false));
                ctx.setValue("LoginUser", GetterUtil.getString(PropsUtil.get("default.admin.screen.name"), StringPool.BLANK));
                ctx.setValue("Password", GetterUtil.getString(PropsUtil.get("default.admin.password"), StringPool.BLANK));
                User loggedInUser = UserLocalServiceUtil.getUser(loggedInUserId);
                ctx.setValue("longgedUserName", loggedInUser.getFirstName() + StringPool.SPACE + loggedInUser.getLastName());
                ctx.setValue("longgedUserEmail", loggedInUser.getEmailAddress());
                ctx.setOperationCode("tenantOnboardNotification");
                DelegateHandler.getInstance().process(ctx);
            }
            catch (Exception e)
            {
                logger.error("Error in tenant notification thread", e);
            }
        }).start();
    }


    /**
     * Adds custom fields to a newly created company's organization.
     * 
     * @param company The company for which to add custom fields
     * @param req The action request containing the custom field values
     * @throws Exception If an error occurs while creating the organization or setting
     *             custom fields
     */
    private void addCustomFields(Company company, ActionRequest req)
    {
        try
        {
            long companyId = company.getCompanyId();
            long defaultUserId = UserLocalServiceUtil.getDefaultUserId(companyId);
            String organizationName = company.getWebId();
            Organization organization = OrganizationLocalServiceUtil.addOrganization(defaultUserId, 0, organizationName, false);
            ExpandoBridge expandoBridge = organization.getExpandoBridge();
            for (String fieldName : CUSTOM_FIELDS)
            {
                expandoBridge.addAttribute(fieldName, ExpandoColumnConstants.STRING, ParamUtil.getString(req, fieldName, ""));
            }
            logger.info("Created organization " + organization.getOrganizationId() + " with custom fields for company: " + company.getWebId());
        }
        catch (Exception e)
        {
            logger.error("Failed to add custom fields for company " + company.getWebId() + ": " + e.getMessage(), e);
        }
    }


    /**
     * Updates custom fields for an existing company's organization.
     * 
     * @param company The company for which to update custom fields
     * @param req The action request containing the updated custom field values
     * @return true if any custom field was updated, false otherwise
     */
    private void updateCustomFields(Company company, ActionRequest req)
    {
        try
        {
            Organization organization = OrganizationLocalServiceUtil.getOrganization(company.getCompanyId(), company.getWebId());
            ExpandoBridge expandoBridge = organization.getExpandoBridge();
            for (String fieldName : CUSTOM_FIELDS)
            {
                expandoBridge.setAttribute(fieldName, ParamUtil.getString(req, fieldName, ""), false);
            }
        }
        catch (Exception e)
        {
            logger.error("Failed to update custom fields for company " + company.getWebId() + ": " + e.getMessage(), e);
            addCustomFields(company, req);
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
    private void updateCompanyProperties(Company company, String virtualHost, String mx, int maxUsers, boolean active) throws Exception
    {
        if (!company.getVirtualHostname().equals(virtualHost))
        {
            company.setVirtualHostname(virtualHost);
        }
        if (!company.getMx().equals(mx))
        {
            company.setMx(mx);
        }
        if (company.getMaxUsers() != maxUsers)
        {
            company.setMaxUsers(maxUsers);
        }
        if (company.isActive() != active)
        {
            company.setActive(active);
        }
        CompanyLocalServiceUtil.updateCompany(company);
        logger.info("Successfully updated company: " + company.getWebId());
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
    private void updateSystemConfigurationSettings(long companyId, String newDateFormat, String newTimeFormat, String newCurrencyFormat,
            String newCurrency)
    {
        Map<String, String> availableCurrenciesMap = ConfUtil.getInstance().getKeyValues("[AvailableCurrencies]", "admin.conf");
        if (Validator.isNull(newDateFormat) || Validator.isNull(newTimeFormat) || Validator.isNull(newCurrencyFormat))
        {
            logger.warn("Skipping format update - one or more format values is null or empty");
        }
        long originalCompanyId = CompanyThreadLocal.getCompanyId();
        try
        {
            Map<String, String> currentFormats = getCurrentFormatSettings(companyId);
            CompanyThreadLocal.setCompanyId(companyId);
            String currentDateFormat = currentFormats.getOrDefault("dateFormat", "");
            if (!newDateFormat.equals(currentDateFormat))
            {
                updateSystemConfiguration(MISC_GROUP, DATE_FORMAT_KEY, newDateFormat);
            }
            String currentTimeFormat = currentFormats.getOrDefault("timeFormat", "");
            if (!newTimeFormat.equals(currentTimeFormat))
            {
                updateSystemConfiguration(MISC_GROUP, TIME_FORMAT_KEY, newTimeFormat);
            }
            if (newDateFormat.equalsIgnoreCase("dd-MMM-yyyy"))
            {
                updateSystemConfiguration(MISC_GROUP, JAVASCRIPT_DATE_FORMAT_KEY, "dd-M-yy");
            }
            else if (newDateFormat.equalsIgnoreCase("dd-MM-yyyy"))
            {
                updateSystemConfiguration(MISC_GROUP, JAVASCRIPT_DATE_FORMAT_KEY, "dd-mm-yy");
            }
            String currentCurrencyFormat = currentFormats.getOrDefault("currencyFormat", "");
            if (!newCurrencyFormat.equals(currentCurrencyFormat))
            {
                updateSystemConfiguration(CONSTANTS_GROUP, CURRENCY_FORMAT_KEY, newCurrencyFormat);
            }
            String currentCurrency = currentFormats.getOrDefault("selectedCurrency", "");
            if (!newCurrency.equals(currentCurrency))
            {
                updateSystemConfiguration(CONSTANTS_GROUP, CURRENCY_NAME, newCurrency);
                updateSystemConfiguration(CONSTANTS_GROUP, CURRENCY_SYMBOL, availableCurrenciesMap.getOrDefault(newCurrency, "$"));
            }
        }
        catch (Exception ex)
        {
            logger.error("Error checking/updating format settings: " + ex.getMessage(), ex);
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
            if (results != null && results.size() >= 4)
            {
                formatSettings.put("dateFormat", convertToString(results.get(0)));
                formatSettings.put("timeFormat", convertToString(results.get(1)));
                formatSettings.put("currencyFormat", convertToString(results.get(2)));
                formatSettings.put("selectedCurrency", convertToString(results.get(3)));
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
            SystemConfigurationsPK configPK = new SystemConfigurationsPK();
            configPK.setConfigGroup(group);
            configPK.setConfigKey(key);
            configPK.setSubSystemIndex(ADMIN_SUBSYSTEM_IDx);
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