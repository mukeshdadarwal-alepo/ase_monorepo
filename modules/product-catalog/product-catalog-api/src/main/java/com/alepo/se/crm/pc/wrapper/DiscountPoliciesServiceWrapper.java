package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.DiscountPolicies;
import com.alepo.se.crm.pc.service.DiscountPoliciesLocalService;
import com.alepo.se.crm.pc.service.DiscountPoliciesLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class DiscountPoliciesServiceWrapper extends DiscountPoliciesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(DiscountPoliciesServiceWrapper.class);


    public DiscountPoliciesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(DiscountPoliciesLocalService discountPoliciesLocalService)
    {
        setWrappedService(discountPoliciesLocalService);
    }


    // Dynamic query methods with company ID restrictions
    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), start, end);
    }


    @Override
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), start, end, orderByComparator);
    }


    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
    }


    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection)
    {
        return super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), projection);
    }


    // Custom implementation methods with company ID handling
    @Override
    public boolean isDuplicateDiscoutType(String discountPolicyIndex) throws NumberFormatException, SystemException
    {
        // Original duplicate check logic is independent of company ID
        return super.isDuplicateDiscoutType(discountPolicyIndex);
    }


    @Override
    public DiscountPolicies getDiscountPolicies(String discountPolicyName) throws SystemException
    {
        DynamicQuery query = dynamicQuery().add(PropertyFactoryUtil.forName("discountPolicyName").eq(discountPolicyName));
        List<DiscountPolicies> results = dynamicQuery(query);
        if (results != null && !results.isEmpty())
        {
            return results.get(0);
        }
        throw new SystemException("Discount policy not found: " + discountPolicyName);
    }


    @Override
    public List<DiscountPolicies> getActiveDiscountPolicies() throws SystemException
    {
        DynamicQuery query = dynamicQuery().add(PropertyFactoryUtil.forName("active").eq(true)).addOrder(OrderFactoryUtil.asc("discountPolicyName"));
        return dynamicQuery(query); // Uses wrapped dynamicQuery with company ID
                                    // restriction
    }


    @Override
    public DiscountPolicies getDiscountPoliciesByNoOfRentals(int noOfRentals) throws SystemException
    {
        // Using persistence directly as it already handles company ID
        return super.getDiscountPoliciesByNoOfRentals(noOfRentals);
    }


    // Base operations with company ID handling
    @Override
    public DiscountPolicies addDiscountPolicies(DiscountPolicies discountPolicies) throws SystemException
    {
        discountPolicies.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addDiscountPolicies(discountPolicies);
    }


    @Override
    public DiscountPolicies createDiscountPolicies(long discountPolicyIndex)
    {
        DiscountPolicies discountPolicies = super.createDiscountPolicies(discountPolicyIndex);
        discountPolicies.setCompanyId(CompanyThreadLocal.getCompanyId());
        return discountPolicies;
    }


    @Override
    public DiscountPolicies fetchDiscountPolicies(long discountPolicyIndex)
    {
        DiscountPolicies discountPolicies = super.fetchDiscountPolicies(discountPolicyIndex);
        if (discountPolicies != null && discountPolicies.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return discountPolicies;
    }


    @Override
    public DiscountPolicies getDiscountPolicies(long discountPolicyIndex) throws PortalException
    {
        DiscountPolicies discountPolicies = super.getDiscountPolicies(discountPolicyIndex);
        if (discountPolicies.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("DiscountPolicies does not exist for current company");
        }
        return discountPolicies;
    }


    @Override
    public List<DiscountPolicies> getDiscountPolicieses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getDiscountPoliciesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public ActionableDynamicQuery getActionableDynamicQuery()
    {
        ActionableDynamicQuery actionableDynamicQuery = super.getActionableDynamicQuery();
        actionableDynamicQuery.setAddCriteriaMethod(dynamicQuery -> DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
        return actionableDynamicQuery;
    }


    @Override
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        IndexableActionableDynamicQuery indexableActionableDynamicQuery = super.getIndexableActionableDynamicQuery();
        indexableActionableDynamicQuery.setAddCriteriaMethod(dynamicQuery -> DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
        return indexableActionableDynamicQuery;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof DiscountPolicies)
        {
            DiscountPolicies discountPolicies = (DiscountPolicies) persistedModel;
            if (discountPolicies.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("DiscountPolicies does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}
