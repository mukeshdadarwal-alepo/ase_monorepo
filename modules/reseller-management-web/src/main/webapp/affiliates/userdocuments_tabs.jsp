<%@ include file="../init.jsp" %>
<%
    String userIndex = request.getParameter("recId");
%>

<jsp:include page="/userdocuments/userdocuments_search.jsp" />
<jsp:include page="/userdocuments/userdocuments_list.jsp" />