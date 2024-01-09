/*
 * Alepo Copyright
 */
package com.alepo.se.crm.provisioning.advice;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ParameterMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersServiceUtil;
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
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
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
import org.apache.log4j.MDC;


// TODO: Auto-generated Javadoc
/**
 * The class ProvisioningQueueUtil contains utility methods which stores the command for
 * performing the provisioning queue operation.
 */
public class ProvisioningAdviceUtil
{

    /** The _log. */
    static Log logger = LogFactoryUtil.getLog(ProvisioningAdviceUtil.class);
    private static Set<String> PROVISIONING_IDENTIFIER_KEY_SET = new HashSet<>(Arrays.asList("MSISDN", "IMSI", "SIP_URI", "USER_NAI"));

    /** The Constant EXPIRE_SERVICETRANSACTION and ACTIVE_SERVICETRANSACTION. */
    /**
     * Checks the provisioning for update operation.
     * 
     * @param userIndex the user index
     * @param detailedCompareResult the detailed compare result
     * @param provisioningTargetIndex the provisioning target index
     * @param provisioningCommand the provisioning command
     * @return the list
     * @throws AlepoCustomException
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
                                                && PROVISIONING_IDENTIFIER_KEY_SET.contains(parameter.getParameterName()));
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


    private static boolean skipCheckForOperation()
    {
        String operationCode = "";
        String[] skipOperationList = {"addSubscriber", "addSubscriberMigration", "purchaseService", "LoginWSC"};
        if (DelegateHandlerThreadLocal.getThreadObect() != null && DelegateHandlerThreadLocal.getThreadObect().getContext() != null
                && DelegateHandlerThreadLocal.getThreadObect().getContext().getOperationCode() != null)
        {
            operationCode = DelegateHandlerThreadLocal.getThreadObect().getContext().getOperationCode();
        }
        return Arrays.asList(skipOperationList).contains(operationCode);
    }


    public static void commonServiceHelper(ProvisioningTargets provisioningTargets, ServicesTransactions servicesTransactions,
            String provisioningCommand, Map<String, Object> entityMap) throws SystemException, PortalException, AlepoCustomException
    {
        List<ServiceParameters> serviceParametersList = ServiceParametersLocalServiceUtil.getAllParameters(servicesTransactions.getServiceIndex(),
                servicesTransactions.getServiceOptionIndex());
        commonHelper(provisioningTargets, servicesTransactions, provisioningCommand, entityMap, serviceParametersList);
    }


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
        MDC.put("instanceId", Subsystem.INSTANCE_ID + StringPool.DASH + provisioningTargets.getProvisioningTargetName());
        logger.debug("Provisioing command queueing : " + servicesTransactions);
        ProvisioningCommandProducer.getInstance(servicesTransactions.getUserIndex(), servicesTransactions.getServiceTransactionIndex(), entityMap,
                provisioningCommand, provisioningTargets).queueCommand(serviceParametersList);
        logger.debug("Provisioing command queued successfully for serviceTransaction. " + provisioningTargets.getProvisioningTargetName());
        MDC.put("instanceId", Subsystem.INSTANCE_ID);
    }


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


    private static Object getSubscriberDetailIfNotExistInContext(DelegateContext context, Subscriber subscriber) throws PortalException
    {
        SubscriberDetail subscriberDetail = (SubscriberDetail) context.getValue(SubscriberDetail.class.getName());
        if (subscriberDetail == null)
        {
            subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        }
        return subscriberDetail;
    }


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
