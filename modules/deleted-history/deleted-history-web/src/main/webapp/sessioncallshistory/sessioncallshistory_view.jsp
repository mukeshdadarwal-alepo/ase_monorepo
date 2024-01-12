<%@ include file="../init.jsp" %>
<alepo-core:help name="session/call-guide"/>
<fieldset><legend><liferay-ui:message key="SEARCH" /></legend>	
		<jsp:include page="sessioncallshistory_search.jsp" />
</fieldset>
<fieldset><legend><liferay-ui:message key="SESSION_CALLS_HISTORY" /></legend>	
		<jsp:include page="sessioncallshistory_list.jsp" />
</fieldset>

