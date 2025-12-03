<%@page import="com.liferay.portal.kernel.util.PropsKeys"%>
<%@page import="com.liferay.portal.kernel.util.PropsUtil"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.LogFactory"%>
<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.util.PortalUtil"%>
<%@page import="java.util.Map"%>
<%@page import="com.liferay.portal.liveusers.LiveUsers"%>
<%@page import="java.util.List"%>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="com.alepo.se.workflow.utils.SqlQueriesUtil"%>
<%
	String defaultTenantWebId=PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID);
    JSONObject json = JSONFactoryUtil.createJSONObject();
    String totalCount = "0";
    String filter_clause = GetterUtil.getString(request.getParameter("type"));
    String ocsId = ConfUtil.getInstance().getKeyValue("ALEPOAPPLICATION", "OCS_Application_ID", "");
    if (StringUtils.isEmpty(ocsId))
    {
		ocsId = "4";
	}
	String pcrfId = ConfUtil.getInstance().getKeyValue("ALEPOAPPLICATION", "PCRF_Application_ID", "");
	if (StringUtils.isEmpty(pcrfId))
	{
	        pcrfId = "16777238";
	}

    try
    {
        if (filter_clause.equalsIgnoreCase("totalUsers"))
        {
            String affCountQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.AFFILIATES.COUNT");
            List<Object> affObj = CustomQueryLocalServiceUtil.queryResultSet(affCountQuery, null, null, null);
            long affCount = Long.parseLong(String.valueOf(affObj.get(0)));
            String userCountQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.USERS.COUNT");
            List<Object> obj = CustomQueryLocalServiceUtil.queryResultSet(userCountQuery, null, null, null);
            long uCount = Long.parseLong(String.valueOf(obj.get(0)));
            totalCount = String.valueOf(uCount - affCount);
        }
        else if (filter_clause.equalsIgnoreCase("nasConfigured"))
        {
            String nasCountQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.NASCONFIG.COUNT");
            List<Object> totalNas = CustomQueryLocalServiceUtil.queryResultSet(nasCountQuery, null, null, null);
            totalCount = String.valueOf(totalNas.get(0));
        }
        else if (filter_clause.equalsIgnoreCase("systemUsersOnline"))
        {
            Map sessionUsers = LiveUsers.getSessionUsers(CompanyThreadLocal.getCompanyId());
            totalCount = String.valueOf(sessionUsers.size());
        }
        else if (filter_clause.equalsIgnoreCase("totalActiveUsers"))
        {
            String affCountQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.AFFILIATES.COUNT");
            List<Object> affObj = CustomQueryLocalServiceUtil.queryResultSet(affCountQuery, null, null, null);
            long affCount = Long.parseLong(String.valueOf(affObj.get(0)));
            String activeUserCountQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.USERS.ACTIVE_COUNT");
            List<Object> obj = CustomQueryLocalServiceUtil.queryResultSet(activeUserCountQuery, null, null, null);
            long uCount = Long.parseLong(String.valueOf(obj.get(0)));
            totalCount = String.valueOf(uCount - affCount);
        }
        else if (filter_clause.equalsIgnoreCase("newCustomers"))
        {
            String newCustomersQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.USERS.NEW_CUSTOMERS_COUNT");
            List<Object> obj = CustomQueryLocalServiceUtil.queryResultSet(newCustomersQuery, null, null, null);
            long uCount = Long.parseLong(String.valueOf(obj.get(0)));
            totalCount = String.valueOf(uCount);
        }
        else if (filter_clause.equalsIgnoreCase("totalAffiliates"))
        {
            String affCountQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.AFFILIATES.COUNT");
            List<Object> affObj = CustomQueryLocalServiceUtil.queryResultSet(affCountQuery, null, null, null);
            long affCount = Long.parseLong(String.valueOf(affObj.get(0)));
            totalCount = String.valueOf(affCount);
        }
        else if (filter_clause.equalsIgnoreCase("ocsSessions"))
        {
            String ocsSessionsQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.SESSIONS.OCS_COUNT");
            ocsSessionsQuery = ocsSessionsQuery.replace("${APPLICATION_ID}", ocsId);
            List<Object> obj1 = CustomQueryLocalServiceUtil.queryResultSet(ocsSessionsQuery, null, null, null);
            totalCount = String.valueOf(obj1.get(0));
        }
        else if (filter_clause.equalsIgnoreCase("policySessions"))
        {
            String policySessionsQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.SESSIONS.POLICY_COUNT");
            policySessionsQuery = policySessionsQuery.replace("${APPLICATION_ID}", pcrfId);
            List<Object> obj1 = CustomQueryLocalServiceUtil.queryResultSet(policySessionsQuery, null, null, null);
            totalCount = String.valueOf(obj1.get(0));
        }
        else if (filter_clause.equalsIgnoreCase("totalSessions"))
        {
            String totalSessionsQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.SESSIONS.TOTAL_COUNT");
            List<Object> obj1 = CustomQueryLocalServiceUtil.queryResultSet(totalSessionsQuery, null, null, null);
            totalCount = String.valueOf(obj1.get(0));
        }
        else if (filter_clause.equalsIgnoreCase("totalTenants"))
        {
            String totalTenantsQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.COMPANY.TENANT_COUNT");
            totalTenantsQuery = totalTenantsQuery.replace("${DEFAULT_TENANT_WEB_ID}", defaultTenantWebId);
            List<Object> obj1 = CustomQueryLocalServiceUtil.queryResultSet(totalTenantsQuery, null, null, null);
            totalCount = String.valueOf(obj1.get(0));
        }
        else if (filter_clause.equalsIgnoreCase("totalActiveTenants"))
        {
            String totalActiveTenantsQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.COMPANY.ACTIVE_TENANT_COUNT");
            totalActiveTenantsQuery = totalActiveTenantsQuery.replace("${DEFAULT_TENANT_WEB_ID}", "'" + defaultTenantWebId + "'");
            List<Object> obj1 = CustomQueryLocalServiceUtil.queryResultSet(totalActiveTenantsQuery, null, null, null);
            totalCount = String.valueOf(obj1.get(0));
        }
        else if (filter_clause.equalsIgnoreCase("totalBilledAmountForAllTenants"))
        {
            String totalBilledAmountQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.BILLS.TOTAL_AMOUNT_ALL_TENANTS");
            List<Object> amountObj = CustomQueryLocalServiceUtil.queryResultSet(totalBilledAmountQuery, null, null, null);
            totalCount = (amountObj != null && !amountObj.isEmpty() && amountObj.get(0) != null) ? String.valueOf(amountObj.get(0)) : "0";
        }
        else if (filter_clause.equalsIgnoreCase("totalBilledAmountForTenant"))
        {
            String totalBilledAmountByTenantQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.BILLS.TOTAL_AMOUNT_BY_TENANT");
            List<Object> amountObj = CustomQueryLocalServiceUtil.queryResultSet(totalBilledAmountByTenantQuery, null, null, null);
            totalCount = (amountObj != null && !amountObj.isEmpty() && amountObj.get(0) != null) ? String.valueOf(amountObj.get(0)) : "0";
        }
    }
    catch (Throwable t)
    {
        t.printStackTrace();
        log(t.getMessage(), t);
    }
    finally
    {
        json.put(filter_clause, totalCount);
        out.print(json.toString());
    }
%>