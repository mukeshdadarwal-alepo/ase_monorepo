<%@include file="../init.jsp" %>

<fieldset><legend><liferay-ui:message key="SEARCH"/></legend>	
		<%@include file="usergroup_search.jsp" %>
</fieldset>
<fieldset><legend ><liferay-ui:message key="USERGROUPLIST"/></legend>	
	<%@include file="usergroup_list.jsp" %>
</fieldset>
<alepo-core:help name="departments-guide"/>