package com.alepo.se.administrator.service.impl;

import com.alepo.se.administrator.model.OperationLimits;
import com.alepo.se.administrator.service.OperationLimitsLocalServiceUtil;
import com.alepo.se.administrator.service.OperationsHistoryLocalServiceUtil;
import com.alepo.se.administrator.service.base.OperationLimitsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides local service implementation for managing operation limits. This class extends
 * the base service implementation, adding business logic for handling the operation
 * limits that are enforced on different events and roles within the system. It serves as
 * a bridge between the raw data and the higher-level business logic that dictates how
 * operation limits are applied and managed.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.OperationLimits", service = AopService.class)
public class OperationLimitsLocalServiceImpl extends OperationLimitsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.administrator.service.OperationLimitsLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.administrator.service.OperationLimitsLocalServiceUtil</code>.
     */

    private static final Log logger = LogFactoryUtil.getLog(OperationLimitsLocalServiceImpl.class);


    /**
     * Determines if an operation exists for a given operations event index. This method
     * is a fundamental check used to confirm the presence of an operation within the
     * system's event index, which is a precursor to many operation-related tasks.
     *
     * @param operationsEventIndex The index of the operations event to check.
     * @return true if the operation exists, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isOperationExist(long operationsEventIndex)
    {
        try
        {
            List<OperationLimits> listObj = operationLimitsPersistence.findByOperationsEvent(operationsEventIndex, CompanyThreadLocal.getCompanyId());
            if (listObj != null && listObj.size() > 0)
                return true;
        }
        catch (SystemException e)
        {
            logger.trace(e.getMessage());
        }
        return false;
    }


    /**
     * Checks if a configuration exists for a given event and role ID. This method is used
     * to verify the existence of operation limit configurations tied to a specific event
     * and role, which is critical for enforcing access controls and operational
     * constraints.
     *
     * @param operationsEventIndex The index of the operations event.
     * @param roleId The role ID to check the configuration against.
     * @return true if a matching configuration exists, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isConfigurationExistForEventAndRoleId(long operationsEventIndex, long roleId)
    {
        try
        {
            List<OperationLimits> listObj = getListByEventAndRoleId(operationsEventIndex, roleId);
            if (listObj != null && listObj.size() > 0)
                return true;
        }
        catch (SystemException e)
        {
            logger.trace(e.getMessage());
        }
        return false;
    }


    /**
     * Checks if a configuration exists for a given limit type and event. This method
     * serves as a boolean check to quickly ascertain the presence of operation limit
     * configurations that match a specific event and limit type, which is essential for
     * validation before performing certain operations.
     *
     * @param operationsEventIndex The index of the operations event.
     * @param applyLimitFor The limit type to check for.
     * @return true if a matching configuration exists, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isConfigurationExistForLimitTypeAndEvent(long operationsEventIndex, int applyLimitFor)
    {
        try
        {
            List<OperationLimits> listObj = getListByEventAndLimitType(operationsEventIndex, applyLimitFor);
            if (listObj != null && listObj.size() > 0)
                return true;
        }
        catch (SystemException e)
        {
            logger.trace(e.getMessage());
        }
        return false;
    }


    /**
     * Retrieves a list of OperationLimits based on a specific event and limit type. This
     * method is crucial for determining the limitations that are applied to certain
     * operations based on their event index and the type of limit that is being enforced.
     *
     * @param operationsEventIndex The index of the operations event.
     * @param applyLimitFor The type of limit to apply, often represented as an integer
     *            constant.
     * @return A list of OperationLimits objects that match the event index and limit
     *         type.
     * @throws SystemException If there's an issue accessing the data source.
     *
     * @AIGeneratedComment.
     */
    public List<OperationLimits> getListByEventAndLimitType(long operationsEventIndex, int applyLimitFor) throws SystemException
    {
        DynamicQuery dynamicQuery = OperationLimitsLocalServiceUtil.dynamicQuery();
        dynamicQuery.add(PropertyFactoryUtil.forName("operationsEventIndex").eq(operationsEventIndex));
        dynamicQuery.add(PropertyFactoryUtil.forName("applyLimitFor").eq(applyLimitFor));
        List list = OperationsHistoryLocalServiceUtil.dynamicQuery(dynamicQuery);
        return list;
    }


    /**
     * Retrieves a list of OperationLimits based on a specific event and role ID. This
     * method is used to fetch all operation limits that are associated with a given event
     * and are applicable to a specific role, aiding in permission and restriction
     * management.
     *
     * @param operationsEventIndex The index of the operations event.
     * @param roleId The ID of the role to filter the operation limits by.
     * @return A list of OperationLimits objects that match the event index and role ID.
     * @throws SystemException If there's an issue accessing the data source.
     *
     * @AIGeneratedComment.
     */
    public List<OperationLimits> getListByEventAndRoleId(long operationsEventIndex, long roleId) throws SystemException
    {
        DynamicQuery dynamicQuery = OperationLimitsLocalServiceUtil.dynamicQuery();
        dynamicQuery.add(PropertyFactoryUtil.forName("operationsEventIndex").eq(operationsEventIndex));
        dynamicQuery.add(PropertyFactoryUtil.forName("roleId").eq(roleId));
        List list = OperationsHistoryLocalServiceUtil.dynamicQuery(dynamicQuery);
        return list;
    }
}
