<%@ include file="../init.jsp" %>
<%
	String tabNames = "USERDOCUMENTS_SEARCH";
	String userIndex = request.getParameter("recId");
	if(userIndex!=null){
		tabNames +=",USERDOCUMENTS_ADD";
	}

%>
<% if(userIndex!=null){ %>
<div id="alepo-liferay-tabs" style="border-style: none !important;">
<liferay-ui:tabs names="<%=tabNames %>" refresh="false">
	<liferay-ui:section>	
		<br>	
	</liferay-ui:section>	
	<liferay-ui:section>
		<jsp:include page="/affiliates/userdocuments_form.jsp" />
	</liferay-ui:section>		
</liferay-ui:tabs>
</div>	
<%}%>