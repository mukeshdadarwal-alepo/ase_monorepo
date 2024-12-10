package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.model.DispatchOrderDetail;
import com.alepo.se.crm.inventory.service.base.DispatchOrderDetailLocalServiceBaseImpl;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;
import java.util.Optional;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing DispatchOrderDetail entities.
 * This class handles the business logic for adding, updating, and retrieving dispatch
 * order details. It extends the base service implementation to leverage common
 * functionality.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.DispatchOrderDetail", service = AopService.class)
public class DispatchOrderDetailLocalServiceImpl extends DispatchOrderDetailLocalServiceBaseImpl
{

    /**
     * Retrieves a list of DispatchOrderDetail objects associated with a specific dispatch
     * order index.
     *
     * @param dispatchOrderIndex The index of the dispatch order whose details are to be
     *            retrieved.
     * @return A list of DispatchOrderDetail objects related to the specified dispatch
     *         order index.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public List<DispatchOrderDetail> getDispatchOrderDetails(long dispatchOrderIndex) throws SystemException
    {
        return dispatchOrderDetailPersistence.findByDispatchOrderIndex(dispatchOrderIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Adds a new DispatchOrderDetail to the system.
     *
     * @param dispatchOrderDetail The DispatchOrderDetail object to be added.
     * @return The DispatchOrderDetail object that was added, with updated information
     *         (such as generated ID).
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