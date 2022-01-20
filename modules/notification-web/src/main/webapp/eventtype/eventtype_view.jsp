<%@include file="../init.jsp"%>
<alepo-core:help name="eventTypes-guide"/>
<div id="main-content">
	<fieldset>
		<legend><liferay-ui:message key="EVENTTYPE" /></legend>
			<jsp:include page="eventtype_form.jsp"/>
	</fieldset>
	<fieldset>
		<legend><liferay-ui:message key="EVENTTYPELIST" /></legend>
			<jsp:include page="eventtype_list.jsp"/>
	</fieldset>
</div>