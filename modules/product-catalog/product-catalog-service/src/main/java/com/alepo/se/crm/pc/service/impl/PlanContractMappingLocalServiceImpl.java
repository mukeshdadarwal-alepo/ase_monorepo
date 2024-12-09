package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.pc.model.PlanContractMapping;
import com.alepo.se.crm.pc.service.ContractLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.PlanContractMappingLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing plan-contract mappings. This
 * class extends the base service implementation and is responsible for handling business
 * logic associated with plan-contract associations in the database.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.PlanContractMapping", service = AopService.class)
public class PlanContractMappingLocalServiceImpl extends PlanContractMappingLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.PlanContractMappingLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.PlanContractMappingLocalServiceUtil</code>.
     */

    private static final Log logger = LogFactoryUtil.getLog(PlanContractMappingLocalServiceImpl.class);


    /**
     * Finds all plan-contract mappings for a given plan index. This method is used to
     * retrieve all mappings between plans and contracts that correspond to the specified
     * plan index. If there is an issue accessing the data, a SystemException is thrown.
     *
     * @param planIndex The plan index for which to find associated contract mappings.
     * @return A list of PlanContractMapping objects for the specified plan index.
     * @throws SystemException if there is a problem accessing the mappings in the
     *             database.
     *
     * @AIGeneratedComment.
     */
    public List<PlanContractMapping> findByPlan(long planIndex) throws SystemException
    {
        return this.planContractMappingPersistence.findByPlanContracts(planIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of contracts associated with a given plan index. This method
     * queries the database to find all contracts linked to the specified plan. It is
     * useful for understanding the contractual obligations tied to a plan.
     *
     * @param planIndex The index of the plan for which to retrieve associated contracts.
     * @return A list of Contract objects associated with the specified plan index.
     *
     * @AIGeneratedComment.
     */
    public List<Contract> getContractsByPlan(long planIndex)
    {
        List<Contract> listContract = null;
        List<PlanContractMapping> findByPlanList;
        try
        {
            findByPlanList = findByPlan(planIndex);
            if (findByPlanList != null && !findByPlanList.isEmpty())
            {
                logger.debug("List found plan are accociated with contract");
                listContract = new ArrayList<Contract>();
                for (PlanContractMapping obj : findByPlanList)
                    listContract.add(ContractLocalServiceUtil.getContract(obj.getContractIndex()));
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.debug("No contract found with this planindex : " + planIndex);
            logger.error(e.getMessage());
        }
        return listContract;
    }


    /**
     * Creates an association between a plan and a contract in the system. This method
     * takes a plan index and a contract object and associates the two within the system's
     * database. If the association fails, a SystemException is thrown.
     *
     * @param planIndex The index of the plan to associate with a contract.
     * @param contractObj The contract object to associate with the plan.
     * @return The newly created PlanContractMapping object representing the association.
     * @throws SystemException if there is an error during the creation of the
     *             association.
     *
     * @AIGeneratedComment.
     */
    public PlanContractMapping createContractAssociationWithPlan(long planIndex, Contract contractObj) throws SystemException
    {
        PlanContractMapping planContractMappingObj = createPlanContractMapping(
                CounterLocalServiceUtil.increment(PlanContractMapping.class.getName()));
        planContractMappingObj.setPlanIndex(planIndex);
        planContractMappingObj.setContractIndex(contractObj.getContractIndex());
        return super.addPlanContractMapping(planContractMappingObj);
    }
}
