<%@ include file="../init.jsp" %>

<% 
String recId = request.getParameter("recId");
Map<String, String> statusMap = null;
statusMap = ConfUtil.getInstance().getKeyValues("[TTStatus]", "Message.properties");

String pushVariables = "appFilter=table.TROUBLETICKETS.troubleTicketIndex:" + (String) request.getParameter("recId");
%>

<script type="text/javascript">
	
$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTableTroubleTicketsHistory-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableTroubleTicketsHistory.row(tr);
         var icon = $(this).find('i');
		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
			icon.removeClass('fa-angle-up').addClass('fa-angle-down');
		} else {
			// Open this row
			row.child(fnFormatDetails(row.data())).show();
			tr.addClass('shown');
			icon.removeClass('fa-angle-down').addClass('fa-angle-up');
			
		}
	});
});

	function getStatusName(statusNumber){
		<% for (String s : statusMap.keySet()){%>
	   		if(statusNumber=='<%=s%>'){
				return '<%=statusMap.get(s)%>';
	   		}
		<%}%>
	}

	function fnFormatDetails(row)
	{
	    var sOut = '<table id="tt-history-' + escape(row['historyDate']) + '" class="taglib-search-iterator width100">';
	    	sOut +='<tbody>';
	    	sOut +='<tr>';
	    	sOut +='<td colspan="4">';
	    	sOut +='<label><liferay-ui:message key="INTERNAL_COMMENTS" /></label><br/>';
	    	sOut +='<textarea readonly="readonly" class="form-control">'+ row['internalComments'] +'</textarea>';
	    	sOut +='</td>';
	    	sOut +='</tr>';
	    	sOut +='<tr>';
	    	sOut +='<td colspan="4">';
	    	sOut +='<label><liferay-ui:message key="EXTERNAL_COMMENTS" /></label><br/>';
	    	sOut +='<textarea readonly="readonly" class="form-control">'+ row['externalComments'] +'</textarea>';
	    	sOut +='</td>';
	    	sOut +='</tr>';
	    	sOut +='</tbody>';
	    	sOut +='</table>';
	    return sOut;
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableTroubleTicketsHistory"
	datatableColumns="
		[d]table.TROUBLETICKETS.historyDate,
		table.TROUBLETICKETS.operator,
		table.TROUBLETICKETS.problemDescription,
		table.TROUBLETICKETS.resoultionDescription,
		table.TROUBLETICKETS.severity,
		table.TROUBLETICKETS.status,
		[d]table.TROUBLETICKETS.lastStatusUpdateTime,
		[d]table.TROUBLETICKETS.createDate,
		table.TROUBLETICKETS.createdBy,
		table.CATEGORY.TTCATEGORYNAME,
		table.ASSIGNEDUSER.SCREENNAME,
		table.PRIORITY.CONFIGVALUE,
		table.TROUBLETICKETS.synopsis,
		table.CUSTOMERS.userid,
		table.TROUBLETICKETS.masterTicketId,
		table.SUBCATEGORY.TTSUBCATEGORYNAME,
		table.DEPARTMENT.name,
		table.TROUBLETICKETS.lastUpdatedFromIP,
		table.TROUBLETICKETS.customField1,
		table.TROUBLETICKETS.customField2,
		table.TROUBLETICKETS.customField3,
		table.TROUBLETICKETS.customField4,
		table.TROUBLETICKETS.customField5,
		table.TROUBLETICKETS.customField6,
		table.TROUBLETICKETS.customField7,
		table.TROUBLETICKETS.customField8,
		table.TROUBLETICKETS.customField9,
		table.TROUBLETICKETS.customField10,
		table.TROUBLETICKETS.customField11,
		table.TROUBLETICKETS.customField12,
		table.TROUBLETICKETS.customField13,
		table.TROUBLETICKETS.customField14,
		table.TROUBLETICKETS.customField15,
		table.TROUBLETICKETS.customField16,
		table.TROUBLETICKETS.customField17,
		table.TROUBLETICKETS.customField18,
		table.TROUBLETICKETS.customField19,
		table.TROUBLETICKETS.customField20,
		table.TROUBLETICKETS.ticketDueDate,
		table.TROUBLETICKETS.internalComments,
		table.TROUBLETICKETS.externalComments,		
		details"
	languageKeyPrefix="TROUBLETICKET_HISTORY"
	aaSorting="[[ 0, 'desc' ]]"
	entityClass="<%=TroubleTickets.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	queryId="TROUBLETICKETS_HISTORY_LIST"
	addVisible="false"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	pushVariables="<%=pushVariables%>"
	hiddenColumnsIndex="2,3,8,9,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40" 
	usePostMethod="true">

	<fnrender columnIndex="0"> 
		return toDateTimeFormat(row['historyDate']);		
	</fnrender>
	<fnrender columnIndex="5"> 
		return getStatusName(row['status']);		
	</fnrender>
	<fnrender columnIndex="6"> 
		return toDateTimeFormat(row['lastStatusUpdateTime']);		
	</fnrender>
	<fnrender columnIndex="7"> 
		return toDateTimeFormat(row['createDate']);		
	</fnrender>
	<fnrender columnIndex="10"> 
		if(row['SCREENNAME']=="") {
			return "Unassigned";
		}else{
			return row['SCREENNAME'];
		}		
	</fnrender>
	
</alepo-datatable:datatable>