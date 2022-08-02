<%@ include file="../init.jsp"%>
<%
    if (ParamUtil.getBoolean(request, "displayActive", true))
    {
%>
<jsp:include page="account_history_list.jsp" />
<%
    }
%>