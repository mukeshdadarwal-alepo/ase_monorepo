package com.alepo.se.administrator.query;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.util.PropsValues;


public class DynamicQueryUtil
{

    /**
     * Adds company ID restriction to any DynamicQuery
     */
    public static DynamicQuery addCompanyIdRestriction(DynamicQuery query)
    {
        long companyId = CompanyThreadLocal.getCompanyId();
        if (companyId == 0)
        {
            try
            {
                Company defaultCompany = CompanyLocalServiceUtil.getCompanyByWebId(PropsValues.COMPANY_DEFAULT_WEB_ID);
                companyId = defaultCompany.getCompanyId();
            }
            catch (PortalException pe)
            {
                _log.error("Unable to get default company", pe);
            }
        }
        // Add company restriction if entity has companyId field
        try
        {
            query.add(PropertyFactoryUtil.forName("companyId").eq(companyId));
        }
        catch (Exception e)
        {
            // Entity doesn't have companyId field, skip restriction
            _log.debug("Entity doesn't support company restriction", e);
        }
        return query;
    }

    private static final Log _log = LogFactoryUtil.getLog(DynamicQueryUtil.class);
}