<%@ include file="../init.jsp" %>

<% 
	String portletNameIdentifier = "viewinvoice_WAR_billing"; 
    long pageLayoutId = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, portletNameIdentifier);
	ResourceURL invoicePathResourceURL = PortletURLFactoryUtil.create(request, portletNameIdentifier, pageLayoutId, PortletRequest.RESOURCE_PHASE);
	invoicePathResourceURL.setParameter("CMD", "downloadHistoryInvoice");

	ResourceURL invoiceDownloadResourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	invoiceDownloadResourceURL.setParameter("downloadRequest", "downloadRequest");
	invoiceDownloadResourceURL.setParameter("isPathAvailable", "true");
%>

<script>
function openInvoicePopUp(invoiceNumber, createDate, element)
{		
	var downloadingContent = $(element).html();;
	$.ajax({
		type: 'GET',
		url: '<%=invoicePathResourceURL.toString()%>',
		dataType: 'json',
		data: {
			'invoiceNumber':invoiceNumber,
			'createDate':createDate
		},
		beforeSend: function()
		{
			console.log("Initiating request with data:", {'invoiceNumber': invoiceNumber, 'createDate': createDate});
			$(element).html('<span class="processing">&nbsp;</span>');
		},
		success: function(data)
		{
			$(element).html(downloadingContent);
			if(data.downloadFilePath != null && data.downloadFilePath != 'undefined' && data.downloadFilePath != " ")
			{
				console.log("Successfully retrieved download path. Initiating download");
				var encodedFileName = encodeURIComponent(data.downloadFilePath);
				window.open('<%=invoiceDownloadResourceURL%>&fileName='+encodedFileName);
				return false;	
			}
			else
			{
				console.log("Download path not found. Unable to proceed with file download.");
            	alert("Invoice not generated.");
			}				
		},
		error: function(data, error)
		{
			console.log("Failed to retrieve the download path:", error);
        	$(element).html(downloadingContent); 
		}
	});
}
</script>
	
<alepo-datatable:datatable tableIdentifier="oTableInvoicesHistory"	
	datatableColumns="
		[d]table.BillsHistory.HistoryDate,
		table.UsersHistory.UserId,
		[d]table.BillsHistory.CreateDate,
		table.BillsHistory.BillIndex,
		[d]table.BillsHistory.BillStartDate,
		[d]table.BillsHistory.BillEndDate,
		table.BillsHistory.Emailed,
		table.TotalCharge.SumCharge, 
		table.UsersHistory.UserIndex,
		table.BillsHistory.BillType"
	searchColumns="
	    table.UsersHistory.UserId,
	    [d]table.BillsHistory.HistoryDate,
	    table.BillsHistory.BillIndex"        
	queryId="deletedhistory.invoicehistory.user" 	
	languageKeyPrefix="DELETEDUSERBILLSHISTORY"
	entityClass="<%=SubscriberHistory.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	hidddenColumnsIndex="4,5,6,8"
	aaSorting="[[ 1, 'asc']]"
	sortedColumnIndex="0,1,2,3,4,5,6,7,8,9"
	addVisible="false"
	deleteVisible="false"
	showUpdateLink="false"
	addUpdateWithPopup="false"
	sPaginationType="full_numbers"
	bAutoWidth="false">
	
	<searchColumnCriterias columnName="table.UsersHistory.UserId">
		eq=Is,sw=StartsWith,ew=EndsWith,like=Contains
    </searchColumnCriterias>
    <searchColumnCriterias columnName="table.BillsHistory.BillIndex">
    	eq=Is,sw=StartsWith,ew=EndsWith,like=Contains
    </searchColumnCriterias>	
	
	<fnrender columnIndex="0">
    	return removeLastZeroOfDate(row['HistoryDate']);
    </fnrender>
    <fnrender columnIndex="2">
    	return removeLastZeroOfDate(row['CreateDate']);
    </fnrender>
    <fnrender columnIndex="4">
    	return  removeLastZeroOfDate(row['BillStartDate']);
    </fnrender> 
	<fnrender columnIndex="5">
    	return  removeLastZeroOfDate(row['BillEndDate']);
    </fnrender> 	
    <fnrender columnIndex="6">
    	return  row['Emailed'] == 0 ? "No" : "Yes";
    </fnrender>	
	<fnrender columnIndex="9">
		return "<a href='javascript:void(0);' onclick='openInvoicePopUp(\""+row["BillIndex"]+"\",\""+row["CreateDate"]+"\",this);'><liferay-ui:message key='VIEW_DOWNLOAD'/></a>";
	</fnrender>
</alepo-datatable:datatable>