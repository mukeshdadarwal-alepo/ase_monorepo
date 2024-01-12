<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>
<% 
String recId = request.getParameter("recId");
Map<String, String> statusMap = null;
statusMap = ConfUtil.getInstance().getKeyValues("[TTStatus]", "Message.properties");
%>

<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<script type="text/javascript">

<%

	ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
%>

	function getStatusName(statusNumber){
		<% for (String s : statusMap.keySet()){%>
	   		if(statusNumber=='<%=s%>'){
				return '<%=statusMap.get(s)%>';
	   		}
		<%}%>
	}

	function fnFormatDetails ( key )
	{
	    var sOut = '<table id="active-sessions-' + escape(key[1]) + '" class="taglib-search-iterator">';
	    	sOut +='<tbody>';
	    	sOut +='<tr>';
	    	sOut +='<td colspan="4">';
	    	sOut +='<label><liferay-ui:message key="INTERNAL_COMMENTS" /></label><BR/>';
	    	sOut +='<textarea readonly="readonly">'+ key[40] +'</textarea>';
	    	sOut +='</td>';
	    	sOut +='</tr>';
	    	sOut +='<tr>';
	    	sOut +='<td colspan="4">';
	    	sOut +='<label><liferay-ui:message key="EXTERNAL_COMMENTS" /></label><BR/>';
	    	sOut +='<textarea readonly="readonly">'+ key[41] +'</textarea>';
	    	sOut +='</td>';
	    	sOut +='</tr>';
	    	sOut +='</tbody>';
	    	sOut +='</table>';
	    return sOut;
	}
	
	/* Add event listener for opening and closing details
	    * Note that the indicator for showing which row is open is not controlled by DataTables,
	    * rather it is done here
	    */
	function details(id) {
	       var nTr = id.parentNode.parentNode;
	       if ( id.src.match('minus') )
	       {
	           /* This row is already open - close it */
	           id.src = "/wintersky-theme/images/ase/plus.png";
	           oTableTroubleTicketsHistory.fnClose( nTr );
	           var aData = oTableTroubleTicketsHistory.fnGetData( nTr );
	           $('#active-sessions-' + escape(aData[1])).remove();
	       }
	       else
	       {
	           /* Open this row */
	           id.src = "/wintersky-theme/images/ase/minus.png";
	           var aData = oTableTroubleTicketsHistory.fnGetData( nTr );
	           var id = aData[1];
	          oTableTroubleTicketsHistory.fnOpen( nTr, fnFormatDetails(aData), 'details' );
	       }
	   }
	var oTableTroubleTicketsHistory;
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	function viewHistory() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableTroubleTicketsHistory = jQuery('#alepo-troubleticketshistory-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"bRetrieve":true,
			"sAjaxSource": '<%=resourceURL.toString()%>',
			"serverProcessing": true,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
						{ "name": "queryId",			"value": "TROUBLETICKETS_HISTORY_LIST"},   						
						{ "name": "searchColumns", 		"value": searchColumns},
						{ "name": "searchValues", 		"value": searchValues},
						{ "name": "searchConditions", 	"value": searchConditions},
						{ "name" : "appFilter", "value": 'table.TROUBLETICKETS.troubleTicketIndex:<%=(String) request.getParameter("recId")%>' }
						);
				jQuery.getJSON( sSource, aoData, function (json) {
					if (json.iTotalDisplayRecords != 0){
						$('#history-table').css('display', '');
					}
					fnCallback(json)
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "desc" ]],
			"aoColumnDefs": [
								{"sName" : "details",
									"fnRender": function ( oObj ) {
										return '<img class="expand" src="/wintersky-theme/images/ase//plus.png" onclick="details(this)">';
									},"bSortable": false, "sClass": "table_colapse",  "aTargets": [0]
								},
								{"sName" : "[d]table.TROUBLETICKETS.historyDate", "bVisible": true , "bSortable": false , "aTargets": [1],
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[1]);
									}
								},
								{"sName" : "table.TROUBLETICKETS.operator" , "bVisible": true , "bSortable": false , "aTargets":[2]},
								{"sName" : "table.TROUBLETICKETS.problemDescription" , "bVisible": false , "bSortable": false , "aTargets": [3]},
								{"sName" : "table.TROUBLETICKETS.resoultionDescription" , "bVisible": false , "bSortable": false , "aTargets": [4]},
								{"sName" : "table.TROUBLETICKETS.severity" , "bVisible": true , "bSortable": false , "aTargets": [5]},
								{"sName" : "table.TROUBLETICKETS.status" ,"bVisible":true,"aTargets": [6],
									"fnRender": function ( oObj ) {
										return getStatusName(oObj.aData[6]);
									}
    								},
								{"sName" : "[d]table.TROUBLETICKETS.lastStatusUpdateTime", "aTargets": [7],
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[7]);
									}
								},
								{"sName" : "[d]table.TROUBLETICKETS.createDate" , "aTargets": [8],
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[8]);
									}
								},
								{"sName" : "table.TROUBLETICKETS.createdBy" , "bVisible": false , "bSortable": false , "aTargets": [9]},
								{"sName" : "table.CATEGORY.TTCATEGORYNAME", "bVisible": false ,"aTargets": [10]},
								{"sName" : "table.ASSIGNEDUSER.SCREENNAME" , "bVisible": true ,"aTargets": [11],
									"fnRender": function ( oObj ) {
										if(oObj.aData[11]=="") {
											return "Unassigned";
										}else{
											return oObj.aData[11];
										}
									}
								},
								{"sName" : "table.PRIORITY.CONFIGVALUE" , "bVisible": true , "bSortable": false , "aTargets": [12]},
								{"sName" : "table.TROUBLETICKETS.synopsis", "bVisible": false , "bSortable": false , "aTargets": [13]},
								{"sName" : "table.CUSTOMERS.userid", "bVisible": false , "bSortable": false , "aTargets": [14]},
								{"sName" : "table.TROUBLETICKETS.masterTicketId", "bVisible": false , "bSortable": false , "aTargets": [15]},
								{"sName" : "table.SUBCATEGORY.TTSUBCATEGORYNAME", "bVisible": false , "bSortable": false , "aTargets": [16]},
								{"sName" : "table.DEPARTMENT.name", "bVisible": false , "bSortable": false , "aTargets": [17]},
								{"sName" : "table.TROUBLETICKETS.lastUpdatedFromIP", "bVisible": false , "bSortable": false , "aTargets": [18],
										"fnRender": function( oObj ) {
										return (oObj.aData[18]);
									}
								},
								{"sName" : "table.TROUBLETICKETS.customField1", "bVisible": false , "bSortable": false , "aTargets": [19]},
								{"sName" : "table.TROUBLETICKETS.customField2", "bVisible": false , "bSortable": false , "aTargets": [20]},
								{"sName" : "table.TROUBLETICKETS.customField3", "bVisible": false , "bSortable": false , "aTargets": [21]},
								{"sName" : "table.TROUBLETICKETS.customField4", "bVisible": false , "bSortable": false , "aTargets": [22]},
								{"sName" : "table.TROUBLETICKETS.customField5", "bVisible": false , "bSortable": false , "aTargets": [23]},
								{"sName" : "table.TROUBLETICKETS.customField6", "bVisible": false , "bSortable": false , "aTargets": [24]},
								{"sName" : "table.TROUBLETICKETS.customField7", "bVisible": false , "bSortable": false , "aTargets": [25]},
								{"sName" : "table.TROUBLETICKETS.customField8", "bVisible": false , "bSortable": false , "aTargets": [26]},
								{"sName" : "table.TROUBLETICKETS.customField9", "bVisible": false , "bSortable": false , "aTargets": [27]},
								{"sName" : "table.TROUBLETICKETS.customField10", "bVisible": false , "bSortable": false , "aTargets": [28]},
								{"sName" : "table.TROUBLETICKETS.customField11", "bVisible": false , "bSortable": false , "aTargets": [29]},
								{"sName" : "table.TROUBLETICKETS.customField12", "bVisible": false , "bSortable": false , "aTargets": [30]},
								{"sName" : "table.TROUBLETICKETS.customField13", "bVisible": false , "bSortable": false , "aTargets": [31]},
								{"sName" : "table.TROUBLETICKETS.customField14", "bVisible": false , "bSortable": false , "aTargets": [32]},
								{"sName" : "table.TROUBLETICKETS.customField15", "bVisible": false , "bSortable": false , "aTargets": [33]},
								{"sName" : "table.TROUBLETICKETS.customField16", "bVisible": false , "bSortable": false , "aTargets": [34]},
								{"sName" : "table.TROUBLETICKETS.customField17", "bVisible": false , "bSortable": false , "aTargets": [35]},
								{"sName" : "table.TROUBLETICKETS.customField18", "bVisible": false , "bSortable": false , "aTargets": [36]},
								{"sName" : "table.TROUBLETICKETS.customField19", "bVisible": false , "bSortable": false , "aTargets": [37]},
								{"sName" : "table.TROUBLETICKETS.customField20", "bVisible": false , "bSortable": false , "aTargets": [38]},
								{"sName" : "table.TROUBLETICKETS.ticketDueDate", "bVisible": false , "bSortable": false , "aTargets": [39]},
								{"sName" : "table.TROUBLETICKETS.internalComments", "bVisible": false , "bSortable": false , "aTargets": [40]},
								{"sName" : "table.TROUBLETICKETS.externalComments", "bVisible": false , "bSortable": false , "aTargets": [41]}
							]
		});
	}
</script>
<fieldset id="history-table">
		<table id="alepo-troubleticketshistory-table" class="display">
			<thead>
				<tr class="portlet-section-header results-header">
					<th>
					</th>
					<th>
						<liferay-ui:message key="HISTORY_DATE" />
					</th>
					<th>
						<liferay-ui:message key="OPERATOR" />
					</th>
					<th>
						<liferay-ui:message key="PROBLEM_DESCRIPTION" />
					</th>
					<th>
						<liferay-ui:message key="RESOLUTION_DESCRIPTION" />
					</th>
					<th>
						<liferay-ui:message key="SEVERITY" />
					</th>
					<th>
						<liferay-ui:message key="STATUS" />
					</th>
					<th>
						<liferay-ui:message key="STATUS_SINCE" />
					</th>

					<th>
						<liferay-ui:message key="OPEN_SINCE" />
					</th>
					<th>
						<liferay-ui:message key="PERFORMED_BY" />
					</th>
					<th>
						<liferay-ui:message key="CATEGORY_NAME" />
					</th>
					<th>
						<liferay-ui:message key="OWNER" />
					</th>
					<th>
						<liferay-ui:message key="PRIORITY" />
					</th>
					<th>
						<liferay-ui:message key="SYNOPSIS" />
					</th>
					<th>
						<liferay-ui:message key="CUSTOMER_U_ID" />
					</th>
					<th>
						<liferay-ui:message key="MASTER_TICKET_ID" />
					</th>
					<th>
						<liferay-ui:message key="SUB_CATEGORY" />
					</th>
					<th>
						<liferay-ui:message key="DEPARTMENT" />
					</th>
					<th>
						<liferay-ui:message key="LASTUPDATEDFROMIP" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD1" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD2" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD3" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD4" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD5" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD6" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD7" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD8" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD9" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD10" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD11" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD12" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD13" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD14" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD15" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD16" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD17" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD18" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD19" />
					</th>
					<th>
						<liferay-ui:message key="TT_CUSTOMFIELD20" />
					</th>
					<th>
						<liferay-ui:message key="TT_TICKETDUEDATE" />
					</th>
					<th>
						<liferay-ui:message key="TT_INTERNALCOMMENTS" />
					</th>
					<th>
						<liferay-ui:message key="TT_EXTERNALCOMMENTS" />
					</th>
					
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
</fieldset>