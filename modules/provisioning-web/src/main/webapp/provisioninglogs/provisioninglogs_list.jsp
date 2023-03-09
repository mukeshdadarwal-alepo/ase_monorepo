<%@ include file="../init.jsp"%>

<%@page import="com.liferay.portal.model.User"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.service.UserLocalServiceUtil"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>

<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>

<%
    String strutsPath = "/ase/provisioninglogs_action";
    actionURL.setParameter("struts_action", strutsPath);
    actionURL.setParameter("CMD", "provisioningCommandExecute");
    actionURL.setParameter("ENTITY", ProvisioningLogs.class.getName());
	String checkBox1 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";
    
	PortletURL editURL = renderResponse.createRenderURL();
    editURL.setParameter("struts_action",strutsPath);
    editURL.setParameter("CMD","edit");
	editURL.setParameter("recId", "recIdValue");
	editURL.setParameter("userInd", "userIndex");
	editURL.setParameter("dateOfProvisioning", "provisionigDate");
    editURL.setParameter("ENTITY", ProvisioningLogs.class.getName());
    editURL.setWindowState(LiferayWindowState.POP_UP);	
   int rowCount = 0;
   User u = UserLocalServiceUtil.getDefaultUser(PortalUtil.getDefaultCompanyId());
   
   String logsListDays="10";
%>
<alepo-core:help name="provisioningLogs-guide"/>

<%@page import="com.alepo.product.ase.model.ProvisioningLogs"%><fieldset><legend><liferay-ui:message key="PROVISIONING_LIST" /></legend>
<script type="text/javascript">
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
	
	function onSuccessExecute(data){
		console.log('data after operation : ',data);
		oTableProvisioningLogs.fnDraw(true);
	}
	
	function editURL(recordId,dateOfProvisioning,userIndex)
	{
		var url='<%=editURL%>';
		if(recordId!=null){
			url = url.replace("recIdValue", recordId);
			url = url.replace("provisionigDate", dateOfProvisioning);
			url = url.replace("userIndex", userIndex);
		}
		modalPopup('Execute Provisioning',url);
		return false;
	}
	
	function details(obj,userIndex){
		var nTr = obj.parentNode.parentNode;
       if ( obj.src.match('minus') )
       {
           /* This row is already open - close it */
           obj.src = "/wintersky-theme/images/ase/plus.png";
           oTableProvisioningLogs.fnClose( nTr );
           var aData = oTableProvisioningLogs.fnGetData( nTr );
       }
       else
       {
           obj.src = "/wintersky-theme/images/ase/minus.png";
           var aData = oTableProvisioningLogs.fnGetData( nTr );
           oTableProvisioningLogs.fnOpen( nTr, getTable(userIndex), 'details' );
		   loadDataTable(userIndex);
       }
	
	}
	function getTable(userIndex){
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
		function checkDeleteAll() {
		var items = document.getElementsByName("deleteItem");
		checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	            checkedCount += 1;
	        }
		}
       	if(checkedCount >= 1){
			$('#execute').css("display","");
			$('.execute').css("display","");
       	}else{
       		$('#execute').css("display","none");
       		$('.execute').css("display","none");
       	}

		return false;
		
	}
	function loadDataTable(userIndex){
		var oTableRetryLogTable;
		var searchColumnsChild='';
		var searchValuesChild='';
		var searchConditionsChild='';
		//code to start data Table
		var countRow = 0;
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableRetryLogTable = jQuery('#alepo-provisioningretrylog-table-'+userIndex+'').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",			"value": "provisioningretrylog.list"},
						{ "name" : "appFilter", "value": 'table.ProvisioningRetryLogs.provisioningLogIndex:'+userIndex}
						);
				jQuery.getJSON( sSource, aoData, function (json) { 
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'rRt',
			"iDisplayLength":1000,
			"bAutoWidth": false,
			"aaSorting": [[ 0, "desc" ]],
			"aoColumnDefs": [
								{"sName" : "[d]table.ProvisioningRetryLogs.dateOfProvisioning", "bVisible": true, "bSortable": true , "aTargets": [0],
									"fnRender": function ( oObj ) {
                                        return toDateTimeFormat(oObj.aData[0]);
                                    }
								},
								{"sName" : "table.user_.screenName", "bVisible": true, "bSortable": true , "aTargets": [1],
									"fnRender": function ( oObj ) {
										if(oObj.aData[1]=='<%=u.getScreenName()%>'){
											return '<liferay-ui:message key='PROVISIONINGLOGS_SCRIPT' />';
										}
										return oObj.aData[1];
									}
								},
								{"sName" : "table.ProvisioningRetryLogs.command", "bVisible": true, "bSortable": true , "aTargets": [2],
									"fnRender": function ( oObj ) {
										return '<div style="width:700px;word-wrap:break-word">'+oObj.aData[2]+'</div>';
									}
								}
								
				     		]
		});
	
		
		
		// code end to populate dataTable
	}

	var oTableProvisioningLogs;
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bCsv = false;
		TableToolsInit.oFeatures.bCopy = false;
  		TableToolsInit.oFeatures.bXls =  false;
		TableToolsInit.oFeatures.bPrint = false;
		oTableProvisioningLogs = jQuery('#alepo-provisioninglog-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"bFilter": false,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				//date population								 
				var ssearch = validateAndGetSearchData('searchProvisioningLog','fromDateCheck','toDateCheck','<%=logsListDays%>');
				aoData.push( 
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",			"value": "provisioninglog.list"},
						{ "name": "searchColumns", 		"value": ssearch['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": ssearch['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": ssearch['SEARCH_CONDITIONS']},
						{ "name": "DISPLAY_ALL", 		"value": false}
						);
					jQuery.getJSON( sSource, aoData, function (json) {
						if (json.iTotalDisplayRecords == 0){
							showSearch('#searchProvisioningLog','#alepo-provisioninglog-fm');
						}
						else{
							hideSearch('#searchProvisioningLog','#alepo-provisioninglog-fm');
						}
						fnCallback(json);
						
					} );
				}
			,
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "desc" ]],
			"aoColumnDefs": [
								{"sName" : "details",  "bSortable": false, 
									"fnRender": function ( oObj ) {
										var temp = oObj.aData[1];
										return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="details(this,'+temp+')">';
									}, "sClass": "table_colapse","bSortable": false, "aTargets": [0]
								},
								{"sName" : "table.ProvisioningLogs.provisioningLogIndex", "bVisible": false, "bSortable": true , "aTargets": [1]},
								{"sName" : "table.ProvisioningLogs.provisioningLogIdentifier", "bVisible": false, "bSortable": true , "aTargets": [2]},
								{"sName" : "table.USERS.userId", "bVisible": true, "bSortable": true , "aTargets": [3],
									"fnRender": function ( oObj ) {
										if(oObj.aData[3]==""){
											return 'Manual Provisioning';
										}
										return 'UserId : '+oObj.aData[3];
									}	
								},
								{"sName" : "table.ProvisioningLogs.operationName", "bVisible": true, "bSortable": true , "aTargets": [4]},
								{"sName" : "table.ProvisioningLogs.jobName", "bVisible": true, "bSortable": true , "aTargets": [5]},
								{"sName" : "table.ProvisioningLogs.command", "bVisible": false, "bSortable": true , "aTargets": [6],
									"fnRender": function ( oObj ) {
										if(oObj.aData[11] == 0){
											return '<div style="width:320px;word-wrap:break-word">'+oObj.aData[6]+'</div>';
										}
										return '<a href="#" onclick="return editURL(\''+oObj.aData[1]+'\',\''+ oObj.aData[9] +'\',\''+ oObj.aData[16] +'\')"><div style="width:320px;word-wrap:break-word">'+oObj.aData[6] + '</div></a>';
									}
								},
								{"sName" : "table.ProvisioningLogs.errorMessage", "bVisible": false, "bSortable": true , "aTargets": [7]},
								{"sName" : "table.ProvisioningLogs.retryCount", "bVisible": false, "bSortable": true , "aTargets": [8]},
								{"sName" : "[d]table.ProvisioningLogs.dateOfProvisioning", "bVisible": true, "bSortable": true , "aTargets": [9]},
								{"sName" : "[d]table.ProvisioningLogs.lastProvisionedDate", "bVisible": true, "bSortable": true , "aTargets": [10],
									"fnRender": function ( oObj ) {
                                        return toDateTimeFormat(oObj.aData[10]);
                                    }
								},
								{"sName" : "table.ProvisioningLogs.errorCode", "bVisible": true, "bSortable": true , "aTargets": [11],
									"fnRender" : function ( oObj ){
										return provisioningStatus(oObj.aData[11]);
									}
								},
								{"sName" : "table.ProvisioningLogs.commandName", "bVisible": false, "bSortable": false , "aTargets": [12]},
								{"sName" : "table.ProvisioningLogs.serviceTransactionIndex", "bVisible": false, "bSortable": false , "aTargets": [13]},
								{"sName" : "table.PROVISIONINGTARGETS.PROVISIONINGTARGETNAME", "bVisible": false, "bSortable": false , "aTargets": [14]},
								{"sName" : "table.ProvisioningLogs.provisioningTransactionId", "bVisible": true, "bSortable": true , "aTargets": [15]},
								{"sName" : "table.ProvisioningLogs.userIndex", "bVisible": false, "bSortable": false , "aTargets": [16]},
				     		]
		}).rowGrouping({
			iGroupingColumnIndex: 3,
			bExpandableGrouping:true			
		});
		$(".ColVis").append($("#execute-button").html());
	});
	
</script>
<form id="alepo-provisioninglog-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
	<div>
		<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="showSearch('#searchProvisioningLog','#alepo-provisioninglog-fm');" />
	</div>
	<br/>
	<table id="alepo-provisioninglog-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th></th>
				<th><liferay-ui:message key="PROVISIONINGLOGS_INDEX" /></th>
				<th><liferay-ui:message key="PROVISIONINGLOGS_IDENTIFIER" /></th>
				<th><liferay-ui:message key="PROVISIONINGLOGS_USER" /></th>
				<th><liferay-ui:message key="PROVISIONINGLOGS_OPERATIONNAME" /></th>
				<th><liferay-ui:message key="PROVISIONINGLOGS_JOBNAME" /></th>
				<th><liferay-ui:message key="PROVISIONINGLOGS_COMMAND" /></th>
				<th><liferay-ui:message key="PROVISIONINGLOGS_ERRORMESSAGE" /></th>
				<th><liferay-ui:message key="PROVISIONINGLOGS_RETRYCOUNT" /></th>
				<th><liferay-ui:message key="PROVISIONINGLOGS_PROVISIONINGDATE" /></th>
				<th><liferay-ui:message key="PROVISIONINGLOGS_LASTPROVISIONINGDATE" /></th>
				<th><liferay-ui:message key="PROVISIONINGLOGS_ERRORCODE" /></th>
				<th><liferay-ui:message key="PROVISIONINGLOGS_COMMANDNAME" /></th>
				<th><liferay-ui:message key="PROVISIONINGLOGS_SERVICE_TRANSACTION_INDEX" /></th>
				<th><liferay-ui:message key="PROVISIONINGTARGET_NAME" /></th>
				<th><liferay-ui:message key="PROVISIONING_TXN_IDENTIFIER" /></th>
				<th><liferay-ui:message key="PROVISIONING_USERINDEX" /></th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="3" class="dataTables_empty">
					Loading data from server
				</td>
			</tr>
		</tbody>
	</table>
</form>
</fieldset>
<br /><br />
