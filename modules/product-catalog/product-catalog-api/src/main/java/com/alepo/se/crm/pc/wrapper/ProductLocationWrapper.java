package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.ProductLocation;
import com.alepo.se.crm.pc.service.ProductLocationLocalService;
import com.alepo.se.crm.pc.service.ProductLocationLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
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
public class ProductLocationWrapper extends ProductLocationLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ProductLocationWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ProductLocation entity does not belong to the current company";


    public ProductLocationWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ProductLocationLocalService productLocationLocalService)
    {
        setWrappedService(productLocationLocalService);
    }


    // Dynamic Query Methods
    @Override
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
    }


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


    // CRUD Operations
    @Override
    public ProductLocation addProductLocation(ProductLocation productLocation)
    {
        productLocation.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addProductLocation(productLocation);
    }


    @Override
    public ProductLocation createProductLocation(long productlocationindex)
    {
        ProductLocation productLocation = super.createProductLocation(productlocationindex);
        productLocation.setCompanyId(CompanyThreadLocal.getCompanyId());
        return productLocation;
    }


    @Override
    public ProductLocation deleteProductLocation(long productlocationindex) throws PortalException
    {
        ProductLocation productLocation = getProductLocation(productlocationindex);
        if (productLocation.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteProductLocation(productlocationindex);
    }


    @Override
    public ProductLocation deleteProductLocation(ProductLocation productLocation)
    {
        if (productLocation.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteProductLocation(productLocation);
    }


    @Override
    public ProductLocation fetchProductLocation(long productlocationindex)
    {
        ProductLocation productLocation = super.fetchProductLocation(productlocationindex);
        if (productLocation != null && productLocation.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return productLocation;
    }


    @Override
    public ProductLocation getProductLocation(long productlocationindex) throws PortalException
    {
        ProductLocation productLocation = super.getProductLocation(productlocationindex);
        if (productLocation.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return productLocation;
    }


    @Override
    public ProductLocation updateProductLocation(ProductLocation productLocation)
    {
        if (productLocation.getCompanyId() == 0)
        {
            productLocation.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (productLocation.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateProductLocation(productLocation);
    }


    // List and Count Methods
    @Override
    public List<ProductLocation> getProductLocations(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getProductLocationsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ProductLocation)
        {
            ProductLocation productLocation = (ProductLocation) persistedModel;
            if (productLocation.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ProductLocation)
        {
            ((ProductLocation) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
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
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}