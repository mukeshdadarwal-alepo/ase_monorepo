<%@ include file="../init.jsp" %>
<%
	String tabNames = "USERDOCUMENTS_SEARCH";
	String userIndex = request.getParameter("recId");
	if(userIndex!=null){
		tabNames +=",USERDOCUMENTS_ADD";
	}

%>
<% if(userIndex!=null){ %>
<liferay-ui:tabs names="<%=tabNames %>" refresh="false">
	<liferay-ui:section>		
		<jsp:include page="userdocuments_search.jsp" />		
	</liferay-ui:section>	
	<liferay-ui:section>
		<jsp:include page="userdocuments_form.jsp" />
	</liferay-ui:section>	
	
</liferay-ui:tabs>	
<% } else{%>
<jsp:include page="userdocuments_search.jsp"></jsp:include>
<%}%>