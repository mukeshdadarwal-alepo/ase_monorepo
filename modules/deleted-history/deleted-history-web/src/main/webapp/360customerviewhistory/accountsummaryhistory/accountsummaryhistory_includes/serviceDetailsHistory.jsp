




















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
		<!-- 	<%//@include file="/360customerviewhistory/accountsummaryhistory/accountsummaryhistory_includes/usersServicesHistory.jsp"%>  -->
		</td>
	</tr>
</table>
</div>