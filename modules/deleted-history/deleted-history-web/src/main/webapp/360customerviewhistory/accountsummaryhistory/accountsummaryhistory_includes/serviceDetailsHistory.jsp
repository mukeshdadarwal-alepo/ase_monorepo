<%@page import="com.alepo.ase.utils.CommonUtils"%>
<%@page import="com.alepo.product.ase.service.PlanLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.Date"%>
<%@page import="java.util.Calendar"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>
<%@page import="com.alepo.delegate.handler.DelegateResponse"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page	import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.alepo.product.ase.model.ServicesTransactions"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page	import="com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.ServicesLocalServiceUtil"%>
<%@page import="java.util.List"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="java.util.HashMap"%>
<%
    long productIndex = 0;
    productIndex = usersHistoryObject.getPlanIndex();
%>

<div class="content-tab">
<h2><liferay-ui:message key="SERVICE_DETAILS" /></h2>
<table class="taglib-search-iterator">
	<tr>
		<td width="40%"><label><liferay-ui:message key="PRODUCT" /></label></td>
		<%
		    String productName = PlanLocalServiceUtil.getPlan(productIndex).getPlanName();
		%>
		<td><%=productName%> </td>
	</tr>
	<tr>
		<td width="40%"><label><liferay-ui:message key="PRODUCT_DESCRIPTION" /></label></td>
		<%
		    String description = PlanLocalServiceUtil.getPlan(productIndex).getDescription();
		%>
		<td><%=description%> </td>
	</tr>
	<tr>
		<td colspan="2">
		<!-- 	<%//@include file="/html/360customerviewhistory/accountsummaryhistory/accountsummaryhistory_includes/usersServicesHistory.jsp"%>  -->
		</td>
	</tr>
</table>
</div>