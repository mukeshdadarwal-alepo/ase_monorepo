<%@ include file="../init.jsp"%>
<jsp:include page="../js/banktypes.js.jsp"></jsp:include>
<alepo-core:help name="chargingSessions-guide"/>

<div id="main-content">
	<fieldset>
		<legend><liferay-ui:message key="SEARCH" /></legend>
		<%@ include file="sessions_search.jsp"%>
	</fieldset>
	<fieldset>
		<legend><liferay-ui:message key="SESSIONS_LIST" /></legend>
		<%@ include file="sessions_list.jsp"%>
	</fieldset>
</div>