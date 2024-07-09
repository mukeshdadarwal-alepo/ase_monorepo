package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.model.DispatchOrderDetail;
import com.alepo.se.crm.inventory.service.base.DispatchOrderDetailLocalServiceBaseImpl;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;
import java.util.Optional;

import org.osgi.service.component.annotations.Component;


/**
 * The DispatchOrderDetailLocalServiceImpl class provides the local service implementation
 * for managing dispatch order details. It extends the base service implementation to
 * provide concrete methods for CRUD operations on dispatch order details within the
 * system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.DispatchOrderDetail", service = AopService.class)
public class DispatchOrderDetailLocalServiceImpl extends DispatchOrderDetailLocalServiceBaseImpl
{

    /**
     * Retrieves a list of DispatchOrderDetail records associated with a given dispatch
     * order index. This method fetches all the dispatch order details related to a
     * specific dispatch order from the persistent store, which can be used for further
     * processing or display.
     *
     * @param dispatchOrderIndex The index of the dispatch order to retrieve details for.
     * @return A list of DispatchOrderDetail objects.
     * @throws SystemException If there is a system-level error during data retrieval.
     *
     * @AIGeneratedComment.
     */
    public List<DispatchOrderDetail> getDispatchOrderDetails(long dispatchOrderIndex) throws SystemException
    {
        return dispatchOrderDetailPersistence.findByDispatchOrderIndex(dispatchOrderIndex);
    }


    /**
     * Adds a new DispatchOrderDetail to the persistent store. This method is used to
     * create and store a new dispatch order detail record. It ensures that the dispatch
     * order detail is properly saved in the system's data store.
     *
     * @param dispatchOrderDetail The DispatchOrderDetail object to add.
     * @return The DispatchOrderDetail object that was added, with updated persistent
     *         information.
     *
     * @AIGeneratedComment.
     */
    public DispatchOrderDetail addDispatchOrderDetail(DispatchOrderDetail dispatchOrderDetail)
    {
        dispatchOrderDetail.setDeviceType(
                Optional.ofNullable(dispatchOrderDetail.getDeviceType()).filter(deviceType -> !deviceType.isBlank()).orElse(StringPool.SPACE));
        return super.addDispatchOrderDetail(dispatchOrderDetail);
    }
}