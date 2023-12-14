/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.model.impl.BillsImpl;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.billing.service.base.BillsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the bills local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.billing.service.BillsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillsLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.billing.model.Bills",
	service = AopService.class
)
public class BillsLocalServiceImpl extends BillsLocalServiceBaseImpl {

    private static Log _log = LogFactoryUtil.getLog(BillsLocalServiceImpl.class);


    /**
     * Returns the bill object by bill index and user index.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @return the bills
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public Bills getBills(Long billIndex, long userIndex) throws PortalException, SystemException
    {
        return this.billsPersistence.findByBills(billIndex, userIndex);
    }
    
    /**
     * Returns the outstanding invoice of a subscriber.
     *   
     * @param userIndex the user index
     * @return the bills
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public List<Bills> getOutstandingInvociesOfSubscriber(long userIndex) throws PortalException, SystemException
    {
            DynamicQuery checkPaymentAgainstInvoiceQuery = BillsLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("paymentNumber").eq(0))
                    .add(PropertyFactoryUtil.forName("userIndex").eq(userIndex));
            List<Bills> paymentAgainstInvoiceList = (List) PaymentsLocalServiceUtil.dynamicQuery(checkPaymentAgainstInvoiceQuery);
           return paymentAgainstInvoiceList;
    }


    /**
     * Returns the bill amount.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @return the bill amount
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public float getBillAmount(Long billIndex, long userIndex) throws PortalException, SystemException
    {
        Bills bill = getBills(billIndex, userIndex);
        return (float) bill.getTotal();
    }


    public void checkIfPaymentAlreadyProcessed(Bills bill, long userIndex) throws AlepoRollBackException
    {
        try
        {
            DynamicQuery checkPaymentAgainstInvoiceQuery = PaymentsLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("paymentInfo2").eq(bill.getBillIndex() + ""))
                    .add(PropertyFactoryUtil.forName("userIndex").eq(userIndex));
            List<Payments> paymentAgainstInvoiceList = (List) PaymentsLocalServiceUtil.dynamicQuery(checkPaymentAgainstInvoiceQuery);
            if (paymentAgainstInvoiceList.size() != 0)
            {
                throw new AlepoRollBackException(BillingErrorKeys.KEY_PAYMENT_ALREADY_DONE_AGAINST_INVOICE, bill.getBillIndex() + "",
                        paymentAgainstInvoiceList.get(0).getPaymentNumber() + "");
            }
        }
        catch (SystemException ex)
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_PRINTMESSAGE, ex, ex.getMessage());
        }
    }


    public Bills getLastBill(long subscriberIndex)
    {
        DynamicQuery dynamicQuery = BillsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex));
        dynamicQuery.addOrder(OrderFactoryUtil.desc("createDate")).setLimit(0, 2);
        List<Bills> bills;
        try
        {
            bills = (List) BillsLocalServiceUtil.dynamicQuery(dynamicQuery);
            if (bills != null && bills.size() > 0)
            {
                return bills.get(0);
            }
        }
        catch (SystemException e)
        {
            _log.error(e);
        }
        _log.debug("returning empty payment Object");
        return new BillsImpl();
    }
    
    public List<Bills> fetchBillsBySubscriberIndex(long subscriberIndex) throws PortalException, SystemException
    {
        return billsPersistence.findByBillsBySubscriberIndex(subscriberIndex);
    }
    
    public List<Bills> getUnPaidBills(long subscriberIndex) throws SystemException
    {
        return billsPersistence.findByUnPaidAmount(subscriberIndex, 0d, true);
    }
}