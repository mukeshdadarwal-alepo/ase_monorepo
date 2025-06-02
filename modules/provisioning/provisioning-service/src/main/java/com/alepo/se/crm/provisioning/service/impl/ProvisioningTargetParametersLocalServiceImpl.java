package com.alepo.se.crm.provisioning.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.ParameterMapping;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ParameterMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.persistence.ParameterMappingUtil;
import com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetParametersLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.base.ProvisioningTargetParametersLocalServiceBaseImpl;
import com.alepo.se.crm.provisioning.service.persistence.ProvisioningTargetParametersUtil;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The ProvisioningTargetParametersLocalServiceImpl class provides a concrete
 * implementation of the local service for managing provisioning target parameters. This
 * service allows for CRUD operations on provisioning target parameters, which are used to
 * define how service options map to provisioning targets within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters", service = AopService.class)
public class ProvisioningTargetParametersLocalServiceImpl extends ProvisioningTargetParametersLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.provisioning.service.
     * ProvisioningTargetParametersLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.provisioning.service.
     * ProvisioningTargetParametersLocalServiceUtil</code>.
     */

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Retrieves a list of ProvisioningTargetParameters based on a provisioning target
     * index. This method is used to gather all parameters related to a specific
     * provisioning target, which is essential for service configuration.
     *
     * @param provisioningTargetIndex The index of the provisioning target for which to
     *            retrieve parameters.
     * @return A list of ProvisioningTargetParameters related to the given index, which
     *         may be empty if no parameters are found.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex) throws SystemException
    {
        return ProvisioningTargetParametersUtil.findByProvisioningTargetIndex(provisioningTargetIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Finds a specific ProvisioningTargetParameters entry based on a provisioning target
     * index and service parameter index. This method is useful when you need to retrieve
     * the parameter settings for a particular combination of provisioning target and
     * service parameter.
     *
     * @param provisioningTargetIndex The index of the provisioning target.
     * @param serviceParameterIndex The index of the service parameter.
     * @return The corresponding ProvisioningTargetParameters object, or null if no
     *         matching parameters are found.
     *
     * @AIGeneratedComment.
     */
    public ProvisioningTargetParameters findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
            throws SystemException, PortalException
    {
        ProvisioningTargetParameters targetParameters = null;
        try
        {
            ParameterMapping parameterMapping = ParameterMappingLocalServiceUtil.findByProvisioningTargetAndServiceParameter(provisioningTargetIndex,
                    serviceParameterIndex);
            if (parameterMapping == null)
            {
                throw new SystemException("ParameterMapping doesn't exist with this combination, provisioningTargetIndex:" + provisioningTargetIndex
                        + ",  serviceParameterIndex:" + serviceParameterIndex);
            }
            targetParameters = ProvisioningTargetParametersLocalServiceUtil
                    .getProvisioningTargetParameters(parameterMapping.getTargetParameterIndex());
        }
        catch (SystemException e)
        {
            throw e;
        }
        catch (PortalException e)
        {
            throw e;
        }
        return targetParameters;
    }


    /**
     * Deletes a specific set of provisioning target parameters from the system. This
     * method removes the configuration associated with a provisioning target, potentially
     * affecting service provisioning.
     *
     * @param provisioningTargetParameters The ProvisioningTargetParameters object to
     *            delete.
     * @return The deleted ProvisioningTargetParameters object, or null if deletion was
     *         unsuccessful.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ProvisioningTargetParameters deleteProvisioningTargetParameters(ProvisioningTargetParameters provisioningTargetParameters)
            throws SystemException
    {
        DependentCheckUtil.getInstance().validateDependencies("provisioningTargetParameters", provisioningTargetParameters.getTargetParameterName(),
                provisioningTargetParameters);
        return super.deleteProvisioningTargetParameters(provisioningTargetParameters);
    }


    /**
     * Fetches a list of all ProvisioningTargetParameters associated with a given
     * provisioning target index. This method is useful for retrieving all parameter
     * configurations for a specific provisioning target.
     *
     * @param provisioningTargetIndex The index of the provisioning target to retrieve
     *            parameters for.
     * @return A list of ProvisioningTargetParameters, which may be empty if no parameters
     *         are associated with the given index.
     *
     * @AIGeneratedComment.
     */
    public List<ProvisioningTargetParameters> getAllParametersByProvisioningTarget(Long provisioningTargetIndex)
            throws SystemException, AlepoRollBackException
    {
        return provisioningTargetParametersPersistence.findByProvisioningTargetIndex(provisioningTargetIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves the maximum index value among all target parameters. This method is
     * typically used to generate a new unique index when adding a new target parameter.
     *
     * @return The highest index number found among target parameters or null if no
     *         parameters are defined.
     *
     * @AIGeneratedComment.
     */
    public Long getMaxTargetParameterIndex()
    {
        Long tempParameterIndex = 0L;
        try
        {
            DynamicQuery query = ProvisioningTargetParametersLocalServiceUtil.dynamicQuery()
                    .setProjection(ProjectionFactoryUtil.max("targetParameterIndex"));
            List<Object> targetParameterList = provisioningTargetParametersPersistence.findWithDynamicQuery(query);
            if (targetParameterList.size() > 0 && targetParameterList.get(0) != null)
            {
                tempParameterIndex = (Long) targetParameterList.get(0);
            }
        }
        catch (SystemException e)
        {
        }
        return tempParameterIndex;
    }


    /**
     * Retrieves the parameter mapping as a JSONObject for a specific provisioning target
     * and service parameter. This method is used to obtain the configuration details
     * necessary to map service options to provisioning targets.
     *
     * @param provisioningTargetName The name of the provisioning target.
     * @param serviceOptionIndex The index of the service option.
     * @return A JSONObject containing the mapping information, or null if no mapping
     *         exists.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getParameterMappingByProvisioningTargetAndServiceParameter(String provisioningTargetName, long serviceOptionIndex)
    {
        JSONObject mappingObject = JSONFactoryUtil.createJSONObject();
        try
        {
            ProvisioningTargets provisioningTarget = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(provisioningTargetName);
            ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionIndex);
            List<ServiceParameters> allParameters = ServiceParametersLocalServiceUtil.getAllParameters((int) serviceOption.getServiceIndex(),
                    (int) serviceOptionIndex);
            for (ServiceParameters serviceParameters : allParameters)
            {
                List<ParameterMapping> parameterMappingList = ParameterMappingUtil.findByProvisioningTargetAndServiceParameter(
                        provisioningTarget.getProvisioningTargetIndex(), serviceParameters.getServiceParameterIndex(),
                        CompanyThreadLocal.getCompanyId());
                if (parameterMappingList.size() > 0)
                {
                    ParameterMapping parameterMapping = parameterMappingList.get(0);
                    ProvisioningTargetParameters provisioningTargetParameters = ProvisioningTargetParametersLocalServiceUtil
                            .getProvisioningTargetParameters(parameterMapping.getTargetParameterIndex());
                    mappingObject.put(serviceParameters.getParameterName(), provisioningTargetParameters.getTargetParameterName());
                }
            }
            logger.debug("mappingObject:" + mappingObject);
        }
        catch (SystemException | PortalException e)
        {
            logger.debug("Exception : " + e.getMessage());
        }
        return mappingObject;
    }
}
