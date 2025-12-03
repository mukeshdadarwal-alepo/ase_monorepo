package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchBillTestUsersException;
import com.alepo.se.crm.subscriber.model.BillTestUsers;
import com.alepo.se.crm.subscriber.service.base.BillTestUsersLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing BillTestUsers entities. This
 * class handles business logic associated with BillTestUsers entities, such as retrieving
 * relationships between users and targets, and other CRUD operations specific to the
 * BillTestUsers. It extends the BillTestUsersLocalServiceBaseImpl to inherit common
 * infrastructure tasks.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.BillTestUsers", service = AopService.class)
public class BillTestUsersLocalServiceImpl extends BillTestUsersLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.BillTestUsersLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.BillTestUsersLocalServiceUtil</code>.
     */

    /**
     * Retrieves a list of BillTestUsers entities associated with the specified
     * targetIndex. This method is typically used to obtain all user relations for a given
     * target. If there is a system error while retrieving the data, a SystemException is
     * thrown.
     * 
     * @param targetIndex the index of the target entity for which relations are to be
     *            retrieved
     * @return a list of BillTestUsers entities related to the given targetIndex
     * @throws SystemException if a system-level error occurs during retrieval
     *
     * @AIGeneratedComment.
     */
    public List<BillTestUsers> getRelationsByTargetIndex(long targetIndex) throws SystemException
    {
        return billTestUsersPersistence.findByTargetIndex(targetIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a BillTestUsers entity based on the provided targetIndex and userId. This
     * method is used to fetch the relationship information for a specific user and
     * target. If the BillTestUsers entity is not found, a NoSuchBillTestUsersException is
     * thrown.
     * 
     * @param targetIndex the index of the target entity
     * @param userIIndex the index of the user entity
     * @return the BillTestUsers entity corresponding to the given targetIndex and userId
     * @throws NoSuchBillTestUsersException if the BillTestUsers entity is not found
     * @throws SystemException if a system-level error occurs
     *
     * @AIGeneratedComment.
     */
    public BillTestUsers getRelationsByTargetIndexAndUserId(long targetIndex, long userIIndex) throws NoSuchBillTestUsersException, SystemException
    {
        return billTestUsersPersistence.findByTargetByTargetIndexAndUserIndex(targetIndex, userIIndex, CompanyThreadLocal.getCompanyId());
    }
}
