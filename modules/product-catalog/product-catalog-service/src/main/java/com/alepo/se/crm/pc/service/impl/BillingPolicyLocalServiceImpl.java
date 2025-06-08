package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException;
import com.alepo.se.crm.pc.exception.NoSuchPlanException;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.model.FreezeAccountPolicy;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.DiscountPoliciesLocalServiceUtil;
import com.alepo.se.crm.pc.service.FreezeAccountPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.BillingPolicyLocalServiceBaseImpl;
import com.alepo.se.utils.billing.BillingHelper;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The BillingPolicyLocalServiceImpl class provides a concrete implementation for handling
 * billing policy operations. It extends the BillingPolicyLocalServiceBaseImpl to utilize
 * common infrastructure while providing specific logic for billing policy management.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.BillingPolicy", service = AopService.class)
public class BillingPolicyLocalServiceImpl extends BillingPolicyLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.BillingPolicyLocalService</code> via injection or
     * a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil</code>.
     */

    protected static final Log logger = LogFactoryUtil.getLog(BillingPolicyLocalServiceImpl.class);


    /**
     * Adds a new billing policy to the system.
     *
     * @param billingPolicy The billing policy object to be added.
     * @return The newly added billing policy object.
     * @throws SystemException If there is a system-level error during the addition.
     * @throws AlepoRollBackException If the addition cannot be completed and a rollback
     *             is required.
     * @throws NumberFormatException If there is a formatting error in the billing
     *             policy's data.
     *
     * @AIGeneratedComment.
     */
    public BillingPolicy addBillingPolicy(BillingPolicy billingPolicy) throws SystemException, AlepoRollBackException, NumberFormatException
    {
        if (!StringUtils.isEmpty(billingPolicy.getDiscountPolicyIndexes()))
        {
            boolean flag = DiscountPoliciesLocalServiceUtil.isDuplicateDiscoutType(billingPolicy.getDiscountPolicyIndexes());
            if (flag)
            {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_DUPLIATE_DISCOUNT_TYPE);
            }
        }
        super.addBillingPolicy(billingPolicy);
        return getBillingPolicy(billingPolicy.getBillingPolicyName());
    }


    /**
     * Retrieves the billing policy object based on its name.
     *
     * @param billingPolicyName The name of the billing policy to retrieve.
     * @return The billing policy object if found, otherwise throws SystemException.
     *
     * @AIGeneratedComment.
     */
    public BillingPolicy getBillingPolicy(String billingPolicyName) throws SystemException
    {
        try
        {
            DynamicQuery query = BillingPolicyLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("billingPolicyName").eq(billingPolicyName));
            return (BillingPolicy) BillingPolicyLocalServiceUtil.dynamicQuery(query).get(0);
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /**
     * Updates the given billing policy in the system.
     *
     * @param billingPolicy The billing policy object to be updated.
     * @return The updated billing policy object.
     * @throws SystemException If there is a system-level error during the update.
     * @throws AlepoRollBackException If the update cannot be completed and a rollback is
     *             required.
     * @throws NumberFormatException If there is a formatting error in the billing
     *             policy's data.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("null")
    public BillingPolicy updateBillingPolicy(BillingPolicy billingPolicy) throws SystemException, AlepoRollBackException, NumberFormatException
    {
        BillingPolicy existingBillingPolicy = null;
        if (billingPolicy == null)
        {
            throw new IllegalArgumentException(ProductCatalogErrorKeys.KEY_BILLING_POLICY_NOT_NULL);
        }
        if (!StringUtils.isEmpty(billingPolicy.getDiscountPolicyIndexes()))
        {
            boolean flag = DiscountPoliciesLocalServiceUtil.isDuplicateDiscoutType(billingPolicy.getDiscountPolicyIndexes());
            if (flag)
            {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_DUPLIATE_DISCOUNT_TYPE);
            }
        }
        try
        {
            existingBillingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(billingPolicy.getBillingPolicyIndex());
        }
        catch (PortalException e)
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_FAILED_TO_GET_BILLING_POLICY);
        }
        if (existingBillingPolicy != null && existingBillingPolicy.getIsActive())
        {
            isBillingPolicyAssociateWithSubscriber(billingPolicy.getBillingPolicyIndex());
        }
        return super.updateBillingPolicy(billingPolicy);
    }


    /**
     * Checks if the billing policy with the given index is associated with any
     * subscriber.
     *
     * @param billingPolicyIndex The index of the billing policy to check for association
     *            with subscribers.
     * @throws SystemException If there is a system-level error during the check.
     * @throws AlepoRollBackException If there is an error that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void isBillingPolicyAssociateWithSubscriber(Long billingPolicyIndex) throws SystemException, AlepoRollBackException
    {
        String billingAssociatedQuery = SqlQueriesUtil.getInstance().getQuery("BILLINGPOLOCYWITHSUBSCRIBER.QUERY");
        billingAssociatedQuery = billingAssociatedQuery.replace("@BILLINGPOLICYINDEX@", billingPolicyIndex.toString());
        List<Object> subscribers = CustomQueryLocalServiceUtil.queryResultSet(billingAssociatedQuery, 1);
        if (subscribers.isEmpty())
        {
            logger.info("billing policy not associated subscriber");
        }
        else
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_BILLING_POLICY_NOT_ALLOWED_UPADTE_ASSOCIATED_SUBSCRIBER);
        }
    }


    /**
     * Deletes the specified billing policy from the system.
     *
     * @param billingPolicy The billing policy object to be deleted.
     * @return The deleted billing policy object.
     * @throws SystemException If there is a system-level error during deletion.
     * @throws AlepoRollBackException If the deletion cannot be completed and a rollback
     *             is required.
     * @throws PortalException If the billing policy cannot be found or is invalid.
     *
     * @AIGeneratedComment.
     */
    public BillingPolicy deleteBillingPolicy(BillingPolicy billingPolicy) throws SystemException, AlepoRollBackException, PortalException
    {
        DependentCheckUtil.getInstance().validateDependencies("billingpolicy", billingPolicy.getBillingPolicyName(), billingPolicy);
        return super.deleteBillingPolicy(billingPolicy);
    }


    /**
     * Determines if the billing policy identified by the given index is cyclic.
     *
     * @param billingPolicyIndex The index of the billing policy to check for cyclic
     *            nature.
     * @return True if the billing policy is cyclic, false otherwise.
     * @throws PortalException If the billing policy index is invalid or not found.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public boolean isCyclic(Long billingPolicyIndex) throws PortalException, SystemException
    {
        BillingPolicy billingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(billingPolicyIndex);
        boolean billingPolicyType = billingPolicy.getIsPrepaid();
        if (billingPolicyType)
        {
            return false;
        }
        else
        {
            return true;
        }
    }


    /**
     * Retrieves the name of the billing policy corresponding to the given index.
     *
     * @param billingPolicyIndex The index of the billing policy to retrieve the name for.
     * @return The name of the billing policy if found, otherwise throws PortalException
     *         or SystemException.
     *
     * @AIGeneratedComment.
     */
    public String getBillingPolicyName(Long billingPolicyIndex) throws PortalException, SystemException
    {
        return BillingPolicyLocalServiceUtil.getBillingPolicy(billingPolicyIndex).getBillingPolicyName();
    }


    /**
     * Determines the end date for a service based on the account index, service option,
     * and start date.
     *
     * @param accountIndex The index of the account for which to calculate the end date.
     * @param serviceOption The service option associated with the account.
     * @param startDate The start date of the service.
     * @param dateStamp The current date used for calculation.
     * @return The calculated end date as a Date object.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public Date getEndDate(long accountIndex, ServiceOptions serviceOption, Date startDate, Date dateStamp) throws PortalException, SystemException
    {
        Calendar calendarStartDate = new GregorianCalendar();
        Date dateWithtime = new Date(dateStamp.getTime());
        Date currentDate = new Date();
        BillingPolicy billingPolicy = getBillingPolicy(Long.valueOf(accountIndex));
        if ((startDate == null) || (startDate.before(dateStamp)))
        {
            startDate = dateStamp;
        }
        currentDate.setTime(dateStamp.getTime());
        Date expireDate = BillingHelper.calculateExpirationDate(startDate, billingPolicy.getCycleDuration(), billingPolicy.getCyclesBeforeInvoicing(),
                billingPolicy.getBillOnAnniversary(), billingPolicy.getCycleDate(), dateStamp);
        calendarStartDate.setTime(expireDate);
        if (serviceOption.getAutoRenew() && serviceOption.getRecurringFeeCycle() != 0)
        {
            int recurringFeeCycle = serviceOption.getRecurringFeeCycle() - 1;
            switch (billingPolicy.getCycleDuration())
            {
                case 1 :
                    calendarStartDate.add(Calendar.DAY_OF_YEAR, recurringFeeCycle); // Daily
                    break;
                case 2 :
                    calendarStartDate.add(Calendar.WEEK_OF_YEAR, recurringFeeCycle); // Weekly
                    break;
                case 3 :
                    calendarStartDate.add(Calendar.MONTH, recurringFeeCycle); // Monthly
                    break;
                case 6 :
                    calendarStartDate.add(Calendar.MONTH, recurringFeeCycle * 3); // Quarterly
                    break;
                case 4 :
                    calendarStartDate.add(Calendar.MONTH, recurringFeeCycle * 6); // Semi-Annually
                    break;
                case 5 :
                    calendarStartDate.add(Calendar.YEAR, recurringFeeCycle);// Annually
                    break;
                default :
                    throw new SystemException("Invalid Cycle duration option recieved" + billingPolicy.getCycleDuration());
            }
        }
        else
        {
            if (serviceOption.getValidityDays() != 0)
            {
                calendarStartDate.setTime(dateWithtime);
                calendarStartDate.add(Calendar.DAY_OF_YEAR, serviceOption.getValidityDays());
            }
            else if (serviceOption.getValidityHours() != 0)
            {
                calendarStartDate.setTime(dateWithtime);
                calendarStartDate.add(Calendar.MINUTE, (int) (serviceOption.getValidityHours() * 60));
            }
            // SER-2742 : No need to add any date for billing fix.
        }
        return calendarStartDate.getTime();
    }


    /**
     * Calculates the end date of a renew option based on various billing parameters.
     *
     * @param cycleDuration The duration of a billing cycle.
     * @param cyclesBeforeInvoicing The number of cycles before invoicing is required.
     * @param billOnAnniversary Whether billing should occur on the anniversary date.
     * @param cycleDate The specific day of the cycle to consider.
     * @param autoRenew Whether the renewal is automatic.
     * @param recurringFeeCycle The recurring fee cycle.
     * @param startDate The start date of the service.
     * @param dateStamp The date stamp used for calculation.
     * @return The calculated end date as a Date object.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public Date getEndDateOfRenewOption(int cycleDuration, int cyclesBeforeInvoicing, boolean billOnAnniversary, int cycleDate, boolean autoRenew,
            int recurringFeeCycle, Date startDate, Date dateStamp) throws PortalException, SystemException
    {
        Calendar calendarStartDate = new GregorianCalendar();
        Date currentDate = new Date();
        if ((startDate == null) || (startDate.before(dateStamp)))
        {
            startDate = dateStamp;
        }
        currentDate.setTime(dateStamp.getTime());
        Date expireDate = BillingHelper.calculateExpirationDate(startDate, cycleDuration, cyclesBeforeInvoicing, billOnAnniversary, cycleDate,
                dateStamp);
        calendarStartDate.setTime(expireDate);
        if (autoRenew && recurringFeeCycle != 0)
        {
            recurringFeeCycle = recurringFeeCycle - 1;
            switch (cycleDuration)
            {
                case 1 :
                    calendarStartDate.add(Calendar.DAY_OF_YEAR, recurringFeeCycle); // Daily
                    break;
                case 2 :
                    calendarStartDate.add(Calendar.WEEK_OF_YEAR, recurringFeeCycle); // Weekly
                    break;
                case 3 :
                    calendarStartDate.add(Calendar.MONTH, recurringFeeCycle); // Monthly
                    break;
                case 6 :
                    calendarStartDate.add(Calendar.MONTH, recurringFeeCycle * 3); // Quarterly
                    break;
                case 4 :
                    calendarStartDate.add(Calendar.MONTH, recurringFeeCycle * 6); // Semi-Annually
                    break;
                case 5 :
                    calendarStartDate.add(Calendar.YEAR, recurringFeeCycle);// Annually
                    break;
                default :
                    throw new SystemException("Invalid Cycle duration option recieved" + cycleDuration);
            }
        }
        return calendarStartDate.getTime();
    }


    /**
     * Retrieves a list of all active billing policies.
     *
     * @return An ArrayList of active BillingPolicy objects.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public ArrayList<BillingPolicy> getActiveBillingPolicies() throws SystemException
    {
        ArrayList<BillingPolicy> activebillingPolicies = new ArrayList<BillingPolicy>();
        List<BillingPolicy> accountTypesList = BillingPolicyLocalServiceUtil.getBillingPolicies(0,
                BillingPolicyLocalServiceUtil.getBillingPoliciesCount());
        for (BillingPolicy billingPolicy : accountTypesList)
        {
            if (billingPolicy.getIsActive() == true && billingPolicy.getIsWithdrawn() == false)
            {
                activebillingPolicies.add(billingPolicy);
            }
        }
        return activebillingPolicies;
    }


    /**
     * Retrieves a list of billing policies associated with a specific tax type index.
     *
     * @param taxTypeIndex The index of the tax type used to filter billing policies.
     * @return A list of BillingPolicy objects that match the given tax type index.
     * @throws SystemException If a system-level error occurs.
     * @throws NoSuchBillingPolicyException If no billing policies are found for the given
     *             tax type index.
     *
     * @AIGeneratedComment.
     */
    public List<BillingPolicy> getBillingPolicyByTaxType(int taxTypeIndex) throws SystemException, NoSuchBillingPolicyException
    {
        return this.billingPolicyPersistence.findBytaxTypeIndex(taxTypeIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a billing policy by its name.
     *
     * @param billingPolicyName The name of the billing policy to retrieve.
     * @return The BillingPolicy object if found.
     * @throws SystemException If a system-level error occurs.
     * @throws NoSuchBillingPolicyException If no billing policy is found with the given
     *             name.
     *
     * @AIGeneratedComment.
     */
    public BillingPolicy getBillingPolicyName(String billingPolicyName) throws SystemException, NoSuchBillingPolicyException
    {
        return billingPolicyPersistence.findByBillingPolicyName(billingPolicyName, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Calculates the prorate coefficient for a given billing policy and service option up
     * to a specified end date.
     *
     * @param billingPolicyIndex The index of the billing policy.
     * @param servicEndDate The end date for the prorate calculation.
     * @param serviceOptionIndex The index of the service option.
     * @return The prorate coefficient as a double.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public double getProrateCoefficient(long billingPolicyIndex, Date servicEndDate, long serviceOptionIndex) throws PortalException, SystemException
    {
        double proratedCofficent = 1;
        BillingPolicy billingPolicy = getBillingPolicy(billingPolicyIndex);
        // code reverted for MTNB83
        // double totalDuration = getDurationWithBillingCycles(serviceOptionIndex,
        // billingPolicy);
        double totalDuration = billingPolicy.getBillingPolicyDuration();
        if (billingPolicy.isIsPrepaid())
        {
            return proratedCofficent;
        }
        if (!billingPolicy.isProrateFirstPeriod())
        {
            return proratedCofficent;
        }
        if (totalDuration == 0)
        {
            return proratedCofficent;
        }
        else
        {
            logger.debug("totalDuration " + totalDuration);
            // Retrieves the current day of the month to initialize the service start day.
            int serviceStartDay = AjaxHelper.getCurrentDateTime().getDate();
            logger.debug("service start date " + serviceStartDay);
            int serviceEndDay = servicEndDate.getDate();
            logger.debug("service end date " + serviceEndDay);
            double differOfDays = DateUtil.daysBetween(AjaxHelper.getCurrentDateTime(), servicEndDate);
            logger.debug("differ Of Days " + differOfDays);
            if (differOfDays == 0)
            {
                return proratedCofficent;
            }
            else if (differOfDays < 0)
            {
                proratedCofficent = (double) ((-1 * differOfDays) / totalDuration);
            }
            else if (differOfDays <= totalDuration)
            {
                proratedCofficent = (double) ((differOfDays) / totalDuration);
            }
            else
            {
                proratedCofficent = (double) ((totalDuration - differOfDays) / totalDuration);
            }
            logger.info("proratedCofficent " + proratedCofficent);
            if (proratedCofficent == 0d)
            {
                return 1;
            }
            return proratedCofficent;
        }
    }


    /**
     * Calculates the duration in terms of billing cycles based on the service option
     * index and billing policy.
     *
     * @param serviceOptionIndex The index of the service option.
     * @param billingPolicy The billing policy used for the calculation.
     * @return The calculated duration as a double.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    private double getDurationWithBillingCycles(long serviceOptionIndex, BillingPolicy billingPolicy) throws PortalException, SystemException
    {
        // code added to consider billing cycles configured in billing policy or service
        // option.
        // Max configured will be considered
        int recurringFeeCycle = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionIndex).getRecurringFeeCycle();
        int billingDuration = billingPolicy.getCyclesBeforeInvoicing();
        logger.debug("Billing cycles configured :: in ServiceOption[ " + recurringFeeCycle + "] and in Billing Policy[" + billingDuration + "]");
        int cycle = 0;
        if (recurringFeeCycle > billingDuration)
        {
            cycle = recurringFeeCycle;
        }
        else
        {
            cycle = billingDuration;
        }
        double totalDuration = billingPolicy.getBillingPolicyDuration() * cycle;
        return totalDuration;
    }


    /**
     * Checks if the provided billing policy includes an advance payment promotion type.
     *
     * @param billingPolicy The billing policy to check.
     * @return True if the billing policy includes an advance payment promotion, false
     *         otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean hasAdvancePaymentPromotionType(BillingPolicy billingPolicy)
    {
        boolean flag = false;
        if (billingPolicy != null)
        {
            String discountPolicyIndexes = billingPolicy.getDiscountPolicyIndexes();
            if (StringUtils.isNotBlank(discountPolicyIndexes))
            {
                String[] discountPolicyArray = discountPolicyIndexes.split(StringPool.COMMA);
                for (String index : discountPolicyArray)
                {
                    try
                    {
                        logger.debug("For advance payment Check discount policy index : " + index);
                        flag = DiscountPoliciesLocalServiceUtil.isAdvancePaymentPromotionType(Long.parseLong(index));
                    }
                    catch (PortalException | SystemException e)
                    {
                        logger.debug(e.getMessage());
                        logger.error(e);
                    }
                    if (flag)
                    {
                        logger.info("Billing policy contain advance payment promotion type");
                        break;
                    }
                }
            }
        }
        return flag;
    }


    /**
     * Retrieves the freeze account policy associated with the given billing policy index.
     *
     * @param billingPolicyIndex The index of the billing policy.
     * @return The FreezeAccountPolicy object if found, otherwise null.
     *
     * @AIGeneratedComment.
     */
    public FreezeAccountPolicy fetchFreezeAccountPolicy(long billingPolicyIndex)
    {
        BillingPolicy billingPolicy;
        try
        {
            logger.debug("Fetch freeze account policy for billing index : " + billingPolicyIndex);
            billingPolicy = getBillingPolicy(billingPolicyIndex);
            return FreezeAccountPolicyLocalServiceUtil.getFreezeAccountPolicy(billingPolicy.getFreezeAccountPolicyIndex());
        }
        catch (PortalException | SystemException e)
        {
            logger.debug(e.getMessage());
            logger.error(e);
        }
        return null;
    }
}
