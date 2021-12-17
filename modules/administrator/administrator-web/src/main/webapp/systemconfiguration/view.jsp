<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>
<div class="container-fluid container-fluid-max-xl">
<p class="caption">
	<liferay-ui:message key="systemconfiguration.caption" />
</p>
<jsp:include page="systemconfiguration_search.jsp" />
<jsp:include page="systemconfiguration_list.jsp" />

<script type="text/javascript">
	var oTableSystemConfiguration;
</script>
</div>