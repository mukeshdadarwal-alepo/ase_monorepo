<%@ include file="../init.jsp"%>

<%
	String pName = "troubleticket_WAR_troubleticket"; 
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName);
	PortletURL troubleTicketURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.RENDER_PHASE);
	troubleTicketURL.setParameter("mvcPath", "/troubleticket/troubleticket_edit_accordion.jsp");
	troubleTicketURL.setParameter("CMD", "edit");
	troubleTicketURL.setParameter("recId", "recIdVal");
	troubleTicketURL.setWindowState(LiferayWindowState.NORMAL);
%>
<script type="text/javascript">
	function returnRenderURL(dataValue)
	{
		var url = "<%=troubleTicketURL%>";
		url = url.replace("recIdVal", dataValue);
		return '<a href="#" onClick="location.href=\''+url+'\'"><i class="fa-solid fa-pen pr-1"></i>'+dataValue+'</a>';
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
		addVisible="false"
		languageKeyPrefix="RELEASEDTROUBLETICKET"
		showUpdateLink="false">  
		<fnrender columnIndex="0"> 
			return returnRenderURL(row['troubleticketindex']);
		</fnrender>
</alepo-datatable:datatable>