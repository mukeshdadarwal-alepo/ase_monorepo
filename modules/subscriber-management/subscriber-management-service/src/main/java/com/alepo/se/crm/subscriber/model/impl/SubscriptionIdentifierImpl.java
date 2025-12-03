package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * The SubscriptionIdentifierImpl class provides a concrete implementation of subscription
 * identifiers. It extends SubscriptionIdentifierBaseImpl to offer additional
 * functionality specific to identifying and managing subscription entities within the
 * system. This class typically interacts with subscription management and tracking
 * systems.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriptionIdentifierImpl extends SubscriptionIdentifierBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.subscriber.model.SubscriptionIdentifier} instead.
     */

    private static final Log logger = LogFactoryUtil.getLog(SubscriptionIdentifierImpl.class);
    private static final long serialVersionUID = 1L;


    /**
     * Constructs a new instance of SubscriptionIdentifierImpl. This constructor
     * initializes the instance with default values or configurations necessary for the
     * subscription identifier implementation.
     *
     * @AIGeneratedComment.
     */
    public SubscriptionIdentifierImpl()
    {
    }


    /**
     * Checks if an external action (activation/cancellation) is required based on the
     * action type. This method encapsulates the logic to determine whether a
     * subscription's state necessitates an external system intervention, such as
     * notifying third-party services or triggering external workflows.
     *
     * @param actionType The type of action to check, typically 'activation' or
     *            'cancellation'.
     * @return true if an external action is required for the given action type, false
     *         otherwise.
     * @throws PortalException if there is an issue with the portal's current state or
     *             configurations.
     * @throws SystemException if there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    private boolean isExternalActionRequired(String actionType) throws PortalException, SystemException
    {
        logger.debug("Checking if external " + actionType + " is required.");
        boolean isExternalActionRequired = false;
        String workflowConfigKey = "SubscriptionTagsFor" + actionType + "WorkFlow";
        String tagsForWorkflowConf = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "ExternalSystems", workflowConfigKey);
        if (StringUtils.isNotEmpty(tagsForWorkflowConf))
        {
            List<String> configuredTokenList = Arrays.asList(tagsForWorkflowConf.split(","));
            // Check if the subscription type is among the configured tokens
            if (configuredTokenList.contains(this.getSubscriptionType()))
            {
                isExternalActionRequired = true;
            }
        }
        return isExternalActionRequired;
    }


    /**
     * Determines if an external activation process is required for the subscription. This
     * method checks the subscription's current state and related business rules to decide
     * whether external systems need to be notified about the activation.
     *
     * @return true if external activation is required, false otherwise.
     * @throws PortalException if there is an issue with the portal's current state or
     *             configurations.
     * @throws SystemException if there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public boolean isExternalActivationRequired() throws PortalException, SystemException
    {
        return isExternalActionRequired("Activation");
    }


    /**
     * Determines if an external cancellation process is required for the subscription.
     * This method checks the subscription's current state and related business rules to
     * decide whether external systems need to be notified about the cancellation.
     *
     * @return true if external cancellation is required, false otherwise.
     * @throws PortalException if there is an issue with the portal's current state or
     *             configurations.
     * @throws SystemException if there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public boolean isExternalCancellationRequired() throws PortalException, SystemException
    {
        return isExternalActionRequired("Cancellation");
    }
}
