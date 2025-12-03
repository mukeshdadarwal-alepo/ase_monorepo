package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.CustomFieldsEntity;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.CustomFieldsEntityLocalService;
import com.alepo.se.administrator.service.CustomFieldsEntityLocalServiceWrapper;
import com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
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
public class CustomFieldsEntityServiceWrapper extends CustomFieldsEntityLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CustomFieldsEntityServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "CustomFieldsEntity entity does not belong to the current company";


    public CustomFieldsEntityServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CustomFieldsEntityLocalService customFieldsEntityLocalService)
    {
        setWrappedService(customFieldsEntityLocalService);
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
    public CustomFieldsEntity addCustomFieldsEntity(CustomFieldsEntity customFieldsEntity) throws SystemException
    {
        customFieldsEntity.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCustomFieldsEntity(customFieldsEntity);
    }


    @Override
    public CustomFieldsEntity createCustomFieldsEntity(CustomFieldsEntityPK customFieldsEntityPK)
    {
        CustomFieldsEntity entity = super.createCustomFieldsEntity(customFieldsEntityPK);
        entity.setCompanyId(CompanyThreadLocal.getCompanyId());
        return entity;
    }


    @Override
    public CustomFieldsEntity deleteCustomFieldsEntity(CustomFieldsEntityPK customFieldsEntityPK) throws PortalException
    {
        CustomFieldsEntity entity = fetchCustomFieldsEntity(customFieldsEntityPK);
        if (entity == null)
        {
            throw new PortalException("CustomFieldsEntity not found with ID: " + customFieldsEntityPK);
        }
        if (entity.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCustomFieldsEntity(customFieldsEntityPK);
    }


    @Override
    public CustomFieldsEntity deleteCustomFieldsEntity(CustomFieldsEntity customFieldsEntity)
    {
        if (customFieldsEntity.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCustomFieldsEntity(customFieldsEntity);
    }


    @Override
    public CustomFieldsEntity fetchCustomFieldsEntity(CustomFieldsEntityPK customFieldsEntityPK)
    {
        CustomFieldsEntity entity = super.fetchCustomFieldsEntity(customFieldsEntityPK);
        if (entity != null && entity.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch CustomFieldsEntity belonging to different company");
            return null;
        }
        return entity;
    }


    @Override
    public CustomFieldsEntity getCustomFieldsEntity(CustomFieldsEntityPK customFieldsEntityPK) throws PortalException
    {
        CustomFieldsEntity entity = super.getCustomFieldsEntity(customFieldsEntityPK);
        if (entity.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return entity;
    }


    @Override
    public CustomFieldsEntity updateCustomFieldsEntity(CustomFieldsEntity customFieldsEntity)
    {
        if (customFieldsEntity.getCompanyId() == 0)
        {
            customFieldsEntity.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (customFieldsEntity.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateCustomFieldsEntity(customFieldsEntity);
    }


    // List and Count methods
    @Override
    public List<CustomFieldsEntity> getCustomFieldsEntities(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getCustomFieldsEntitiesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // PersistedModel methods
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof CustomFieldsEntity)
        {
            ((CustomFieldsEntity) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof CustomFieldsEntity)
        {
            CustomFieldsEntity entity = (CustomFieldsEntity) persistedModel;
            if (entity.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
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