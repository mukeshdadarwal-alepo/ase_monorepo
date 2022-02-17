<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page
	import="com.alepo.product.ase.service.ConfNodeTypeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNodeType"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.model.ConfOperations"%>
<%@page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"%>
<%@page import="com.alepo.product.ase.service.ConfNodeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.ConfOperationsLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfigurationNodes"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="com.alepo.product.ase.service.ConfigurationNodesLocalServiceUtil"%>

<%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/nodetypes_action"; 
actionURL.setParameter("struts_action", strutsPath); 
actionURL.setParameter("CMD", "delete"); 
actionURL.setParameter("ENTITY", ConfNode.class.getName());

actionURL2.setParameter("struts_action", "/ase/confmanage_action"); 
actionURL2.setParameter("CMD", "executeOperation"); 
actionURL2.setParameter("ENTITY", ConfNode.class.getName());

%>
<div class="accordion">
	<h5 class="portlet-msg-accordian">
		<a href="#"><liferay-ui:message key="NODETYPES_NODES_STATUS" /></a>
	</h5>
	<div class="ui-accordion ui-accordion-content ui-widget-content">
		<div class="contents contact-form">
			<form id="alepo-nodes-list" name="<portlet:namespace/>fm"
				action="<%=actionURL%>" method="post">
				<div class="colapse-section">

					<table id="alepo-nodes-table" class="display">
						<thead>
							<tr class="portlet-section-header results-header">
								<th>
									<liferay-ui:message key="NODETYPES_RECORDID" />
								</th>
								<th>
									<liferay-ui:message key="NODETYPES_HOST" />
								</th>
								<th>
									<liferay-ui:message key="NODETYPES_STATUS" />
								</th>
								<th>
									<liferay-ui:message key="NODETYPES_OPERATIONS" />
								</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td colspan="2" class="dataTables_empty">
									Loading data from server
								</td>
							</tr>
						</tbody>
					</table>
				</div>
			</form>
		</div>
		<div style="clear: both"></div>
		<br />
	</div>
</div>

<script type="text/javascript">
var searchColumns='';
var searchValues='';
var searchConditions='';
	var oTableAccountingSummaryLog	;
	jQuery(document).ready(function() {			
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableAccountingSummaryLog = jQuery('#alepo-nodes-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				jQuery("#delete-button").css('display', 'none');
				aoData.push( 
						{ 
							"name": "modelClass", "value": '<%=ConfNode.class.getName()%>'						
						});
						<% if(GetterUtil.getInteger(request.getParameter("global"))==1){%>
						aoData.push( 
						{ 
							"name": "appFilter", "value" : 'nodeType:<%=request.getParameter("nodeType")%>' 						
						});
						<% }else{%>
						aoData.push( 
						{ 
							"name": "appFilter", "value" : 'recId:<%=request.getParameter("nodeType")%>' 						
						});
						<% }%>
				jQuery.getJSON( sSource, aoData, function (json) { 				
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'flCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "recId"  , "aTargets": [0],"bVisible": false},
								{"sName" : "host"  , "aTargets": [1]},
								{"sName" : "status"  , "aTargets": [2],
									"fnRender": function ( oObj ) {									
										return "<div id='statuscont"+oObj.aData[0]+"'><div class='loading_node'>Loading</div></div>"+getStatus(oObj.aData[0]);                  						
									}},
								{"sName" : "details", 
									"fnRender": function ( oObj ) {
										return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="sessionCallsDetails(this)">';
									},"bSortable": false, "sClass": "table_colapse",  "aTargets": [3]
								}
				     		]
		});
	});	
	
</script>
<script>
jQuery(document).ready(function(){
	createAccordian();
	
	$( "#dialog-form" ).dialog({
			autoOpen: false,
			height: 400,
			width: 500,
			modal: true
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

	function sessionCallsDetails(id) {
	       var nTr = id.parentNode.parentNode;
	       if ( id.src.match('minus') )
	       {
	           /* This row is already open - close it */
	           id.src = "/wintersky-theme/images/ase/plus.png";
	           oTableAccountingSummaryLog.fnClose( nTr );
	           var aData = oTableAccountingSummaryLog.fnGetData( nTr );
	           $('#session-calls-' + aData[1]).remove();
	       }
	       else
	       {
	           /* Open this row */
	           id.src = "/wintersky-theme/images/ase/minus.png";
	           var aData = oTableAccountingSummaryLog.fnGetData( nTr );
	           var id = aData[0];
		    	
	           oTableAccountingSummaryLog.fnOpen( nTr, fnFormatSessionCallsDetails(id), 'details' );	           
	           $('#session-calls-' + id).dataTable({
	   			"bProcessing": true,
				"bServerSide": true,
				"sAjaxSource": serverProcessingPath,
				"fnServerData": function ( sSource, aoData, fnCallback ) {
					aoData.push(							
	   						{ "name": "queryId",			"value": "conf.command.list"},
	   						{ "name": "appFilter",			"value": 'table.b.recid:'+id},							
							{ "name": "searchColumns", 		"value": searchColumns},
							{ "name": "searchValues", 		"value": searchValues},
							{ "name": "searchConditions", 	"value": searchConditions}
							
							);
					jQuery.getJSON( sSource, aoData, function (json) { 
						if(json.aaData.length == 0){
	   						oTableAccountingSummaryLog.fnClose( nTr );
	   						$('#session-calls-' + aData[1]).remove();
	   					}
						fnCallback(json)
					} );
				},
				"sPaginationType": "full_numbers",
				"sDom": 'rRtp',
				"bAutoWidth": false,
				"bFilter": true,
				"aaSorting": [[ 0, "asc" ]],
				"aoColumnDefs": [
									{"sName" : "table.a.recId" , bVisible: true, "aTargets": [0]},
									{"sName" : "table.a.operationName" , bVisible: true, "aTargets": [1]},
									{"sName" : "table.a.isGlobal" , bVisible: true, "aTargets": [2],
										"fnRender": function ( oObj ) {																			
											return oObj.aData[2]==1?"Cluster":"Node";                  						
										}},																						
									{"sName" : "table.a.isAsync" , bVisible: false, "aTargets": [3]},
									{"sName" : "asynch" , bVisible: true, "aTargets": [3],
										"fnRender": function ( oObj ) {
																			
											return oObj.aData[3]==1?"Yes":"No";                  						
										}},																						
									{"sName" : "execute" , bVisible: true, "aTargets": [4],									
										"fnRender": function ( oObj ) {									
										var async = oObj.aData[2]==1?true:false;
										if(oObj.aData[1] =="uploadLicenseFile")
											return " ";
										else
											return "<a href='#' onClick='return executeCommand("+oObj.aData[0]+","+id+","+async+")'>Execute</a>";                  						
										}}															
									
					     		]
			});
	       }
	   }
	function fnFormatSessionCallsDetails ( key )
	{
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
	
</script>

<div id="dialog-form" title="Execute Response">
	<div class="cmdResponse" style="padding:5px;height:300px;overflow: auto;border:#ddd 1px solid;width:93%;"></div>	
	
	<br/>
	<input id="close-button" type="button" value="Close"  onclick="javascript:  Liferay.Popup.close(this);" />
</div>


