<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="java.util.Arrays"%>
<%@page import="java.util.Set"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.List"%>
<%@page import="java.util.*"%>
<%
	PortletURL renderURL7 = renderResponse.createRenderURL();
	renderURL7.setParameter("struts_action", "/history/extendexpirydatehistoryaction");
	renderURL7.setParameter("CMD", "subscriptionrack"); 
	renderURL7.setWindowState(LiferayWindowState.POP_UP);
	renderURL7.setParameter("recId", recId);
%>



<div class="content-tab">
<h2><liferay-ui:message key="ACCESS_DETAILS"/></h2> 
<table class="taglib-search-iterator">
	<tr>
		<td width="40%"><label style="white-space: normal;"><liferay-ui:message key="STATIC_IP_ADDRESS"/></label></td>
		<td>	</td>
	</tr>
	<tr>
		<td width="40%"><label><liferay-ui:message key="NOTES"/></label></td>
		<td ><textarea name="<portlet:namespace/>comments" style="width: 200px; height: 78px;"
				 readonly="readonly" ><%=userDetailsHistoryObject.getComments()%></textarea></td>
	</tr>
	</table>
</div>