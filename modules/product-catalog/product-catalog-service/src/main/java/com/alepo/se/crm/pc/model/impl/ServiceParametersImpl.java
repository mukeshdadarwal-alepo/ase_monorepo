package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;


/**
 * Implements service parameters specific to the service implementation.
 *
 * This class provides the functionality to manage service parameters, including default
 * values, identifiers for addons, and other service-specific properties.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ServiceParametersImpl extends ServiceParametersBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.pc.model.ServiceParameters} instead.
     */

    private static final long serialVersionUID = 1L;
    private static final Log logger = LogFactoryUtil.getLog(ServiceParametersImpl.class);


    /**
     * Constructor for ServiceParametersImpl. Initializes a new instance of the
     * ServiceParametersImpl class.
     *
     * @AIGeneratedComment.
     */
    public ServiceParametersImpl()
    {
    }


    /**
     * Retrieves the default value of a service parameter.
     *
     * @return The default value of the service parameter.
     *
     * @AIGeneratedComment.
     */
    public String getDefaultValue()
    {
        try
        {
            if (this.getValueInputControl() == 9 || this.getValueInputControl() == 10)
            {
                EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
                return algo.decrypt(this.getValue());
            }
            return this.getValue();
        }
        catch (Exception e)
        {
            // _log.debug("Decryption Error"+e);
            return null;
        }
    }


    /**
     * Sets the default value for a service parameter.
     *
     * @param value_ The default value to set for the service parameter.
     *
     * @AIGeneratedComment.
     */
    public void setDefaultValue(String value_)
    {
        try
        {
            if (this.getValueInputControl() == 9 || this.getValueInputControl() == 10)
            {
                EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
                String encryptedValue = algo.encrypt(value_);
                if (encryptedValue != null && !encryptedValue.equals(algo.getAlgoConstantString()))
                {
                    this.setValue(encryptedValue);
                }
            }
            else
            {
                this.setValue(value_);
            }
        }
        catch (Exception e)
        {
            // _log.info("Error while setting the encrypted password"+e.getMessage());
        }
    }


    /**
     * Checks if the current service parameters are set as identifiers for an addon.
     *
     * @return True if the current service parameters are identifiers for an addon, false
     *         otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isIdentifierForAddon()
    {
        boolean isIdentifierForAddon = false;
        try
        {
            Services service = ServicesLocalServiceUtil.getServices((long) this.getServiceIndex());
            List<Services> servicesList = ServicesLocalServiceUtil.getServicesBySubscriptionType(service.getSubscriptionType());
            // if the subscription type is empty then it would return all the services
            // Holds a set of identifier parameters in the order they were inserted.
            // @AIGeneratedComment.
            // list with empty subscription type, which is logically incorrect
            Set<String> identifierParameterSet = new LinkedHashSet<>();
            for (Services service1 : servicesList)
            {
                identifierParameterSet
                        .addAll(ServiceParametersLocalServiceUtil.getSubscriptionIdentifierParameterNameSet((int) service1.getServiceIndex()));
            }
            isIdentifierForAddon = (identifierParameterSet.contains(this.getParameterName().toLowerCase()) && !this.isServiceIdentifier());
        }
        catch (PortalException | SystemException e)
        {
        }
        return isIdentifierForAddon;
    }


    /**
     * Determines if the service option at the specified index is an identifier for an
     * addon.
     *
     * @param serviceOptionIndex The index of the service option to check.
     * @return True if the service option at the given index is an identifier for an
     *         addon, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isIdentifierForAddon(int serviceOptionIndex)
    {
        logger.debug("Verifying whether the Identifier is For Addon service option with service Option Index: " + serviceOptionIndex);
        boolean isIdentifierForAddon = false;
        try
        {
            ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionIndex);
            if (serviceOption.getPurchaseOption() != 0)
            {
                logger.debug("Service option has a non-compulsory purchase option. Checking if it is a service identifier.");
                isIdentifierForAddon = this.isServiceIdentifier();
            }
            else
            {
                logger.debug("Service option has a compulsory with plan purchase option.");
            }
        }
        catch (PortalException e)
        {
            logger.warn("Failed to get the service option for the service option index " + serviceOptionIndex + ": " + e.getMessage());
        }
        return isIdentifierForAddon;
    }
}
