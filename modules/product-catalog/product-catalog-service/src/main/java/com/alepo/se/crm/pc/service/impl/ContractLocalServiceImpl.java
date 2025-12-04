package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException;
import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.pc.model.PlanContractMapping;
import com.alepo.se.crm.pc.model.PlanServiceOptions;
import com.alepo.se.crm.pc.service.ContractLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanContractMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.ContractLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The ContractLocalServiceImpl class provides the concrete implementation of the local
 * service for managing contracts.
 *
 * This class implements the business logic for contract retrieval and management, and
 * extends ContractLocalServiceBaseImpl to inherit base service functionalities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.Contract", service = AopService.class)
public class ContractLocalServiceImpl extends ContractLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.ContractLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.ContractLocalServiceUtil</code>.
     */

    private static final Log logger = LogFactoryUtil.getLog(ContractLocalServiceImpl.class);


    /**
     * Finds a single contract by its name.
     *
     * @param name The name of the contract to find.
     * @return The Contract object with the specified name, or null if no match is found.
     * @throws SystemException if there is an error during the search operation.
     *
     * @AIGeneratedComment.
     */
    public Contract findByName(String name) throws SystemException
    {
        return this.contractPersistence.fetchByName(name, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of contracts associated with a specific service option plan index.
     *
     * @param serviceOptionIndex The index of the service option plan used to filter
     *            contracts.
     * @return A list of Contract objects associated with the given service option plan
     *         index.
     * @throws SystemException if there is an error accessing the data source.
     *
     * @AIGeneratedComment.
     */
    public List<Contract> getContractsByServiceOptionPlan(long serviceOptionIndex) throws SystemException
    {
        List<Contract> contractList = null;
        List<PlanServiceOptions> planObjectList = null;
        List<PlanContractMapping> planContractObjectList = null;
        try
        {
            planObjectList = PlanServiceOptionsLocalServiceUtil.getPlanServiceOptionsByServiceOption(serviceOptionIndex);
        }
        catch (NoSuchPlanServiceOptionsException e)
        {
            logger.error("No Such Plan and service option mapping.");
        }
        if (null != planObjectList && CollectionUtils.isNotEmpty(planObjectList))
        {
            Set<Long> planSet = planObjectList.stream().map(PlanServiceOptions::getPlanIndex).collect(Collectors.toSet());
            DynamicQuery queryPlanContractMapping = PlanContractMappingLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("planIndex").in(planSet));
            planContractObjectList = (List) PlanContractMappingLocalServiceUtil.dynamicQuery(queryPlanContractMapping);
            if (null != planContractObjectList && CollectionUtils.isNotEmpty(planContractObjectList))
            {
                Set<Long> contractSet = planContractObjectList.stream().map(PlanContractMapping::getContractIndex).collect(Collectors.toSet());
                DynamicQuery queryContract = ContractLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("contractIndex").in(contractSet));
                contractList = (List) ContractLocalServiceUtil.dynamicQuery(queryContract);
            }
        }
        logger.debug("Plan Contract list : " + contractList);
        return contractList;
    }


    /**
     * Retrieves a list of contracts that match the given name.
     *
     * @param name The name of the contracts to retrieve.
     * @return A list of Contract objects that have the specified name.
     * @throws SystemException if there is an error accessing the data source.
     *
     * @AIGeneratedComment.
     */
    public List<Contract> getContractsByName(String name) throws SystemException
    {
        List<Contract> contractList = null;
        DynamicQuery contract = ContractLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("name").eq(name));
        contractList = (List) ContractLocalServiceUtil.dynamicQuery(contract);
        logger.debug("Contract list : " + contractList);
        return contractList;
    }
}
