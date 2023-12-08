/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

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
 * The extended model implementation for the ServiceOptions service. Represents a row in the &quot;serviceoptions&quot; database table, with each column mapped to a property of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.pc.model.ServiceOptions</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class ServiceOptionsImpl extends ServiceOptionsBaseImpl {

    /** The Constant _logger. */
    private static final Log _logger = LogFactoryUtil.getLog(ServiceOptionsImpl.class);


    /**
     * Returns true, if service option has bank associated with it.
     * 
     * @return true or false
     * @throws SystemException the system exception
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
     * Fetches the service and returns the service object on which service option is
     * linked.
     * 
     * @return
     * @throws PortalException
     * @throws SystemException
     */
    public Services fetchService() throws PortalException, SystemException
    {
        return ServicesLocalServiceUtil.getServices((long) getServiceIndex());
    }


    /**
     * Returns the service option type. The possible value are AutoRenew,
     * ExpireAfterCycles, FixedValidity or Perpetual.
     * 
     * @return AotuRenew,ExpierAfterCycles,fixedValidity
     * @throws NoSuchServiceOptionsException the no such service options exception
     * @throws SystemException the system exception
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
     * Validates whether the service option is active and available for use.
     * 
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void validate() throws AlepoRollBackException
    {
        if (isActive())
        {
            Date currentDate = new Date();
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


    /**
     * Returns the service option's bank credit tokens.
     * 
     * @return the credit limit token
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public String fetchCreditLimitToken() throws PortalException, SystemException
    {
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
     * Calculates the priority tokens based on service end date.
     * 
     * @param serviceEndDate
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    public String calaculateProrityTokens(Date serviceEndDate) throws PortalException, SystemException, AlepoRollBackException
    {
        return getRatingTokens().replaceAll(StringPool.QUOTE, StringPool.BLANK);
    }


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