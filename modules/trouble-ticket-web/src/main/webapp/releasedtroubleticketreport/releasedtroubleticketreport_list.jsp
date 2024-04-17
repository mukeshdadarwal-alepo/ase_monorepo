<%@ include file="../init.jsp"%>
<script type="text/javascript">
	function returnRenderURL(dataValue)
	{
		var url = Liferay.PortletURL.createRenderURL();
		url.setWindowState('exclusive');
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket")%>');
		url.setPortletId('troubleticket_WAR_troubleticket');
		url.setParameter("CMD","edit");
		url.setPortletMode("view");
		//url.setParameter("mvcPath","/ase/troubleticket_action");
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
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 
		deleteVisible="true" 
		addVisible="true"
		languageKeyPrefix="RELEASEDTROUBLETICKET"
		showUpdateLink="false" 
		addUpdateWithPopup="false">  
		<fnrender columnIndex="0"> 
			return returnRenderURL(row[0]);
		</fnrender>
</alepo-datatable:datatable> 