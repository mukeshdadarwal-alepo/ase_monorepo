<%@ include file="../init.jsp"%>
<%
actionURL2.setParameter("CMD", "executeOperation"); 
actionURL2.setParameter("ENTITY", ConfNode.class.getName());

%>

<script type="text/javascript">

$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTableAccountingSummaryLog-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableAccountingSummaryLog.row(tr);

		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
		} else {
			// Open this row
			row.child(fnFormatSessionCallsDetails(row.data())).show();
			tr.addClass('shown');
		}
	});
});
function getStatus(nodeid){
	$("#statuscont"+nodeid).html("<div class='loading_node'>Loading</div>");
	 $.ajax({
		  type: "POST",
		  url: "<%=actionURL2%>",
		  dataType: "json",
		  data:{"nodeid":nodeid,"operationId":'ServerStatus',"fetchIdFromName":"true",'async':'false'},
		  success:function(json){
			if(json.statusCode === "0"){
				$("#statuscont"+nodeid).html(json.STATUS+" &nbsp;&nbsp;<a href='#' onclick='getStatus("+nodeid+");return false;'>Refresh</a>");
			}else{
				$("#statuscont"+nodeid).html("<font color='red'>JMX Agent Not Running</font>"+" &nbsp;&nbsp;<a href='#' onclick='getStatus("+nodeid+");return false;'>Refresh</a>");
			}					  
		  }
	});	
	return "";		
}
function fnFormatSessionCallsDetails ( row )
{
    var sOut = '<table id="session-calls-' + row + '" class="display">';
    	sOut +='<thead>';
    	sOut +='<tr class="portlet-section-header results-header">';
    	sOut +='<th width=1>Operation ID</th>';
    	sOut +='<th>Operation Name</th>';	    	
    	sOut +='<th>Operation Type</th>';	  	    	
    	sOut +='<th>Is Asynchronous</th>';	    	
    	sOut +='<th>Execute</th>';
    	sOut +='</tr>';
    	sOut +='</thead>';
    	sOut +='<tbody>';
    	sOut +='<tr>'
    	sOut +='<td colspan="10" class="dataTables_empty">'
    	sOut +='Loading data from server';
    	sOut +='</td>';
    	sOut +='</tr>';
    	sOut +='</tbody>';
    	sOut +='</table>';
    return sOut;
}
function executeCommand(operationId,nodeId,asynch){
	$.blockUI({ message: '<h3><img src="/wintersky-theme/javascript/ase/html/images/wait30trans.gif" /> Executing Operation ...</h3>' });
	$.ajax({
	  type: "POST",
	  url: "<%=actionURL2%>",
	  dataType: "json",
	  data:{"nodeid":nodeId,"operationId":operationId,'async':''+asynch},
	  success:function(json){	
	  	if(json.statusCode === "0"){
			$(".cmdResponse").html(json.STATUS);	
		}else{
			$(".cmdResponse").html("<font color='red'>"+json.statusText+"</font>");
		}			  	 		  
		 $.unblockUI();	
		 $( "#dialog-form" ).dialog( "open" );							  
	  }
    });	
	
	return false;
}

function sessionCallsDetails(id) {
    var nTr = id.parentNode.parentNode;
    if ( id.src.match('minus') )
    {
        /* This row is already open - close it */
        id.src = "/o/wintersky-theme/images/ase/plus.png";
        oTableAccountingSummaryLog.fnClose( nTr );
        var aData = oTableAccountingSummaryLog.fnGetData( nTr );
        $('#session-calls-' + row['operationName']).remove();
    }
    else
    {
        /* Open this row */
        id.src = "/o/wintersky-theme/images/ase/minus.png";
        var aData = oTableAccountingSummaryLog.fnGetData( nTr );
        var id = row['recId'];
        oTableAccountingSummaryLog.fnOpen( nTr, fnFormatSessionCallsDetails(id), 'details' );	
       
        
    }
}

</script>
<alepo-datatable:datatable tableIdentifier="oTableNodeList"
	datatableColumns="
		table.ConfNodes.recId,
		table.ConfNodes.host,
		status,
		Operations"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfNodes.list"
	languageKeyPrefix="NODETYPES_NODELIST"
	entityClass="<%=ConfNode.class.getName() %>"
	hidddenColumnsIndex="0"
	addVisible="false"
	addMvcPath="/nodetypes/addnodetype.jsp"
	updateMvcPath="/nodetypes/addnodetype.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="false" showUpdateLink="false" 
	addUpdateWithPopup="true"
	linkColumnIndex="1">
	<fnrender columnIndex="2">
		return "<div id='statuscont" + row['recId'] + "'><div class='loading_node'>Loading</div></div>"+getStatus(row['recId']);                  						
		
	</fnrender>
	<fnrender columnIndex="3">
		return '<img class="expand" src="/o/wintersky-theme/images/ase/plus.png" onclick="sessionCallsDetails(this)">';
	</fnrender>
</alepo-datatable:datatable>

<alepo-datatable:datatable tableIdentifier="oTableAccountingSummaryLog"
	datatableColumns="
		table.a.recId,
		table.a.operationName,
		table.a.isGlobal,
		table.a.isAsync,
		execute"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="conf.command.list"
	languageKeyPrefix="NODETYPES_NODELIST"
	entityClass="<%=ConfNode.class.getName() %>"
	hidddenColumnsIndex="0,3"
	addVisible="false"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="false" showUpdateLink="false" 
	addUpdateWithPopup="true"
	linkColumnIndex="1">
	<fnrender columnIndex="2">
			if (row['isGlobal'] == '1')
		{ 
			return "Cluster"; 
		} 
		return "Node"; 		
	</fnrender>
	<fnrender columnIndex="3">
			if (row['isAsync'] == '1')
		{ 
			return "Yes"; 
		} 
		return "No"; 		
	</fnrender>
	</alepo-datatable:datatable>