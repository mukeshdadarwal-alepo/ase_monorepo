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
            List<Object> affObj = CustomQueryLocalServiceUtil.queryResultSet("SELECT count(affiliateIndex) FROM affiliates where companyId=${CompanyId}", null, null, null);
            long affCount = Long.parseLong(String.valueOf(affObj.get(0)));
            List<Object> obj = CustomQueryLocalServiceUtil.queryResultSet("select count(users.userIndex) from users where companyId=${CompanyId}",null, null, null);
            long uCount = Long.parseLong(String.valueOf(obj.get(0)));
            totalCount = String.valueOf(uCount - affCount);
        }
        else if (filter_clause.equalsIgnoreCase("nasConfigured"))
        {
            List<Object> totalNas = CustomQueryLocalServiceUtil.queryResultSet(
                    "select count(nasIndex) from nasConfig where companyId=${CompanyId}", null, null, null);
            totalCount = String.valueOf(totalNas.get(0));
        }
        else if (filter_clause.equalsIgnoreCase("systemUsersOnline"))
        {
            Map sessionUsers = LiveUsers.getSessionUsers(CompanyThreadLocal.getCompanyId());
            totalCount = String.valueOf(sessionUsers.size());
        }
        else if (filter_clause.equalsIgnoreCase("totalActiveUsers"))
        {
            List<Object> affObj = CustomQueryLocalServiceUtil.queryResultSet("SELECT count(affiliateIndex) FROM affiliates where companyId=${CompanyId}", null, null, null);
            long affCount = Long.parseLong(String.valueOf(affObj.get(0)));
            List<Object> obj = CustomQueryLocalServiceUtil.queryResultSet("select count(users.userIndex) from users where companyId=${CompanyId} and userActive=1",null, null, null);
            long uCount = Long.parseLong(String.valueOf(obj.get(0)));
            totalCount = String.valueOf(uCount - affCount);
        }
        else if (filter_clause.equalsIgnoreCase("newCustomers"))
        {
            List<Object> obj = CustomQueryLocalServiceUtil.queryResultSet("SELECT COUNT(users.userIndex) FROM users WHERE companyId=${CompanyId} and startDate >= CURDATE() - INTERVAL 30 DAY",null, null, null);
            long uCount = Long.parseLong(String.valueOf(obj.get(0)));
            totalCount = String.valueOf(uCount);
        }
        else if (filter_clause.equalsIgnoreCase("totalAffiliates"))
        {
            List<Object> affObj = CustomQueryLocalServiceUtil.queryResultSet("SELECT count(affiliateIndex) FROM affiliates where companyId=${CompanyId}", null, null, null);
            long affCount = Long.parseLong(String.valueOf(affObj.get(0)));
            totalCount = String.valueOf(affCount);
        }
        else if (filter_clause.equalsIgnoreCase("ocsSessions"))
        {
            List<Object> obj1 = CustomQueryLocalServiceUtil.queryResultSet(
                    "select count(sessionId) from Sessions where companyId=${CompanyId} and applicationId='" +  ocsId + "' and parentSessionId=''", null, null, null);
            totalCount = String.valueOf(obj1.get(0));
        }
        else if (filter_clause.equalsIgnoreCase("policySessions"))
        {
            List<Object> obj1 = CustomQueryLocalServiceUtil.queryResultSet(
                    "select count(sessionId) from Sessions where companyId=${CompanyId} and applicationId='"+ pcrfId +"' and parentSessionId=''", null, null, null);
            totalCount = String.valueOf(obj1.get(0));
        }
        else if (filter_clause.equalsIgnoreCase("totalSessions"))
        {
            List<Object> obj1 = CustomQueryLocalServiceUtil.queryResultSet(
                    "select count(sessionId) from Sessions where companyId=${CompanyId} and parentSessionId=''", null, null, null);
            totalCount = String.valueOf(obj1.get(0));
        }
        else if (filter_clause.equalsIgnoreCase("totalTenants"))
        {
            List<Object> obj1 = CustomQueryLocalServiceUtil.queryResultSet(
                    "select count(companyId) from company where webId != '" + defaultTenantWebId + "'", null, null, null);
            totalCount = String.valueOf(obj1.get(0));
        }
        else if (filter_clause.equalsIgnoreCase("totalActiveTenants"))
        {
            List<Object> obj1 = CustomQueryLocalServiceUtil.queryResultSet(
                    "select count(companyId) from company where active_=1 and webId != '" + defaultTenantWebId + "'", null, null, null);
            totalCount = String.valueOf(obj1.get(0));
        }
        else if (filter_clause.equalsIgnoreCase("totalBilledAmountForAllTenants"))
        {
            List<Object> amountObj = CustomQueryLocalServiceUtil.queryResultSet("SELECT SUM(TOTAL) FROM BILLS", null, null, null);
            totalCount = (amountObj != null && !amountObj.isEmpty() && amountObj.get(0) != null) ? String.valueOf(amountObj.get(0)) : "0";
        }
        else if (filter_clause.equalsIgnoreCase("totalBilledAmountForTenant"))
        {
            List<Object> amountObj = CustomQueryLocalServiceUtil.queryResultSet("SELECT SUM(TOTAL) FROM BILLS WHERE COMPANYID = " + CompanyThreadLocal.getCompanyId() , null, null, null);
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