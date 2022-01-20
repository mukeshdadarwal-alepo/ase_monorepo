<%@include file="../init.jsp"%>

<div id="main-content">
	<fieldset>
		<legend><liferay-ui:message key="VARIABLENAME" /></legend>
			<jsp:include page="templatevar_form.jsp"/>
	</fieldset>
	<fieldset>
		<legend><liferay-ui:message key="VARIABLE_LIST" /></legend>
			<jsp:include page="templatevar_list.jsp"/>
	</fieldset>
</div>