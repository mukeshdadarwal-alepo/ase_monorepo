<%@ include	file="../init.jsp"%>
<%@ include file="../js/portlet_js.jsp" %>
<%
    actionURL.setParameter("CMD", "deleteAttachment");
	actionURL.setParameter("ENTITY", TicketAttachments.class.getName());
	String ticketIndex = request.getParameter("recId");
	
	ResourceURL downloadURL = PortletURLFactoryUtil.create(portletRequest, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE, Copy.NONE);
	downloadURL.setParameter("CMD", "downloadFile");
	
	String pushVariables = "appFilter=table.ticketattachments.ticketIndex:" + ParamUtil.getString(request, "recId");
	
	boolean isAffiliateloggedIn = LiferayExtensionHelper.getLoggedInAffiliateIndex()>0?true:false;
%>

<script type="text/javascript">
$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTableAttachments-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableAttachments.row(tr);
        var icon = $(this).find('i');
		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
			icon.removeClass('fa-angle-up').addClass('fa-angle-down');
		} else {
			// Open this row
			row.child(attachmentDetails(row.data())).show();
			tr.addClass('shown');
			icon.removeClass('fa-angle-down').addClass('fa-angle-up');
		}
	});
});

function attachmentDetails(row){
       var sOut = '<table class="width100">';
	   sOut += '<tr style="width:8%"><td><liferay-ui:message key="DESCRIPTION" />: </td><td>'+row['description']+'</td></tr>';
	   sOut += '</table>';	
	   return sOut;
}

	function downloadFile(fileIndex){
		window.open('<%=downloadURL%>&attachmentIndex='+fileIndex);
		return false;
	}
</script>


<alepo-datatable:datatable tableIdentifier="oTableAttachments"
	datatableColumns="
		checkbox,
		table.ticketattachments.attachmentIndex,
		[d]table.ticketattachments.createdDate,
		table.ticketattachments.description,
		table.ticketattachments.filename,
		table.ticketattachments.contentLength,
		table.ticketattachments.createdby,
		action,
		null"
	languageKeyPrefix="TICKET_ATTACHMENT"
	aaSorting="[[ 2, 'desc' ]]"
	entityClass="<%=TicketAttachments.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	queryId="ticket.attachments"
	addVisible="false"
	deleteVisible="false"
	pushVariables="<%=pushVariables%>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	hiddenColumnsIndex="1,3"
	sortedColumnIndex="2,3,4,5,6"
	deleteKeyColumnIndex="1">

	<fnrender columnIndex="2"> 		
		return toDateTimeFormat(row['createdDate']);
	</fnrender>
	<fnrender columnIndex="5"> 		
		return  (row['contentLength']/1024).toFixed(2);
	</fnrender>
	<fnrender columnIndex="7"> 		
		return  '<a href="#" onclick="return downloadFile(\''+row['attachmentIndex']+'\')"><liferay-ui:message key="DOWNLOAD" /></a>';
	</fnrender>
	
	<actionHTML> 
	<button class="add-button d-flex"  style="align-items:center;" type="button" onclick="addAttachments()">
		<i class="fa-solid fa-plus btn-icon"></i> 
		<liferay-ui:message key="ADD_ATTACHMENTS"/>
	</button>
	<%if(!isAffiliateloggedIn){%>
		<button class="delete-button oTableAttachments_delete-button" type="button" onClick="javascript: confirmAndDeleteMultiple('<%=actionURL.toString()%>',oTableAttachments)" style="display: none;"><i class="fa-regular fa-trash-can btn-icon"></i><liferay-ui:message key="DELETE_ATTACHMENTS"/>
		</button>
	<%}%>
	</actionHTML>
</alepo-datatable:datatable>