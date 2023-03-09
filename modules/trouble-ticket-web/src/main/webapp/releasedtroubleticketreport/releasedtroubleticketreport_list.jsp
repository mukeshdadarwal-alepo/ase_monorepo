<jsp:directive.page isELIgnored="false" />
<jsp:directive.page	import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page	import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.product.ase.model.TroubleTickets" />
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>

<script type="text/javascript">
	function returnRenderURL(dataValue)
	{
		var url = Liferay.PortletURL.createRenderURL();
		url.setWindowState('exclusive');
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket5231")%>');
		url.setPortletId('troubleticket_WAR_troubleticket5231');
		url.setParameter("CMD","edit");
		url.setPortletMode("view");
		//url.setParameter("struts_action","/ase/troubleticket_action");
		url.setParameter("recId",dataValue);		
		url.setParameter("from360","");
		var edit= "edit";
		return '<a name="TicketNum" href="javascript:displayPage(\'' + url + '\',\'ticketrelease-content-panel\');">' + dataValue + '</a>';
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableReleasedTroubleTicketsReport" 
		datatableColumns="
				table.tt.troubleticketindex,
				table.tth.operator,
				[d]table.tth.historydate" 
		searchColumns="
				table.tth.operator,
				[d]table.tth.historydate"
		queryId="releasetroubletickets.list" 
		entityClass="<%=TroubleTickets.class.getName()%>" 
		deleteVisible="true" 
		addVisible="true"
		languageKeyPrefix="RELEASEDTROUBLETICKET"
		showUpdateLink="false" 
		addUpdateWithPopup="false">  
		
		<fnrender columnIndex="0"> 
			return returnRenderURL(oObj.aData[0]);
		</fnrender>
</alepo-datatable:datatable> 