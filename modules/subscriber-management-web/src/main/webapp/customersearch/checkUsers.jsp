<%@page import="java.util.List"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>


<%
    JSONObject json = JSONFactoryUtil.createJSONObject();
    String filter_clause = request.getParameter("filter-clause");
    String usersQuery = "SELECT USERS.USERINDEX, USERS.USERID FROM USERS, USERDETAILS WHERE USERS.companyId=USERDETAILS.companyId AND companyId=${CompanyId} and USERS.USERINDEX=USERDETAILS.USERINDEX AND 1=1 " + filter_clause;
    boolean directRedirect = false;
    try
    {
        List<Object> obj = CustomQueryLocalServiceUtil.queryResultSet(usersQuery, 5);
        if (obj.size() == 1)
        {
            Object[] userObj = (Object[]) obj.get(0);
            directRedirect = true;
            json.put("userIndex", String.valueOf(userObj[0]));
            json.put("userId", String.valueOf(userObj[1]));
        }
    }
    catch (Throwable t)
    {
        t.printStackTrace();
    }
    finally
    {
        json.put("directRedirect", directRedirect);
        out.print(json.toString());
    }
%>