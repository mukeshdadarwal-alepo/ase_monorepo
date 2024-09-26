package com.alepo.se.crm.provisioning.helper;

import com.alepo.crm.provisioning.client.threadlocal.TokenObjectThreadLocal;
import com.alepo.crm.provisioning.client.threadlocal.TokenThreadObject;
import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.AlepoRestClientFactory;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.ServiceContextUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import com.alepo.se.extension.keycloak.KeycloakUtil;


/**
 * The ProvisioningHelper class provides utility methods to assist with the provisioning
 * of services in a telecommunications system. It offers functionality to retrieve
 * provisioning clients and parameters specific to service provisioning targets.
 *
 * This class serves as a central point for accessing provisioning-related operations,
 * ensuring that different parts of the system can perform provisioning tasks consistently
 * and efficiently.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProvisioningHelper
{

    private static final Log logger = LogFactoryUtil.getLog(ProvisioningHelper.class.getName());


    /**
     * Fetches a mapping of provisioning target parameters by service index. This method
     * is typically used to retrieve configuration parameters that are necessary for
     * provisioning services. The method throws a SystemException if there is an issue
     * retrieving the parameters.
     *
     * @param serviceIndex The index of the service for which to retrieve provisioning
     *            target parameters.
     * @return A Map where the key is a Long representing the provisioning target ID, and
     *         the value is another Map with Long keys representing parameter IDs and
     *         String values representing parameter values.
     * @throws SystemException If retrieval of provisioning target parameters fails.
     *
     * @AIGeneratedComment.
     */
    public static Map<Long, Map<Long, String>> getProvisionigTargetParameterMapByService(long serviceIndex) throws SystemException,
            IllegalArgumentException, ClassNotFoundException, IllegalAccessException, NoSuchMethodException, InvocationTargetException
    {
        Map<Long, Map<Long, String>> targetParameterMap = new ConcurrentHashMap<Long, Map<Long, String>>();
        List<ProvisioningTargets> provisioningTargetsList = ProvisioningTargetsLocalServiceUtil.getActiveProvisioningTargets();
        for (ProvisioningTargets provisioningTargets : provisioningTargetsList)
        {
            logger.trace("The provisioning target:" + provisioningTargets.getProvisioningTargetName());
            String targetParamMapQuery = "select ptp.TARGETPARAMETERINDEX,ptp.TARGETPARAMETERNAME "
                    + " from provisioningtargetparameters ptp, parametermapping  pm,serviceparameters sp  "
                    + " where ptp.TARGETPARAMETERINDEX=pm.TARGETPARAMETERINDEX and sp.serviceParameterIndex=pm.serviceParameterIndex "
                    + " and sp.SERVICEOPTIONINDEX=0  and sp.SERVICEINDEX=" + serviceIndex + " and ptp.provisioningTargetIndex="
                    + provisioningTargets.getProvisioningTargetIndex();
            logger.trace("Query for getting param map:" + targetParamMapQuery);
            List<Object> paramMappingList = CustomQueryLocalServiceUtil.queryResultSet(targetParamMapQuery, 1000);
            logger.trace("paramMappingList size" + paramMappingList);
            Map<Long, String> targetParamMap = new ConcurrentHashMap<Long, String>();
            for (Object paramMapping : paramMappingList)
            {
                Object[] paramMappingArray = (Object[]) paramMapping;
                Long targetParamIndex = GetterUtil.getLong(String.valueOf(paramMappingArray[0]), 0);
                String targetParamName = GetterUtil.getString(String.valueOf(paramMappingArray[1]), "");
                targetParamMap.put(targetParamIndex, targetParamName);
            }
            targetParameterMap.put(provisioningTargets.getProvisioningTargetIndex(), targetParamMap);
        }
        logger.trace("targetParameterMap size" + targetParameterMap.size());
        return targetParameterMap;
    }


    /**
     * Retrieves an instance of AlepoRESTClient configured for a specific provisioning
     * target. This method is used to interact with the provisioning system via REST API.
     * It ensures that the REST client is properly set up with the necessary target
     * configuration.
     *
     * @param provisioningTargets The provisioning target details required to configure
     *            the REST client.
     * @return An instance of AlepoRESTClient configured for the given provisioning
     *         target.
     *
     * @AIGeneratedComment.
     */
    public static AlepoRESTClient getProvisioningRestClient(ProvisioningTargets provisioningTargets)
    {
        AlepoRESTClient alepoRest = null;
        if (provisioningTargets.getBasicAuth())
        {
            alepoRest = AlepoRestClientFactory.getInstance().getClient(provisioningTargets.getWebServiceEndPointUser(),
                    provisioningTargets.getWebServiceEndPointPassword(), provisioningTargets.getProvisioningTargetName(), "Basic");
        }
        else
        {
            TokenThreadObject tokenThreadObject = TokenObjectThreadLocal.getObject();
            // In case of schedulers execution tokenThreadObject may be null.
            logger.info("verifying token status " + tokenThreadObject);
            if (tokenThreadObject == null)
            {
                try
                {
                    String tokenString = KeycloakUtil.getInstance().directGrantAuth(provisioningTargets.getWebServiceEndPointUser(),
                            provisioningTargets.getWebServiceEndPointPassword());
                    TokenObjectThreadLocal.setObject(new TokenThreadObject(tokenString));
                }
                catch (Exception e)
                {
                    logger.debug("unable to generate token" + e.getMessage());
                }
            }
            alepoRest = AlepoRestClientFactory.getInstance().getClient(provisioningTargets.getWebServiceEndPointUser(),
                    provisioningTargets.getWebServiceEndPointPassword(), provisioningTargets.getProvisioningTargetName());
        }
        return alepoRest;
    }
}
