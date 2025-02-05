package com.alepo.se.crm.provisioning.advice;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ParameterMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.producer.ProvisioningCommandProducer;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.ProvisioningConstants;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;


/**
 * Utility class for handling provisioning advice logic.
 *
 * This class provides static methods and constants to support the provisioning process.
 * It includes functionality for validating provisioning parameters, executing
 * provisioning commands, and managing the provisioning advice workflow.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProvisioningAdviceUtil
{

    static Log logger = LogFactoryUtil.getLog(ProvisioningAdviceUtil.class);
    /**
     * A set of keys representing the parameters required for provisioning. This static
     * set is utilized to quickly identify and validate the necessary parameters for
     * provisioning operations. It includes keys such as MSISDN, IMSI, etc., which are
     * commonly used in telecom provisioning systems.
     *
     * @AIGeneratedComment.
     */
    private static Set<String> PROVISIONING_PARAMETERS_KEY_SET = new HashSet<>(Arrays.asList("MSISDN", "IMSI", "SIP_URI", "USER_NAI", "PACKAGENAME"));


    /**
     * Checks the provisioning requirements for an update operation on a subscriber. This
     * method is responsible for ensuring that the update operation adheres to the
     * provisioning rules. It compares the existing subscriber data with the new data and
     * determines if provisioning is necessary.
     *
     * @param subscriber The subscriber being updated.
     * @param detailedCompareResult A map containing the detailed comparison of the
     *            subscriber's existing and new data.
     * @throws AlepoCustomException If the provisioning check fails or if the update is
     *             not permissible.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("rawtypes")
    public static void checkProvisioningForUpdateOperation(Subscriber subscriber, Map detailedCompareResult) throws AlepoCustomException
    {
        try
        {
            if (skipCheckForOperation())
            {
                return;
            }
            // It will better to pass provisioningTargetsList from here, instead of
            // getting the list in the for.
            List<ProvisioningTargets> provisioningTargetsList = ProvisioningTargetsLocalServiceUtil.getActiveProvisioningTargets();
            //
            List<ServicesTransactions> activeAndExpiredServiceTransactions = ServicesTransactionsLocalServiceUtil
                    .getActiveAndExpiredServiceTransactions(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
            //
            for (ProvisioningTargets provisioningTargets : provisioningTargetsList)
            {
                for (ServicesTransactions servicesTransactions : activeAndExpiredServiceTransactions)
                {
                    Map<String, Object> entityMap = new LinkedHashMap<String, Object>();
                    entityMap.put(ServicesTransactions.class.getSimpleName(), servicesTransactions);
                    List<ServiceParameters> serviceParametersList = ServiceParametersLocalServiceUtil
                            .getAllParameters(servicesTransactions.getServiceIndex(), servicesTransactions.getServiceOptionIndex()).stream()
                            .filter(parameter -> {
                                return parameter.getValidation().contains("required")
                                        || (StringUtils.isNotEmpty(parameter.getStoreValueIn())
                                                && detailedCompareResult.containsKey(parameter.getStoreValueIn().toUpperCase()))
                                        || (StringUtils.isNotBlank(parameter.getParameterName())
                                                && PROVISIONING_PARAMETERS_KEY_SET.contains(parameter.getParameterName()));
                            }).collect(Collectors.toList());
                    //
                    ProvisioningAdviceUtil.commonHelper(provisioningTargets, servicesTransactions, ProvisioningConstants.SERVICESONUPDATECOMMAND,
                            entityMap, serviceParametersList);
                }
            }
        }
        catch (SystemException | PortalException | ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException
                | InvocationTargetException e)
        {
            logger.warn("FAiled to process provisioning request for update subscriber!");
        }
    }


    /**
     * Determines whether to skip checks for a given operation. This method encapsulates
     * the logic to decide if certain checks should be bypassed based on the current
     * operation context. It is useful for optimizing performance and avoiding unnecessary
     * validations under specific conditions.
     *
     * @return true if checks should be skipped, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private static boolean skipCheckForOperation()
    {
        String operationCode = "";
        // Converted operation names to lower case for case-insensitive comparison.
        String[] skipOperationList = {PipelineOperationsConstants.ADDSUBSCRIBER.toLowerCase(),
                PipelineOperationsConstants.ADDSUBSCRIBERMIGRATION.toLowerCase(), PipelineOperationsConstants.PURCHASESERVICE.toLowerCase(),
                PipelineOperationsConstants.LOGINWSC.toLowerCase()};
        if (DelegateHandlerThreadLocal.getThreadObect() != null && DelegateHandlerThreadLocal.getThreadObect().getContext() != null
                && DelegateHandlerThreadLocal.getThreadObect().getContext().getOperationCode() != null)
        {
            operationCode = DelegateHandlerThreadLocal.getThreadObect().getContext().getOperationCode();
        }
        return Arrays.asList(skipOperationList).contains(operationCode.toLowerCase());
    }


    /**
     * Assists with common service-related provisioning tasks. This method consolidates
     * various operations such as validating provisioning targets, preparing service
     * transactions, and executing provisioning commands. It is a central point for
     * handling exceptions and ensuring the integrity of the provisioning process.
     *
     * @param provisioningTargets The targets for provisioning.
     * @param servicesTransactions The service transactions to be provisioned.
     * @param provisioningCommand The command to be executed for provisioning.
     * @param entityMap A map containing entities related to the provisioning.
     * @throws SystemException If a system-level error occurs during provisioning.
     * @throws PortalException If there is an issue with the portal during provisioning.
     * @throws AlepoCustomException If a custom exception specific to Alepo systems is
     *             encountered.
     *
     * @AIGeneratedComment.
     */
    public static void commonServiceHelper(ProvisioningTargets provisioningTargets, ServicesTransactions servicesTransactions,
            String provisioningCommand, Map<String, Object> entityMap) throws SystemException, PortalException, AlepoCustomException
    {
        List<ServiceParameters> serviceParametersList = ServiceParametersLocalServiceUtil.getAllParameters(servicesTransactions.getServiceIndex(),
                servicesTransactions.getServiceOptionIndex());
        commonHelper(provisioningTargets, servicesTransactions, provisioningCommand, entityMap, serviceParametersList);
    }


    /**
     * Provides common utility functionality for provisioning operations. This method acts
     * as a helper to aggregate the necessary data and perform common tasks required
     * across different provisioning operations, such as setting parameters and preparing
     * the transaction.
     *
     * @param provisioningTargets The targets for provisioning.
     * @param servicesTransactions The service transactions to be provisioned.
     * @param provisioningCommand The command to be executed for provisioning.
     * @param entityMap A map containing entities related to the provisioning.
     * @param serviceParametersList A list of service parameters to be used.
     *
     * @AIGeneratedComment.
     */
    public static void commonHelper(ProvisioningTargets provisioningTargets, ServicesTransactions servicesTransactions, String provisioningCommand,
            Map<String, Object> entityMap, List<ServiceParameters> serviceParametersList)
            throws SystemException, PortalException, AlepoCustomException
    {
        populateSubscriberData(entityMap);
        // Checking if provisioning is indeed needed , if no parameters are mapped for a
        // particular provisioning target , then provisioning will be skipped.
        List<ServiceParameters> filteredServiceParameters = serviceParametersList.stream().filter(serviceParameter -> {
            boolean performProvisioning = false;
            try
            {
                long count = ParameterMappingLocalServiceUtil
                        .getParameterMappingByProvisioningTargetAndServiceParameter(provisioningTargets.getProvisioningTargetIndex(),
                                serviceParameter.getServiceParameterIndex())
                        .stream().count();
                if (count > 0)
                {
                    performProvisioning = true;
                }
            }
            catch (SystemException e)
            {
                logger.warn("failed to fetch parameter mapping" + e.getMessage());
            }
            return performProvisioning;
        }).collect(Collectors.toList());
        //
        logger.info(
                "filteredServiceParameters : " + filteredServiceParameters + " filteredServiceParameters count :" + filteredServiceParameters.size());
        if (filteredServiceParameters.size() <= 0)
        {
            return;
        }
        //
        MDCHelper.put("instanceId", Subsystem.INSTANCE_ID + StringPool.DASH + provisioningTargets.getProvisioningTargetName());
        logger.debug("Provisioing command queueing : " + servicesTransactions);
        ProvisioningCommandProducer.getInstance(servicesTransactions.getUserIndex(), servicesTransactions.getServiceTransactionIndex(), entityMap,
                provisioningCommand, provisioningTargets).queueCommand(serviceParametersList);
        logger.debug("Provisioing command queued successfully for serviceTransaction. " + provisioningTargets.getProvisioningTargetName());
        MDCHelper.put("instanceId", Subsystem.INSTANCE_ID);
    }


    /**
     * Populates subscriber-related data into a map. This method takes a map and fills it
     * with subscriber data extracted from various sources. It is typically used to
     * prepare data for further processing or provisioning operations.
     *
     * @param entityMap The map to be populated with subscriber data.
     *
     * @AIGeneratedComment.
     */
    private static void populateSubscriberData(Map<String, Object> entityMap)
    {
        try
        {
            DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
            Subscriber subscriber = getSubscriberIfNotExistInContext(context, entityMap);
            entityMap.put(Subscriber.class.getSimpleName(), subscriber);
            entityMap.put(SubscriberDetail.class.getSimpleName(), getSubscriberDetailIfNotExistInContext(context, subscriber));
        }
        catch (Exception e)
        {
            logger.debug("Error occurred while populateSubscriberData , provisioning will not be succedded : " + e.getMessage());
        }
    }


    /**
     * Fetches the Subscriber object if it is not present in the given context. This
     * method is designed to prevent redundant database queries by checking the context
     * first. If the subscriber is not in the context, it retrieves the subscriber from
     * the entityMap.
     *
     * @param context The context where the subscriber might have been stored.
     * @param entityMap The map containing entity data from which the subscriber can be
     *            retrieved if not in context.
     * @return The Subscriber object, or null if it is already in the context.
     * @throws PortalException If there is an error retrieving the subscriber from the
     *             entity map.
     *
     * @AIGeneratedComment.
     */
    private static Subscriber getSubscriberIfNotExistInContext(DelegateContext context, Map<String, Object> entityMap) throws PortalException
    {
        Subscriber subscriber = (Subscriber) context.getValue(Subscriber.class.getName());
        if (subscriber == null)
        {
            ServicesTransactions servicesTransactions = (ServicesTransactions) entityMap.get(ServicesTransactions.class.getSimpleName());
            subscriber = SubscriberLocalServiceUtil.getSubscriber(servicesTransactions.getUserIndex());
        }
        return subscriber;
    }


    /**
     * Retrieves subscriber details if they are not already present in the context. This
     * method checks the context for the existence of subscriber details and fetches them
     * if they are not found. It is used to ensure that the subscriber information is
     * readily available when needed without redundant fetch operations.
     *
     * @param context The delegate context where subscriber details might be stored.
     * @param subscriber The subscriber whose details are being requested.
     * @return An object containing the subscriber's details or null if already present in
     *         context.
     * @throws PortalException If there is an issue accessing the subscriber's details.
     *
     * @AIGeneratedComment.
     */
    private static Object getSubscriberDetailIfNotExistInContext(DelegateContext context, Subscriber subscriber) throws PortalException
    {
        SubscriberDetail subscriberDetail = (SubscriberDetail) context.getValue(SubscriberDetail.class.getName());
        if (subscriberDetail == null)
        {
            subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        }
        return subscriberDetail;
    }


    /**
     * Wraps the provisioning advice for service transactions. This method acts as an
     * intermediary to handle provisioning commands for a given service transaction. It
     * ensures that the necessary steps are taken before the provisioning command is
     * executed.
     *
     * @param servicesTransactions The service transaction details to be provisioned.
     * @param provisioningCommand The specific provisioning command to be executed.
     *
     * @AIGeneratedComment.
     */
    public static void serviceTransactionProvisioningAdviceWrapper(ServicesTransactions servicesTransactions, String provisioningCommand)
            throws AlepoCustomException
    {
        try
        {
            // SER-4834:Provisioning failure on running purchaseService API on multi
            // thread
            // ServicesTransactions servicesTransactions = (ServicesTransactions)
            // objectToLog;
            logger.debug("Provisioning queue initiated :" + servicesTransactions);
            // servicesTransactions =
            // ServicesTransactionsLocalServiceUtil.getServiceTransactionFromDB(servicesTransactions);
            //
            Map<String, Object> entityMap = new LinkedHashMap<String, Object>();
            entityMap.put(ServicesTransactions.class.getSimpleName(), servicesTransactions);
            List<ProvisioningTargets> provisioningTargetsList = ProvisioningTargetsLocalServiceUtil.getActiveProvisioningTargets();
            for (ProvisioningTargets provisioningTargets : provisioningTargetsList)
            {
                ProvisioningAdviceUtil.commonServiceHelper(provisioningTargets, servicesTransactions, provisioningCommand, entityMap);
            }
        }
        catch (ClassNotFoundException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | SystemException
                | PortalException e)
        {
            logger.debug("Provisioning queue initiated :" + servicesTransactions);
        }
    }
}
