<%@ include file="../init.jsp" %>

<%
	String userIndex = request.getParameter("userIndex");
	request.setAttribute("userIndex", userIndex);
%>
<div><%@ include file="promotionshistory_list.jsp" %> </div>  
<div><%@ include file="promotionalOfferForManualPromotion_list.jsp" %></div> 
