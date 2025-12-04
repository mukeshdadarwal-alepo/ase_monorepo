package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.service.ServiceAllowanceLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.ServiceAllowanceLocalServiceBaseImpl;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Provides a concrete implementation of the ServiceAllowanceLocalService interface. This
 * class implements the business logic for service allowances and extends the base service
 * implementation to provide local service functionality specific to service allowances.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.ServiceAllowance", service = AopService.class)
public class ServiceAllowanceLocalServiceImpl extends ServiceAllowanceLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.ServiceAllowanceLocalService</code> via injection
     * or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.ServiceAllowanceLocalServiceUtil</code>.
     */

    /**
     * A thread-safe map to store lists of service allowances indexed by service option
     * IDs. This map is used to cache service allowance data for quick access.
     *
     * @AIGeneratedComment.
     */
    private static final Log logger = LogFactoryUtil.getLog(ServiceAllowanceLocalServiceImpl.class);
    private static Map<Long, List<ServiceAllowance>> allServiceAllowanceListMap = new ConcurrentHashMap<Long, List<ServiceAllowance>>();


    /**
     * Retrieves all service banks associated with a given service option. This method
     * fetches a list of all service allowance banks linked to a specific service option.
     *
     * @param serviceOptionIndex The index of the service option for which to retrieve the
     *            banks.
     * @return A list of service allowance banks associated with the specified service
     *         option.
     * @throws SystemException if there is an error during the retrieval process.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServiceAllowance> getServiceOptionBanks(long serviceOptionIndex) throws SystemException
    {
        if (allServiceAllowanceListMap.isEmpty() || !allServiceAllowanceListMap.containsKey(serviceOptionIndex))
        {
            synchronized (allServiceAllowanceListMap)
            {
                allServiceAllowanceListMap.put(serviceOptionIndex,
                        serviceAllowancePersistence.findByServiceOptionIndex(serviceOptionIndex, CompanyThreadLocal.getCompanyId()));
            }
        }
        return allServiceAllowanceListMap.get(serviceOptionIndex);
    }


    /**
     * Retrieves a specific service bank based on the bank type and service option
     * indices. This method fetches a single service allowance bank from the system using
     * its identifying indices.
     *
     * @param bankTyeIndex The index of the bank type.
     * @param serviceOptionIndex The index of the service option.
     * @return The retrieved service allowance bank object, or null if not found.
     * @throws SystemException if there is an error during the retrieval process.
     *
     * @AIGeneratedComment.
     */
    public ServiceAllowance getServiceBank(Long bankTyeIndex, Long serviceOptionIndex) throws SystemException
    {
        List<ServiceAllowance> serviceAllowanceList = this.serviceAllowancePersistence.findByServiceOptionAndBankType(serviceOptionIndex,
                bankTyeIndex, CompanyThreadLocal.getCompanyId());
        if (serviceAllowanceList.size() > 0)
        {
            return serviceAllowanceList.get(0);
        }
        else
        {
            return null;
        }
    }


    /**
     * Deletes all service banks associated with the specified service option. This method
     * removes all service allowance banks linked to a service option from persistent
     * storage.
     *
     * @param serviceOptionIndex The index of the service option whose banks are to be
     *            deleted.
     * @throws SystemException if there is an error during the deletion process.
     *
     * @AIGeneratedComment.
     */
    public void serviceBanksDelete(Long serviceOptionIndex) throws SystemException
    {
        List<ServiceAllowance> ServiceAllowances = getServiceOptionBanks(serviceOptionIndex);
        if (ServiceAllowances.size() > 0)
        {
            for (ServiceAllowance serviceAllowance : ServiceAllowances)
            {
                ServiceAllowanceLocalServiceUtil.deleteServiceAllowance(serviceAllowance);
            }
        }
    }


    /**
     * Adds a new service bank with the specified value to a service option. This method
     * creates a new service allowance bank and associates it with the given service
     * option.
     *
     * @param bankValue The value to assign to the new service bank.
     * @param serviceOptionIndex The index of the service option to which the new bank
     *            will be added.
     * @return The newly created service allowance bank object.
     * @throws SystemException if there is an error during the creation process.
     * @throws AlepoRollBackException if a rollback occurs during the process.
     * @throws PortalException if a portal-specific exception occurs.
     *
     * @AIGeneratedComment.
     */
    public ServiceAllowance serviceBankAdd(String bankValue, Long serviceOptionIndex) throws SystemException, AlepoRollBackException, PortalException
    {
        String bankValues[] = bankValue.split(":");
        if (bankValues.length == 7)
        {
            // code to check if record already exist with banktype index and serviec
            // option index.
            boolean isNew = false;
            ServiceAllowance serviceAllowance = ServiceAllowanceLocalServiceUtil.getServiceBank(Long.parseLong(bankValues[0]), serviceOptionIndex);
            if (serviceAllowance == null)
            {
                isNew = true;
                serviceAllowance = createServiceAllowance(CounterLocalServiceUtil.increment(ServiceAllowance.class.getName()));
                serviceAllowance.setServiceOptionIndex(serviceOptionIndex);
                serviceAllowance.setBankTypeIndex(Long.parseLong(bankValues[0]));
            }
            String unlimited = bankValues[1];
            if (StringUtils.equalsIgnoreCase(unlimited, "1"))
            {
                serviceAllowance.setIsUnlimited(true);
                serviceAllowance.setCreditValue(0);
                Map<String, String> creditLimit1 = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "CreditLimit");
                String serviceUnitType = BankTypesLocalServiceUtil.getBankTypes(Long.parseLong(bankValues[0])).getServiceUnitType();
                if (serviceUnitType.contains("Volume"))
                {
                    serviceAllowance.setCreditLimit(Long.parseLong(creditLimit1.get("DataCreditLimit")));
                }
                else
                {
                    serviceAllowance.setCreditLimit(Long.parseLong(creditLimit1.get("NonDataCreditLimit")));
                }
            }
            else
            {
                serviceAllowance.setIsUnlimited(false);
                serviceAllowance.setCreditValue(Long.parseLong(bankValues[2]));
                serviceAllowance.setCreditLimit(Long.parseLong(bankValues[3]));
            }
            serviceAllowance.setValidity((Long.parseLong(bankValues[4])));
            serviceAllowance.setRollOverRule(bankValues[5]);
            serviceAllowance.setRolloverpoliciesindex((Long.parseLong(bankValues[6])));
            if (isNew)
            {
                return ServiceAllowanceLocalServiceUtil.addServiceAllowance(serviceAllowance);
            }
            else
            {
                return ServiceAllowanceLocalServiceUtil.updateServiceAllowance(serviceAllowance);
            }
        }
        else
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_INCORRECT_BANK_VALUES);
        }
    }


    /**
     * Clones the service allowance from one service option to another. This method copies
     * the allowance configurations from an existing service option to a new one.
     *
     * @param oldServiceOptionIndex The index of the service option from which to clone
     *            allowances.
     * @param newServiceOptionIndex The index of the service option to which the
     *            allowances will be cloned.
     * @throws SystemException if there is an error during the cloning process.
     *
     * @AIGeneratedComment.
     */
    public void cloneServiceAllowance(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException
    {
        List<ServiceAllowance> serviceAllowances = getServiceOptionBanks(oldServiceOptionIndex);
        for (ServiceAllowance serviceAllowance : serviceAllowances)
        {
            ServiceAllowance cloneServiceAllowance = (ServiceAllowance) serviceAllowance.clone();
            cloneServiceAllowance.setServiceOptionIndex(newServiceOptionIndex);
            cloneServiceAllowance.setServiceAllowanceIndex(CounterLocalServiceUtil.increment(ServiceAllowance.class.getName()));
            ServiceAllowanceLocalServiceUtil.addServiceAllowance(cloneServiceAllowance);
        }
    }


    /**
     * Adds a new service allowance to the system. This method creates a new record for
     * the service allowance in the persistent storage.
     *
     * @param serviceAllowance The service allowance object to add.
     * @return The newly created service allowance object.
     * @throws SystemException if there is an error during the creation process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ServiceAllowance addServiceAllowance(ServiceAllowance serviceAllowance) throws SystemException
    {
        clearCache();
        return super.addServiceAllowance(serviceAllowance);
    }


    /**
     * Updates the provided service allowance in the system. This method applies the
     * changes made to the service allowance object to the persistent storage.
     *
     * @param serviceAllowance The service allowance object with updated information.
     * @return The updated service allowance object reflecting the changes.
     * @throws SystemException if there is an error during the update process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ServiceAllowance updateServiceAllowance(ServiceAllowance serviceAllowance) throws SystemException
    {
        clearCache();
        return super.updateServiceAllowance(serviceAllowance);
    }


    /**
     * Deletes the specified service allowance from the system. This method removes the
     * service allowance record from persistent storage.
     *
     * @param serviceAllowance The service allowance to delete.
     * @return The deleted service allowance object.
     * @throws SystemException if there is an error during the deletion process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ServiceAllowance deleteServiceAllowance(ServiceAllowance serviceAllowance) throws SystemException
    {
        clearCache();
        return super.deleteServiceAllowance(serviceAllowance);
    }


    /**
     * Clears the cache of service allowances. This method should be called when the
     * cached data is no longer valid or needs to be refreshed.
     *
     * @AIGeneratedComment.
     */
    public void clearCache()
    {
        synchronized (allServiceAllowanceListMap)
        {
            logger.debug("Clear ServiceAllowance cache...");
            allServiceAllowanceListMap.clear();
        }
    }
}
