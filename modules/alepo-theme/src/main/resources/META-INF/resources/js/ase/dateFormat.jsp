
<%@page import="com.liferay.portal.kernel.util.PortalUtil"%>
<%@page import="java.util.Date"%>
<%@page import="com.alepo.se.workflow.utils.AjaxHelper"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%
JSONObject json = JSONFactoryUtil.createJSONObject();

json.put("dateFormat", ConfUtil.get("admin.date.format", "dd-MMM-yyyy"));
json.put("timeFormat", ConfUtil.get("admin.time.format", "HH:mm:ss"));
json.put("serverDateTime", AjaxHelper.formatDate(new Date()));
try{
json.put("customFieldPid",PortalUtil.getPlidFromPortletId(Long.parseLong(request.getParameter("scopeId")), "customfields_WAR_alepoutils5231"));
}
catch(Exception e){
    log("customFieldPid", e);
}
out.print(json.toString());
%>
