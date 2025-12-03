package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.crm.billing.model.CashRegister;
import com.alepo.se.crm.billing.model.CashRegisterLedger;
import com.alepo.se.crm.billing.service.CashRegisterLedgerLocalServiceUtil;
import com.alepo.se.crm.billing.service.CashRegisterLocalServiceUtil;
import com.alepo.se.crm.billing.service.base.CashRegisterLedgerLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Date;

import org.osgi.service.component.annotations.Component;


/**
 * Provides a concrete implementation of local service methods for managing cash register
 * ledger entries.
 *
 * This class implements the business logic for creating, updating, and querying cash
 * register ledger transactions. It extends the base implementation, providing a local
 * service layer that interacts directly with the data source.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.CashRegisterLedger", service = AopService.class)
public class CashRegisterLedgerLocalServiceImpl extends CashRegisterLedgerLocalServiceBaseImpl
{

    /**
     * Logs a transaction in the cash register ledger.
     *
     * This method records a transaction with details such as amount, transaction type,
     * remarks, and adjustment type. It also includes metadata like the screen name where
     * the transaction was initiated, the operation performed, and a reference number. The
     * payment method and transaction number are also logged, along with the change
     * returned if applicable.
     *
     * @param cashRegisterIndex The index of the cash register where the transaction is
     *            logged.
     * @param amount The amount of the transaction.
     * @param transactionType The type of the transaction (e.g., sale, refund).
     * @param remarks Additional remarks for the transaction.
     * @param adjustmentType The type of adjustment if any (e.g., discount, surcharge).
     * @param screenName The name of the screen where the transaction was initiated.
     * @param operation The operation performed (e.g., add, update).
     * @param reference An optional reference number for the transaction.
     * @param paymentMethod The payment method used (e.g., cash, credit card).
     * @param number The transaction number or identifier.
     * @param changeReturn The change returned to the customer, if any.
     *
     * @AIGeneratedComment.
     */
    public void logCashRegisterLedger(Long cashRegisterIndex, double amount, String transactionType, String remarks, String adjustmentType,
            String screenName, String operation, Integer reference, int paymentMethod, String number, double changeReturn)
            throws SystemException, PortalException
    {
        CashRegister cashRegister = CashRegisterLocalServiceUtil.getCashRegister(cashRegisterIndex);
        CashRegisterLedger cashRegisterLedger = CashRegisterLedgerLocalServiceUtil
                .createCashRegisterLedger(CounterLocalServiceUtil.increment(CashRegisterLedger.class.getName()));
        cashRegisterLedger.setCashRegisterIndex(cashRegister.getPrimaryKey());
        cashRegisterLedger.setBalance(cashRegister.getCurrentBalance());
        cashRegisterLedger.setTransactionBy(screenName);
        cashRegisterLedger.setTransactionDate(new Date());
        cashRegisterLedger.setTransactionType(transactionType);
        cashRegisterLedger.setTransactionValue(amount);
        cashRegisterLedger.setRemarks(remarks);
        cashRegisterLedger.setAdjustmentType(adjustmentType);
        cashRegisterLedger.setOperation(operation);
        cashRegisterLedger.setReference(reference);
        cashRegisterLedger.setPaymentMethod(paymentMethod);
        cashRegisterLedger.setNumber(number);
        cashRegisterLedger.setChangeReturned(changeReturn);
        CashRegisterLedgerLocalServiceUtil.addCashRegisterLedger(cashRegisterLedger);
    }
}
