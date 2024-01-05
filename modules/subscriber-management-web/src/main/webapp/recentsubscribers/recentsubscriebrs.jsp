<jsp:directive.page import="com.liferay.portlet.PortletURLImpl"/>
<jsp:directive.page import="javax.portlet.PortletRequest"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.SubscriberDetail"/>
<jsp:directive.page import="javax.portlet.WindowState"/>
<jsp:directive.page import="javax.portlet.PortletURL"/>
<jsp:directive.page import="com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.service.UserLocalServiceUtil"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.liferay.portal.model.Layout"/>
<jsp:directive.page import="com.liferay.portal.service.LayoutLocalServiceUtil"/>

<%
long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement5231");
 %>

<style>
table.display thead th {
    border-bottom: 1px solid #5a5a5a;
    cursor: pointer;
    font-weight: normal;
    padding: 17px 18px 3px 10px;
}
</style>

<script>
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableImportTemplates = jQuery('#recent-users-table').dataTable({
			"bAutoWidth": false,
			"aaSorting": [[ 5, "asc" ]],
			"iDisplayLength": 10,
			"sDom": 'lTrRtip'
		});
	});
</script>
<alepo-core:help name="recentVisitedCustomers-guide"/>
<fieldset><legend><liferay-ui:message key="RECENT_HISTORY"/></legend>
<table id="recent-users-table" class="display">
	<thead>
		<tr class="portlet-section-header results-header">
			<th><liferay-ui:message key="USER_ID" /></th>
			<th><liferay-ui:message key="USER_NAME" /></th>
			<th><liferay-ui:message key="LAST_VISIT_TIME" /></th>
		</tr>
	</thead>
	<tbody>
		<%
		Map<String, String> usersMap=(Map<String, String>)session.getAttribute("recentViewMap");
		if (usersMap != null){
		for(String userStr:usersMap.keySet())
		{
			try { 
			 Subscriber subscriebr = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userStr));
			SubscriberDetail subscriebrDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(userStr));
			
			PortletURL pURL = new PortletURLImpl(request, "customerview_WAR_subscribermanagement5231", plidVal, PortletRequest.RENDER_PHASE);
			pURL.setWindowState(WindowState.MAXIMIZED);
			pURL.setParameter("struts_action", "/ase/customerview_action");
			pURL.setParameter("CMD", "view");
			pURL.setParameter("recId", String.valueOf(subscriebr.getSubscriberIndex()));  
			String url = pURL.toString() + "&userId=" + 
			        subscriebr.getSubscriberId() + "&userIndex=" + 
			                subscriebr.getSubscriberIndex() + "&currentTime=" + System.currentTimeMillis();
		%>
		<tr>
			<td><a href="<%=url.toString() %> "><%=subscriebr.getSubscriberId()%></a></td>
			<td><%=subscriebrDetail.getFirstName() + " " + subscriebrDetail.getLastName()%></td>
			<td><%=usersMap.get(userStr) %></td>
		</tr>
		<%
		}catch(Exception e) {}}
		}
		%>
	</tbody>

</table>

</fieldset>