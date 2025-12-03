package com.alepo.se.administrator.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.base.OperationsEventLocalServiceBaseImpl;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The OperationsEventLocalServiceImpl class provides a concrete implementation of the
 * OperationsEventLocalService interface. This class is responsible for managing
 * operations events within the system, including CRUD operations and any business logic
 * associated with these events. It acts as a service layer between the application and
 * the data access layer, ensuring that business rules are enforced and data integrity is
 * maintained.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.OperationsEvent", service = AopService.class)
public class OperationsEventLocalServiceImpl extends OperationsEventLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.administrator.service.OperationsEventLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.administrator.service.OperationsEventLocalServiceUtil</code>.
     */

    private static final Log logger = LogFactoryUtil.getLog(OperationsEventLocalServiceImpl.class);


    /**
     * Retrieves an OperationsEvent object based on a given command name. This method is
     * used to fetch the details of an operations event, such as the event's operation
     * code, associated entity classes, and fields to update, based on the command name.
     *
     * @param commandName The name of the command for which to retrieve the
     *            OperationsEvent.
     * @return The OperationsEvent object corresponding to the given command name.
     * @throws NoSuchOperationsEventException If no OperationsEvent is found for the given
     *             command name.
     * @throws SystemException If there is a system-level error accessing the data.
     *
     * @AIGeneratedComment.
     */
    public OperationsEvent getOperationsEvent(String commandName) throws NoSuchOperationsEventException, SystemException
    {
        return this.operationsEventPersistence.findByCommandName(commandName, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a string representing the fields that need to be updated for a given
     * operation code. This method is typically used to determine which fields of an
     * entity need to be changed as part of an operation.
     *
     * @param operationCode The code representing the operation for which to fetch the
     *            fields to update.
     * @return A string representing the fields to be updated, or an empty string if no
     *         updates are necessary.
     * @throws NoSuchOperationsEventException If the operation code provided does not
     *             correspond to any known operation.
     * @throws SystemException If there is a system-level error retrieving the
     *             information.
     *
     * @AIGeneratedComment.
     */
    public String getFieldsToUpdate(String operationCode) throws NoSuchOperationsEventException, SystemException
    {
        OperationsEvent operationEvent = getOperationsEvent(operationCode);
        return operationEvent.getFieldsUpdated();
    }


    /**
     * Retrieves a comma-separated string of entity classes associated with a given
     * operation code. This method is used to understand which entities are impacted by a
     * particular operation.
     *
     * @param operationCode The code representing the operation for which to fetch
     *            associated entity classes.
     * @return A string containing a comma-separated list of entity class names.
     * @throws NoSuchOperationsEventException If the operation code provided does not
     *             correspond to any known operation.
     * @throws SystemException If there is a system-level error accessing the data.
     * @throws AlepoRollBackException If a rollback occurs due to a transaction failure.
     *
     * @AIGeneratedComment.
     */
    public String getEntityClasses(String operationCode) throws NoSuchOperationsEventException, SystemException, AlepoRollBackException
    {
        OperationsEvent operationEvent = getOperationsEvent(operationCode);
        String enityClass = operationEvent.getEntityClass();
        if (StringUtils.isBlank(enityClass))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_OPERATION_EVENT_NOT_CONFIGURED);
        }
        return enityClass;
    }


    /**
     * Updates an existing OperationsEvent record in the system. This method takes an
     * OperationsEvent object as a parameter and attempts to update the corresponding
     * record in the data store. If the update is successful, the updated OperationsEvent
     * object is returned.
     *
     * @param operationsEvent The OperationsEvent object containing the updated fields.
     * @return The updated OperationsEvent object reflecting the changes made.
     * @throws SystemException If there is a system-level error preventing the update
     *             operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public OperationsEvent updateOperationsEvent(OperationsEvent operationsEvent) throws SystemException
    {
        OperationsEvent operationsEventObj = super.updateOperationsEvent(operationsEvent);
        return operationsEventObj;
    }
}
