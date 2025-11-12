package com.alepo.product.ase.extensions.action;

import com.alepo.product.ase.extensions.util.LogoUploadUtil;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.SystemConfigurations;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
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
import com.liferay.portal.kernel.upload.UploadPortletRequest;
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

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;

import org.apache.commons.lang.StringUtils;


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
        else if (cmd.equalsIgnoreCase("addTenant"))
        {
            return createCompany(req);
        }
        else if (cmd.equalsIgnoreCase("editTenant"))
        {
            return updateCompany(req);
        }
        else
        {
            return super.processSpecific(req, url, entity);
        }
    }


    /**
     * Uploads a logo file for the specified company to both the file system and Document
     * and Media library using the LogoUploadUtil.
     *
     * @param req The action request containing the logo data and company information
     * @return ActionResponseClass with the result of the operation
     * @throws Exception If an error occurs during logo upload
     */
    private ActionResponseClass uploadLogo(ActionRequest req) throws Exception
    {
        try
        {
            // Convert to UploadPortletRequest for proper file handling
            UploadPortletRequest uploadPortletRequest = PortalUtil.getUploadPortletRequest(req);
            long companyId = ParamUtil.getLong(uploadPortletRequest, "companyId", 0);
            String logoData = ParamUtil.getString(uploadPortletRequest, "logoData", "");
            String logoFileName = ParamUtil.getString(uploadPortletRequest, "logoFileName", "logo-light.png");
            String logoFileType = ParamUtil.getString(uploadPortletRequest, "logoFileType", "image/png");
            logger.info("Processing logo upload action for company " + companyId + " - fileName: " + logoFileName);
            // Use LogoUploadUtil to handle the upload
            Map<String, Object> uploadResult = LogoUploadUtil.uploadLogo(uploadPortletRequest, companyId, logoData, logoFileName, logoFileType);
            if ((Boolean) uploadResult.get("success"))
            {
                Map<String, Object> responseData = new HashMap<>();
                responseData.put("logoPath", uploadResult.get("logoPath"));
                responseData.put("absolutePath", uploadResult.get("absolutePath"));
                return new ActionResponseClass(0, LanguageUtil.get(PortalUtil.getLocale(req), LiferayExtensionErrorKeys.KEY_LOGO_UPLOAD_SUCCESS),
                        responseData);
            }
            else
            {
                throw new AlepoCustomException("uploadLogo", LiferayExtensionErrorKeys.KEY_FAILED_TO_UPLOAD_LOGO,
                        (String) uploadResult.get("errorMessage"));
            }
        }
        catch (Exception e)
        {
            logger.error("Error uploading logo:" + e.getMessage(), e);
            if (e instanceof AlepoCustomException)
            {
                throw e;
            }
            throw new AlepoCustomException("uploadLogo", LiferayExtensionErrorKeys.KEY_FAILED_TO_UPLOAD_LOGO, e.getMessage());
        }
    }


    /**
     * Removes the logo for the specified company using LogoUploadUtil.
     *
     * @param req The action request containing the company ID and logo filename
     * @return ActionResponseClass with the result of the operation
     * @throws Exception If an error occurs during logo removal
     */
    private ActionResponseClass removeLogo(ActionRequest req) throws Exception
    {
        try
        {
            long companyId = ParamUtil.getLong(req, "companyId", 0);
            String logoFileName = ParamUtil.getString(req, "logoFileName", "logo-light.png");
            logger.info("Processing logo removal for company " + companyId + " - fileName: " + logoFileName);
            // Use LogoUploadUtil to handle the removal
            Map<String, Object> removeResult = LogoUploadUtil.removeLogo(companyId, logoFileName);
            if ((Boolean) removeResult.get("success"))
            {
                return new ActionResponseClass(0, (String) removeResult.get("message"), null);
            }
            else
            {
                throw new AlepoCustomException("removeLogo", LiferayExtensionErrorKeys.KEY_FAILED_TO_REMOVE_LOGO,
                        (String) removeResult.get("errorMessage"));
            }
        }
        catch (Exception e)
        {
            logger.error("Error removing logo:" + e.getMessage(), e);
            if (e instanceof AlepoCustomException)
            {
                throw e;
            }
            throw new AlepoCustomException("removeLogo", LiferayExtensionErrorKeys.KEY_FAILED_TO_REMOVE_LOGO, e.getMessage());
        }
    }


    /**
     * Checks if a logo exists for the specified company using LogoUploadUtil.
     *
     * @param req The action request containing the company ID and logo filename
     * @return ActionResponseClass with the result of the operation
     * @throws Exception If an error occurs during logo check
     */
    private ActionResponseClass checkLogo(ActionRequest req) throws Exception
    {
        try
        {
            long companyId = ParamUtil.getLong(req, "companyId", 0);
            String logoFileName = ParamUtil.getString(req, "logoFileName", "logo-light.png");
            logger.info("Processing logo check for company " + companyId + " - fileName: " + logoFileName);
            // Use LogoUploadUtil to handle the check
            Map<String, Object> checkResult = LogoUploadUtil.checkLogo(companyId, logoFileName);
            if ((Boolean) checkResult.get("success"))
            {
                Map<String, Object> responseData = new HashMap<>();
                responseData.put("hasLogo", checkResult.get("hasLogo"));
                responseData.put("logoPath", checkResult.get("logoPath"));
                responseData.put("logoUrl", checkResult.get("logoUrl"));
                return new ActionResponseClass(0, (String) checkResult.get("message"), responseData);
            }
            else
            {
                throw new AlepoCustomException("checkLogo", LiferayExtensionErrorKeys.KEY_FAILED_TO_CHECK_LOGO,
                        (String) checkResult.get("errorMessage"));
            }
        }
        catch (Exception e)
        {
            logger.error("Error checking logo:" + e.getMessage(), e);
            if (e instanceof AlepoCustomException)
            {
                throw e;
            }
            throw new AlepoCustomException("checkLogo", LiferayExtensionErrorKeys.KEY_FAILED_TO_CHECK_LOGO, e.getMessage());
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
                logger.warn("Attempt to create duplicate tenant | WebID='" + webId + "' | CompanyID=" + existingCompany.getCompanyId());
                throw new AlepoCustomException("addTenant", LiferayExtensionErrorKeys.KEY_DUPLICATE_TENANT_ERROR, webId);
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
            return new ActionResponseClass(0, LanguageUtil.get(PortalUtil.getLocale(req), LiferayExtensionErrorKeys.KEY_TENANT_ADD_SUCCESS), company);
        }
        catch (Exception ex)
        {
            if (ex instanceof AlepoCustomException)
            {
                String errorMsg = ((AlepoCustomException) ex).getErrorMessage();
                logger.error("Failed to create company | WebID='" + webId + "' | Error: " + errorMsg);
                throw ex;
            }
            else
            {
                logger.error("Failed to create company | WebID='" + webId + "' | Error: " + ex.getMessage(), ex);
                throw new AlepoCustomException("addTenant", LiferayExtensionErrorKeys.KEY_FAILED_TO_ADD_TENANT, webId);
            }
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
            updateColorScheme(companyId, ParamUtil.getString(req, "colorScheme"));
            updateCustomFields(company, req);
            updateLanguageAndTimeZone(companyId, ParamUtil.getString(req, "selectedLanguage", "en_US"), ParamUtil.getString(req, "timeZone", "UTC"));
            return new ActionResponseClass(0, LanguageUtil.get(PortalUtil.getLocale(req), LiferayExtensionErrorKeys.KEY_TENANT_UPDATE_SUCCESS),
                    company);
        }
        catch (Exception ex)
        {
            if (ex instanceof AlepoCustomException)
            {
                String errorMsg = ((AlepoCustomException) ex).getErrorMessage();
                logger.error("Failed to update company | WebID='" + webId + "' | Error: " + errorMsg);
            }
            else
            {
                logger.error("Failed to update company | WebID='" + webId + "' | Error: " + ex.getMessage(), ex);
            }
            throw new AlepoCustomException("updateTenant", LiferayExtensionErrorKeys.KEY_FAILED_TO_UPDATE_TENANT, webId);
        }
    }


    private void updateColorScheme(long companyId, String updatedColorScheme)
    {
        long originalCompanyId = CompanyThreadLocal.getCompanyId();
        CompanyThreadLocal.setCompanyId(companyId);
        try
        {
            String colorScheme = GetterUtil.getString(SystemConfigurationsLocalServiceUtil.get("colorScheme"), "");
            if (StringUtils.isBlank(colorScheme) && StringUtils.isBlank(updatedColorScheme))
            {
                return;
            }
            SystemConfigurationsPK configPK = new SystemConfigurationsPK();
            configPK.setConfigGroup(MISC_GROUP);
            configPK.setConfigKey("colorScheme");
            configPK.setSubSystemIndex(ADMIN_SUBSYSTEM_IDx);
            if (StringUtils.isBlank(colorScheme) && !StringUtils.isBlank(updatedColorScheme))
            {
                SystemConfigurations systemConfig = SystemConfigurationsLocalServiceUtil.createSystemConfigurations(configPK);
                systemConfig.setConfigValue(updatedColorScheme);
                SystemConfigurationsLocalServiceUtil.addSystemConfigurations(systemConfig);
            }
            else if (!StringUtils.isBlank(colorScheme) && StringUtils.isBlank(updatedColorScheme))
            {
                SystemConfigurationsLocalServiceUtil.deleteSystemConfigurations(configPK);
                SystemConfigurationsLocalServiceUtil.clearCache();
            }
            else
            {
                updateSystemConfiguration(MISC_GROUP, "colorScheme", updatedColorScheme);
            }
        }
        catch (PortalException e)
        {
            logger.error("Error occurred while setting the colorScheme : " + e.getMessage());
        }
        finally
        {
            CompanyThreadLocal.setCompanyId(originalCompanyId);
        }
    }


    private void updateLanguageAndTimeZone(long companyId, String languageId, String timeZoneId)
    {
        int companyUsersCount = UserLocalServiceUtil.getCompanyUsersCount(companyId);
        List<User> userList = UserLocalServiceUtil.getCompanyUsers(companyId, 0, companyUsersCount);
        for (User user : userList)
        {
            user.setLanguageId(languageId);
            user.setTimeZoneId(timeZoneId);
            UserLocalServiceUtil.updateUser(user);
        }
        try
        {
            User defaultUser = UserLocalServiceUtil.getDefaultUser(companyId);
            defaultUser.setLanguageId(languageId);
            defaultUser.setTimeZoneId(timeZoneId);
            UserLocalServiceUtil.updateUser(defaultUser);
        }
        catch (PortalException e)
        {
            logger.error("Error while updating the language and timezone setting for default user" + e.getMessage());
        }
        logger.info("Successfully updated language and timezone settings for all users in company: " + companyId);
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
        String currentVirtualHost = company.getVirtualHostname();
        if (currentVirtualHost == null || !currentVirtualHost.equals(virtualHost))
        {
            company.setVirtualHostname(virtualHost);
        }
        String currentMx = company.getMx();
        if (currentMx == null || !currentMx.equals(mx))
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
        CompanyLocalServiceUtil.updateCompany(
            company.getCompanyId(),
            virtualHost,
            mx,
            maxUsers,
            active
        );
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
            if (ex instanceof AlepoCustomException)
            {
                logger.error("Error checking/updating format settings: " + ((AlepoCustomException) ex).getErrorMessage());
            }
            else
            {
                logger.error("Error checking/updating format settings: " + ex.getMessage(), ex);
            }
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
            if (ex instanceof AlepoCustomException)
            {
                logger.error("Error retrieving format settings for company " + companyId + ": " + ((AlepoCustomException) ex).getErrorMessage());
            }
            else
            {
                logger.error("Error retrieving format settings for company " + companyId + ": " + ex.getMessage(), ex);
            }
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