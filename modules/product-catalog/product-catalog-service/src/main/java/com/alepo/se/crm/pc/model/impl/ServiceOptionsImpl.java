package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.constants.ServiceOptionType;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServiceAllowanceLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * Implementation of service options that extends the base implementation. This class
 * provides concrete implementations for the service options functionality.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ServiceOptionsImpl extends ServiceOptionsBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.pc.model.ServiceOptions} instead.
     */

    private static final Log _logger = LogFactoryUtil.getLog(ServiceOptionsImpl.class);


    /**
     * Checks whether a bank is associated with the service options. This method could
     * throw a SystemException if there is an error accessing the system resources.
     *
     * @return True if a bank is associated, false otherwise.
     * @throws SystemException if there is a system-level error during the check.
     *
     * @AIGeneratedComment.
     */
    public boolean hasBank() throws SystemException
    {
        List<ServiceAllowance> optionBank = ServiceAllowanceLocalServiceUtil.getServiceOptionBanks(getServiceOptionIndex());
        if (optionBank.isEmpty())
        {
            return false;
        }
        else
        {
            return true;
        }
    }


    /**
     * Fetches the service associated with the current service options. This method may
     * throw exceptions if there are issues accessing the service.
     *
     * @return The Services object corresponding to the service options, or null if not
     *         found.
     * @throws PortalException if there is an issue with the portal's internal logic.
     * @throws SystemException if there is a system-level error while fetching the
     *             service.
     *
     * @AIGeneratedComment.
     */
    public Services fetchService() throws PortalException, SystemException
    {
        return ServicesLocalServiceUtil.getServices((long) getServiceIndex());
    }


    /**
     * Retrieves the type of service option associated with this instance. If the service
     * option type does not exist, a NoSuchServiceOptionsException is thrown.
     *
     * @return The ServiceOptionType enum value representing the type of service option.
     * @throws NoSuchServiceOptionsException if the service option type cannot be found.
     * @throws SystemException if there is a system-level error while performing the
     *             operation.
     *
     * @AIGeneratedComment.
     */
    public ServiceOptionType getServiceOptionType() throws NoSuchServiceOptionsException, SystemException
    {
        if (isAutoRenew())
        {
            return ServiceOptionType.AUTORENEW;
        }
        else if (isPerpetual())
        {
            return ServiceOptionType.PERPETUAL;
        }
        else
        {
            if (getExpiresAfterCycles() != 0)
            {
                return ServiceOptionType.EXPIERAFTERCYCLES;
            }
            else
            {
                return ServiceOptionType.FIXEDVALIDITY;
            }
        }
    }


    /**
     * Validates the current state of the object.
     *
     * @throws AlepoRollBackException If validation fails and a rollback is required.
     *
     * @AIGeneratedComment.
     */
    public void validate() throws AlepoRollBackException
    {
        if (isActive())
        {
            Date currentDate = AjaxHelper.getCurrentDateTime();
            Date startDate = getStartDate();
            Date endDate = getEndDate();
            if (startDate != null)
            {
                if (currentDate.after(startDate))
                {
                    _logger.info("current Date " + currentDate + "is after start date " + startDate);
                }
                else
                {
                    throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_SERVICEOPTION_IS_NOT_ALIVALABLE_TO_USE);
                }
            }
            if (startDate != null && endDate != null)
            {
                if (currentDate.compareTo(startDate) >= 0 && currentDate.compareTo(endDate) <= 0)
                {
                    _logger.info("current Date " + currentDate + "is between  start date " + startDate + " and end date " + endDate);
                }
                else
                {
                    throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_SERVICEOPTION_IS_NOT_ALIVALABLE_TO_USE);
                }
            }
        }
        else
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_INACTIVE_SERVICEOPTION);
        }
    }

	/*
	 * @Override public Date getStartDate() { return
	 * AjaxHelper.getTenantDateTimeAsDate(super.getStartDate()); }
	 * 
	 * @Override public Date getEndDate() { return
	 * AjaxHelper.getTenantDateTimeAsDate(super.getEndDate()); }
	 */
    
    /**
     * Fetches the credit limit token from the system.
     *
     * @return The fetched credit limit token.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is a system-related exception.
     *
     * @AIGeneratedComment.
     */
    public String fetchCreditLimitToken() throws PortalException, SystemException
    {
        // An ArrayList to store credit tokens.
        ArrayList<String> creditToken = new ArrayList<String>();
        List<ServiceAllowance> serviceAllowanceList = ServiceAllowanceLocalServiceUtil.getServiceOptionBanks(getServiceOptionIndex());
        for (ServiceAllowance serviceAllowance : serviceAllowanceList)
        {
            BankTypes objBankTypes = BankTypesLocalServiceUtil.getBankTypes(serviceAllowance.getBankTypeIndex());
            if (StringUtils.isNotBlank(objBankTypes.getCreditLimitTokenLabel()))
            {
                if (serviceAllowance.isIsUnlimited() && serviceAllowance.getCreditLimit() == 0)
                {
                    Map<String, String> creditLimit = ConfUtil.getConfiguration("admin", "", "CreditLimit");
                    if (objBankTypes.getServiceUnitType().contains("Volume"))
                    {
                        creditToken.add(objBankTypes.getCreditLimitTokenLabel() + "=" + creditLimit.get("DataCreditLimit"));
                    }
                    else
                    {
                        creditToken.add(objBankTypes.getCreditLimitTokenLabel() + "=" + creditLimit.get("NonDataCreditLimit"));
                    }
                }
                else
                {
                    creditToken.add(objBankTypes.getCreditLimitTokenLabel() + "=" + serviceAllowance.getCreditLimit());
                }
            }
        }
        return StringUtils.join(creditToken, ",");
    }


    /**
     * Retrieves the name of the service.
     *
     * @return The name of the service.
     *
     * @AIGeneratedComment.
     */
    public String getServiceName()
    {
        try
        {
            Services service = ServicesLocalServiceUtil.getServices((long) getServiceIndex());
            return service.getServiceName();
        }
        catch (Exception ex)
        {
            _logger.error(ex);
        }
        return "";
    }


    /**
     * Calculates the rating tokens based on current service data.
     *
     * @return The calculated rating tokens.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is a system-related exception.
     * @throws AlepoRollBackException If there is an exception that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public String calculateRatingTokens() throws PortalException, SystemException, AlepoRollBackException
    {
        Services service = fetchService();
        JSONObject jsonServiceType = service.fetchServiceTypeValue();
        String ratingToken = getRatingTokens();
        String[] ratingTokens = ratingToken.split(",");
        if (jsonServiceType.getBoolean("ratingToken"))
        {
            String prefix = jsonServiceType.getString("prefix");
            if (jsonServiceType.getString("name").equalsIgnoreCase("CUG"))
            {
                return "";
            }
            else if (StringUtils.isBlank(prefix))
            {
                return ratingToken;
            }
            else
            {
                // A list to store tokens.
                List<String> tokens = new ArrayList<String>();
                for (String token : ratingTokens)
                {
                    String calToken = prefix + token;
                    tokens.add(calToken);
                }
                return StringUtils.join(tokens, ",");
            }
        }
        else
        {
            return ratingToken;
        }
    }


    /**
     * Calculates priority tokens based on the service end date.
     *
     * @param serviceEndDate The end date of the service for which the priority tokens are
     *            calculated.
     * @return The calculated priority tokens.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is a system-related exception.
     * @throws AlepoRollBackException If there is an exception that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public String calaculateProrityTokens(Date serviceEndDate) throws PortalException, SystemException, AlepoRollBackException
    {
        return getRatingTokens().replaceAll(StringPool.QUOTE, StringPool.BLANK);
    }


    /**
     * Calculates the service tokens for Closed User Group (CUG) service based on the old
     * service token and CUG ID.
     *
     * @param oldServiceToken The previous service token before updating the CUG service.
     * @param cugId The identifier of the CUG service.
     * @return The new calculated service token for the CUG service.
     *
     * @AIGeneratedComment.
     */
    public String calculateServiceTokensForCUGService(String oldServiceToken, String cugId)
    {
        String tokenIdentifer = "CUG=";
        if (StringUtils.isBlank(oldServiceToken))
        {
            return tokenIdentifer + cugId;
        }
        else
        {
            return oldServiceToken + "," + tokenIdentifer + cugId;
        }
    }


    /**
     * Calculates the rating tokens for Closed User Group (CUG) service based on the old
     * rating token and CUG ID.
     *
     * @param oldRatingToken The previous rating token before updating the CUG service.
     * @param cugId The identifier of the CUG service.
     * @return The new calculated rating token for the CUG service.
     *
     * @AIGeneratedComment.
     */
    public String calculateRatingTokensForCUGService(String oldRatingToken, String cugId)
            throws SystemException, PortalException, AlepoRollBackException
    {
        String perfix = fetchService().fetchServiceTypeValue().getString("prefix");
        String[] optionratingTokens = getRatingTokens().split(",");
        String calculateToken = "";
        for (String token : optionratingTokens)
        {
            if (StringUtils.isBlank(calculateToken))
            {
                calculateToken = perfix + cugId + "_" + token;
            }
            else
            {
                calculateToken = calculateToken + "," + perfix + cugId + "_" + token;
            }
        }
        if (StringUtils.isBlank(oldRatingToken))
        {
            return calculateToken;
        }
        else
        {
            return oldRatingToken + "," + calculateToken;
        }
    }


    /**
     * Checks if the inventory parameter is set in the current context.
     *
     * @return True if the inventory parameter exists, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean hasInventoryParameter()
    {
        Map<String, ServiceParameters> allServiceParameter;
        try
        {
            allServiceParameter = ServiceParametersLocalServiceUtil.getAllServiceParameter(this);
            ServiceParameters invServiceParameter = allServiceParameter.values().stream()
                    .filter(serviceParameter -> (serviceParameter.getInventoryTypeIndex() > 0)).findFirst().orElse(null);
            return (invServiceParameter.getInventoryTypeIndex() > 0);
        }
        catch (Exception e)
        {
            _logger.error("Service option with inventory not found : " + e.getMessage());
        }
        return false;
    }
}
