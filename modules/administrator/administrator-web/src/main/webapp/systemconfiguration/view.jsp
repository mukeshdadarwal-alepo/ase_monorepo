<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>
<p class="caption">
	<liferay-ui:message key="systemconfiguration.caption" />
</p>
<jsp:include page="systemconfiguration_search.jsp" />
<jsp:include page="systemconfiguration_list.jsp" />

<script type="text/javascript">
	var oTableSystemConfiguration;
</script>
<liferay-ui:success key="ADDED_SUCCESSFULLY" message="ADDED_SUCCESSFULLY" />