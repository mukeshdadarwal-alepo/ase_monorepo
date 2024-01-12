<%@ include file="../init.jsp" %>
<alepo-core:help name="customers-guide"/>
<fieldset><legend><liferay-ui:message key="SEARCH" /></legend>	
		<jsp:include page="userhistory_search.jsp" />
</fieldset>
<fieldset><legend><liferay-ui:message key="USER_DELETE_HISTORY" /></legend>	
		<jsp:include page="userhistory_list.jsp" />
</fieldset>

