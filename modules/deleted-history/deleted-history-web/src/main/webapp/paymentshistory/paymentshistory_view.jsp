<%@ include file="../init.jsp" %>
<alepo-core:help name="payments-guide"/>
<fieldset><legend><liferay-ui:message key="SEARCH" /></legend>	
		<jsp:include page="paymentshistory_search.jsp" />
</fieldset>
<fieldset><legend><liferay-ui:message key="PAYMENT_HISTORY" /></legend>	
		<jsp:include page="paymentshistory_list.jsp" />
</fieldset>

