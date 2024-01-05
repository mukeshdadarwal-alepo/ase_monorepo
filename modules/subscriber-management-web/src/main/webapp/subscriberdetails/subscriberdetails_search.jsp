
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.service.AffiliatesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.Affiliates"%>
<%@page import="java.util.List"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"%>
<%@page import="com.alepo.product.ase.model.Plan"%>
<%@page import="com.alepo.product.ase.service.PlanLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.BillingPolicy"%>
<%@page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil" %>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.HashMap"%>
<%@page import="org.apache.axis.utils.StringUtils"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>

<%@ include file="../init.jsp" %>
<%
	boolean isGlobalSearchEnabled = GetterUtil.getBoolean(PropsUtil.get("alepo.globalsearch.enabled"), false);
%>

<script type="text/javascript">
jQuery(document).ready(function() 
{
	<%if(!isGlobalSearchEnabled){ %>
		jQuery('#advancedSearchOptions').css('display', '');
	<%}%>
});
var Filter_name = document.getElementsByTagName('legend')[0];
function hideSearch(){
	$('#searchCustomerDetails').css('display','none');
	$('#show_filter').css('display','');
	Filter_name.style.display='none';
}

function showSearch(){
	$('#searchCustomerDetails').css('display','');
	$('#show_filter').css('display','none');
	Filter_name.style.display='';
}

</script>
<style>
select {
	min-width: 80px;
	max-width: 15px;
}
</style>

<table class="taglib-search-iterator">
	<%if(isGlobalSearchEnabled){ %>
	<tr id="advancedSearchOptionsLink" >
		<td colspan="3">
			<a href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', 'none');jQuery('#advancedSearchOptions').css('display', '');return false;"><liferay-ui:message key="SHOW_ADVANCED_SEARCH" /></a>
		</td>
	</tr>
	<%} %>
	
	<tr id="advancedSearchOptions" style="display: none;">
		<td colspan="3">
			<br/>
			<%if(isGlobalSearchEnabled){ %>
			<hr><a class="seperator" class="seperator" href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', '');jQuery('#advancedSearchOptions').css('display', 'none');return false;"><liferay-ui:message key="HIDE_ADVANCED_SEARCH" /></a>
			<%} %>
			<form id="searchCustomerDetails">
				<jsp:include page="advanceSearch.jsp"></jsp:include>
				<br/>
				<hr>
				<br/>
				<input id="search-button" class="search-button" TYPE="submit" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="callSearch();  return false;"/>
				<input class="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchCustomerDetails');oTableCustomerDetails.fnDraw(true);"/>
	            <input class="hide-search" type="button" onclick="hideSearch();" value="<liferay-ui:message key="HIDE_SEARCH"/>">
			</form>
			<div id="show_filter" class="actions">
				<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="showSearch();" />
			</div>
		</td>
	</tr>
</table>
