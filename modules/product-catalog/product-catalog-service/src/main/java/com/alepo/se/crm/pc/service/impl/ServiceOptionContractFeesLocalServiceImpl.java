package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.ServiceOptionContractFeesLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Implements the local service for managing ServiceOptionContractFees. This class
 * provides methods to handle the creation, retrieval, and deletion of service option
 * contract fees. It acts as a bridge between the application's business logic and the
 * underlying database model.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.ServiceOptionContractFees", service = AopService.class)
public class ServiceOptionContractFeesLocalServiceImpl extends ServiceOptionContractFeesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceUtil</code>.
     */

    private static Log logger = LogFactoryUtil.getLog(ServiceOptionContractFeesLocalServiceImpl.class);


    /**
     * Finds all contract fee entries associated with a given service option. This method
     * is typically used to retrieve all fees for a particular service option, for
     * example, when displaying them to an administrator or processing them as part of a
     * billing routine.
     *
     * @param serviceOptionIndex The index of the service option whose contract fees are
     *            to be retrieved.
     * @return A list of ServiceOptionContractFees associated with the specified service
     *         option.
     *
     * @AIGeneratedComment.
     */
    public List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex)
    {
        List<ServiceOptionContractFees> optionFeesList = null;
        try
        {
            return (List) this.serviceOptionContractFeesPersistence.findByServiceOption(serviceOptionIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            optionFeesList = null;
        }
        return optionFeesList;
    }


    /**
     * Retrieves a specific service option contract fee entry based on the service option
     * index, GL code, and contract index. This method is used to locate a particular
     * contract fee entry that matches the given criteria, typically for display or
     * further processing.
     *
     * @param serviceOptionIndex The index of the service option to search within.
     * @param glCode The GL code associated with the contract fee.
     * @param contractIndex The index of the contract to which the fee is associated.
     * @return The matching ServiceOptionContractFees entry, or null if no match is found.
     * @throws SystemException If there is a system-level error during the search process.
     *
     * @AIGeneratedComment.
     */
    public ServiceOptionContractFees findByContractSpecificFee(long serviceOptionIndex, long glCode, long contractIndex) throws SystemException
    {
        FeesType feesTypeObj = FeesTypeLocalServiceUtil.findByGLCode((int) glCode);
        List<ServiceOptionContractFees> findByContractAndFeeType = this.serviceOptionContractFeesPersistence
                .findByContractSpecificFee(serviceOptionIndex, feesTypeObj.getFeeTypeIndex(), contractIndex, CompanyThreadLocal.getCompanyId());
        if (findByContractAndFeeType != null && !findByContractAndFeeType.isEmpty())
        {
            logger.debug(
                    "Service contract Fee found for service option " + serviceOptionIndex + " and fee type index " + feesTypeObj.getFeeTypeIndex());
            return findByContractAndFeeType.get(0);
        }
        else
        {
            return null;
        }
    }


    /**
     * Deletes all contract fees associated with a specific service option. This method is
     * typically called when a service option is being removed and all related contract
     * fees need to be cleaned up to maintain data integrity.
     *
     * @param serviceOptionIndex The index of the service option whose contract fees are
     *            to be deleted.
     * @throws SystemException If there is a system-level error during the deletion
     *             process.
     * @throws PortalException If there are issues specific to the portal's business
     *             logic.
     *
     * @AIGeneratedComment.
     */
    public void deleteServiceOptionContractFeesByServiceOption(long serviceOptionIndex) throws SystemException, PortalException
    {
        List<ServiceOptionContractFees> optionFeesList = ServiceOptionContractFeesLocalServiceUtil.findByServiceOption(serviceOptionIndex);
        if (optionFeesList != null && !optionFeesList.isEmpty())
        {
            for (ServiceOptionContractFees obj : optionFeesList)
            {
                ServiceOptionContractFeesLocalServiceUtil.deleteServiceOptionContractFees(obj.getServiceOptionContractFeeIndex());
            }
        }
    }


    /**
     * Clones the contract fees associated with an old service option to a new service
     * option. This method is used when creating a new service option that should inherit
     * the contract fees from an existing service option.
     *
     * @param oldServiceOptionIndex The index of the old service option whose contract
     *            fees are to be cloned.
     * @param newServiceOptionIndex The index of the new service option to which the
     *            contract fees will be associated.
     * @throws SystemException If there is a system-level error during the cloning
     *             process.
     * @throws PortalException If there are issues specific to the portal's business
     *             logic.
     *
     * @AIGeneratedComment.
     */
    public void cloneServiceOptionContractFees(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException, PortalException
    {
        List<ServiceOptionContractFees> optionFeesList = ServiceOptionContractFeesLocalServiceUtil.findByServiceOption(oldServiceOptionIndex);
        for (ServiceOptionContractFees obj : optionFeesList)
        {
            ServiceOptionContractFees cloneServiceOptionsFees = (ServiceOptionContractFees) obj.clone();
            cloneServiceOptionsFees
                    .setServiceOptionContractFeeIndex(Long.valueOf(CounterLocalServiceUtil.increment(ServiceOptionContractFees.class.getName())));
            cloneServiceOptionsFees.setServiceOptionIndex(Long.valueOf(newServiceOptionIndex));
            ServiceOptionContractFeesLocalServiceUtil.addServiceOptionContractFees(cloneServiceOptionsFees);
        }
    }
}
