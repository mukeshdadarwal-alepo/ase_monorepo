package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.ParameterMapping;
import com.alepo.se.crm.pc.service.ParameterMappingLocalService;
import com.alepo.se.crm.pc.service.ParameterMappingLocalServiceWrapper;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class ParameterMappingServiceWrapper extends ParameterMappingLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ParameterMappingServiceWrapper.class);
    // Cache maps with company-specific entries
    private static final Map<String, ParameterMapping> allParameterMapping = new ConcurrentHashMap<>();
    private static final Map<String, List<ParameterMapping>> allParameterMappingList = new ConcurrentHashMap<>();
    private static final Map<String, List<ParameterMapping>> parameterMappingByTarget = new ConcurrentHashMap<>();


    public ParameterMappingServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ParameterMappingLocalService parameterMappingLocalService)
    {
        setWrappedService(parameterMappingLocalService);
    }


    // Dynamic Query Methods with Company ID Restrictions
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


    // Custom finder methods with caching and company ID handling
    @Override
    public ParameterMapping findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
            throws SystemException
    {
        String parameterKey = createCacheKey(provisioningTargetIndex, serviceParameterIndex);
        if (allParameterMapping.isEmpty() || !allParameterMapping.containsKey(parameterKey))
        {
            synchronized (allParameterMapping)
            {
                try
                {
                    List<ParameterMapping> parameterMappingList = super.dynamicQuery(
                            createProvisioningTargetAndServiceParameterQuery(provisioningTargetIndex, serviceParameterIndex));
                    if (!parameterMappingList.isEmpty())
                    {
                        allParameterMapping.put(parameterKey, parameterMappingList.get(0));
                    }
                }
                catch (Exception e)
                {
                    _logger.error("Error fetching parameter mapping", e);
                    throw new SystemException(e);
                }
            }
        }
        ParameterMapping mapping = allParameterMapping.get(parameterKey);
        if (mapping == null)
        {
            throw new SystemException("ParameterMapping doesn't exist with provisioningTargetIndex:" + provisioningTargetIndex
                    + ", serviceParameterIndex:" + serviceParameterIndex);
        }
        return mapping;
    }


    @Override
    public List<ParameterMapping> getParameterMappingByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
            throws SystemException
    {
        String parameterKey = createCacheKey(provisioningTargetIndex, serviceParameterIndex);
        if (allParameterMappingList.isEmpty() || !allParameterMappingList.containsKey(parameterKey))
        {
            synchronized (allParameterMappingList)
            {
                try
                {
                    List<ParameterMapping> parameterMappingList = super.dynamicQuery(
                            createProvisioningTargetAndServiceParameterQuery(provisioningTargetIndex, serviceParameterIndex));
                    allParameterMappingList.put(parameterKey, parameterMappingList);
                }
                catch (Exception e)
                {
                    _logger.error("Error fetching parameter mappings", e);
                    throw new SystemException(e);
                }
            }
        }
        return allParameterMappingList.get(parameterKey);
    }


    @Override
    public List<ParameterMapping> getParameterMappingByProvisioningTarget(long provisioningTargetIndex) throws SystemException
    {
        String cacheKey = createTargetCacheKey(provisioningTargetIndex);
        if (parameterMappingByTarget.isEmpty() || !parameterMappingByTarget.containsKey(cacheKey))
        {
            synchronized (parameterMappingByTarget)
            {
                try
                {
                    DynamicQuery query = super.dynamicQuery().add(PropertyFactoryUtil.forName("provisioningTargetIndex").eq(provisioningTargetIndex));
                    List<ParameterMapping> mappings = super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(query));
                    parameterMappingByTarget.put(cacheKey, mappings);
                }
                catch (Exception e)
                {
                    _logger.error("Error fetching parameter mappings by target", e);
                    throw new SystemException(e);
                }
            }
        }
        return parameterMappingByTarget.get(cacheKey);
    }


    // Cache management
    @Override
    public void clearCache()
    {
        _logger.debug("Clearing ParameterMapping cache...");
        synchronized (allParameterMapping)
        {
            allParameterMapping.clear();
        }
        synchronized (allParameterMappingList)
        {
            allParameterMappingList.clear();
        }
        synchronized (parameterMappingByTarget)
        {
            parameterMappingByTarget.clear();
        }
    }


    // CRUD operations with company ID handling
    @Override
    public ParameterMapping addParameterMapping(ParameterMapping parameterMapping) throws SystemException
    {
        parameterMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addParameterMapping(parameterMapping);
    }


    @Override
    public ParameterMapping createParameterMapping(long parameterMappingIndex)
    {
        ParameterMapping mapping = super.createParameterMapping(parameterMappingIndex);
        mapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return mapping;
    }


    @Override
    public ParameterMapping fetchParameterMapping(long parameterMappingIndex)
    {
        ParameterMapping mapping = super.fetchParameterMapping(parameterMappingIndex);
        if (mapping != null && mapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return mapping;
    }


    @Override
    public ParameterMapping updateParameterMapping(ParameterMapping parameterMapping)
    {
        if (parameterMapping.getCompanyId() == 0)
        {
            parameterMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateParameterMapping(parameterMapping);
    }


    // Helper methods
    private String createCacheKey(long provisioningTargetIndex, long serviceParameterIndex)
    {
        return CompanyThreadLocal.getCompanyId() + "_" + provisioningTargetIndex + "_" + serviceParameterIndex;
    }


    private String createTargetCacheKey(long provisioningTargetIndex)
    {
        return CompanyThreadLocal.getCompanyId() + "_" + provisioningTargetIndex;
    }


    private DynamicQuery createProvisioningTargetAndServiceParameterQuery(long provisioningTargetIndex, long serviceParameterIndex)
    {
        DynamicQuery query = super.dynamicQuery().add(PropertyFactoryUtil.forName("provisioningTargetIndex").eq(provisioningTargetIndex))
                .add(PropertyFactoryUtil.forName("serviceParameterIndex").eq(serviceParameterIndex));
        return DynamicQueryUtil.addCompanyIdRestriction(query);
    }
}