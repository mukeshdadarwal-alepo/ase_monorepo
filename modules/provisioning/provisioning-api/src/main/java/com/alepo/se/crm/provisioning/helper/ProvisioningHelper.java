/*
 * Alepo Copyright
 */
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
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


/**
 * The class ProvisioningHelper provides help for the provisioning operations.
 */
public class ProvisioningHelper
{

    /** The Constant logger. */
    private static final Log logger = LogFactoryUtil.getLog(ProvisioningHelper.class.getName());


    /**
     * Returns the provisioning target parameter map based on service.
     *
     * @param serviceIndex the service index
     * @return the provisionig target parameter map by service
     * @throws SystemException the system exception
     * @throws IllegalArgumentException the illegal argument exception
     * @throws ClassNotFoundException the class not found exception
     * @throws IllegalAccessException the illegal access exception
     * @throws NoSuchMethodException the no such method exception
     * @throws InvocationTargetException the invocation target exception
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
                // TODO : Change the code for the latest keycloak packages and code
                // Ratnesh Sachan please check and make necessary changes if any
                //
                /*
                 * try { AccessTokenResponse token =
                 * KeyCloakUtil.directAuth(provisioningTargets.getWebServiceEndPointUser()
                 * , provisioningTargets.getWebServiceEndPointPassword());
                 * TokenObjectThreadLocal.setObject(new TokenThreadObject(token)); } catch
                 * (IOException | VerificationException e) {
                 * logger.debug("unable to generate token" + e.getMessage()); }
                 */
                //
            }
            alepoRest = AlepoRestClientFactory.getInstance().getClient(provisioningTargets.getWebServiceEndPointUser(),
                    provisioningTargets.getWebServiceEndPointPassword(), provisioningTargets.getProvisioningTargetName());
        }
        return alepoRest;
    }
}
