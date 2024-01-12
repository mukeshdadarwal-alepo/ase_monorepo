<script type="text/javascript" src="/wintersky-theme/javascript/ase/onload.js?t=<%=request.getSession().getCreationTime()%>">
</script>
<%@ include file="../init.jsp"%>
<jsp:include page="customercareaudittrail_search.jsp" />
<jsp:include page="customercareaudittrail_list.jsp" />
<alepo-core:help name="customerCareAuditTrail-guide"/>