<%@ include file="../init.jsp" %>
<%
long timeStamp=new Date().getTime();
%>
<script type="text/javascript" src="<%=ctxPath%>/js/inventoryrepository.js?t=<%=timeStamp%>">
</script>
<jsp:include page="inventorytype_list.jsp"></jsp:include>