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


public class CopyParameterToTxnClone
{

    private static final Log logger = LogFactoryUtil.getLog(CopyParameterToTxnClone.class);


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
