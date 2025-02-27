package com.alepo.product.ase.extensions.action;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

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

    private static Log logger = LogFactoryUtil.getLog(CompanyAction.class);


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
            Company company = CompanyLocalServiceUtil.addCompany(CounterLocalServiceUtil.increment(Company.class.getName()), webId,
                    ParamUtil.getString(req, "virtualHost"), ParamUtil.getString(req, "mx"), false, ParamUtil.getInteger(req, "maxUsers"),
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
        String mx = ParamUtil.getString(req, "mx");
        String virtualHost = ParamUtil.getString(req, "virtualHost");
        int maxUsers = ParamUtil.getInteger(req, "maxUsers");
        boolean active = ParamUtil.getBoolean(req, "active_");
        try
        {
            Company company = CompanyLocalServiceUtil.getCompany(companyId);
            boolean hasChanges = false;
            if (!company.getVirtualHostname().equals(virtualHost))
            {
                company.setVirtualHostname(virtualHost);
                hasChanges = true;
                logger.info("Changing virtual host for company " + company.getWebId());
            }
            if (!company.getMx().equals(mx))
            {
                company.setMx(mx);
                hasChanges = true;
                logger.info("Changing mail domain for company " + company.getWebId());
            }
            if (company.getMaxUsers() != maxUsers)
            {
                company.setMaxUsers(maxUsers);
                hasChanges = true;
                logger.info("Changing max users for company " + company.getWebId());
            }
            if (company.isActive() != active)
            {
                company.setActive(active);
                hasChanges = true;
                logger.info("Changing active status for company " + company.getWebId());
            }
            if (hasChanges)
            {
                CompanyLocalServiceUtil.updateCompany(company);
                logger.info("Successfully updated company: " + company.getWebId());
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