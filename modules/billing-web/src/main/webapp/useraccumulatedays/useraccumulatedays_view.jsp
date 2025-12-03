<%@page import="com.liferay.portal.kernel.util.PortalUtil" %>
<% 
	request.getSession().setAttribute("USERNAME","");
	String url=PortalUtil.getCurrentURL(request);
%>
<div class="colapse-section">
		<% if(url.contains("manualexpiration_add")) { %>
		<jsp:include page="useraccumulatedays_form.jsp" />
		<%}else if(url.contains("manualexpiration_view")){ %>
		<br/>
		<jsp:include page="useraccumulatedays_list.jsp" />
		<%}else{ %>
			
			<br/>
			<jsp:include page="useraccumulatedays_list.jsp" />
		<%} %>
		</div>