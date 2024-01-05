<%@ include file="../init.jsp" %>

<fieldset><legend><liferay-ui:message key="SEARCH" /></legend>	
		<jsp:include page="transactionshistory_search.jsp" />
</fieldset>
<fieldset><legend><liferay-ui:message key="TRANSACTIONS_HISTORY" /></legend>	
		<jsp:include page="transactionshistory_list.jsp" />
</fieldset>
