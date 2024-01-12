<%@ include file="../init.jsp" %>
<alepo-core:help name="invoicesArchived-guide"/>
<fieldset>
	<legend><liferay-ui:message key="SEARCH" /></legend>	
	<jsp:include page="invoiceshistory_search.jsp" />
</fieldset>
<fieldset>
	<legend><liferay-ui:message key="INVOICE_HISTORY" /></legend>	
	<jsp:include page="invoiceshistory_list.jsp" />
</fieldset>