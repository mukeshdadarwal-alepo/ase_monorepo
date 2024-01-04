<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%
long affiliateIndex=GetterUtil.getLong((String) request.getParameter("affiliateIndex"), 0);
%>
<%if(affiliateIndex==0){%>
<jsp:include page="stocktransferpolicy_list.jsp"></jsp:include>
<%}else{%>
<jsp:include page="stocktransferpolicy_listOveride.jsp"></jsp:include>
<%}%>
