package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.enums.InventoryState;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ServiceOptionType;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Date;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * Implements the core functionalities for service transactions within the system.
 *
 * This class provides concrete implementations for the service transaction operations
 * defined in the ServicesTransactionsBaseImpl class. It includes methods to fetch and
 * manipulate service transaction data, and to interact with related entities such as
 * subscribers and service options.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ServicesTransactionsImpl extends ServicesTransactionsBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.subscriber.model.ServicesTransactions} instead.
     */

    /**
     * Retrieves the subscriber associated with the service transaction. This method
     * attempts to fetch the subscriber entity related to the current service transaction.
     * It may throw exceptions if there are issues retrieving the subscriber.
     *
     * @return The Subscriber object associated with the transaction.
     * @throws PortalException if a portal-specific error occurs during the operation.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public Subscriber fetchSubscriber() throws PortalException, SystemException
    {
        return SubscriberLocalServiceUtil.getSubscriber(getUserIndex());
    }


    /**
     * Retrieves the type of service transaction from the system. This method fetches the
     * service option type that is associated with the current transaction, and may throw
     * an exception if the service option does not exist.
     *
     * @return The ServiceOptionType associated with the transaction.
     * @throws NoSuchServiceOptionsException if the service option type cannot be found.
     * @throws SystemException if a system-level error occurs during the operation.
     * @throws PortalException if a portal-specific error occurs.
     *
     * @AIGeneratedComment.
     */
    public ServiceOptionType fetchServiceTransactionType() throws NoSuchServiceOptionsException, SystemException, PortalException
    {
        return fetchServiceOption().getServiceOptionType();
    }


    /**
     * Checks if the service transaction is currently active. This method determines the
     * active status by checking relevant flags and conditions in the system.
     *
     * @return true if the service transaction is active, false otherwise.
     * @throws SystemException if a system-level error occurs during the operation.
     * @throws PortalException if a portal-specific error occurs.
     *
     * @AIGeneratedComment.
     */
    public boolean isActive() throws SystemException, PortalException
    {
        if ((fetchServiceOption().isPerpetual() || getEndDate().after(new Date())) && getState() == 0)
        {
            return true;
        }
        return false;
    }


    /**
     * Checks if the current service transaction includes inventory parameters. This
     * method determines whether there are parameters related to inventory management that
     * need to be considered during processing of the service transaction.
     *
     * @return true if inventory parameters are present; false otherwise.
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public boolean hasInventoryParameter() throws PortalException, SystemException
    {
        ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(Long.valueOf(getServiceOptionIndex()));
        Map<String, ServiceParameters> allServiceParameter = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
        for (Map.Entry<String, ServiceParameters> param : allServiceParameter.entrySet())
        {
            if (param.getValue().getInventoryTypeIndex() != 0)
            {
                return true;
            }
        }
        return false;
    }


    /**
     * Creates a deep copy of the current ServicesTransactions instance. This method is
     * used to duplicate the current instance with all its properties, ensuring that
     * changes to the clone do not affect the original instance. This is particularly
     * useful in scenarios where an immutable snapshot of the current state is needed.
     *
     * @return A new ServicesTransactions instance that is a deep clone of the current
     *         one.
     *
     * @AIGeneratedComment.
     */
    public ServicesTransactions deepClone()
    {
        ServicesTransactions transaction;
        try
        {
            transaction = (ServicesTransactions) org.apache.commons.beanutils.BeanUtils.cloneBean(this);
            return transaction;
        }
        catch (Exception e)
        {
            return null;
        }
    }


    /**
     * Fetches the current service options for a particular service. Service options may
     * include various settings and preferences that affect how the service is delivered
     * and billed. This method is used to retrieve those settings for further processing
     * or display.
     *
     * @return An instance of ServiceOptions containing the current settings for the
     *         service.
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public ServiceOptions fetchServiceOption() throws PortalException, SystemException
    {
        return ServiceOptionsLocalServiceUtil.getServiceOptions((long) getServiceOptionIndex());
    }


    /**
     * Retrieves the service details associated with the current context. This method
     * accesses the underlying service management system to obtain all relevant details
     * about the service, such as service type, configuration, and status.
     *
     * @return An instance of Services containing the service details.
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public Services fetchService() throws PortalException, SystemException
    {
        return ServicesLocalServiceUtil.getServices((long) getServiceIndex());
    }


    /**
     * Updates the tokens associated with a service based on the given service options.
     * This method is responsible for recalculating and persisting token values that may
     * affect user billing or service access, triggered by changes in service options.
     *
     * @param serviceOption The new service options to be considered for token updates.
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void updateTokens(ServiceOptions serviceOption) throws PortalException, SystemException, AlepoRollBackException
    {
        StringBuilder serviceTokens = new StringBuilder();
        serviceTokens.append(serviceOption.getProvidesTokens());
        if (StringUtils.isNotBlank(serviceOption.getProvidesTokens()) && StringUtils.isNotBlank(serviceOption.fetchCreditLimitToken()))
        {
            serviceTokens.append(StringPool.COMMA);
        }
        serviceTokens.append(serviceOption.fetchCreditLimitToken());
        setServiceTokens(serviceTokens.toString());
        evaluateRatingTokens(serviceOption);
    }


    /**
     * Evaluates and updates the rating tokens based on the provided service options. This
     * private method is used internally to process and apply rating logic to tokens when
     * service options change, ensuring that billing and rating systems have the correct
     * information.
     *
     * @param serviceOption The service options that may affect rating tokens.
     * @throws SystemException If there is a system-level error during processing.
     * @throws PortalException If there is an issue with the portal environment.
     * @throws AlepoRollBackException If there is an error that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    private void evaluateRatingTokens(ServiceOptions serviceOption) throws SystemException, PortalException, AlepoRollBackException
    {
        Services service = serviceOption.fetchService();
        String ratingTokens = serviceOption.calculateRatingTokens();
        if (service.getServiceType() == 3)
        {
            String priorityTokens = ServiceOptionsLocalServiceUtil.getPriorityTokensJSON(getEndDate(), serviceOption);
            setPriorityTokens(priorityTokens);
        }
        else
        {
            setRatingTokens(ratingTokens);
        }
    }


    /**
     * Resets the tokens associated with the current context to their default state. This
     * method is typically called to clear any cached or stored tokens during a session or
     * after certain transactions, ensuring that subsequent operations use fresh tokens.
     *
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    // TODO: accept service option or check from where this method is getting called
    public void reSetTokens() throws PortalException, SystemException, AlepoRollBackException
    {
        setServiceTokens("");
        setRatingTokens(" ");
        setPriorityTokens("");
        updateTokens(fetchServiceOption());
    }


    /**
     * Fetches the current state of the service transaction. This method is used to
     * determine the status of a transaction associated with a service, which could be in
     * various states such as 'active', 'suspended', or 'terminated'.
     *
     * @return An enum of type ServiceState representing the current state of the service
     *         transaction.
     *
     * @AIGeneratedComment.
     */
    public ServiceState fetchServiceTransactionState()
    {
        return ServiceState.valueOf(getState());
    }


    /**
     * Obtains the unique identifier for the current subscription. The
     * SubscriptionIdentifier object encapsulates the necessary details to uniquely
     * identify a subscription within the system.
     *
     * @return An instance of SubscriptionIdentifier representing the unique ID of the
     *         subscription.
     *
     * @AIGeneratedComment.
     */
    public SubscriptionIdentifier fetchSubscriptionIdentifier()
    {
        SubscriptionIdentifier subscriptionIdentifier = null;
        try
        {
            subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil.getSubscriptionIdentifier(this.getSubscriptionIdentifierIndex());
        }
        catch (PortalException | SystemException e)
        {
            subscriptionIdentifier = null;
        }
        return subscriptionIdentifier;
    }


    /**
     * Retrieves the type of subscription associated with the current context. This method
     * queries the underlying data store to determine the subscription type, which may
     * include values like 'prepaid' or 'postpaid'.
     *
     * @return The subscription type as a String.
     *
     * @AIGeneratedComment.
     */
    public String fetchSubscriptionType()
    {
        try
        {
            return this.fetchService().getSubscriptionType();
        }
        catch (PortalException | SystemException e)
        {
            return "";
        }
    }


    public boolean isEsimService()
    {
        Map<String, ServiceParameters> serviceParametersMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(getServiceIndex(),
                getServiceOptionIndex());
        if (serviceParametersMap != null && serviceParametersMap.containsKey(StringPoolExt.ESIM))
        {
            ServiceParameters eSimParameter = serviceParametersMap.get(StringPoolExt.ESIM);
            return Boolean.parseBoolean(eSimParameter.getValue());
        }
        return false;
    }


    public boolean isAllowEsimServiceCancellation(boolean forceCancellationOfEsimService, String iccidValue)
    {
        boolean isAllowCancel = true;
        if (!forceCancellationOfEsimService)
        {
            if (StringUtils.isNotEmpty(iccidValue))
            {
                InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(iccidValue);
                int esimStatus = inventoryRepository.getEsimStatus();
                if (esimStatus == InventoryState.INSTALLED.getIntValue() || esimStatus == InventoryState.DOWNLOADED.getIntValue())
                {
                    isAllowCancel = false;
                }
            }
            else
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_ICCID_NOT_FOUND);
            }
        }
        return isAllowCancel;
    }


    public String getICCID()
    {
        Map<String, ServiceParameters> serviceParametersMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(getServiceIndex(),
                getServiceOptionIndex());
        if (serviceParametersMap != null && serviceParametersMap.containsKey(StringPoolExt.ICCID))
        {
            ServiceParameters iccidParameter = serviceParametersMap.get(StringPoolExt.ICCID);
            String iccidValue = UIHelper.invokeMethod(this, iccidParameter.getServiceTransactionColumn());
            return iccidValue;
        }
        return StringPool.BLANK;
    }
}
