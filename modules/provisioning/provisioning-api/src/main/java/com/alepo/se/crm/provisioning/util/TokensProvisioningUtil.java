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


/**
 * The TokensProvisioningUtil class provides static utility methods for managing tokens in
 * the context of service provisioning.
 *
 * It offers methods to retrieve and calculate token objects based on provisioning targets
 * and service transactions. The class is designed to be used as a helper for provisioning
 * services, facilitating the token handling required for such operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class TokensProvisioningUtil
{

    private static Log logger = LogFactoryUtil.getLog(TokensProvisioningUtil.class);


    /**
     * Retrieves a Tokens object for a specific provisioning target index and a single
     * service transaction. This method is used when tokens are needed for a particular
     * service transaction during the provisioning process.
     *
     * @param provisioningTargetIndex The index of the provisioning target.
     * @param serviceTransaction The service transaction for which tokens are to be
     *            retrieved.
     * @return The Tokens object corresponding to the provided provisioning target index
     *         and service transaction.
     *
     * @AIGeneratedComment.
     */
    public static Tokens getTokens(long provisioningTargetIndex, ServicesTransactions serviceTransaction)
    {
        try
        {
            String key = serviceTransaction.getServiceIndex() + "_" + serviceTransaction.getServiceOptionIndex();
            Map<String, ServicesTransactions> transactionMap = ServicesTransactionsLocalServiceUtil
                    .getTransactionsForProvisioning(serviceTransaction);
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


    /**
     * Calculates and constructs a Tokens object for a given provisioning target index
     * based on a map of service transactions. This private method is used internally to
     * generate token objects that are necessary for the provisioning process, using the
     * details of service transactions mapped by their identifiers.
     *
     * @param provisioningTargetIndex The index of the provisioning target.
     * @param transactionMap A map of service transaction identifiers to
     *            ServicesTransactions objects.
     * @return The calculated Tokens object.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Checks if a token mapping exists for the given provisioning target index and
     * service parameter. This method is used to determine if a mapping between a
     * provisioning target and a service parameter is already defined, which is critical
     * for avoiding duplicate mappings.
     *
     * @param provisioningTargetIndex The index of the provisioning target.
     * @param serviceParameter The service parameter to check against the token mapping.
     * @return true if a token mapping exists; false otherwise.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves a Tokens object based on the provisioning target index and the provided
     * services transactions update history. This method is typically used to obtain the
     * necessary tokens for provisioning operations after updates to services transactions
     * have occurred.
     *
     * @param provisioningTargetIndex The index of the provisioning target.
     * @param servicesTransactionsHistory The history of services transactions updates.
     * @return The Tokens object corresponding to the given provisioning target index and
     *         services transactions history.
     *
     * @AIGeneratedComment.
     */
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
