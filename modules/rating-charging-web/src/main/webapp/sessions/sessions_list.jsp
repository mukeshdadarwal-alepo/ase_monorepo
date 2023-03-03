<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>

<%@page import="com.alepo.se.crm.rc.utils.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.product.ase.model.Sessions"%>

<%
	Log logger = LogFactoryUtil.getLog(Sessions.class);

    actionURL.setParameter("struts_action", strutsPath);
    actionURL.setParameter("CMD", "deleteOnlineSession");
    actionURL.setParameter("ENTITY", Sessions.class.getName());

    String checkBox1 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";
%>

<script type="text/javascript">

	function getTable(parentsessionid)
	{	
		//var sessionid = "'" + decodeURIComponent(parentsessionid) + "'";		
	  	var str ="";
	  	str = str+"<table id='alepo-sessions-table-"+parentsessionid+"' class='display' >";
	  	str = str+"<thead>";
	  	str = str+"<tr class='portlet-section-header results-header'>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='SESSIONID' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='ORIGINHOST' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='DESTINATIONHOST' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='ORIGINREALM' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='FRAMEDIPADDRESS' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='STARTDATETIME' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='LASTUPDATETIME' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='POLICYNAME' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='SUBSCRIBERID' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='DESTINATIONREALM' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='CONNECTFEE' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='LASTQUOTAALLOCATED' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='QUOTAALLOCATED' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='LASTQUOTAALLOCATEDFROMBANKS' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='BANKDEDUCTED' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='SHARED_BANK_DECUCTED' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='SESSIONSTATUS' />";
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
	
	function loadDataTable(sessionid)
	{
		var oTableChildSessions;
		var searchColumnsChild='';
		var searchValuesChild='';
		var searchConditionsChild='';
		//code to start data Table
		
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableChildSessions = jQuery('#alepo-sessions-table-'+sessionid+'').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				$("#delete-button").css('display', 'none');
				var search = getSearchCriteria('searchCustomerDetails');
				aoData.push( 
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",			"value": "childsessions.list"},
						{ "name": "searchColumns",			"value": "table.sessions.parentsessionid"},
						{ "name": "searchConditions",			"value": "eq"},
						{ "name": "searchValues",			"value": sessionid.replace(/-COL-/g,";").replace(/-FCOL-/g,":").replace(/-PIPE-/g,"|").replace(/-DOT-/g,".")}
						);
				jQuery.getJSON( sSource, aoData, function (json) { 
				
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'rRt',
			"iDisplayLength":1000,
			"bAutoWidth": false,
			"aaSorting": [[ 0, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.sessions.sessionId", "bVisible": true, "bSortable": false , "aTargets": [0]},
								{"sName" : "table.sessions.originHost", "bVisible": true, "bSortable": false , "aTargets": [1]},
								{"sName" : "table.sessions.destinationHost", "bVisible": true, "bSortable": false , "aTargets": [2]},
								{"sName" : "table.sessions.originRealm", "bVisible": true, "bSortable": false , "aTargets": [3]},
								{"sName" : "[ip]table.sessions.framedIpAddress", "bVisible": true, "bSortable": false , "aTargets": [4]},
								{"sName" : "[d]table.sessions.startDateTime", "bVisible": true, "bSortable": false , "aTargets": [5], 
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[5]);
									} 
								},
								{"sName" : "[d]table.sessions.lastUpdateTime", "bVisible": true, "bSortable": false , "aTargets": [6], 
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[6]);
									} 
								},
								{"sName" : "table.sessions.policyName", "bVisible": true, "bSortable": false , "aTargets": [7]},
								{"sName" : "table.subscriptions.SUBSCRIBERID", "bVisible": true, "bSortable": false , "aTargets": [8]},
								{"sName" : "table.sessions.destinationRealm", "bVisible": true, "bSortable": false , "aTargets": [9]},
								{"sName" : "table.sessions.connectFee", "bVisible": true, "bSortable": false , "aTargets": [10]},
								{"sName" : "table.sessions.LASTQUOTAALLOCATED", "bVisible": false, "bSortable": false , "aTargets": [11]},
								{"sName" : "table.sessions.QUOTAALLOCATED", "bVisible": false, "bSortable": false , "aTargets": [12]},
								{"sName" : "table.sessions.LASTQUOTAALLOCATEDFROMBANKS", "bVisible": true, "bSortable": false , "aTargets": [13], 
									"fnRender": function ( oObj ) {
										return showBanksDeducted(oObj.aData[13]);
									} 
								},
								{"sName" : "table.sessions.BANKDEDUCTED", "bVisible": true, "bSortable": false , "aTargets": [14], 
									"fnRender": function ( oObj ) {
										return showBanksDeducted(oObj.aData[14]);
									} 
								},
								{"sName" : "table.sessions.sharedbankdeducted", "bVisible": true, "bSortable": false , "aTargets": [15], 
									"fnRender": function ( oObj ) {
										return showBanksDeducted(oObj.aData[15]);
									} 
								},
								{"sName" : "table.sessions.SESSIONSTATUS", "bVisible": true, "bSortable": false , "aTargets": [16]}

				     		]
		});
		// code end to populate dataTable
	}
	
	function details(obj,sessionid)
	{
		var nTr = obj.parentNode.parentNode;
       if ( obj.src.match('minus') )
       {
           /* This row is already open - close it */
           obj.src = "/wintersky-theme/images/ase/plus.png";
           oTableParentSessions.fnClose( nTr );
           var aData = oTableParentSessions.fnGetData( nTr );
       }
       else
       {
           obj.src = "/wintersky-theme/images/ase/minus.png";
           var aData = oTableParentSessions.fnGetData( nTr );
           oTableParentSessions.fnOpen( nTr, getTable(sessionid), 'details' );
		   loadDataTable(sessionid);
       }
	
	}
	
	var oTableParentSessions;
	jQuery(document).ready(function() 
	{
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bCopy = false;
  		TableToolsInit.oFeatures.bXls =  false;
		TableToolsInit.oFeatures.bPrint = false;
		oTableParentSessions = jQuery('#alepo-subscriptions-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
			setDefaultSearchDate('searchSubscriptions','fromStartDateTime','toStartDateTime');
			   var ssearch = getSearchCriteria('searchSubscriptions');
				$("#delete-button").css('display', 'none');
				aoData.push( 
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",			"value": "parentsessions.list"},
						{ "name": "searchColumns", 		"value": ssearch['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": ssearch['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": ssearch['SEARCH_CONDITIONS']}
					);
				$.ajax( {
					"dataType": 'json',
					"type": "POST",
					"url": sSource,
					"data": aoData,
					"success": function (json) {
						if (json.iTotalDisplayRecords == 0){
							showSearch('#searchSubscriptions','#alepo-subscriptions-list');
						}
						else{
							hideSearch('#searchSubscriptions','#alepo-subscriptions-list');
						}
						fnCallback(json);
					}
				});
				}
			,
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 0, "dsc" ]],
			"aoColumnDefs": [
					{"sName" : "details",  "bSortable": false, 
										"fnRender": function ( oObj ) {
											var sessionid = oObj.aData[1].replace(/\;/g,"-COL-");		
											sessionid = sessionid.replace(/\:/g,"-FCOL-");
											sessionid = sessionid.replace(/\|/g,"-PIPE-");
											sessionid = sessionid.replace(/\./g,"-DOT-");
											return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="details(this,\''+sessionid+'\')">';
										}, "sClass": "table_colapse","bSortable": false, "aTargets": [0]
									},
					{"sName" : "table.sessions.sessionId", "bVisible": true, "bSortable": false , "aTargets": [1]},
					{"sName" : "table.sessions.parentsessionid", "bVisible": false, "bSortable": false , "aTargets": [2]},
					{"sName" : "table.users.userId", "bVisible": true, "bSortable": false , "aTargets": [3]},
					{"sName" : "table.sessions.originHost", "bVisible": true, "bSortable": true , "aTargets": [4]},
					{"sName" : "table.sessions.destinationHost", "bVisible": true, "bSortable": false , "aTargets": [5]},
					{"sName" : "table.sessions.originRealm", "bVisible": true, "bSortable": false , "aTargets": [6]},
					{"sName" : "[ip]table.sessions.framedIpAddress", "bVisible": true, "bSortable": false , "aTargets": [7]},
					{"sName" : "[d]table.sessions.startDateTime", "bVisible": true, "bSortable": true , "aTargets": [8], 
						"fnRender": function ( oObj ) {
							return toDateTimeFormat(oObj.aData[8]);
						} 
					},
					{"sName" : "[d]table.sessions.lastUpdateTime", "bVisible": true, "bSortable": true , "aTargets": [9], 
						"fnRender": function ( oObj ) {
							return toDateTimeFormat(oObj.aData[9]);
						} 
					},
					{"sName" : "table.sessions.policyName", "bVisible": true, "bSortable": false , "aTargets": [10]},
					
					{"sName" : "table.sessions.destinationRealm", "bVisible": true, "bSortable": false , "aTargets": [11]},
					{"sName" : "table.sessions.connectFee", "bVisible": false, "bSortable": false , "aTargets": [12]},
					{"sName" : "table.sessions.LASTQUOTAALLOCATED", "bVisible": false, "bSortable": false , "aTargets": [13]},
					{"sName" : "table.sessions.QUOTAALLOCATED", "bVisible": false, "bSortable": false , "aTargets": [14]},
					{"sName" : "table.sessions.LASTQUOTAALLOCATEDFROMBANKS", "bVisible": false, "bSortable": false , "aTargets": [15], 
						"fnRender": function ( oObj ) {
							return oObj.aData[15];
						} 
					},
					{"sName" : "table.sessions.BANKDEDUCTED", "bVisible": false, "bSortable": false , "aTargets": [16], 
						"fnRender": function ( oObj ) {
							return oObj.aData[16];
						} 
					},
					{"sName" : "table.sessions.sharedbankdeducted", "bVisible": false, "bSortable": false , "aTargets": [17], 
						"fnRender": function ( oObj ) {
							return oObj.aData[17];
						} 
					},
					{"sName" : "table.sessions.SESSIONSTATUS", "bVisible": true, "bSortable": false , "aTargets": [18]},
					
					
					{"sName" : "table.sessions.CUSTOMFIELD2", "bVisible": false, "bSortable": false , "aTargets": [19]},
					{"sName" : "table.sessions.CUSTOMFIELD1", "bVisible": false, "bSortable": false , "aTargets": [20]},					
					{"sName" : "checkBox" , "bSortable": false, "aTargets": [22],
						"fnRender": function ( oObj ) {
							return '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[1] + '"' + ' onClick="checkAllRev();" />';
						}
					}
					
			]
		});
	});
</script>

<form id="alepo-subscriptions-list" name="<portlet:namespace/>fm" action="<%=actionURL%>"
	method="post">	
	<div class="actions">
		<input id="delete-button" type="Button" value="<liferay-ui:message key="SESSIONS_DELETE"/>" style="display: none;" 
		onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>', oTableParentSessions,'','','json');">
		<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchSubscriptions','#alepo-subscriptions-list');" />
	</div>
	<br/>
	<table id="alepo-subscriptions-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th></th>
				<th><liferay-ui:message key="SESSIONID" /></th>
				<th><liferay-ui:message key="PARENT_SESSION_ID" /></th>	
				<th><liferay-ui:message key="USERID" /></th>	
				<th><liferay-ui:message key="ORIGINHOST" /></th>
				<th><liferay-ui:message key="DESTINATIONHOST" /></th>
				<th><liferay-ui:message key="ORIGINREALM" /></th>
				<th><liferay-ui:message key="FRAMEDIPADDRESS" /></th>
				<th><liferay-ui:message key="STARTDATETIME" /></th>
				<th><liferay-ui:message key="LASTUPDATETIME" /></th>
				<th><liferay-ui:message key="POLICYNAME" /></th>
				<th><liferay-ui:message key="DESTINATIONREALM" /></th>
				<th><liferay-ui:message key="CONNECTFEE" /></th>	
				<th><liferay-ui:message key="LASTQUOTAALLOCATED" /></th>
				<th><liferay-ui:message key="QUOTAALLOCATED" /></th>
				<th><liferay-ui:message key="LASTQUOTAALLOCATEDFROMBANKS" /></th>
				<th><liferay-ui:message key="BANKDEDUCTED" /></th>	
				<th><liferay-ui:message key="SHARED_BANK_DECUCTED" /></th>
				<th><liferay-ui:message key="SESSIONSTATUS" /></th>	
				<th><liferay-ui:message key="SESSION_CUSTOMFIELD2" /></th>
				<th><liferay-ui:message key="SESSION_CUSTOMFIELD1" /></th>				
				<th><%=checkBox1%></th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="4" class="dataTables_empty">
					Loading data from server
				</td>
			</tr>
		</tbody>
	</table>
</form>
