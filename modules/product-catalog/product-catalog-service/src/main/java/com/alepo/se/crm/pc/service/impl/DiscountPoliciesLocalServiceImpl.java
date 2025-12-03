package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.exception.NoSuchDiscountPoliciesException;
import com.alepo.se.crm.pc.model.DiscountPolicies;
import com.alepo.se.crm.pc.service.DiscountPoliciesLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.DiscountPoliciesLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides local service implementation for managing discount policies.
 *
 * This class offers methods to add, delete, and retrieve discount policies, as well as
 * perform checks related to discount policies within the system. It serves as the
 * business logic layer that interacts directly with the data source.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.DiscountPolicies", service = AopService.class)
public class DiscountPoliciesLocalServiceImpl extends DiscountPoliciesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.DiscountPoliciesLocalService</code> via injection
     * or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.DiscountPoliciesLocalServiceUtil</code>.
     */

    public static final int REFERRAL = 1;
    public static final int FLAT = 0;


    /**
     * Checks for the existence of a discount policy with the given index. This method is
     * used to verify if a discount policy with the specified index already exists to
     * prevent duplicates.
     *
     * @param discountPolicyIndex The index of the discount policy to check for
     *            duplication.
     * @return True if a duplicate discount policy exists, false otherwise.
     * @throws NumberFormatException if the discount policy index is not a valid number.
     * @throws SystemException if there is an error accessing the policy data.
     *
     * @AIGeneratedComment.
     */
    public boolean isDuplicateDiscoutType(String discountPolicyIndex) throws NumberFormatException, SystemException
    {
        String[] dPolicyIndex = discountPolicyIndex.split(",");
        int referralTypeCount = 0;
        int flatTypeCount = 0;
        for (String index : dPolicyIndex)
        {
            int type = 0;
            try
            {
                type = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(Long.parseLong(index)).getType();
            }
            catch (PortalException ex)
            {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_FAILED_TO_ASSOCIATE_DISCOUNT_POLICY);
            }
            if (type == REFERRAL)
            {
                referralTypeCount++;
            }
            else if (type == FLAT)
            {
                flatTypeCount++;
            }
        }
        if (referralTypeCount > 1 || flatTypeCount > 1)
        {
            return true;
        }
        return false;
    }


    /**
     * Adds a new discount policy to the system. This method creates a new discount policy
     * based on the provided DiscountPolicies object and saves it in the system.
     *
     * @param discountPolicies The DiscountPolicies object to add.
     * @return The newly added DiscountPolicies object.
     * @throws SystemException if there is an error while saving the new policy.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DiscountPolicies addDiscountPolicies(DiscountPolicies discountPolicies) throws SystemException
    {
        DiscountPolicies addDiscountPolicies = super.addDiscountPolicies(discountPolicies);
        return getDiscountPolicies(addDiscountPolicies.getDiscountPolicyName());
    }


    /**
     * Retrieves a discount policy by its name. This method searches for a discount policy
     * that matches the given name and returns it if found.
     *
     * @param discountPolicyName The name of the discount policy to retrieve.
     * @return The DiscountPolicies object corresponding to the given name, or null if no
     *         matching policy is found.
     * @throws SystemException if there is an error accessing the policy data.
     *
     * @AIGeneratedComment.
     */
    public DiscountPolicies getDiscountPolicies(String discountPolicyName) throws SystemException
    {
        try
        {
            DynamicQuery query = DiscountPoliciesLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("discountPolicyName").eq(discountPolicyName));
            return (DiscountPolicies) DiscountPoliciesLocalServiceUtil.dynamicQuery(query).get(0);
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /**
     * Deletes a discount policy from the system. This method removes a given discount
     * policy and ensures that it is no longer available for application.
     *
     * @param discountPolicies The DiscountPolicies object to delete.
     * @return The deleted DiscountPolicies object.
     * @throws SystemException if there is an error during the deletion process.
     * @throws AlepoRollBackException if a rollback is necessary due to a failure during
     *             the delete operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DiscountPolicies deleteDiscountPolicies(DiscountPolicies discountPolicies) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("discountPolicies", discountPolicies.getDiscountPolicyName(), discountPolicies);
        return super.deleteDiscountPolicies(discountPolicies);
    }


    /**
     * Retrieves a list of all active discount policies. This method compiles a list of
     * discount policies that are currently active and available for use.
     *
     * @return A List of DiscountPolicies that are active.
     * @throws SystemException if there is an error accessing the policy data.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<DiscountPolicies> getActiveDiscountPolicies() throws SystemException
    {
        DynamicQuery query = DiscountPoliciesLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("active").eq(true))
                .addOrder(OrderFactoryUtil.asc("discountPolicyName"));
        return (List) DiscountPoliciesLocalServiceUtil.dynamicQuery(query);
    }


    /**
     * Checks if the discount policy identified by the index is of the type 'Advance
     * Payment Promotion'. This method is used to determine if a particular discount
     * policy encourages advance payments.
     *
     * @param discountPolicyIndex The index of the discount policy to check.
     * @return True if the discount policy is an 'Advance Payment Promotion' type, false
     *         otherwise.
     * @throws PortalException if the discount policy index is not valid.
     * @throws SystemException if there is an error accessing the policy data.
     *
     * @AIGeneratedComment.
     */
    public boolean isAdvancePaymentPromotionType(long discountPolicyIndex) throws PortalException, SystemException
    {
        DiscountPolicies discountPolicy = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(discountPolicyIndex);
        if (discountPolicy.getType() == 3)
        {
            return true;
        }
        return false;
    }


    /**
     * Retrieves the discount policies based on the number of rentals. This method fetches
     * discount policies that are applicable for a specific number of rental transactions.
     *
     * @param noOfRentals The number of rentals to find applicable discount policies for.
     * @return DiscountPolicies object containing the applicable discount policies.
     * @throws SystemException if there is an error accessing the policy data.
     *
     * @AIGeneratedComment.
     */
    public DiscountPolicies getDiscountPoliciesByNoOfRentals(int noOfRentals) throws SystemException
    {
        try
        {
            return this.discountPoliciesPersistence.findBydiscountPoliciesByNoOfRentals(noOfRentals, CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchDiscountPoliciesException e)
        {
            return null;
        }
    }
}
