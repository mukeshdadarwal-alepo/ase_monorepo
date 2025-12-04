package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.crm.billing.model.ManualBilling;
import com.alepo.se.crm.billing.service.ManualBillingLocalServiceUtil;
import com.alepo.se.crm.billing.service.base.ManualBillingLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Date;

import org.osgi.service.component.annotations.Component;


/**
 * Provides local service implementation for manual billing operations. This class handles
 * the business logic associated with manual billing entries, such as adding, updating,
 * and querying billing records for subscribers.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.ManualBilling", service = AopService.class)
public class ManualBillingLocalServiceImpl extends ManualBillingLocalServiceBaseImpl
{

    /**
     * Adds a manual billing entry for a subscriber without specifying a GL code. This
     * method creates a new manual billing record with the given details.
     *
     * @param subscriberIndex The index of the subscriber for whom the manual billing is
     *            to be added.
     * @param transactionType The type of transaction being recorded.
     * @param loggedInUserid The user ID of the user adding the manual billing.
     * @param description A description of the manual billing transaction.
     * @param amount The amount to be billed manually.
     * @return The newly created ManualBilling object.
     *
     * @AIGeneratedComment.
     */
    public ManualBilling addManualBilling(long subscriberIndex, String transactionType, long loggedInUserid, String description, float amount)
            throws SystemException
    {
        int glCode = 512; // Default GLCODE for Debit
        if (transactionType.equalsIgnoreCase("Credit"))
        {
            amount = -amount;
            glCode = 503; // GLCODE for Credit
        }
        return addManualBilling(subscriberIndex, transactionType, loggedInUserid, description, amount, glCode);
    }


    /**
     * Adds a manual billing entry for a subscriber. This method creates a new manual
     * billing record with the given details and associates it with the specified GL code.
     *
     * @param subscriberIndex The index of the subscriber for whom the manual billing is
     *            to be added.
     * @param transactionType The type of transaction being recorded.
     * @param loggedInUserid The user ID of the user adding the manual billing.
     * @param description A description of the manual billing transaction.
     * @param amount The amount to be billed manually.
     * @param glcode The general ledger (GL) code associated with this transaction.
     * @return The newly created ManualBilling object.
     * @throws SystemException if there is an error during the creation of the manual
     *             billing record.
     *
     * @AIGeneratedComment.
     */
    public ManualBilling addManualBilling(long subscriberIndex, String transactionType, long loggedInUserid, String description, float amount,
            int glcode) throws SystemException
    {
        ManualBilling manualBilling = ManualBillingLocalServiceUtil.createManualBilling(0L);
        manualBilling.setManualBillingIndex(0l);
        manualBilling.setType(1);
        manualBilling.setCreateDate(new Date());
        manualBilling.setCreator(loggedInUserid);
        manualBilling.setUserIndex(subscriberIndex);
        manualBilling.setRemark(description);
        manualBilling.setCharge(amount);
        manualBilling.setChargeGlCode(glcode);
        return super.addManualBilling(manualBilling);
    }
}
