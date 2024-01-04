<%@ include file="../init.jsp" %>
<%
long timeStamp=new Date().getTime();
%>
<script type="text/javascript" src="/inventory-management-5.2.3.1/html/js/inventoryrepository.js?t=<%=timeStamp %>">
</script>
<jsp:include page="inventorytype_list.jsp"></jsp:include>