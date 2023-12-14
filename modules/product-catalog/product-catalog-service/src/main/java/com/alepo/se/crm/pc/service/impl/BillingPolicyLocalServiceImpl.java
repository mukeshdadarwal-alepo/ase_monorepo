/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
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
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the billing policy local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.BillingPolicyLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillingPolicyLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.BillingPolicy", service = AopService.class)
public class BillingPolicyLocalServiceImpl extends BillingPolicyLocalServiceBaseImpl
{

    /** The Constant logger. */
    protected static final Log logger = LogFactoryUtil.getLog(BillingPolicyLocalServiceImpl.class);


    /**
     * purpose of this function is to check wither given billing policy has Duplicate
     * Discount configuration.
     * 
     * @param billingPolicy the billing policy
     * @return Exception if Duplicate Discount is configured.
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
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


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.BillingPolicyLocalService#getBillingPolicy(java.lang
     * .String)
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
     * purpose of this function is to check wither given billing policy has Duplicate
     * Discount configuration.
     * 
     * @param billingPolicy the billing policy
     * @return Exception if Duplicate Discount is configured.
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     */
    public BillingPolicy updateBillingPolicy(BillingPolicy billingPolicy) throws SystemException, AlepoRollBackException, NumberFormatException
    {
        if (!StringUtils.isEmpty(billingPolicy.getDiscountPolicyIndexes()))
        {
            boolean flag = DiscountPoliciesLocalServiceUtil.isDuplicateDiscoutType(billingPolicy.getDiscountPolicyIndexes());
            if (flag)
            {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_DUPLIATE_DISCOUNT_TYPE);
            }
        }
        if (!billingPolicy.isIsActive())
        {
            isBillingPolicyAssociateWithSubscriber(billingPolicy.getBillingPolicyIndex());
        }
        return super.updateBillingPolicy(billingPolicy);
    }


    /**
     * purpose of this function is to check wither given billing policy index is
     * associated with subscriber.
     * 
     * @param billingPolicyIndex the billing policy index
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * purpose of this function is to check wither given billing policy is associated with
     * Plan or Affiliate.
     * 
     * @param billingPolicy the billing policy
     * @return Exceptiion if associated with Plan Exception if associated with Affiliate
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NoSuchPlanException the no such plan exception
     * @throws PortalException the portal exception
     */
    public BillingPolicy deleteBillingPolicy(BillingPolicy billingPolicy) throws SystemException, AlepoRollBackException, PortalException
    {
        DependentCheckUtil.getInstance().validateDependencies("billingpolicy", billingPolicy.getBillingPolicyName(), billingPolicy);
        return super.deleteBillingPolicy(billingPolicy);
    }


    /**
     * purpose of this function is to check wither given billing policy is cyclic.
     * 
     * @param billingPolicyIndex the billing policy index
     * @return cyclic or not
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * purpose of this function to return billing policy name on the base of billing
     * index.
     * 
     * @param billingPolicyIndex the billing policy index
     * @return billing policy name
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public String getBillingPolicyName(Long billingPolicyIndex) throws PortalException, SystemException
    {
        return BillingPolicyLocalServiceUtil.getBillingPolicy(billingPolicyIndex).getBillingPolicyName();
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.BillingPolicyLocalService#getEndDate(long,
     * com.alepo.product.ase.model.ServiceOptions, java.util.Date, java.util.Date)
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
     * This method will return list of active billing policies.
     * 
     * @return list of Billing Policy
     * @throws SystemException the system exception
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
     * This method will give Billing Policy details according to the TaxType Index.
     * 
     * @param taxTypeIndex the tax type index
     * @return Billing Policy Object
     * @throws SystemException the system exception
     * @throws NoSuchBillingPolicyException the no such billing policy exception
     */
    public List<BillingPolicy> getBillingPolicyByTaxType(int taxTypeIndex) throws SystemException, NoSuchBillingPolicyException
    {
        return this.billingPolicyPersistence.findBytaxTypeIndex(taxTypeIndex);
    }


    /**
     * This method will give Billing Policy details according to the billing Policy Name.
     * 
     * @param billingPolicyName
     * @return
     * @throws SystemException
     * @throws NoSuchBillingPolicyException
     */
    public BillingPolicy getBillingPolicyName(String billingPolicyName) throws SystemException, NoSuchBillingPolicyException
    {
        return billingPolicyPersistence.findByBillingPolicyName(billingPolicyName);
    }


    /**
     * This method calculate proratedCofficent as per service start date and end date
     * 
     * @param proratedCofficent
     * @return
     * @throws SystemException
     * @throws PortalException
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
            int serviceStartDay = new Date().getDate();
            logger.debug("service start date " + serviceStartDay);
            int serviceEndDay = servicEndDate.getDate();
            logger.debug("service end date " + serviceEndDay);
            double differOfDays = DateUtil.daysBetween(new Date(), servicEndDate);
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
     * Purpose of this function is to check given billing policy contain advance advance
     * payment discount type.
     * 
     * @param billingPolicy the billing policy
     * @return true or false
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
     * This method is used to fetch freeze policy associated with the billing policy.
     * 
     * @param billingPolicyIndex
     * @return
     * @throws PortalException
     * @throws SystemException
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