package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException;
import com.alepo.se.crm.subscriber.model.BillTestTarget;
import com.alepo.se.crm.subscriber.service.base.BillTestTargetLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing BillTestTarget entities.
 *
 * This class implements the business logic for adding, retrieving, updating, and deleting
 * BillTestTarget entities. It extends the base service class which provides the
 * connection to the persistence layer. This service should be used locally and not
 * remotely.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.BillTestTarget", service = AopService.class)
public class BillTestTargetLocalServiceImpl extends BillTestTargetLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.BillTestTargetLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.BillTestTargetLocalServiceUtil</code>.
     */

    /**
     * Retrieves a BillTestTarget entity based on its name.
     *
     * This method searches for a BillTestTarget entity with the specified name. If found,
     * it returns the entity, otherwise, it throws a NoSuchBillTestTargetException. If the
     * operation cannot be completed due to a system error, a SystemException is thrown.
     *
     * @param billTestTargetName The name of the BillTestTarget to retrieve.
     * @return The BillTestTarget entity with the specified name.
     * @throws SystemException If there is a system-level error that prevents the
     *             operation.
     * @throws NoSuchBillTestTargetException If no BillTestTarget is found with the given
     *             name.
     *
     * @AIGeneratedComment.
     */
    public BillTestTarget getByBillTestTargetName(String billTestTargetName) throws SystemException, NoSuchBillTestTargetException
    {
        return billTestTargetPersistence.findByBillTestTargetByTargetName(billTestTargetName, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Deletes the given BillTestTarget from the system.
     *
     * This method will remove the provided BillTestTarget entity from the data store. It
     * is expected to be used when a BillTestTarget is no longer needed or valid. If the
     * operation fails due to system-level issues, a SystemException will be thrown.
     *
     * @param billTestTarget The BillTestTarget entity to delete.
     * @return The deleted BillTestTarget entity.
     * @throws SystemException If there is a system-level error preventing the operation.
     *
     * @AIGeneratedComment.
     */
    public BillTestTarget deleteBillTestTarget(BillTestTarget billTestTarget) throws SystemException
    {
        DependentCheckUtil.getInstance().validateDependencies("billTestTarget", billTestTarget.getBillTestTargetName(), billTestTarget);
        return super.deleteBillTestTarget(billTestTarget);
    }
}
