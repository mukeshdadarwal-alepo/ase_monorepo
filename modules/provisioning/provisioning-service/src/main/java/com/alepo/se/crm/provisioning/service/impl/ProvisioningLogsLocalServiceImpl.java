package com.alepo.se.crm.provisioning.service.impl;

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException;
import com.alepo.se.crm.provisioning.model.ProvisioningLogs;
import com.alepo.se.crm.provisioning.service.base.ProvisioningLogsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The ProvisioningLogsLocalServiceImpl class provides a local service implementation for
 * managing provisioning logs. This class handles the data access and manipulation of
 * provisioning logs, allowing for the recording, retrieval, and deletion of log entries
 * related to user provisioning activities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.provisioning.model.ProvisioningLogs", service = AopService.class)
public class ProvisioningLogsLocalServiceImpl extends ProvisioningLogsLocalServiceBaseImpl
{

    private static final String COMPANY_MISMATCH_MESSAGE = "ProvisioningLogs entity does not belong to the current company";
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.provisioning.service.ProvisioningLogsLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.provisioning.service.ProvisioningLogsLocalServiceUtil</code>
     * .
     */


    /**
     * Acquires a provisioning log entry based on the provisioningTransactionId and the
     * userIndex. This method is used to obtain logs associated with a particular user and
     * transaction, which is helpful for user-centric analysis and reporting.
     * 
     * @param provisioningTransactionId The identifier of the provisioning transaction to
     *            look up.
     * @param userIndex The user index related to the transaction.
     * @return The corresponding ProvisioningLogs object or null if no such entry exists.
     *
     * @AIGeneratedComment.
     */
    public ProvisioningLogs getByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex)
            throws NoSuchProvisioningLogsException, SystemException
    {
        return provisioningLogsPersistence.findByProvisioningTransactionIdAndUserIndex(provisioningTransactionId, userIndex,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a provisioning log entry based on a combination of
     * provisioningTransactionId, userIndex, and dateOfProvisioning. This method is useful
     * when a precise log entry needs to be fetched, such as for detailed auditing or
     * troubleshooting.
     * 
     * @param provisioningTransactionId The transaction ID of the provisioning log.
     * @param userIndex The index of the user associated with the log entry.
     * @param dateOfProvisioning The date when the provisioning occurred.
     * @return The ProvisioningLogs entry that matches all the given parameters, or throws
     *         an exception if not found.
     * @throws NoSuchProvisioningLogsException If no matching provisioning log is found.
     * @throws SystemException If a system-level error occurs during retrieval.
     *
     * @AIGeneratedComment.
     */
    public ProvisioningLogs getByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning) throws NoSuchProvisioningLogsException, SystemException
    {
        return provisioningLogsPersistence.findByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId, userIndex,
                dateOfProvisioning, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Obtains a provisioning log entry using the unique provisioningTransactionId. This
     * method is essential for operations that require referencing a specific provisioning
     * action.
     * 
     * @param provisioningTransactionId The unique identifier for the provisioning
     *            transaction.
     * @return The ProvisioningLogs object associated with the given transaction ID, or
     *         throws an exception if not found.
     * @throws NoSuchProvisioningLogsException If the provisioning log with the specified
     *             ID does not exist.
     * @throws SystemException If a system-level error occurs during retrieval.
     *
     * @AIGeneratedComment.
     */
    public ProvisioningLogs getByProvisioningTransactionId(String provisioningTransactionId) throws NoSuchProvisioningLogsException, SystemException
    {
        return provisioningLogsPersistence.findByProvisioningTransactionId(provisioningTransactionId, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Fetches a list of provisioning logs for a specific user and transaction index. This
     * method is used to trace the provisioning activities performed for a user within a
     * particular transaction scope.
     * 
     * @param userindex The index identifying the user whose logs are to be retrieved.
     * @param serviceTransactionIndex The index of the service transaction to filter the
     *            logs.
     * @return A list of ProvisioningLogs entries matching the criteria, or an empty list
     *         if no logs are found.
     *
     * @AIGeneratedComment.
     */
    public List<ProvisioningLogs> getByUserIndexAndTransactionIndex(long userindex, long serviceTransactionIndex)
            throws NoSuchProvisioningLogsException, SystemException
    {
        return provisioningLogsPersistence.findByUserIndexAndTransactionIndex(userindex, serviceTransactionIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a provisioning log entry based on the provided provisioningLogIndex and
     * dateOfProvisioning. This method is typically used for audit purposes or to review
     * the details of a specific provisioning action.
     * 
     * @param provisioningLogIndex The index of the provisioning log to retrieve.
     * @param dateOfProvisioning The date associated with the provisioning log entry.
     * @return The ProvisioningLogs object containing the log details, or null if no
     *         matching log is found.
     *
     * @AIGeneratedComment.
     */
    public ProvisioningLogs getProvisioningLogs(long provisioningLogIndex, Date dateOfProvisioning)
            throws NoSuchProvisioningLogsException, SystemException, PortalException
    {
        return provisioningLogsPersistence.findByProvisioningIndexAndDate(provisioningLogIndex, dateOfProvisioning,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Deletes the provisioning logs identified by provisioningLogIndex and
     * dateOfProvisioning. This method is used to purge logs that are older or no longer
     * relevant to current system state.
     * 
     * @param provisioningLogIndex The index of the provisioning log to delete.
     * @param dateOfProvisioning The date of the provisioning log to use for identifying
     *            the log to delete.
     * @throws SystemException If there is a system-level error during the deletion
     *             process.
     * @throws PortalException If there is an issue specific to the portal during the
     *             deletion process.
     *
     * @AIGeneratedComment.
     */
    public void deleteProvisioningLogs(long provisioningLogIndex, long dateOfProvisioning) throws SystemException, PortalException
    {
        provisioningLogsLocalService.deleteProvisioningLogs(provisioningLogIndex);
    }


    public ProvisioningLogs updateProvisioningLogs(ProvisioningLogs provisioningLogs, long companyId)
    {
        if (provisioningLogs.getCompanyId() == 0)
        {
            provisioningLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (provisioningLogs.getCompanyId() != companyId)
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateProvisioningLogs(provisioningLogs);
    }


    public ProvisioningLogs getProvisioningLogs(long provisioningLogIndex, long companyId) throws PortalException
    {
        return provisioningLogsPersistence.findByProvisioningIndexAndCompanyId(provisioningLogIndex, companyId);
    }
}
