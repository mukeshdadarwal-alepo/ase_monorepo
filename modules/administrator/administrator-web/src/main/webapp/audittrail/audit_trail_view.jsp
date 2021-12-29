<%@ include file="../init.jsp"%>
<div class="container-fluid container-fluid-max-xl">
<fieldset><legend ><liferay-ui:message key="SEARCH"/></legend>
	<jsp:include page="audittrail_search.jsp"></jsp:include>
	</fieldset>
<fieldset><legend ><liferay-ui:message key="AUDITTRAIL_AHDITTRAILLIST"/></legend>
	<jsp:include page="audit_trail_list.jsp"></jsp:include>
</fieldset>
</div>