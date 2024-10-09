package com.alepo.se.crm.subscriber.activity.processor.utils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.beanutils.BeanUtils;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;
import com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsImpl;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPDetailsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public final class ServiceConfigEOPConversionUtil
{

    private static final Log LOGGER = LogFactoryUtil.getLog(ServiceConfigEOPConversionUtil.class);
    private static final Map<String, ServiceConfigEOPConversionUtil> INSTANCES = new ConcurrentHashMap<>();
    private final String operationCode;

    private ServiceConfigEOPConversionUtil(String operationCode)
    {
        this.operationCode = operationCode;
        LOGGER.debug("ServiceConfigEOPConversionUtil created with operationCode: " + operationCode);
    }


    public static ServiceConfigEOPConversionUtil getInstance(String operationCode)
    {
        return INSTANCES.computeIfAbsent(operationCode, ServiceConfigEOPConversionUtil::new);
    }


    public SwitchProductConfigEOPDetails toEOPDetails(ServicesTransactions transaction, long planChangeRequestIndex, int commandState)
            throws AlepoCustomException, SystemException
    {
        validateInput(transaction, "ServicesTransactions");
        SwitchProductConfigEOPDetails eopDetails = SwitchProductConfigEOPDetailsLocalServiceUtil.createSwitchProductConfigEOPDetails(0);
        try
        {
            eopDetails.setPlanChangeDetailsIndex(CounterLocalServiceUtil.increment(SwitchProductConfigEOPDetails.class.getName()));
            eopDetails.setPlanChangeRequestIndex(planChangeRequestIndex);
            eopDetails.setCommandState(commandState);
            eopDetails.setServiceTransactionIndex(transaction.getServiceTransactionIndex());
            eopDetails.setServiceIndex(transaction.getServiceIndex());
            eopDetails.setServiceOptionIndex(transaction.getServiceOptionIndex());
            eopDetails.setUserIndex(transaction.getUserIndex());
            eopDetails.setStartDate(transaction.getStartDate());
            eopDetails.setEndDate(transaction.getEndDate());
            eopDetails.setPlanIndex(transaction.getPlanIndex());
            eopDetails.setBarringStatus(transaction.getBarringStatus());
            eopDetails.setServiceTokens(transaction.getServiceTokens());
            eopDetails.setRatingTokens(transaction.getRatingTokens());
            eopDetails.setSubscriptionIdentifierIndex(transaction.getSubscriptionIdentifierIndex());
            eopDetails.setLastModify(transaction.getLastModify());
            eopDetails.setProvisioningStatus(transaction.getProvisioningStatus());
            eopDetails.setState(transaction.getState());
            eopDetails.setServiceBillState(transaction.getServiceBillState());
            eopDetails.setPriorityTokens(transaction.getPriorityTokens());
         // Copy inputData1 to inputData25
            for (int i = 1; i <= 25; i++) {
                String methodName = "setInputData" + i;
                String getterName = "getInputData" + i;
                try {
                    java.lang.reflect.Method setter = eopDetails.getClass().getMethod(methodName, String.class);
                    java.lang.reflect.Method getter = transaction.getClass().getMethod(getterName);
                    setter.invoke(eopDetails, getter.invoke(transaction));
                } catch (Exception e) {
                    LOGGER.info("Failed to copy inputData" + i, e);
                }
            }
            
            LOGGER.info("Successfully converted ServicesTransactions to SwitchProductConfigEOPDetails. ServiceTransactionIndex: "
                    + transaction.getServiceTransactionIndex() + ", PlanChangeDetailIndex: " + eopDetails.getPlanChangeDetailsIndex());
        }
        catch (Exception e)
        {
            LOGGER.error("Error converting ServicesTransactions to SwitchProductConfigEOPDetails. ServiceTransactionIndex: "
                    + transaction.getServiceTransactionIndex(), e);
            throw new AlepoCustomException(operationCode, SubscriberActivityErrorKeys.KEY_FAILED_EOP_CONVERSION,
                    "converting ServicesTransactions to SwitchProductConfigEOPDetails");
        }
        return eopDetails;
    }


    public ServicesTransactions toServicesTransactions(SwitchProductConfigEOPDetails eopDetails) throws AlepoCustomException
    {
        validateInput(eopDetails, "SwitchProductConfigEOPDetails");
        ServicesTransactions transaction = new ServicesTransactionsImpl();
        try
        {
            BeanUtils.copyProperties(transaction, eopDetails);
            LOGGER.info("Successfully converted SwitchProductConfigEOPDetails to ServicesTransactions. ServiceTransactionIndex: "
                    + eopDetails.getServiceTransactionIndex());
        }
        catch (Exception e)
        {
            LOGGER.error("Error converting SwitchProductConfigEOPDetails to ServicesTransactions. ServiceTransactionIndex: "
                    + eopDetails.getServiceTransactionIndex(), e);
            throw new AlepoCustomException(operationCode, SubscriberActivityErrorKeys.KEY_FAILED_EOP_CONVERSION,
                    "converting SwitchProductConfigEOPDetails to ServicesTransactions");
        }
        return transaction;
    }


    public List<SwitchProductConfigEOPDetails> toEOPDetailsList(List<ServicesTransactions> transactions, long planChangeRequestIndex,
            int commandState) throws AlepoCustomException, SystemException
    {
        validateInput(transactions, "List<ServicesTransactions>");
        List<SwitchProductConfigEOPDetails> eopDetailsList = new ArrayList<>(transactions.size());
        for (ServicesTransactions transaction : transactions)
        {
            eopDetailsList.add(toEOPDetails(transaction, planChangeRequestIndex, commandState));
        }
        LOGGER.debug("Successfully converted " + eopDetailsList.size() + " ServicesTransactions to SwitchProductConfigEOPDetails");
        return eopDetailsList;
    }


    public List<ServicesTransactions> toServicesTransactionsList(List<SwitchProductConfigEOPDetails> eopDetailsList) throws AlepoCustomException
    {
        validateInput(eopDetailsList, "List<SwitchProductConfigEOPDetails>");
        List<ServicesTransactions> transactionsList = new ArrayList<>(eopDetailsList.size());
        for (SwitchProductConfigEOPDetails eopDetails : eopDetailsList)
        {
            transactionsList.add(toServicesTransactions(eopDetails));
        }
        LOGGER.debug("Successfully converted " + transactionsList.size() + " SwitchProductConfigEOPDetails to ServicesTransactions");
        return transactionsList;
    }


    private void validateInput(Object input, String inputType) throws AlepoCustomException
    {
        if (input == null)
        {
            throw new AlepoCustomException(operationCode, SubscriberActivityErrorKeys.KEY_INVALID_INPUT_EOP_CONVERSION, inputType);
        }
    }


    public void removeServiceEOPConfig(List<SwitchProductConfigEOPDetails> serviceTxns)
    {
        try
        {
            HashSet<Long> serviceTransactionIndexSet = new HashSet<>();
            for (SwitchProductConfigEOPDetails deleteServiceTxn : serviceTxns)
            {
                serviceTransactionIndexSet.add(deleteServiceTxn.getPlanChangeRequestIndex());
                SwitchProductConfigEOPDetailsLocalServiceUtil.deleteSwitchProductConfigEOPDetails(deleteServiceTxn);
            }
            // iterate hashset and delete the records
            for (Long planChangeRequestIndex : serviceTransactionIndexSet)
            {
                SwitchProductConfigEOPLocalServiceUtil.deleteSwitchProductConfigEOP(planChangeRequestIndex);
                LOGGER.info(" deleting switch product config record " + planChangeRequestIndex);
            }
        }
        catch (SystemException | PortalException e)
        {
            LOGGER.error(" unable to delete switch product config records " + e.getMessage());
        }
    }
}
