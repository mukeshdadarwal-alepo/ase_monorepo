package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException;
import com.alepo.se.crm.billing.model.UserAccumulateDays;
import com.alepo.se.crm.billing.service.UserAccumulateDaysLocalServiceUtil;
import com.alepo.se.crm.billing.service.base.UserAccumulateDaysLocalServiceBaseImpl;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides local service implementation for managing UserAccumulateDays entities. This
 * class extends the base service implementation to provide business logic for user
 * accumulation of days based on transactions.
 *
 * @AIGeneratedComment.
 *
 * @author Your Name
 */
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.UserAccumulateDays", service = AopService.class)
public class UserAccumulateDaysLocalServiceImpl extends UserAccumulateDaysLocalServiceBaseImpl
{

    /**
     * Logs the accumulation of days for a subscriber based on transaction type and
     * duration, with a specific bank name. This method captures the accumulation of days
     * for a subscriber's transaction, taking into account the bank involved.
     *
     * @param subscriberIndex The index of the subscriber whose accumulation days are to
     *            be logged.
     * @param transactionType The type of transaction that affects the accumulation.
     * @param durationOption The option that defines how the duration affects the
     *            accumulation.
     * @param duration The duration value to be used in the calculation.
     * @param bankName The name of the bank involved in the transaction.
     * @return The updated UserAccumulateDays object after logging the accumulate days.
     * @throws SystemException if there is a system error during the logging process.
     * @throws NoSuchBankTypesException if the bank type does not exist.
     * @throws NoSuchOperationsEventException if the operation event does not exist.
     *
     * @AIGeneratedComment.
     */
    public UserAccumulateDays logSubscriberAccumulateDays(Long subscriberIndex, String transactionType, String durationOption, String duration,
            String bankName) throws SystemException, NoSuchBankTypesException, NoSuchOperationsEventException
    {
        UserAccumulateDays userAccumulateDay = createAccumulateObject(subscriberIndex, transactionType, durationOption, duration);
        userAccumulateDay.setBankName(bankName);
        userAccumulateDay.setBankCategory(BankTypesLocalServiceUtil.getBankType(bankName).getBankCategory());
        return addAndRefresh(subscriberIndex, userAccumulateDay);
    }


    /**
     * Logs the accumulation of days for a subscriber based on transaction type and
     * duration, adjusting services accordingly. This method handles the logic of logging
     * and updating the accumulate days for a subscriber, considering service adjustments.
     *
     * @param subscriberIndex The index of the subscriber whose accumulation days are to
     *            be logged.
     * @param transactionType The type of transaction that affects the accumulation.
     * @param durationOption The option that defines how the duration affects the
     *            accumulation.
     * @param duration The duration value to be used in the calculation.
     * @param adjustServices A list of service identifiers that need adjustments.
     * @param serviceIndifers A string representing service indifferences that might
     *            affect the accumulation.
     * @return The updated UserAccumulateDays object after logging the accumulate days.
     * @throws SystemException if there is a system error during the logging process.
     *
     * @AIGeneratedComment.
     */
    public UserAccumulateDays logSubscriberAccumulateDays(Long subscriberIndex, String transactionType, String durationOption, String duration,
            List<Long> adjustServices, String serviceIndifers) throws SystemException
    {
        UserAccumulateDays userAccumulateDay = createAccumulateObject(subscriberIndex, transactionType, durationOption, duration);
        userAccumulateDay.setServiceIndices(adjustServices.toString());
        userAccumulateDay.setServiceIdentifier(serviceIndifers);
        return addAndRefresh(subscriberIndex, userAccumulateDay);
    }


    /**
     * Adds and refreshes the accumulation days for a given subscriber's
     * UserAccumulateDays object. This method updates the accumulation days and refreshes
     * the state of the object in the system.
     *
     * @param subscriberIndex The index of the subscriber whose accumulation is to be
     *            updated.
     * @param userAccumulateDay The UserAccumulateDays object to be refreshed and updated.
     * @return The refreshed UserAccumulateDays object with updated accumulation days.
     * @throws SystemException if there is a system error during the update process.
     *
     * @AIGeneratedComment.
     */
    private UserAccumulateDays addAndRefresh(Long subscriberIndex, UserAccumulateDays userAccumulateDay) throws SystemException
    {
        userAccumulateDay.setOperationEventIndex(ContextHelperUtil.getOpereationIndex());
        UserAccumulateDaysLocalServiceUtil.addUserAccumulateDays(userAccumulateDay);
        try
        {
            return this.userAccumulateDaysPersistence.findByUserAccumulateDays(subscriberIndex.intValue(), ContextHelperUtil.getContextDate(),
                    CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchUserAccumulateDaysException e)
        {
            return userAccumulateDay;
        }
    }


    /**
     * Creates a new UserAccumulateDays object for a subscriber with the specified
     * transaction details. This method initializes the accumulation object based on the
     * subscriber's index and transaction information.
     *
     * @param subscriberIndex The index of the subscriber for whom the accumulation object
     *            is to be created.
     * @param transactionType The type of transaction that will affect the accumulation.
     * @param durationOption The option that defines how the duration affects the
     *            accumulation.
     * @param duration The duration value to be used in the accumulation.
     * @return A new UserAccumulateDays object initialized with the provided details.
     *
     * @AIGeneratedComment.
     */
    private UserAccumulateDays createAccumulateObject(Long subscriberIndex, String transactionType, String durationOption, String duration)
            throws SystemException
    {
        UserAccumulateDays userAccumulateDay = createUserAccumulateDays(CounterLocalServiceUtil.increment(UserAccumulateDays.class.getName()));
        userAccumulateDay.setUserIndex(subscriberIndex.intValue());
        userAccumulateDay.setAdjustedOnDate(ContextHelperUtil.getContextDate());
        userAccumulateDay.setTransactionType(Integer.parseInt(transactionType.equalsIgnoreCase("Credit") ? "1" : "2"));
        userAccumulateDay.setAdminUser(DelegateHandlerThreadLocal.getThreadObect().getContext().getUser().getScreenName());
        userAccumulateDay.setComments("Manual Time Posting");
        userAccumulateDay = setchangeTime(userAccumulateDay, transactionType, durationOption, duration);
        return userAccumulateDay;
    }


    /**
     * Sets the change time for a UserAccumulateDays object based on the transaction type
     * and duration. This method adjusts the accumulate days based on the transaction type
     * and the specified duration option.
     *
     * @param userAccumulateDay The UserAccumulateDays object to be updated.
     * @param transactionType The type of transaction that affects the accumulation.
     * @param durationOption The option that defines how the duration affects the
     *            accumulation.
     * @param duration The duration value to be used in the calculation.
     * @return The updated UserAccumulateDays object with the new change time set.
     *
     * @AIGeneratedComment.
     */
    private UserAccumulateDays setchangeTime(UserAccumulateDays userAccumulateDay, String transactionType, String durationOption, String duration)
    {
        int timeTochange = 0;
        if (durationOption.equalsIgnoreCase("Days"))
        {
            timeTochange = Integer.parseInt(duration);
            if (transactionType.equalsIgnoreCase("Debit"))
            {
                timeTochange = -timeTochange;
            }
            userAccumulateDay.setDays(timeTochange);
            userAccumulateDay.setMonths(0);
            userAccumulateDay.setMinutes(0);
        }
        else if (durationOption.equalsIgnoreCase("Months"))
        {
            timeTochange = Integer.parseInt(duration);
            if (transactionType.equalsIgnoreCase("Debit"))
            {
                timeTochange = -timeTochange;
            }
            userAccumulateDay.setDays(0);
            userAccumulateDay.setMonths(timeTochange);
            userAccumulateDay.setMinutes(0);
        }
        else if (durationOption.equalsIgnoreCase("Minutes"))
        {
            timeTochange = Integer.parseInt(duration);
            if (transactionType.equalsIgnoreCase("Debit"))
            {
                timeTochange = -timeTochange;
            }
            userAccumulateDay.setDays(0);
            userAccumulateDay.setMonths(0);
            userAccumulateDay.setMinutes(timeTochange);
        }
        return userAccumulateDay;
    }
}
