/*
 * Alepo Copyright
 */
package com.alepo.product.ase.provisioning.util;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

import com.alepo.constants.ServiceState;
import com.alepo.product.ase.model.ServiceParameters;
import com.alepo.product.ase.model.ServicesTransactions;
import com.alepo.product.ase.model.ServicesTransactionsUpdateHistory;
import com.alepo.product.ase.model.impl.ServicesTransactionsImpl;
import com.alepo.product.ase.provisioning.model.Tokens;
import com.alepo.product.ase.service.ParameterMappingLocalServiceUtil;
import com.alepo.product.ase.service.ServiceParametersLocalServiceUtil;
import com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.utils.UIHelper;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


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
                    .getTransactionsForProvisioning(serviceTransaction);
            if (serviceTransaction.getState() != ServiceState.CANCELLED.getIntValue().intValue()
                    && serviceTransaction.getState() != ServiceState.EXPIRED.getIntValue().intValue())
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
            List<String> provisionedTokenList = null;
            try
            {
                List<ServiceParameters> serviceParametersList = ServiceParametersLocalServiceUtil.getAllParameters(transaction.getServiceIndex(),
                        transaction.getServiceOptionIndex());
                provisionedTokenList = serviceParametersList.stream().filter(serviceParameter -> {
                    return ((serviceParameter.getStoreValueIn().trim().equalsIgnoreCase("Tokens.PRIORITYTOKENS")
                            || serviceParameter.getStoreValueIn().trim().equalsIgnoreCase("Tokens.RATINGTOKENS")
                            || serviceParameter.getStoreValueIn().trim().equalsIgnoreCase("Tokens.SUBSCRIPTIONTOKENS"))
                            && isTokenMappingExist(provisioningTargetIndex, serviceParameter));
                }).map(mapper -> mapper.getStoreValueIn().replace("Tokens.", "")).collect(Collectors.toList());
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
            long count = ParameterMappingLocalServiceUtil.getParameterMappingByProvisioningTargetAndServiceParameter(provisioningTargetIndex,
                    serviceParameter.getServiceParameterIndex().longValue()).stream().count();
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
            ServicesTransactions dummyServicesTransactions = (ServicesTransactions) UIHelper.getObject(objectAsMap, ServicesTransactionsImpl.class);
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
