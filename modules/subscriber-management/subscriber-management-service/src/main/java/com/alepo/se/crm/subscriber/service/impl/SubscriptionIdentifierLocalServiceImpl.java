package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPDetailsLocalServiceUtil;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.SubscriptionIdentifierLocalServiceBaseImpl;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Implements the local service layer for managing SubscriptionIdentifier entities.
 *
 * This class provides the concrete implementation for the local service interface. It
 * allows clients to add, update, and retrieve subscription identifiers within the system.
 * Extends the base service implementation to utilize common persistence operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriptionIdentifier", service = AopService.class)
public class SubscriptionIdentifierLocalServiceImpl extends SubscriptionIdentifierLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalService</code>
     * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil</
     * code>.
     */

    private static final Log logger = LogFactoryUtil.getLog(SubscriptionIdentifierLocalServiceImpl.class);

    /**
     * Adds a new subscription identifier to the system.
     *
     * This method is responsible for persisting a new SubscriptionIdentifier object to
     * the data store. It ensures that all necessary validation and pre-persistence logic
     * is executed prior to saving.
     *
     * @param subscriptionIdentifier The SubscriptionIdentifier object to be added.
     * @return The SubscriptionIdentifier object that was added, with updated persistence
     *         information.
     *
     * @AIGeneratedComment.
     */
    public SubscriptionIdentifier addSubscriptionIdentifier(SubscriptionIdentifier subscriptionIdentifier)
    {
        // SBN-434: Add validation to prevent database constraint violation for NULL
        // identifierValue
        if (StringUtils.isEmpty(subscriptionIdentifier.getIdentifierValue()))
        {
            logger.warn("Cannot add SubscriptionIdentifier with null or empty identifierValue for identifierKey: "
                    + subscriptionIdentifier.getIdentifierKey() + ", subscriberIndex: " + subscriptionIdentifier.getSubscriberIndex());
            throw new IllegalArgumentException("IdentifierValue cannot be null or empty when creating SubscriptionIdentifier");
        }
        subscriptionIdentifier.setSubscriptionType(Optional.ofNullable(subscriptionIdentifier.getSubscriptionType())
                .filter(identifier -> !identifier.isBlank()).orElse(StringPool.SPACE));
        return subscriptionIdentifierPersistence.update(subscriptionIdentifier);
    }


    /**
     * Manages the lifecycle of a SubscriptionIdentifier entity for a given service. This
     * method is responsible for creating or updating the SubscriptionIdentifier based on
     * the provided service parameters and identifier value. It plays a crucial role in
     * ensuring that services transactions are correctly associated with their
     * identifiers.
     *
     * @param serviceParameter The parameters of the service that may affect the
     *            management of the identifier.
     * @param identifierValue The value of the identifier that needs to be managed.
     * @param servicesTransaction The services transaction that is associated with this
     *            identifier.
     * @return The SubscriptionIdentifier object that has been managed.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that necessitates a rollback of
     *             the transaction.
     *
     * @AIGeneratedComment.
     */
    public SubscriptionIdentifier manageSubscriptionIdentifierEntity(ServiceParameters serviceParameter, String identifierValue,
            ServicesTransactions servicesTransaction) throws PortalException, SystemException, AlepoRollBackException
    {
        return manageSubscriptionIdentifierEntity(serviceParameter, identifierValue, servicesTransaction, true);
    }


    public SubscriptionIdentifier manageSubscriptionIdentifierEntity(ServiceParameters addonParams, String identifierValue,
            SwitchProductConfigEOPDetails switchTransaction, boolean isDependentRequest)
            throws PortalException, SystemException, AlepoRollBackException
    {
        String identifierKey = addonParams.getParameterName();
        Services service = switchTransaction.fetchService();
        SubscriptionIdentifier subscriptionId = getSubscriberIdentifierByIDKeyAndType(switchTransaction.getUserIndex(), identifierKey,
                identifierValue, service.getSubscriptionType());
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        if (subscriptionId == null || addonParams.getServiceIdentifier())
        {
            if (switchTransaction.getSubscriptionIdentifierIndex() > 0)
            {
                subscriptionId = getSubscriptionIdentifier(switchTransaction.getSubscriptionIdentifierIndex());
                subscriptionId.setIdentifierKey(identifierKey);
                subscriptionId.setIdentifierValue(identifierValue);
                SubscriptionIdentifierLocalServiceUtil.updateSubscriptionIdentifier(subscriptionId);
                SwitchProductConfigEOPDetailsLocalServiceUtil.setParameterValueInColumn(subscriptionId.getIdentifierValue(),
                        addonParams.getStoreValueIn(), switchTransaction);
                if (isDependentRequest)
                {
                    updateDependantServicesTransaction(identifierKey, identifierValue, switchTransaction, addonParams,
                            subscriptionId.getSubscriptionIdentifierIndex());
                }
            }
            else if (switchTransaction.getSubscriptionIdentifierIndex() == 0 && subscriptionId != null
                    && (PipelineOperationsConstants.SWITCHPRODUCT.equalsIgnoreCase(ctx.getOperationCode())
                            || PipelineOperationsConstants.SWITCHPRODUCTENDOFPERIOD.equalsIgnoreCase(ctx.getOperationCode())
                            || PipelineOperationsConstants.SWITCHPRODUCTCONFIGEOP.equalsIgnoreCase(ctx.getOperationCode())
                            || ctx.containsKey("skipResettingIdentifier")))
            {
                switchTransaction.setSubscriptionIdentifierIndex(subscriptionId.getSubscriptionIdentifierIndex());
            }
            else
            {
                // SBN-434: Validate identifierValue before creating new
                // SubscriptionIdentifier
                // to prevent database constraint violation for NULL identifierValue
                if (StringUtils.isEmpty(identifierValue))
                {
                    logger.warn("Cannot create SubscriptionIdentifier with null or empty identifierValue for identifierKey: " + identifierKey
                            + ", subscriberIndex: " + switchTransaction.getUserIndex());
                    // Return null or throw exception based on business requirement
                    // For now, we'll skip creating the subscription identifier
                    return null;
                }
                subscriptionId = SubscriptionIdentifierLocalServiceUtil
                        .createSubscriptionIdentifier(CounterLocalServiceUtil.increment(SubscriptionIdentifier.class.getName()));
                subscriptionId.setSubscriberIndex(switchTransaction.getUserIndex());
                subscriptionId.setSubscriptionType(service.getSubscriptionType());
                subscriptionId.setIdentifierKey(identifierKey);
                subscriptionId.setIdentifierValue(identifierValue);
                SubscriptionIdentifierLocalServiceUtil.addSubscriptionIdentifier(subscriptionId);
                SwitchProductConfigEOPDetailsLocalServiceUtil.setParameterValueInColumn(subscriptionId.getIdentifierValue(),
                        addonParams.getStoreValueIn(), switchTransaction);
                switchTransaction.setSubscriptionIdentifierIndex(subscriptionId.getPrimaryKey());
            }
        }
        else
        {
            switchTransaction.setSubscriptionIdentifierIndex(subscriptionId.getSubscriptionIdentifierIndex());
        }
        return subscriptionId;
    }


    public SubscriptionIdentifier manageSubscriptionIdentifierForAddon(ServiceParameters addonParams, String requestedIdentifier,
            SwitchProductConfigEOPDetails productSwitch) throws PortalException, SystemException, AlepoRollBackException
    {
        if (!addonParams.isIdentifierForAddon())
        {
            return null;
        }
        SubscriptionIdentifier addonIdentifier = getAnySubscriberIdentifierIfNotPresentAndSubscriptionType(productSwitch.getUserIndex(),
                addonParams.getParameterName(), requestedIdentifier, productSwitch.fetchService().getSubscriptionType());
        if (addonIdentifier != null)
        {
            SwitchProductConfigEOPDetailsLocalServiceUtil.setParameterValueInColumn(addonIdentifier.getIdentifierValue(),
                    addonParams.getStoreValueIn(), productSwitch);
            productSwitch.setSubscriptionIdentifierIndex(addonIdentifier.getSubscriptionIdentifierIndex());
        }
        return addonIdentifier;
    }


    /**
     * Manages the lifecycle of a SubscriptionIdentifier entity, with additional
     * consideration for whether the request is dependent on another service. This method
     * may create or update subscription identifiers as needed.
     *
     * @param serviceParameter The service parameters that may influence the management
     *            process.
     * @param identifierValue The value of the identifier to be managed.
     * @param servicesTransaction The transaction associated with the service.
     * @param isDependentRequest A flag indicating whether the request is dependent on
     *            another service.
     * @return The managed SubscriptionIdentifier object.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public SubscriptionIdentifier manageSubscriptionIdentifierEntity(ServiceParameters serviceParameter, String identifierValue,
            ServicesTransactions servicesTransaction, boolean isDependentRequest) throws PortalException, SystemException, AlepoRollBackException
    {
        String identifierKey = serviceParameter.getParameterName();
        Services service = ServicesLocalServiceUtil.getServices((long) servicesTransaction.getServiceIndex());
        SubscriptionIdentifier subscriptionIdentifier = getSubscriberIdentifierByIDKeyAndType((long) servicesTransaction.getUserIndex(),
                identifierKey, identifierValue, service.getSubscriptionType());
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        if (subscriptionIdentifier == null || serviceParameter.getServiceIdentifier())
        {
            if (servicesTransaction.getSubscriptionIdentifierIndex() > 0)
            {
                subscriptionIdentifier = getSubscriptionIdentifier(servicesTransaction.getSubscriptionIdentifierIndex());
                subscriptionIdentifier.setIdentifierKey(identifierKey);
                subscriptionIdentifier.setIdentifierValue(identifierValue);
                SubscriptionIdentifierLocalServiceUtil.updateSubscriptionIdentifier(subscriptionIdentifier);
                ServicesTransactionsLocalServiceUtil.setParameterValueInColumn(subscriptionIdentifier.getIdentifierValue(),
                        serviceParameter.getStoreValueIn(), servicesTransaction);
                if (isDependentRequest)
                {
                    updateDependantServicesTransaction(identifierKey, identifierValue, servicesTransaction, serviceParameter,
                            subscriptionIdentifier.getSubscriptionIdentifierIndex());
                }
            } // if skipResettingIdentifier set existing subscriptionIdentifier as it is a
              // purchase request of same service and different service option
            else if (servicesTransaction.getSubscriptionIdentifierIndex() == 0 && subscriptionIdentifier != null
                    && ("SwitchProduct".equalsIgnoreCase(ctx.getOperationCode())
                            || PipelineOperationsConstants.SWITCHPRODUCTENDOFPERIOD.equalsIgnoreCase(ctx.getOperationCode())
                            || ctx.containsKey("skipResettingIdentifier")))
            {
                servicesTransaction.setSubscriptionIdentifierIndex(subscriptionIdentifier.getSubscriptionIdentifierIndex());
            }
            else
            {
                // SBN-434: Validate identifierValue before creating new
                // SubscriptionIdentifier
                // to prevent database constraint violation for NULL identifierValue
                if (StringUtils.isEmpty(identifierValue))
                {
                    logger.warn("Cannot create SubscriptionIdentifier with null or empty identifierValue for identifierKey: " + identifierKey
                            + ", subscriberIndex: " + servicesTransaction.getUserIndex());
                    // Return null or throw exception based on business requirement
                    // For now, we'll skip creating the subscription identifier
                    return null;
                }
                subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                        .createSubscriptionIdentifier(CounterLocalServiceUtil.increment(SubscriptionIdentifier.class.getName()));
                subscriptionIdentifier.setSubscriberIndex(servicesTransaction.getUserIndex());
                subscriptionIdentifier.setSubscriptionType(service.getSubscriptionType());
                subscriptionIdentifier.setIdentifierKey(identifierKey);
                subscriptionIdentifier.setIdentifierValue(identifierValue);
                SubscriptionIdentifierLocalServiceUtil.addSubscriptionIdentifier(subscriptionIdentifier);
                ServicesTransactionsLocalServiceUtil.setParameterValueInColumn(subscriptionIdentifier.getIdentifierValue(),
                        serviceParameter.getStoreValueIn(), servicesTransaction);
                servicesTransaction.setSubscriptionIdentifierIndex(subscriptionIdentifier.getPrimaryKey());
            }
        }
        else
        {
            servicesTransaction.setSubscriptionIdentifierIndex(subscriptionIdentifier.getSubscriptionIdentifierIndex());
        }
        return subscriptionIdentifier;
    }


    /**
     * Manages the subscription identifier for an add-on service, handling the creation or
     * update of a SubscriptionIdentifier based on the given service parameters,
     * identifier value, and services transaction. This method ensures the correct
     * association between add-ons and their corresponding subscription identifiers.
     *
     * @param serviceParameter The parameters defining the service.
     * @param identifierValue The value of the identifier to be managed.
     * @param servicesTransaction The transaction associated with the service.
     * @return The updated or newly created SubscriptionIdentifier object.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public SubscriptionIdentifier manageSubscriptionIdentifierForAddon(ServiceParameters serviceParameter, String identifierValue,
            ServicesTransactions servicesTransaction) throws PortalException, SystemException, AlepoRollBackException
    {
        SubscriptionIdentifier subscriptionIdentifier = null;
        if (serviceParameter.isIdentifierForAddon())
        {
            subscriptionIdentifier = getAnySubscriberIdentifierIfNotPresentAndSubscriptionType((long) servicesTransaction.getUserIndex(),
                    serviceParameter.getParameterName(), identifierValue, servicesTransaction.fetchService().getSubscriptionType());
            if (subscriptionIdentifier != null)
            {
                ServicesTransactionsLocalServiceUtil.setParameterValueInColumn(subscriptionIdentifier.getIdentifierValue(),
                        serviceParameter.getStoreValueIn(), servicesTransaction);
                servicesTransaction.setSubscriptionIdentifierIndex(subscriptionIdentifier.getSubscriptionIdentifierIndex());
            }
        }
        return subscriptionIdentifier;
    }


    /**
     * Updates dependent service transactions based on the provided identifier key and
     * value. This private method is used to ensure that all related service transactions
     * reflect changes made to a main transaction. It is a part of the transaction
     * consistency mechanism within the system.
     *
     * @param identifierKey The key associated with the identifier for the transaction.
     * @param identifierValue The value of the identifier.
     * @param mainTransaction The main ServicesTransactions object to be updated.
     * @param serviceParameter Additional parameters related to the service.
     * @param subscriptionIdentifierIndex The index of the subscription identifier
     *            associated with the transaction.
     *
     * @AIGeneratedComment.
     */
    private void updateDependantServicesTransaction(String identifierKey, String identifierValue, ServicesTransactions mainTransaction,
            ServiceParameters serviceParameter, long subscriptionIdentifierIndex)
    {
        try
        {
            List<ServicesTransactions> transactionList = ServicesTransactionsLocalServiceUtil
                    .getServiceTransactionsBySubscriptionIdentifierIndex(mainTransaction.getSubscriptionIdentifierIndex());
            for (ServicesTransactions servicesTransaction : transactionList)
            {
                if (mainTransaction.getServiceTransactionIndex() != servicesTransaction.getServiceTransactionIndex())
                {
                    servicesTransaction.setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
                    updateStoreInValueColumn(identifierValue, serviceParameter.getServiceTransactionColumn(), servicesTransaction);
                    ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTransaction);
                    logger.debug("Updated dependant services transactions");
                }
            }
        }
        catch (NoSuchServicesTransactionsException | SystemException | AlepoRollBackException e)
        {
            logger.warn("No ServicesTransactions exist for given SubscriptionIdentifierIndex" + mainTransaction.getSubscriptionIdentifierIndex());
        }
    }


    private void updateDependantServicesTransaction(String identifierKey, String newIdentifierValue, SwitchProductConfigEOPDetails primaryTransaction,
            ServiceParameters serviceParams, long newSubscriptionIdentifierIndex)
    {
        long primarySubscriptionId = primaryTransaction.getSubscriptionIdentifierIndex();
        long primaryTransactionId = primaryTransaction.getServiceTransactionIndex();
        try
        {
            List<SwitchProductConfigEOPDetails> dependantTransactions = SwitchProductConfigEOPDetailsLocalServiceUtil
                    .getBySubscriptionIdAndState(primarySubscriptionId, ServiceState.CANCELLED.getIntValue());
            for (SwitchProductConfigEOPDetails dependantTx : dependantTransactions)
            {
                if (dependantTx.getServiceTransactionIndex() != primaryTransactionId)
                {
                    updateSingleDependantTransaction(dependantTx, newSubscriptionIdentifierIndex, newIdentifierValue,
                            serviceParams.getServiceTransactionColumn());
                }
            }
        }
        catch (SystemException | AlepoRollBackException e)
        {
            logger.error("Error updating dependant services transactions for SubscriptionIdentifierIndex: " + primarySubscriptionId, e);
        }
    }


    private void updateSingleDependantTransaction(SwitchProductConfigEOPDetails dependantTx, long newSubscriptionId, String newIdentifierValue,
            String serviceTransactionColumn) throws SystemException, AlepoRollBackException
    {
        dependantTx.setSubscriptionIdentifierIndex(newSubscriptionId);
        updateStoreInValueColumn(newIdentifierValue, serviceTransactionColumn, dependantTx);
        SwitchProductConfigEOPDetailsLocalServiceUtil.updateSwitchProductConfigEOPDetails(dependantTx);
        logger.debug("Updated dependant services transaction: " + dependantTx.getServiceTransactionIndex());
    }


    private void updateStoreInValueColumn(String identifierValue, String serviceTransactionColumn, SwitchProductConfigEOPDetails switchTransaction)
            throws AlepoRollBackException, SystemException
    {
        SwitchProductConfigEOPDetailsLocalServiceUtil.storeParameterValue(identifierValue, serviceTransactionColumn, "SwitchProductConfigEOPDetails",
                switchTransaction);
    }


    /**
     * Updates the store with the given identifier value in the specified service
     * transaction column. This is a private method typically used internally to maintain
     * the consistency of transaction-related data.
     *
     * @param identifierValue The value to be updated in the store.
     * @param serviceTransactionColumn The column in which the value is to be updated.
     * @param servicesTransaction The ServicesTransactions object containing the
     *            transaction data.
     *
     * @AIGeneratedComment.
     */
    private void updateStoreInValueColumn(String identifierValue, String serviceTransactionColumn, ServicesTransactions servicesTransaction)
            throws AlepoRollBackException, SystemException
    {
        ServicesTransactionsLocalServiceUtil.storeParameterValue(identifierValue, serviceTransactionColumn, "ServicesTransactions",
                servicesTransaction);
    }


    /**
     * Retrieves a SubscriptionIdentifier object that matches the given subscriber index,
     * identifier key, identifier value, and subscription type. Throws an
     * AlepoRollBackException if the identifier cannot be found or if any other error
     * occurs during retrieval.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param identifierKey The key for the identifier.
     * @param identifierValue The value of the identifier.
     * @param subscriptionType The type of subscription associated with the identifier.
     * @return The matching SubscriptionIdentifier object.
     * @throws AlepoRollBackException If the identifier cannot be retrieved or if an error
     *             occurs.
     *
     * @AIGeneratedComment.
     */
    public SubscriptionIdentifier getSubscriberIdentifierByIDKeyAndType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType) throws AlepoRollBackException
    {
        SubscriptionIdentifier subscriptionIdentifier = null;
        try
        {
            logger.debug("Searching for subscriptionIdentifier with values - subscriberIndex :" + subscriberIndex + ", identifierKey:" + identifierKey
                    + ", identifierValue:" + identifierValue + " , subscriptionType:" + subscriptionType);
            subscriptionIdentifier = subscriptionIdentifierPersistence.findBySubscriberIdentifierAndSubscriptionType(subscriberIndex, identifierKey,
                    identifierValue, subscriptionType, CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchSubscriptionIdentifierException | SystemException e)
        {
            logger.debug("SubscriptionIdentifier not found with values - subscriberIndex :" + subscriberIndex + ", identifierKey:" + identifierKey
                    + ", identifierValue:" + identifierValue + " , subscriptionType:" + subscriptionType);
        }
        return subscriptionIdentifier;
    }


    /**
     * Attempts to retrieve any SubscriptionIdentifier based on the provided criteria. If
     * no identifier is present, it may perform additional operations to handle the
     * absence, potentially including the creation of a new identifier or triggering a
     * rollback exception.
     *
     * @param subscriberIndex The subscriber index to search for.
     * @param identifierKey The key for the identifier to retrieve.
     * @param identifierValue The value of the identifier to match.
     * @param subscriptionType The subscription type associated with the identifier.
     * @return A SubscriptionIdentifier if one is found or meets certain conditions;
     *         otherwise, an exception is thrown.
     * @throws AlepoRollBackException If the operation cannot be completed and a rollback
     *             is required.
     *
     * @AIGeneratedComment.
     */
    public SubscriptionIdentifier getAnySubscriberIdentifierIfNotPresentAndSubscriptionType(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType) throws AlepoRollBackException
    {
        SubscriptionIdentifier subscriptionIdentifier = null;
        if (StringUtils.isEmpty(identifierValue))
        {
            try
            {
                subscriptionIdentifier = getSubscriberIdentifierAndSubscriptionTypeWithDescOrder(subscriberIndex, identifierKey, identifierValue,
                        subscriptionType);
                logger.debug("Searching for subscriptionIdentifier with values - subscriberIndex :" + subscriberIndex + ", identifierKey:"
                        + identifierKey + ", identifierValue:" + identifierValue + " , subscriptionType:" + subscriptionType);
            }
            catch (NoSuchSubscriptionIdentifierException e)
            {
                logger.debug("SubscriptionIdentifier not found with values - subscriberIndex :" + subscriberIndex + ", identifierKey:" + identifierKey
                        + ", identifierValue:" + identifierValue + " , subscriptionType:" + subscriptionType);
                logger.debug("It will get the latest added record");
                List<SubscriptionIdentifier> subscriptionIdentifierList = getBySubscriberTypeAndIdentifierWithDescOrder(subscriberIndex,
                        identifierKey, subscriptionType);
                if (!subscriptionIdentifierList.isEmpty())
                {
                    subscriptionIdentifier = subscriptionIdentifierList.get(0);
                }
            }
        }
        else
        {
            try
            {
                subscriptionIdentifier = subscriptionIdentifierPersistence.findBySubscriberIdentifierAndSubscriptionType(subscriberIndex,
                        identifierKey, identifierValue, subscriptionType, CompanyThreadLocal.getCompanyId());
            }
            catch (NoSuchSubscriptionIdentifierException | SystemException e)
            {
                logger.debug("NoSuchSubscriptionIdentifierException, It will get the latest added record. It will be without subscriptionIdentifier");
            }
        }
        return subscriptionIdentifier;
    }


    /**
     * Retrieves a list of SubscriptionIdentifier objects for a given subscriber type and
     * identifier, sorted in descending order. This method is useful when the most
     * recently created identifiers are to be fetched first.
     *
     * @param subscriberIndex The index of the subscriber to filter by.
     * @param identifierKey The key associated with the subscriber's identifier.
     * @param subscriptionType The type of subscription to filter the results.
     * @return A list of SubscriptionIdentifier objects sorted in descending order.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<SubscriptionIdentifier> getBySubscriberTypeAndIdentifierWithDescOrder(long subscriberIndex, String identifierKey,
            String subscriptionType)
    {
        List<SubscriptionIdentifier> list = new ArrayList<>();
        try
        {
            DynamicQuery dynamicQuery = SubscriptionIdentifierLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex))
                    .add(PropertyFactoryUtil.forName("identifierKey").eq(identifierKey))
                    .add(PropertyFactoryUtil.forName("subscriptionType").eq(subscriptionType))
                    .addOrder(OrderFactoryUtil.desc("subscriptionIdentifierIndex"));
            list = (List) SubscriptionIdentifierLocalServiceUtil.dynamicQuery(dynamicQuery);
            if (list.isEmpty())
            {
                list = SubscriptionIdentifierLocalServiceUtil.getBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType);
            }
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination! subscriberIndex:" + subscriberIndex + " , identifierKey:" + identifierKey
                    + ", subscriptionType : " + subscriptionType);
        }
        return list;
    }


    /**
     * Fetches a single SubscriptionIdentifier object based on the provided subscriber
     * index, identifier key, identifier value, and subscription type, with results
     * ordered in descending order. If no matching SubscriptionIdentifier is found, a
     * NoSuchSubscriptionIdentifierException is thrown.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param identifierKey The key used for the identifier.
     * @param identifierValue The value of the identifier.
     * @param subscriptionType The type of the subscription.
     * @return The SubscriptionIdentifier object that matches the provided criteria.
     * @throws NoSuchSubscriptionIdentifierException If no SubscriptionIdentifier is
     *             found.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public SubscriptionIdentifier getSubscriberIdentifierAndSubscriptionTypeWithDescOrder(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType) throws NoSuchSubscriptionIdentifierException
    {
        List<SubscriptionIdentifier> list = new ArrayList<>();
        try
        {
            DynamicQuery dynamicQuery = SubscriptionIdentifierLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex))
                    .add(PropertyFactoryUtil.forName("identifierKey").eq(identifierKey))
                    .add(PropertyFactoryUtil.forName("identifierValue").eq(identifierValue))
                    .add(PropertyFactoryUtil.forName("subscriptionType").eq(subscriptionType))
                    .addOrder(OrderFactoryUtil.desc("subscriptionIdentifierIndex"));
            list = (List) SubscriptionIdentifierLocalServiceUtil.dynamicQuery(dynamicQuery);
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination! subscriberIndex:" + subscriberIndex + " , identifierKey:" + identifierKey
                    + ", subscriptionType : " + subscriptionType);
            throw new NoSuchSubscriptionIdentifierException(" No records found with given combination! subscriberIndex:" + subscriberIndex
                    + " , identifierKey:" + identifierKey + ", subscriptionType : " + subscriptionType);
        }
        if (list.isEmpty())
        {
            throw new NoSuchSubscriptionIdentifierException(" No records found with given combination! subscriberIndex:" + subscriberIndex
                    + " , identifierKey:" + identifierKey + ", subscriptionType : " + subscriptionType);
        }
        return list.get(0);
    }


    /**
     * Retrieves a list of SubscriptionIdentifier objects filtered by subscriber type and
     * identifier. It uses the subscriber index to narrow down the search scope and the
     * identifier key and subscription type to further filter the results. Useful for
     * obtaining all identifiers associated with a particular subscriber type and key.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param identifierKey The key that identifies the subscriber.
     * @param subscriptionType The type of subscription to filter by.
     * @return A list of SubscriptionIdentifier objects that match the given criteria.
     *
     * @AIGeneratedComment.
     */
    public List<SubscriptionIdentifier> getBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType)
    {
        List<SubscriptionIdentifier> list = new ArrayList<>();
        try
        {
            list = subscriptionIdentifierPersistence.findBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination!");
        }
        return list;
    }


    /**
     * Fetches a single SubscriptionIdentifier for a subscriber based on both an
     * identifier key and value. This method is particularly useful when a unique
     * identifier is required for a subscriber, and ensures that the correct identifier is
     * retrieved based on the specified criteria.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param identifierKey The key part of the identifier to search for.
     * @param identifierValue The value part of the identifier to search for.
     * @return The SubscriptionIdentifier that matches the key and value, or null if there
     *         is no match.
     *
     * @AIGeneratedComment.
     */
    public SubscriptionIdentifier getBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue)
    {
        try
        {
            return subscriptionIdentifierPersistence.findBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchSubscriptionIdentifierException | SystemException e)
        {
            logger.warn(" No records found with given combination!");
            return null;
        }
    }


    /**
     * Obtains a list of SubscriptionIdentifier objects for a subscriber based on a
     * specific identifier key. This method filters subscription identifiers by key for a
     * given subscriber, which can be useful in scenarios where identifiers need to be
     * segregated or processed based on their types or categories.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param identifierKey The identifier key to filter the subscription identifiers.
     * @return A list of SubscriptionIdentifier objects that match the specified key for
     *         the subscriber.
     *
     * @AIGeneratedComment.
     */
    public List<SubscriptionIdentifier> getBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey)
    {
        try
        {
            return subscriptionIdentifierPersistence.findBySubscriberAndIdentifierKey(subscriberIndex, identifierKey,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination!");
            return Collections.emptyList();
        }
    }


    /**
     * Retrieves a specific SubscriptionIdentifier based on a combination of identifier
     * key and value. This method locates a subscription identifier that matches both the
     * provided key and value, ensuring a precise match for operations that require a high
     * level of specificity.
     *
     * @param identifierKey The key part of the identifier to match.
     * @param identifierValue The value part of the identifier to match.
     * @return The matching SubscriptionIdentifier object, or null if no match is found.
     *
     * @AIGeneratedComment.
     */
    public SubscriptionIdentifier getSubscriptionIdentifierByIdentifierKeyAndValue(String identifierKey, String identifierValue)
    {
        try
        {
            return subscriptionIdentifierPersistence.findByIdentifierKeyAndValue(identifierKey, identifierValue, CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchSubscriptionIdentifierException | SystemException e)
        {
            logger.warn(" No records found with given combination!");
            return null;
        }
    }


    /**
     * Retrieves a list of SubscriptionIdentifier objects associated with a given
     * subscriber index. This method is used to fetch all subscription identifiers linked
     * to a specific subscriber, which can then be used for various business logic
     * operations.
     *
     * @param subscriberIndex The index identifying the subscriber.
     * @return A list of SubscriptionIdentifier objects associated with the subscriber
     *         index.
     *
     * @AIGeneratedComment.
     */
    public List<SubscriptionIdentifier> getBySubscriberIndex(long subscriberIndex)
    {
        List<SubscriptionIdentifier> list = new ArrayList<>();
        try
        {
            list = subscriptionIdentifierPersistence.findBySubscriberIndex(subscriberIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination!");
        }
        return list;
    }


    /**
     * Compiles a map of subscription types to their ordered list of
     * SubscriptionIdentifier objects for a subscriber. This method is used to organize
     * subscription identifiers by their types and order them in a predefined manner,
     * facilitating easy access and management of these identifiers.
     *
     * @param subscriberIndex The index of the subscriber for whom the map is to be
     *            constructed.
     * @return A map with subscription type strings as keys and lists of
     *         SubscriptionIdentifier objects as values.
     *
     * @AIGeneratedComment.
     */
    public Map<String, List<SubscriptionIdentifier>> getOrderedSubscriptionTypeIdentifierMap(long subscriberIndex)
    {
        Map<String, List<SubscriptionIdentifier>> identifierMap = new HashMap<>();
        try
        {
            DynamicQuery dynamicQuery = SubscriptionIdentifierLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).addOrder(OrderFactoryUtil.asc("subscriptionType"))
                    .addOrder(OrderFactoryUtil.asc("identifierKey"));
            List<Object> subscriptionIdentifierList = SubscriptionIdentifierLocalServiceUtil.dynamicQuery(dynamicQuery);
            logger.info("subscriptionIdentifierList size " + subscriptionIdentifierList.size());
            String oldSubscriptionType = StringPool.BLANK;
            List<SubscriptionIdentifier> subList = new ArrayList<SubscriptionIdentifier>();
            for (Object object : subscriptionIdentifierList)
            {
                SubscriptionIdentifier subscriptionIdentifier = (SubscriptionIdentifier) object;
                String newSubscriptionType = subscriptionIdentifier.getSubscriptionType();
                if (!oldSubscriptionType.equalsIgnoreCase(newSubscriptionType))
                {
                    if (!subList.isEmpty())
                    {
                        identifierMap.put(oldSubscriptionType, subList);
                    }
                    subList = new ArrayList<SubscriptionIdentifier>();
                }
                subList.add(subscriptionIdentifier);
                oldSubscriptionType = newSubscriptionType;
            }
            if (!subList.isEmpty())
            {
                identifierMap.put(oldSubscriptionType, subList);
            }
            logger.info("identifierMap size : " + identifierMap.size());
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination!");
        }
        return identifierMap;
    }


    /**
     * Retrieves a map of unique subscription identifiers and their corresponding index
     * values for a subscriber. This method is useful for operations that require a
     * reverse lookup from identifier value to its index, and can be used in various data
     * processing scenarios.
     *
     * @param subscriberIndex The index of the subscriber for whom the identifier
     *            index-value map is to be fetched.
     * @return A map where keys are subscription identifier indices and values are the
     *         identifier values.
     * @throws PortalException If a portal-related exception occurs during the operation.
     * @throws SystemException If a system-level exception occurs during the operation.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, String> fetchUnqiueSubscriptionIdentifierIndexValueMap(long subscriberIndex) throws PortalException, SystemException
    {
        Map<Long, String> subscriptionIdentifierMap = new LinkedHashMap<>();
        List<SubscriptionIdentifier> subscriptionIdentifierList = getBySubscriberIndex(subscriberIndex);
        for (SubscriptionIdentifier subscriptionIdentifier : subscriptionIdentifierList)
        {
            subscriptionIdentifierMap.put(subscriptionIdentifier.getSubscriptionIdentifierIndex(), subscriptionIdentifier.getIdentifierValue());
        }
        return subscriptionIdentifierMap;
    }


    /**
     * Fetches a map of unique subscription identifiers and their corresponding values for
     * a specific subscriber. This method constructs a key-value mapping of subscription
     * identifiers, which can be used for various lookup and validation purposes.
     *
     * @param subscriberIndex The index of the subscriber for whom the identifier map is
     *            to be fetched.
     * @return A map where keys are subscription identifier keys and values are their
     *         corresponding values.
     * @throws PortalException If a portal-related exception occurs during the operation.
     * @throws SystemException If a system-level exception occurs during the operation.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> fetchUnqiueSubscriptionIdentifierKeyValueMap(long subscriberIndex) throws PortalException, SystemException
    {
        Map<String, String> subscriptionIdentifierMap = new LinkedHashMap<>();
        List<SubscriptionIdentifier> subscriptionIdentifierList = getBySubscriberIndex(subscriberIndex);
        for (SubscriptionIdentifier subscriptionIdentifier : subscriptionIdentifierList)
        {
            subscriptionIdentifierMap.put(subscriptionIdentifier.getIdentifierValue() + "-" + subscriptionIdentifier.getIdentifierKey().toLowerCase(),
                    subscriptionIdentifier.getIdentifierValue());
        }
        return subscriptionIdentifierMap;
    }


    /**
     * Resets the subscription identifier associated with a given service transaction.
     * This method is typically used to clear or reinitialize the subscription identifier
     * in cases such as transaction rollback or cleanup operations.
     *
     * @param servicesTransaction The service transaction whose subscription identifier
     *            needs to be reset.
     *
     * @AIGeneratedComment.
     */
    public void resetSubscriptionIdentifier(ServicesTransactions servicesTransaction)
    {
        if (servicesTransaction.getSubscriptionIdentifierIndex() > 0)
        {
            try
            {
                deleteSubscriptionIdentifier(servicesTransaction.getSubscriptionIdentifierIndex());
            }
            catch (PortalException | SystemException e)
            {
                logger.info("Subscription identifier is already deleted, skipping.");
            }
        }
    }


    /**
     * Obtains a unique subscription identifier for a given service request. This method
     * is used to fetch a subscription identifier that is linked to a particular user and
     * service request of a specified subscription type.
     *
     * @param userIndex The index of the user associated with the service request.
     * @param serviceRequest The service request for which the subscription identifier is
     *            required.
     * @param subscriptionType The type of subscription associated with the service
     *            request.
     * @return The subscription identifier as a long value.
     *
     * @AIGeneratedComment.
     */
    public long getServiceRequestSubscriptionIdentifier(long userIndex, ServiceRequest serviceRequest, String subscriptionType)
    {
        Map<String, String> parameters = serviceRequest.getInputDataParameters();
        Iterator<Entry<String, String>> iterator = parameters.entrySet().iterator();
        while (iterator.hasNext())
        {
            Entry<String, String> paramenters = iterator.next();
            try
            {
                SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                        .getSubscriberIdentifierByIDKeyAndType(userIndex, paramenters.getKey(), paramenters.getValue(), subscriptionType);
                if (subscriptionIdentifier != null)
                {
                    return subscriptionIdentifier.getSubscriptionIdentifierIndex();
                }
            }
            catch (Exception e)
            {
                logger.info(e.getMessage());
            }
        }
        return 0l;
    }


    /**
     * Retrieves a SubscriptionIdentifier object based on the provided identifier value.
     * This method searches through the available subscription identifiers and returns the
     * one that matches the given identifier value.
     *
     * @param IdentifierValue The value of the identifier to search for.
     * @return The SubscriptionIdentifier object that corresponds to the provided value,
     *         or null if no matching identifier is found.
     *
     * @AIGeneratedComment.
     */
    public SubscriptionIdentifier getSubscriptionIdentifierByIdentifierValue(String IdentifierValue)
    {
        try
        {
            return subscriptionIdentifierPersistence.findByIdentifierValue(IdentifierValue, CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchSubscriptionIdentifierException | SystemException e)
        {
            logger.warn(e.getMessage());
            return null;
        }
    }
}
