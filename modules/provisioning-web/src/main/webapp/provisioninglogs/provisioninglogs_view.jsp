<%@page import="com.liferay.petra.string.StringPool"%>
<%@ include file="../init.jsp"%>
<%

	String userIndex = ParamUtil.getString(request, "userIndex");
	boolean isFromCust360 = GetterUtil.getBoolean(ParamUtil.getString(request, "isFromCust360"),false);

	PortletURL editURL = renderResponse.createRenderURL();
	editURL.setParameter("mvcPath", "/provisioninglogs/provisioninglogs_form.jsp");
	editURL.setParameter("CMD", "edit");
	editURL.setParameter("recId", "recIdValue");
	editURL.setParameter("userInd", "userIndex");
	editURL.setParameter("dateOfProvisioning", "provisionigDate");
    editURL.setParameter("ENTITY", ProvisioningLogs.class.getName());
	editURL.setWindowState(LiferayWindowState.POP_UP);
	//	
	String searchColumns = "table.userId,table.ProvisioningLogs.errorCode,table.ProvisioningLogs.operationName,[d]table.ProvisioningLogs.dateOfProvisioning,table.ProvisioningLogs.command,table.ProvisioningLogs.provisioningLogIdentifier,table.ProvisioningLogs.provisioningTargetIndex";
	if(isFromCust360){
	    searchColumns = "table.ProvisioningLogs.errorCode,table.ProvisioningLogs.operationName,[d]table.ProvisioningLogs.dateOfProvisioning,table.ProvisioningLogs.command,table.ProvisioningLogs.provisioningLogIdentifier,table.ProvisioningLogs.provisioningTargetIndex";
	}
	
	String targetOption="=All";
	List<ProvisioningTargets> provisioningTargetsList = ProvisioningTargetsLocalServiceUtil.getActiveProvisioningTargets();
	for(ProvisioningTargets provTargets : provisioningTargetsList) 
	{
	    targetOption += ","+provTargets.getProvisioningTargetIndex() +"="+provTargets.getProvisioningTargetName();
	}    
%>
<script type="text/javascript">
	$(document).ready(function() {
		// Add event listener for opening and closing details
		$('#oTableProvisioningLogs-table tbody').on('click', 'td.dt-control', function() {
			var tr = $(this).closest('tr');
			var row = oTableProvisioningLogs.row(tr);
	
			if (row.child.isShown()) {
				// This row is already open - close it
				row.child.hide();
				tr.removeClass('shown');
			} else {
				// Open this row
				row.child(getTable(row.data())).show();
				tr.addClass('shown');
				loadDataTable(row.data());
			}
		});
	});

	function loadDataTable(row){
		console.log('row:',row);

		oTableProvisioningRetryLogTable = jQuery('#alepo-provisioningretrylog-table-'+row['userIndex']).DataTable({
	        'processing': true,
	        'serverSide': true,
	        'colReorder': true,
	        'pagingType': 'full_numbers',
	        'dom': '<"alptabletop">r<"alptablewrapper"t>ip<"alptablebottom">',
	        'autoWidth': false,
	        'sTaglibTable': 'true',
	        'ajax': {
	            'url': '<%=cleanResourceURL.toString()%>',
	            'type': 'POST',
	            'data': function(data, callback) {
	            	console.log('data:',data);
	                data['processorType'] = 'com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor';
	                //var search = getSearchCriteria('oTableBankTypes-search');
	                data['queryId'] = 'provisioningretrylog.list';
	                return data;
	            }
	        },
	        'drawCallback': function(settings) {
	        	loadInnerDatatableCss();
	            var api = this.api();
	        },
	        'columnDefs': [{
	            'targets': 0,
	            'visible': true,
	            'orderable': false
	        },{
	            'targets': 1,
	            'visible': true,
	            'orderable': true
	        },{
	            'targets': 2,
	            'visible': true,
	            'orderable': true
	        }],
			'columns': [{
	            'data': 'dateOfProvisioning',
	            'name': '[d]table.ProvisioningRetryLogs.dateOfProvisioning',
	            'title': 'ProvisioningRetryLogs_dateOfProvisioning'
	        },
	        {
	            'data': 'screenName',
	            'name': 'table.user_.screenName',
	            'title': 'user_screenName'
	        },
	        {
	            'data': 'command',
	            'name': 'table.ProvisioningRetryLogs.command',
	            'title': 'ProvisioningRetryLogs_command',
	            "render": function(data, type, row) {
	                return data.substring(0, 100);
	            }
	        }]
	    });
	}
	
	function getTable(row){
	  var str ="";
	  str = str+"<table id='alepo-provisioningretrylog-table-"+row['userIndex']+"' class='display' >";
	  str = str+"<thead>";
	  str = str+"	<tr class='portlet-section-header results-header'>";
	  	str = str+"<th>";
		str = str+"<liferay-ui:message key='PROVISIONINGLOGS_PROVISIONEDDATE' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='PROVISIONINGLOGS_RETRIEDBY' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='PROVISIONINGLOGS_COMMAND' />";
		str = str+"</th>";
		str = str+"</tr>";
		str = str+"</thead>";
		str = str+"<tbody>";
		str = str+"<tr class='odd'>";
		str = str+"<td colspan='14' class='dataTables_empty' >Loading data from server</td>";
		str = str+"</tr>";
		str = str+"</tbody>";
		str = str+"</table>";
		return str;
	}
	
	function fnFormatProvisioningLogsDetails(row) {
		// `d` is the original data object for the row
		var str ="";
		  str = str+"<table id='alepo-provisioningretrylog-table-"+userIndex+"' class='display' >";
		  str = str+"<thead>";
		  str = str+"	<tr class='portlet-section-header results-header'>";
		  	str = str+"<th>";
			str = str+"<liferay-ui:message key='PROVISIONINGLOGS_PROVISIONEDDATE' />";
			str = str+"</th>";
			str = str+"<th>";
			str = str+"<liferay-ui:message key='PROVISIONINGLOGS_RETRIEDBY' />";
			str = str+"</th>";
			str = str+"<th>";
			str = str+"<liferay-ui:message key='PROVISIONINGLOGS_COMMAND' />";
			str = str+"</th>";
			str = str+"</tr>";
			str = str+"</thead>";
			str = str+"<tbody>";
			str = str+"<tr class='odd'>";
			str = str+"<td colspan='14' class='dataTables_empty' >Loading data from server</td>";
			str = str+"</tr>";
			str = str+"</tbody>";
			str = str+"</table>";
			return str;
	}
	function editURL(recordId,dateOfProvisioning,userIndex)
	{
		var url='<%=editURL%>';
		if(recordId!=null){
			url = url.replace("recIdValue", recordId);
			url = url.replace("provisionigDate", dateOfProvisioning);
			url = url.replace("userIndex", userIndex);
		}
		modalPopup('EXECUTE_PROVISIONING',url, 600, 630);
		return false;
	}
	function provisioningStatus(data)
	{
		var status = "";
		if(data == 0)
		{
			status = "Pass";	
		}
		else if (data == -1) {
			status = "In Progress";
		}
		else
		{
			status = "Fail";
		}
		return status;
	}
	function wrapAndShrinkWord(data){
		if(data.length>100){
			var firstPart = data.substring(0, 100);
			return '<div style="max-width:300px; word-wrap: break-word;" title="'+data+'">' + firstPart + '<a href="#" onclick="expandRow(this);return false">...</a></div>';
		}else{
			return '<div style="max-width:300px; word-wrap: break-word;">' + data + '</div>';	
		}
	}
	function pushFunctionSubscriberProvisioningLogs(formId, data){
		<%if(isFromCust360){%>
			data['appFilter']= "table.ProvisioningLogs.userIndex:<%=userIndex%>";
		<%}%>
	}
</script>
<alepo-datatable:datatable tableIdentifier="oTableProvisioningLogs"	
	datatableColumns="
		null,
		table.ProvisioningLogs.provisioningLogIndex,
		table.ProvisioningLogs.provisioningLogIdentifier,
		table.userId,
		table.ProvisioningLogs.operationName,
		table.ProvisioningLogs.jobName,
		table.ProvisioningLogs.command,
		table.ProvisioningLogs.errorMessage,
		table.ProvisioningLogs.retryCount,
		[d]table.ProvisioningLogs.dateOfProvisioning,
		[d]table.ProvisioningLogs.lastProvisionedDate,
		table.ProvisioningLogs.errorCode,
		table.ProvisioningLogs.commandName,
		table.ProvisioningLogs.serviceTransactionIndex,
		table.ProvisioningLogs.PROVISIONINGTARGETNAME,
		table.ProvisioningLogs.provisioningTransactionId,
		table.ProvisioningLogs.userIndex"
	searchColumns="<%=searchColumns %>"
	queryId="PROVISIONINGLOG.LIST" 	
	languageKeyPrefix="PROVISIONING"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=ProvisioningLogs.class.getName()%>"
	hidddenColumnsIndex="1,2,5,6,7,8,12,13,14,16"
	sortedColumnIndex="1,2,3,4,5,6,7,8,9,10,11,15" 
	addVisible="false"
	updateMvcPath="/provisioninglogs/provisioninglogs_form.jsp"
	aaSorting="[[ 1, 'desc' ]]"
	deleteVisible="false" showUpdateLink="true"
	addUpdateWithPopup="true" 
	popupWidthHeight = "650,450"
	usePostMethod="true"
	defaultDate="0"
	beforecallbackfunction="pushFunctionSubscriberProvisioningLogs"
	dateRangeRestriction="table.ProvisioningLogs.dateOfProvisioning:10"> 
	<searchColumnValues columnName="table.ProvisioningLogs.provisioningTargetIndex">
          <%=targetOption %>
	 </searchColumnValues>
	 <searchColumnCriterias columnName="table.ProvisioningLogs.provisioningTargetIndex">
            eq=Equals
    </searchColumnCriterias>
	<fnrender columnIndex="3">
		if(row['errorCode'] == 0){
			return '<div style="width:320px;word-wrap:break-word">'+row['command'].substring(0, 50)+'</div>';
		}
		return '<a href="#" onclick="return editURL(\''+row['provisioningLogIndex']+'\',\''+ row['dateOfProvisioning'] +'\',\''+ row['userIndex'] +'\')"><div style="width:320px;word-wrap:break-word">'+row['command'].substring(0, 50) + '</div></a>';
	</fnrender>
	<fnrender columnIndex="6">
		if(row['userId']==""){
			return 'Manual Provisioning';
		}
		return 'UserId : '+row['userId'];
	</fnrender>
	<fnrender columnIndex="11">
		return provisioningStatus(row['errorCode']);
	</fnrender>	
	<rowGroupingJS columnName="userId">
			return group +' ('+rows.count()+')' ;
	</rowGroupingJS>
	
</alepo-datatable:datatable>