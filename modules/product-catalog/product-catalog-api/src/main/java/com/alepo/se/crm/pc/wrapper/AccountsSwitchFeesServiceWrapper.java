package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.AccountsSwitchFees;
import com.alepo.se.crm.pc.service.AccountsSwitchFeesLocalService;
import com.alepo.se.crm.pc.service.AccountsSwitchFeesLocalServiceWrapper;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.*;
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
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class AccountsSwitchFeesServiceWrapper extends AccountsSwitchFeesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(AccountsSwitchFeesServiceWrapper.class);


    public AccountsSwitchFeesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(AccountsSwitchFeesLocalService accountsSwitchFeesLocalService)
    {
        setWrappedService(accountsSwitchFeesLocalService);
    }


    // Dynamic query methods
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


    // Custom service methods
    @Override
    public List<AccountsSwitchFees> getAccountsSwitchFeeses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getAccountsSwitchFeesesCount()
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


    // Implementation-specific methods with company ID handling
    @Override
    public List<AccountsSwitchFees> getAccountsSwitchFeess(Map<String, Object> ctxMap, int productIndex, int destProductIndex, String operationCode)
            throws SystemException
    {
        DynamicQuery query = super.dynamicQuery();

        if (ctxMap.containsKey("adminImmediate"))
        {
            query.add(RestrictionsFactoryUtil.eq("adminImmediate", true));
        }
        else if (operationCode.equalsIgnoreCase("switchProductEOP") && StringPoolExt.SOURCE_WSRC.equalsIgnoreCase(ContextHelperUtil.getSubsystem()))
        {
            query.add(RestrictionsFactoryUtil.eq("userPeriodEnd", true));
        }
        else if (operationCode.equalsIgnoreCase("switchProductEOP"))
        {
            query.add(RestrictionsFactoryUtil.eq("adminPeriodEnd", true));
        }
        else if (operationCode.equalsIgnoreCase("SwitchProduct") && StringPoolExt.SOURCE_WSRC.equalsIgnoreCase(ContextHelperUtil.getSubsystem()))
        {
            query.add(RestrictionsFactoryUtil.eq("userImmediate", true));
        }
        else if (operationCode.equalsIgnoreCase("SwitchProduct"))
        {
            query.add(RestrictionsFactoryUtil.eq("adminImmediate", true));
        }
        else if (ctxMap.containsKey("switchType") && "now".equalsIgnoreCase(String.valueOf(ctxMap.get("switchType"))))
        {
            query.add(RestrictionsFactoryUtil.eq("userImmediate", true));
        }
        else if (ctxMap.containsKey("switchType") && "eop".equalsIgnoreCase(String.valueOf(ctxMap.get("switchType"))))
        {
            query.add(RestrictionsFactoryUtil.eq("userPeriodEnd", true));
        }

        query.add(RestrictionsFactoryUtil.or(
                PropertyFactoryUtil.forName("origAccountIndex").eq(0),
                PropertyFactoryUtil.forName("origAccountIndex").eq(productIndex)));
        query.add(RestrictionsFactoryUtil.or(
                PropertyFactoryUtil.forName("destAccountIndex").eq(0),
                PropertyFactoryUtil.forName("destAccountIndex").eq(destProductIndex)));

        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(query));
    }


    @Override
    public AccountsSwitchFees getAccountSwithingFee(Map<String, Object> ctxMap, int productIndex, int destProductIndex, String operationCode)
            throws PortalException, SystemException
    {
        List<AccountsSwitchFees> listAccountsSwitchFees = getAccountsSwitchFeess(ctxMap, productIndex, destProductIndex, operationCode);
        AccountsSwitchFees accountsSwitchFee = null;

        if (listAccountsSwitchFees.size() == 1)
        {
            accountsSwitchFee = listAccountsSwitchFees.get(0);
        }
        else
        {
            for (AccountsSwitchFees accountsSwitchingFee : listAccountsSwitchFees)
            {
                if (accountsSwitchingFee.getOrigAccountIndex() != 0 && accountsSwitchingFee.getDestAccountIndex() != 0)
                {
                    accountsSwitchFee = accountsSwitchingFee;
                    break;
                }
                else if (accountsSwitchingFee.getOrigAccountIndex() != 0 && accountsSwitchingFee.getDestAccountIndex() == 0)
                {
                    accountsSwitchFee = accountsSwitchingFee;
                    break;
                }
                else if (accountsSwitchingFee.getOrigAccountIndex() == 0 && accountsSwitchingFee.getDestAccountIndex() != 0)
                {
                    accountsSwitchFee = accountsSwitchingFee;
                    break;
                }
                else if (accountsSwitchingFee.getOrigAccountIndex() == 0 && accountsSwitchingFee.getDestAccountIndex() == 0)
                {
                    accountsSwitchFee = accountsSwitchingFee;
                    break;
                }
            }
        }
        return accountsSwitchFee;
    }


    // Base operation methods with company ID handling
    @Override
    public AccountsSwitchFees addAccountsSwitchFees(AccountsSwitchFees accountsSwitchFees) throws SystemException
    {
        accountsSwitchFees.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addAccountsSwitchFees(accountsSwitchFees);
    }


    @Override
    public AccountsSwitchFees createAccountsSwitchFees(long accountsSwitchFeesIndex)
    {
        AccountsSwitchFees accountsSwitchFees = super.createAccountsSwitchFees(accountsSwitchFeesIndex);
        accountsSwitchFees.setCompanyId(CompanyThreadLocal.getCompanyId());
        return accountsSwitchFees;
    }


    @Override
    public AccountsSwitchFees fetchAccountsSwitchFees(long accountsSwitchFeesIndex)
    {
        AccountsSwitchFees accountsSwitchFees = super.fetchAccountsSwitchFees(accountsSwitchFeesIndex);
        if (accountsSwitchFees != null && accountsSwitchFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return accountsSwitchFees;
    }


    @Override
    public AccountsSwitchFees getAccountsSwitchFees(long accountsSwitchFeesIndex) throws PortalException
    {
        AccountsSwitchFees accountsSwitchFees = super.getAccountsSwitchFees(accountsSwitchFeesIndex);
        if (accountsSwitchFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("AccountsSwitchFees does not exist for current company");
        }
        return accountsSwitchFees;
    }


    @Override
    public AccountsSwitchFees updateAccountsSwitchFees(AccountsSwitchFees accountsSwitchFees)
    {
        if (accountsSwitchFees.getCompanyId() == 0)
        {
            accountsSwitchFees.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateAccountsSwitchFees(accountsSwitchFees);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof AccountsSwitchFees)
        {
            AccountsSwitchFees accountsSwitchFees = (AccountsSwitchFees) persistedModel;
            if (accountsSwitchFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("AccountsSwitchFees does not exist for current company");
            }
        }
        return persistedModel;
    }
}