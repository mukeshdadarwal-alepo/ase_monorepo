<%@ include file="../init.jsp"%>
<%
actionURL2.setParameter("CMD", "executeOperation"); 
actionURL2.setParameter("ENTITY", ConfNode.class.getName());

%>
<script type="text/javascript">

$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTableNodeList-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableNodeList.row(tr);

		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
		} else {
			// Open this row
			var key = row.data()['recId'];
			row.child(fnShowNodeDetails(key)).show();
			tr.addClass('shown');
			
			//render inner table
			oTableNodeListDetails = jQuery('#session-calls-'+key).DataTable({
		        'processing': true,
		        'serverSide': true,
		        'pagingType': 'simple',
		        'dom': '<"alptabletop">r<"alptablewrapper"t><"alptablebottom">',
		        'autoWidth': false,
		        'order': [
		            [1, "asc"]
		        ],
		        'sTaglibTable': 'true',
		        'ajax': {
		            'url': '<%=resourceURL.toString() %>',
		            'type': 'POST',
		            'data': function(data, callback) {
		                data['processorType'] = '<%=DataTableAjaxProcessor.class.getName()%>';
		                data['queryId'] = 'conf.command.list';
		                data['appFilter'] = 'table.b.recId:'+key;
		                return data;
		            }
		        },
		        'columnDefs': [{
		            'targets': 0,
		            'visible': false,
		            'orderable': false
		        }],
		        'columns': [{
		            'data': 'recId',
		            'name': 'table.a.recId',
		            'title': 'Operation ID'
		        }, {
		            'data': 'operationName',
		            'name': 'table.a.operationName',
		            'title': 'Operation Name'
		        }, {
		            'data': 'isGlobal',
		            'name': 'table.a.isGlobal',
		            'title': 'Operation Type',
		            'render': function(data, type, row) {
		                return data==1?"Cluster":"Node";
		            }
		        }, {
		            'data': 'isAsync',
		            'name': 'table.a.isAsync',
		            'title': 'Is Asynchronous',
		            'render': function(data, type, row) {
		                return data==1?"Yes":"No";
		            }
		        }, {
		            'data': 'execute',
		            'name': 'execute',
		            'title': 'Execute',
		            'render': function(data, type, row) {
		            	var async = row['isGlobal']==1?true:false;
						if(row['operationName'] =="uploadLicenseFile")
							return " ";
						else
							return "<a href='#' onClick='return executeCommand("+row['recId']+","+key+","+async+")'>Execute</a>";
		            }
		        }],
		    });
			
			try{
				
				$( "#dialog-form" ).dialog({
					autoOpen: false,
					height: 400,
					width: 500,
					modal: true
				});
			}catch(e){
				console.log(e);
			}
		}
	});
	
	//
	$( "#dialog-form" ).dialog({
		autoOpen: false,
		height: 400,
		width: 500,
		modal: true
	});
});
function fnShowNodeDetails(key){
	var sOut = '<table id="session-calls-' + key + '" class="display">';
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
	$.blockUI({ message: '<h3><img src="/o/alepo-theme/images/ase/wait30trans.gif" /> Executing Operation ...</h3>' });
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
function pushfunction(formId, data){
	<% if(GetterUtil.getInteger(request.getParameter("global"))==1){%>
		data['appFilter']="table.ConfNodes.nodeType:"+ <%=request.getParameter("nodeType")%>
	<%}else{%>
		data['appFilter']="table.ConfNodes.recId:"+ <%=request.getParameter("nodeType")%>
	<%}%>
}
</script>
<div id="dialog-form" title="Execute Response">
	<div class="cmdResponse" style="padding:5px;height:300px;overflow: auto;border:#ddd 1px solid;width:93%;"></div>	
	
	<br/>
	<button id="close-button" type="button" class="btn btn-outline-secondary" onclick="javascript: $( '#dialog-form' ).dialog( 'close' );">
		<i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CLOSE"/>
	</button>
</div>
<alepo-datatable:datatable tableIdentifier="oTableNodeList"
	datatableColumns="
		table.ConfNodes.recId,
		table.ConfNodes.host,
		status,
		null"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfNodes.list"
	languageKeyPrefix="NODETYPES_NODELIST"
	entityClass="<%=ConfNode.class.getName() %>"
	hiddenColumnsIndex="0"
	addVisible="false"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="false" showUpdateLink="false" 
	addUpdateWithPopup="true"
	beforecallbackfunction="pushfunction"
	linkColumnIndex="1"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">
	<fnrender columnIndex="2">
		return "<div id='statuscont" + row['recId'] + "'><div class='loading_node'>Loading</div></div>"+getStatus(row['recId']);                  						
	</fnrender>
</alepo-datatable:datatable>