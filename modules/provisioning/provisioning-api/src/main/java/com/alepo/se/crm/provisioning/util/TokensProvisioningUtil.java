/*
 * Alepo Copyright
 */
package com.alepo.se.crm.provisioning.util;

import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ParameterMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.provisioning.custom.model.Tokens;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;


// TODO: Auto-generated Javadoc
/**
 * The class TokensProvisioningUtil contains utility methods to manage the provisioning
 * tokens.
 */
public final class TokensProvisioningUtil
{

    private static Log logger = LogFactoryUtil.getLog(TokensProvisioningUtil.class);


    public static Tokens getTokens(long provisioningTargetIndex, ServicesTransactions serviceTransaction)
    {
        try
        {
            String key = serviceTransaction.getServiceIndex() + "_" + serviceTransaction.getServiceOptionIndex();
            Map<String, ServicesTransactions> transactionMap = ServicesTransactionsLocalServiceUtil
                    .getTransactionsForProvisioningToken(serviceTransaction);
            if (serviceTransaction.getState() != ServiceState.CANCELLED.getIntValue()
                    && serviceTransaction.getState() != ServiceState.EXPIRED.getIntValue())
            {
                transactionMap.put(key, serviceTransaction);
            }
            return calculateTokenObject(provisioningTargetIndex, transactionMap);
        }
        catch (Exception exception)
        {
            logger.error(exception);
            return null;
        }
    }


    private static Tokens calculateTokenObject(long provisioningTargetIndex, Map<String, ServicesTransactions> transactionMap)
    {
        logger.trace("Services transactions to provision tokens " + transactionMap);
        //
        StringBuilder priorityTokens = new StringBuilder();
        StringBuilder ratingTokens = new StringBuilder();
        StringBuilder subscriptionTokens = new StringBuilder();
        //
        transactionMap.forEach((K, transaction) -> {
            List<String> provisionedTokenList = new ArrayList<String>();
            try
            {
                List<ServiceParameters> serviceParametersList = ServiceParametersLocalServiceUtil.getAllParameters(transaction.getServiceIndex(),
                        transaction.getServiceOptionIndex());
                List<String> provisionedToken = serviceParametersList.stream().filter(serviceParameter -> {
                    return ((serviceParameter.getStoreValueIn().trim().equalsIgnoreCase("Tokens.PRIORITYTOKENS")
                            || serviceParameter.getStoreValueIn().trim().equalsIgnoreCase("Tokens.RATINGTOKENS")
                            || serviceParameter.getStoreValueIn().trim().equalsIgnoreCase("Tokens.SUBSCRIPTIONTOKENS"))
                            && isTokenMappingExist(provisioningTargetIndex, serviceParameter));
                }).map(mapper -> mapper.getStoreValueIn().replace("Tokens.", "")).collect(Collectors.toList());
                provisionedTokenList.clear();
                provisionedTokenList.addAll(provisionedToken);
            }
            catch (SystemException e1)
            {
                logger.warn("Error occurred :" + e1.getMessage());
            }
            // Calculate PriorityTokens
            if (provisionedTokenList.contains("PRIORITYTOKENS"))
            {
                String prToken = transaction.getPriorityTokens();
                if (StringUtils.isNotBlank(prToken))
                {
                    try
                    {
                        JSONObject ratecutterJSON = new JSONObject(prToken);
                        if (ratecutterJSON.length() != 0)
                        {
                            if (priorityTokens.length() > 0)
                                priorityTokens.append("@");
                            priorityTokens.append(prToken);
                        }
                    }
                    catch (JSONException e)
                    {
                        logger.debug(e.getMessage());
                    }
                }
            }
            // calculate RatingTokens
            if (provisionedTokenList.contains("RATINGTOKENS"))
            {
                String rToken = transaction.getRatingTokens();
                if (StringUtils.isNotBlank(rToken))
                {
                    if (ratingTokens.length() > 0)
                        ratingTokens.append(",");
                    ratingTokens.append(rToken);
                }
            }
            // Calculate Subscription Token
            if (provisionedTokenList.contains("SUBSCRIPTIONTOKENS"))
            {
                String stoken = transaction.getServiceTokens();
                if (StringUtils.isNotBlank(stoken))
                {
                    if (subscriptionTokens.length() > 0)
                        subscriptionTokens.append(",");
                    subscriptionTokens.append(stoken);
                }
            }
        });
        // Create token object
        Tokens provisioningTokens = new Tokens(ratingTokens.toString(), subscriptionTokens.toString(), priorityTokens.toString());
        logger.info("Provisioning Tokens for : " + provisioningTokens);
        return provisioningTokens;
    }


    public static boolean isTokenMappingExist(long provisioningTargetIndex, ServiceParameters serviceParameter)
    {
        boolean mappingExist = false;
        try
        {
            long count = ParameterMappingLocalServiceUtil
                    .getParameterMappingByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameter.getServiceParameterIndex())
                    .stream().count();
            if (count > 0)
            {
                mappingExist = true;
            }
        }
        catch (SystemException e)
        {
            logger.warn("failed to fetch parameter mapping" + e.getMessage());
        }
        return mappingExist;
    }


    public static Tokens getTokens(long provisioningTargetIndex, ServicesTransactionsUpdateHistory servicesTransactionsHistory)
    {
        try
        {
            String key = servicesTransactionsHistory.getServiceIndex() + "_" + servicesTransactionsHistory.getServiceOptionIndex();
            Map<String, Object> objectAsMap = UIHelper.getObjectPropertiesAsMap(servicesTransactionsHistory);
            ServicesTransactions dummyServicesTransactions = (ServicesTransactions) UIHelper.getObject(objectAsMap,
                    UIHelper.returnEntityIMPL(ServicesTransactions.class));
            Map<String, ServicesTransactions> transactionMap = new HashMap<>();
            transactionMap.put(key, dummyServicesTransactions);
            return calculateTokenObject(provisioningTargetIndex, transactionMap);
        }
        catch (Exception exception)
        {
            logger.error(exception);
            return null;
        }
    }
}
