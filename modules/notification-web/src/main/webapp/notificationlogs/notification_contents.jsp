<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.se.notification.service.NotificationObjLocalServiceUtil"%>
<%@page import="com.alepo.se.notification.model.NotificationObj"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="java.util.Map"%>
<%

JSONObject json = JSONFactoryUtil.createJSONObject();
String contents = "";
long nfid = GetterUtil.getLong(request.getParameter("nfid"));
try
{
   NotificationObj obj =  NotificationObjLocalServiceUtil.getNotificationObj(nfid);
   contents = obj.getContents();    
}
catch (Throwable t) 
{
	log(t.getMessage(),t);
}
finally
{
    json.put("contents", contents);
	out.print(json.toString());
} 
%>