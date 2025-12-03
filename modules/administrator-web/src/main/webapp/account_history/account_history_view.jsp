<%@ include file="../init.jsp"%>
<%if (ParamUtil.getBoolean(request, "displayActive", true))
{%>
	<jsp:include page="account_history_list.jsp"/>
<%}%>
<%if (ParamUtil.getBoolean(request, "displayDeleted", true))
{%>
	<jsp:include page="account_history_deleted_users_list.jsp"/>
<%}%>