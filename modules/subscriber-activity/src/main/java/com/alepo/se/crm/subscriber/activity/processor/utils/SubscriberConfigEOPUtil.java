package com.alepo.se.crm.subscriber.activity.processor.utils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import com.alepo.se.crm.subscriber.enums.SwitchProductConfigEOPConstants;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPDetailsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public final class SubscriberConfigEOPUtil
{

    private static final Log LOGGER = LogFactoryUtil.getLog(SubscriberConfigEOPUtil.class);
    private static SubscriberConfigEOPUtil instance = null;


    private SubscriberConfigEOPUtil()
    {
        LOGGER.debug("SubscriberConfigEOPUtil instance created");
    }


    public static SubscriberConfigEOPUtil getInstance()
    {
        if (instance == null)
        {
            synchronized (SubscriberConfigEOPUtil.class)
            {
                if (instance == null)
                {
                    instance = new SubscriberConfigEOPUtil();
                }
            }
        }
        return instance;
    }


    public boolean isCancelEopConfiguredForServiceTransaction(long subscriberIndex, long serviceTransactionIndex)
            throws PortalException, SystemException
    {
        LOGGER.debug("Checking Cancel Service EOP configuration for subscriberIndex: " + subscriberIndex + ", serviceTransactionIndex: "
                + serviceTransactionIndex);
        Set<Long> cancelEopServiceTransactions = getCancelEopServiceTransactions(subscriberIndex);
        boolean isConfigured = cancelEopServiceTransactions.contains(serviceTransactionIndex);
        LOGGER.info(isConfigured
                ? "Cancel Service EOP configuration found for serviceTransactionIndex: " + serviceTransactionIndex
                : "No Cancel Service EOP configuration found for serviceTransactionIndex: " + serviceTransactionIndex);
        return isConfigured;
    }


    public Set<Long> getCancelEopServiceTransactions(long subscriberIndex) throws PortalException, SystemException
    {
        return getEopTransactions(subscriberIndex, SwitchProductConfigEOPConstants.cancelOperationType);
    }


    public boolean isSwitchProductEopConfiguredForSubscriber(long subscriberIndex) throws PortalException, SystemException
    {
        return !getEopConfigs(subscriberIndex, SwitchProductConfigEOPConstants.switchProductOperationType).isEmpty();
    }


    public boolean hasScheduledEopCancellationForExistingService(long subscriberIndex, int currentServiceIndex, int newServiceOptionIndex)
            throws PortalException, SystemException
    {
        Set<Integer> scheduledCancellationServices = getEopServiceIndexes(subscriberIndex, SwitchProductConfigEOPConstants.cancelOperationType);
        Set<Integer> scheduledCancellationOptions = getEopServiceOptionIndexes(subscriberIndex, SwitchProductConfigEOPConstants.cancelOperationType);
        return scheduledCancellationServices.contains(currentServiceIndex) && !scheduledCancellationOptions.contains(newServiceOptionIndex);
    }


    public boolean hasScheduledEopCancellationForExistingService(String subscriberId, int currentServiceIndex, int newServiceOptionIndex)
            throws PortalException, SystemException
    {
        long subscriberIndex = getSubscriberIndex(subscriberId);
        return hasScheduledEopCancellationForExistingService(subscriberIndex, currentServiceIndex, newServiceOptionIndex);
    }


    public int getScheduledEopServiceOptionIndex(String subscriberId, int serviceIndex, int inputServiceOptionIndex)
            throws PortalException, SystemException
    {
        long subscriberIndex = getSubscriberIndex(subscriberId);
        return getScheduledEopServiceOptionIndex(subscriberIndex, serviceIndex, inputServiceOptionIndex);
    }


    public int getScheduledEopServiceOptionIndex(long subscriberIndex, int serviceIndex, int inputServiceOptionIndex)
            throws PortalException, SystemException
    {
        LOGGER.debug("Checking scheduled EOP for subscriberIndex: " + subscriberIndex + ", serviceIndex: " + serviceIndex
                + ", inputServiceOptionIndex: " + inputServiceOptionIndex);
        Set<Integer> scheduledEopServiceIndexes = getEopServiceIndexes(subscriberIndex, SwitchProductConfigEOPConstants.cancelOperationType);
        if (!scheduledEopServiceIndexes.contains(serviceIndex))
        {
            LOGGER.info("No scheduled EOP found for serviceIndex: " + serviceIndex);
            return 0;
        }
        List<SwitchProductConfigEOP> eopConfigs = getEopConfigs(subscriberIndex, SwitchProductConfigEOPConstants.cancelOperationType);
        for (SwitchProductConfigEOP eopConfig : eopConfigs)
        {
            try
            {
                List<SwitchProductConfigEOPDetails> eopDetails = SwitchProductConfigEOPDetailsLocalServiceUtil
                        .getByPlanChangeRequest(eopConfig.getPlanChangeRequestIndex());
                for (SwitchProductConfigEOPDetails detail : eopDetails)
                {
                    if (detail.getServiceIndex() == serviceIndex)
                    {
                        int scheduledServiceOptionIndex = detail.getServiceOptionIndex();
                        if (scheduledServiceOptionIndex == inputServiceOptionIndex)
                        {
                            LOGGER.info("Matching scheduled EOP found. Returning 0.");
                            return 0;
                        }
                        else
                        {
                            LOGGER.info("Non-matching scheduled EOP found. Returning serviceOptionIndex: " + scheduledServiceOptionIndex);
                            return scheduledServiceOptionIndex;
                        }
                    }
                }
            }
            catch (SystemException e)
            {
                LOGGER.error("Error getting EOP details for planChangeRequestIndex: " + eopConfig.getPlanChangeRequestIndex(), e);
            }
        }
        LOGGER.info("No matching scheduled EOP found. Returning 0.");
        return 0;
    }


    private Set<Long> getEopTransactions(long subscriberIndex, String operationType) throws PortalException, SystemException
    {
        LOGGER.debug("Getting all " + operationType + " transactions for subscriberIndex: " + subscriberIndex);
        List<SwitchProductConfigEOP> eopConfigs = getEopConfigs(subscriberIndex, operationType);
        if (eopConfigs.isEmpty())
        {
            LOGGER.info("No " + operationType + " configurations found for subscriberIndex: " + subscriberIndex);
            return new HashSet<>();
        }
        Set<Long> transactions = eopConfigs.stream().flatMap(eopConfig -> {
            try
            {
                return SwitchProductConfigEOPDetailsLocalServiceUtil.getByPlanChangeRequest(eopConfig.getPlanChangeRequestIndex()).stream();
            }
            catch (SystemException e)
            {
                LOGGER.error("Error getting EOP details for planChangeRequestIndex: " + eopConfig.getPlanChangeRequestIndex(), e);
                return Stream.empty();
            }
        }).map(SwitchProductConfigEOPDetails::getServiceTransactionIndex).collect(Collectors.toSet());
        LOGGER.debug("Found " + transactions.size() + " " + operationType + " transactions for subscriberIndex: " + subscriberIndex);
        return transactions;
    }


    private Set<Integer> getEopServiceIndexes(long subscriberIndex, String operationType) throws PortalException, SystemException
    {
        return getEopIndexes(subscriberIndex, operationType, SwitchProductConfigEOPDetails::getServiceIndex);
    }


    private Set<Integer> getEopServiceOptionIndexes(long subscriberIndex, String operationType) throws PortalException, SystemException
    {
        return getEopIndexes(subscriberIndex, operationType, SwitchProductConfigEOPDetails::getServiceOptionIndex);
    }


    private Set<Integer> getEopIndexes(long subscriberIndex, String operationType,
            java.util.function.Function<SwitchProductConfigEOPDetails, Integer> indexExtractor) throws PortalException, SystemException
    {
        LOGGER.debug("Getting all " + operationType + " indexes for subscriberIndex: " + subscriberIndex);
        List<SwitchProductConfigEOP> eopConfigs = getEopConfigs(subscriberIndex, operationType);
        if (eopConfigs.isEmpty())
        {
            LOGGER.info("No " + operationType + " configurations found for subscriberIndex: " + subscriberIndex);
            return new HashSet<>();
        }
        Set<Integer> indexes = eopConfigs.stream().flatMap(eopConfig -> {
            try
            {
                return SwitchProductConfigEOPDetailsLocalServiceUtil.getByPlanChangeRequest(eopConfig.getPlanChangeRequestIndex()).stream();
            }
            catch (SystemException e)
            {
                LOGGER.error("Error getting EOP details for planChangeRequestIndex: " + eopConfig.getPlanChangeRequestIndex(), e);
                return Stream.empty();
            }
        }).map(indexExtractor).collect(Collectors.toSet());
        LOGGER.debug("Found " + indexes.size() + " " + operationType + " indexes for subscriberIndex: " + subscriberIndex);
        return indexes;
    }


    private List<SwitchProductConfigEOP> getEopConfigs(long subscriberIndex, String operationType) throws PortalException, SystemException
    {
        return SwitchProductConfigEOPLocalServiceUtil.getSwitchProductConfigEOPsByUserIndexAndOperationType(subscriberIndex, operationType);
    }


    private long getSubscriberIndex(String subscriberId) throws PortalException, SystemException
    {
        return SubscriberLocalServiceUtil.getSubscriber(subscriberId).getSubscriberIndex();
    }
}