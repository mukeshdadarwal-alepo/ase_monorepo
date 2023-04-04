<%@page import="com.alepo.se.crm.rc.service.HolidayPolicyLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.rc.model.HolidayPolicy"%>
<%@ include file="/init.jsp" %>
<%
HolidayPolicy holidayPolicy = HolidayPolicyLocalServiceUtil.getHolidayPolicy(1L);
%>
HolidayPolicyNameXXXZZZ : <%=holidayPolicy.getHolidayPolicyName() %>

<p class="caption">
	<liferay-ui:message key="rating-charging-web-legacy.caption" />
</p>