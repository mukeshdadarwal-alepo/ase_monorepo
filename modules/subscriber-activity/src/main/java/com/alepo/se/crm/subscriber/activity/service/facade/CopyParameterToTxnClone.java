package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * The CopyParameterToTxnClone class is responsible for cloning parameters from one
 * transaction to another. It provides functionality to copy parameters and set them in a
 * new transaction object based on various conditions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class CopyParameterToTxnClone
{

    private static final Log logger = LogFactoryUtil.getLog(CopyParameterToTxnClone.class);


    /**
     * Maps service parameters from the input data to the services transaction. It updates
     * the transaction with values from the input map, considering service options, and
     * subscriber details.
     *
     * @param servicesTransaction The services transaction to be updated with parameters.
     * @param inputDataParam A map containing input data parameters.
     * @param serviceOption The service options that may affect the mapping.
     * @param subscriber The subscriber associated with the transaction.
     * @param subscriberDetail Additional details about the subscriber.
     * @throws SystemException If a system error occurs during the mapping process.
     * @throws AlepoRollBackException If an error occurs that requires a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public static void mapServiceParameter(ServicesTransactions servicesTransaction, Map<String, String> inputDataParam, ServiceOptions serviceOption,
            Subscriber subscriber, SubscriberDetail subscriberDetail) throws SystemException, AlepoRollBackException
    {
        Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
        Map<String, String> inputDataParams = inputDataParam != null ? inputDataParam : null;
        if (serviceParamMap != null)
        {
            if (inputDataParams == null)
            {
                inputDataParams = java.util.Collections.emptyMap();
            }
            for (Map.Entry<String, ServiceParameters> entry : serviceParamMap.entrySet())
            {
                String inputData = "";
                if (inputDataParams.containsKey(entry.getKey()))
                {
                    inputData = inputDataParams.get(entry.getKey());
                }
                ServiceParameters serviceParameter = entry.getValue();
                String storeValueIn = serviceParameter.getStoreValueIn();
                if (inputData != null && !StringUtils.isEmpty(storeValueIn) && !StringUtils.isEmpty(inputData))
                {
                    setParameterValueInColumn(inputData, storeValueIn, servicesTransaction);
                }
            }
        }
    }


    /**
     * Sets the parameter value in a specific column of the ServicesTransactions object.
     *
     * @param inputData The data to be set as the parameter value.
     * @param storeValueIn The name of the column where the value will be stored.
     * @param servicesTransaction The ServicesTransactions object where the data is to be
     *            set.
     *
     * @AIGeneratedComment.
     */
    private static void setParameterValueInColumn(String inputData, String storeValueIn, ServicesTransactions servicesTransaction)
            throws AlepoRollBackException
    {
        String[] values = storeValueIn.split("\\.");
        String tableName = values[0];
        String columnName = values[1];
        if (columnName != null && columnName.toUpperCase().startsWith("INPUTDATA"))
        {
            logger.info("service parameter value :" + inputData + " mapped with : " + storeValueIn);
            ServicesTransactionsLocalServiceUtil.storeParameterValue(inputData, columnName, tableName, servicesTransaction);
        }
    }
}
