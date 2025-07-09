package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.ServiceOptionsFeesLocalServiceBaseImpl;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Implements the local service for managing service option fees. This class provides the
 * business logic to create, update, delete, and retrieve service option fees. It serves
 * as the bridge between the data access layer and the business logic layer.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.ServiceOptionsFees", service = AopService.class)
public class ServiceOptionsFeesLocalServiceImpl extends ServiceOptionsFeesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil</code>.
     */

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Retrieves a list of reference columns from a specified reference table. This method
     * is typically used to obtain metadata about the columns of a table for dynamic
     * processing or validation purposes.
     *
     * @param referenceTable The name of the reference table from which to retrieve the
     *            column information.
     * @return A list of Objects representing the reference columns of the specified
     *         table.
     * @throws SystemException If retrieving the reference columns fails due to a
     *             system-level error.
     *
     * @AIGeneratedComment.
     */
    public List<Object> getReferenceColumns(String referenceTable) throws SystemException
    {
        String query = SqlQueriesUtil.getInstance().getQuery("PRODUCT_CATALOG.REFERENCE_TABLE.SELECT_ALL");
        query = query.replace("${TABLE_NAME}", referenceTable);
        List<Object> columnList_ = CustomQueryLocalServiceUtil.queryResultSet(query, 1000);
        if (columnList_ != null && !columnList_.isEmpty())
        {
            return columnList_;
        }
        return null;
    }


    /**
     * Retrieves a list of service option fees for a specific service option index and fee
     * category. This method filters the fees by the given service option and the
     * specified fee category.
     *
     * @param serviceOptionIndex The index of the service option whose fees are to be
     *            retrieved.
     * @param feeCategory The category to filter the fees by.
     * @return A list of ServiceOptionsFees objects that match the service option index
     *         and fee category.
     *
     * @AIGeneratedComment.
     */
    public List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(long serviceOptionIndex, int feeCategory)
    {
        try
        {
            logger.info("Searching for Service Option Fees with service option index " + serviceOptionIndex + " and fee category " + feeCategory);
            return serviceOptionsFeesPersistence.findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.error("An error occurred while finding Service Options Fees: " + e.getMessage());
            return null;
        }
    }


    /**
     * Retrieves a list of service option fees for a given service option index. This
     * method is used to fetch all fees associated with a specific service option.
     *
     * @param serviceOptionIndex The index of the service option whose fees are to be
     *            retrieved.
     * @return A list of ServiceOptionsFees objects associated with the given service
     *         option index.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServiceOptionsFees> findByServiceOption(long serviceOptionIndex)
    {
        List<ServiceOptionsFees> optionFeesList = null;
        try
        {
            return (List) this.serviceOptionsFeesPersistence.findByServiceOption(serviceOptionIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            optionFeesList = null;
        }
        return optionFeesList;
    }


    /**
     * Finds a service option fee by its service option index and fee type index. This
     * method is used to retrieve a specific fee associated with a service option and a
     * particular fee type.
     *
     * @param serviceOptionIndex The index of the service option for which the fee is
     *            being retrieved.
     * @param feeTypeIndex The index of the fee type to match.
     * @return The ServiceOptionsFees object matching the service option and fee type
     *         indices, or null if not found.
     * @throws SystemException If retrieving the service option fee fails due to a
     *             system-level error.
     *
     * @AIGeneratedComment.
     */
    public ServiceOptionsFees findByServiceOptionAndFeeType(long serviceOptionIndex, long feeTypeIndex) throws SystemException
    {
        try
        {
            logger.trace("Service Option Fee found for service option " + serviceOptionIndex + " and fee type index " + feeTypeIndex);
            return serviceOptionsFeesPersistence.findByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    /**
     * Retrieves a service option fee by matching the service option index and the fee
     * type's general ledger (GL) code. This method is used to find a specific fee
     * associated with a service option that corresponds to a given GL code.
     *
     * @param serviceOptionIndex The index of the service option for which the fee is
     *            being retrieved.
     * @param glCode The general ledger code of the fee type to match.
     * @return The ServiceOptionsFees object matching the service option index and GL
     *         code, or null if not found.
     * @throws SystemException If retrieving the service option fee fails due to a
     *             system-level error.
     *
     * @AIGeneratedComment.
     */
    public ServiceOptionsFees findByServiceOptionAndFeeTypeGLCode(long serviceOptionIndex, int glCode) throws SystemException
    {
        FeesType feesTypeObj = FeesTypeLocalServiceUtil.findByGLCode(glCode);
        return findByServiceOptionAndFeeType(serviceOptionIndex, feesTypeObj.getFeeTypeIndex());
    }


    /**
     * Updates the details of a specific service option fee. This method allows for
     * modifying the fee amount, the pricing column, the multiplier, the formulation flag,
     * and the fee category for a given service option and fee type.
     *
     * @param serviceOptionIndex The index of the service option for which the fee is
     *            being updated.
     * @param feeTypeIndex The index of the fee type being updated.
     * @param feeAmount The new fee amount to be set.
     * @param optionFeePriceColumn The column name where the fee price is to be updated.
     * @param feeMultiplier The multiplier to be applied to the fee amount.
     * @param formulateFeeFlag A flag indicating whether the fee should be formulated.
     * @param feeCategory The category of the fee being updated.
     * @return The updated ServiceOptionsFees object reflecting the changes made.
     * @throws SystemException If updating the service option fees fails due to a
     *             system-level error.
     *
     * @AIGeneratedComment.
     */
    public ServiceOptionsFees updateServiceOptionsFees(long serviceOptionIndex, long feeTypeIndex, double feeAmount, String optionFeePriceColumn,
            double feeMultiplier, boolean formulateFeeFlag, int feeCategory) throws SystemException
    {
        ServiceOptionsFees serviceOptionsFeesObj = findByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex);
        boolean isNew = false;
        if (serviceOptionsFeesObj == null)
        {
            logger.trace("New Service option fee type found, So we will add this.");
            isNew = true;
            serviceOptionsFeesObj = createServiceOptionsFees(CounterLocalServiceUtil.increment(ServiceOptionsFees.class.getName()));
            serviceOptionsFeesObj.setServiceOptionIndex(serviceOptionIndex);
            serviceOptionsFeesObj.setFeeTypeIndex(feeTypeIndex);
            serviceOptionsFeesObj.setFeeAmount(feeAmount);
        }
        else
        {
            logger.trace("Update Service option fee type amount.");
            serviceOptionsFeesObj.setFeeAmount(feeAmount);
        }
        if (optionFeePriceColumn != null && serviceOptionsFeesObj != null)
        {
            logger.trace("Update Service option fee price identifier.");
            serviceOptionsFeesObj.setReferenceColumn(optionFeePriceColumn);
            serviceOptionsFeesObj.setFeeMultiplier(feeMultiplier);
        }
        serviceOptionsFeesObj.setFeeType(formulateFeeFlag);
        serviceOptionsFeesObj.setFeeCategory(feeCategory);
        if (isNew)
        {
            logger.debug("New Service option added for fee type index " + feeTypeIndex + " and amount will be " + feeAmount);
            return ServiceOptionsFeesLocalServiceUtil.addServiceOptionsFees(serviceOptionsFeesObj);
        }
        else
        {
            logger.debug("Update Service option fee type with amount. " + feeAmount);
            return ServiceOptionsFeesLocalServiceUtil.updateServiceOptionsFees(serviceOptionsFeesObj);
        }
    }


    /**
     * Clones the service option fees from an existing service option to a new service
     * option. This method is used to duplicate all fees associated with one service
     * option to another, effectively copying the fee structure.
     *
     * @param oldServiceOptionIndex The index of the existing service option whose fees
     *            are to be cloned.
     * @param newServiceOptionIndex The index of the new service option to which the fees
     *            will be cloned.
     * @throws SystemException If cloning the service option fees fails due to a
     *             system-level error.
     *
     * @AIGeneratedComment.
     */
    public void cloneServiceOptionFees(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException
    {
        List<ServiceOptionsFees> serviceOptionsFees = this.serviceOptionsFeesPersistence.findByServiceOption(Long.valueOf(oldServiceOptionIndex),
                CompanyThreadLocal.getCompanyId());
        for (ServiceOptionsFees serviceOptionsFee : serviceOptionsFees)
        {
            ServiceOptionsFees cloneServiceOptionsFees = (ServiceOptionsFees) serviceOptionsFee.clone();
            cloneServiceOptionsFees.setServiceOptionFeeIndex(Long.valueOf(CounterLocalServiceUtil.increment(ServiceOptionsFees.class.getName())));
            cloneServiceOptionsFees.setServiceOptionIndex(Long.valueOf(newServiceOptionIndex));
            ServiceOptionsFeesLocalServiceUtil.addServiceOptionsFees(cloneServiceOptionsFees);
        }
    }
}
