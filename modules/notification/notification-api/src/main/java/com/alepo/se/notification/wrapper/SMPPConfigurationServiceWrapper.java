package com.alepo.se.notification.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.notification.model.SMPPConfiguration;
import com.alepo.se.notification.service.SMPPConfigurationLocalService;
import com.alepo.se.notification.service.SMPPConfigurationLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class SMPPConfigurationServiceWrapper extends SMPPConfigurationLocalServiceWrapper
{

    public SMPPConfigurationServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SMPPConfigurationLocalService smppConfigurationLocalService)
    {
        setWrappedService(smppConfigurationLocalService);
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


    @Override
    public List<SMPPConfiguration> getSMPPConfigurations(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSMPPConfigurationsCount()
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


    // CRUD Operations with Company ID handling
    @Override
    public SMPPConfiguration addSMPPConfiguration(SMPPConfiguration smppConfiguration)
    {
        smppConfiguration.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSMPPConfiguration(smppConfiguration);
    }


    @Override
    public SMPPConfiguration createSMPPConfiguration(int recId)
    {
        SMPPConfiguration smppConfiguration = super.createSMPPConfiguration(recId);
        smppConfiguration.setCompanyId(CompanyThreadLocal.getCompanyId());
        return smppConfiguration;
    }


    @Override
    public SMPPConfiguration fetchSMPPConfiguration(int recId)
    {
        SMPPConfiguration smppConfiguration = super.fetchSMPPConfiguration(recId);
        if (smppConfiguration != null && smppConfiguration.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return smppConfiguration;
    }


    @Override
    public SMPPConfiguration getSMPPConfiguration(int recId) throws PortalException
    {
        SMPPConfiguration smppConfiguration = super.getSMPPConfiguration(recId);
        if (smppConfiguration.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("SMPPConfiguration does not exist for current company");
        }
        return smppConfiguration;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SMPPConfiguration)
        {
            SMPPConfiguration smppConfiguration = (SMPPConfiguration) persistedModel;
            if (smppConfiguration.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("SMPPConfiguration does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public SMPPConfiguration updateSMPPConfiguration(SMPPConfiguration smppConfiguration)
    {
        if (smppConfiguration.getCompanyId() == 0)
        {
            smppConfiguration.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateSMPPConfiguration(smppConfiguration);
    }


    // DSL Query delegation
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}