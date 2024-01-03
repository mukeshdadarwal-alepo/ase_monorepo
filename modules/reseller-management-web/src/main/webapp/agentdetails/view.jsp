<%@include file="../init.jsp" %>
<fieldset><legend><liferay-ui:message key="SYSTEM_USER_SEARCH"/></legend>	
		<jsp:include page="agentdetails_search.jsp" />
</fieldset>
<fieldset><legend ><liferay-ui:message key="SYSTEM_USER_LIST"/></legend>	
		<jsp:include page="agentdetails_list.jsp" />
</fieldset>

<alepo-core:help name="manageSystemUsers-guide"/>