<%@ include file="../init.jsp"%>
<fieldset>
	<legend><liferay-ui:message key="SEARCH" /></legend>
	<div class="colapse-section">
		<jsp:include page="tieredtariffpolicy_search.jsp"></jsp:include>
	</div>
</fieldset>
<hr>
<fieldset>
	<legend>
		<liferay-ui:message key="TIEREDTARIFFPOLICY_TIEREDTARIFFPOLICYLIST" />
	</legend>
	<jsp:include page="tieredtariffpolicy_list.jsp"></jsp:include>
</fieldset>
