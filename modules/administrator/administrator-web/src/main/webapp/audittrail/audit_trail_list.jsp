<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>
<%@ include file="../init.jsp" %>
<%
    ResourceURL auditResourceURL = renderResponse.createResourceURL();
    auditResourceURL.setParameter("BLOCK_MODE", "true");
    auditResourceURL.setParameter("queryId", "auditTrail.list");
    String appFilter = "";
    String tableName = "";
    if (request.getParameter("tableName") != null)
    {
        tableName = request.getParameter("tableName").trim();
        appFilter = "table.tableName:" + tableName;
    }
    String recordId = "";
    if (request.getParameter("recordId") != null)
    {
        recordId = request.getParameter("recordId").trim();
        appFilter = appFilter + ",table.recordId:" + recordId;
    }
    if (recordId != "" && tableName != "")
    {
        auditResourceURL.setParameter("appFilter", appFilter);
    }
%>

<%@page import="javax.portlet.ResourceURL"%><script type="text/javascript">
function addDetailLink(id){
	<%PortletURL renderURL2 = renderResponse.createRenderURL();
			renderURL2.setParameter("mvcPath", "/audittrail/audit_trail_detail.jsp");
            renderURL2.setParameter("CMD", "details");%>
	var url = '<%=renderURL2%>' + "&" + '<%=plns%>' + "actionLogIndex=" + id;
	return url;
}

function addHistoryLink(id){
	<%PortletURL renderURL3 = renderResponse.createRenderURL();
            renderURL3.setParameter("mvcPath", "/audittrail/audit_trail_history.jsp");
            renderURL3.setParameter("CMD", "history");%>
	var url = '<%=renderURL3%>' + "&" + '<%=plns%>' + "actionLogIndex=" + id;
	return url;
}


	var oTableAuditTrail;
	jQuery(document).ready(function() {
		$(".search-button").hide();
		//TableToolsInit.sSwfPath = swfPath;
		//TableToolsInit.oFeatures.bCopy = false;
		//TableToolsInit.oFeatures.bXls =  false;
		//TableToolsInit.oFeatures.bPrint = false;
		oTableAuditTrail = jQuery('#alepo-audittrail-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": '<%=auditResourceURL%>',
			"fnServerData": function ( sSource, aoData, fnCallback ) {				
				var searchFileds = validateAndGetSearchData('auditTrailSearchForm','fromDateCheck','toDateCheck','10');
				aoData.push( 			
						{ "name": "searchColumns", 		"value": searchFileds['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": searchFileds['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": searchFileds['SEARCH_CONDITIONS']},
						{ "name": "DISPLAY_ALL", 		"value": false}
						);
				jQuery.getJSON( sSource, aoData, function (json) { 
					fnCallback(json)
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
		 	"oLanguage": {
                "sEmptyTable": "No matching records found"
        	},
			"bAutoWidth": false,
			"aaSorting": [[ 0, "desc" ]],
			"aoColumnDefs": [
								{"sName" : "table.actionLog.actionLogIndex" ,  "aTargets": [0], "bVisible": false},
								{"sName" : "[d]table.actionLog.actionTime" ,  "bSortable": true , "aTargets": [1],
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[1]);
									}
								},
								{"sName" : "table.actionLog.userId" ,  "bSortable": true , "aTargets": [2]},
								{"sName" : "table.actionLog.operation" , "bSortable": false ,
									"fnRender": function ( oObj ) {
									if (oObj.aData[3] == 1){
										return 'Add';
									}
									if (oObj.aData[3] == 2){
										return 'Update';
									}
									if (oObj.aData[3] == 3){
										return 'Delete';
									}
									if (oObj.aData[3] == 4){
										return 'Transfer';
									}
         							 return '';
         						}, "aTargets": [3]},
								{"sName" : "table.actionLog.tableName" , "bVisible": true,  "aTargets": [4]},
								{"sName" : "table.actionLog.recordId" , "bSortable": true , "bVisible": true,  "aTargets": [5]},
								{"sName" : "[ip]table.actionLog.IPAddress" , "bSortable": true , "bVisible": true,  "aTargets": [6]},
								{"sName" : "details" , "bSortable": false,
          						 	"fnRender": function ( oObj ) {
         							 return '<a href="' + addDetailLink(oObj.aData[0])+ '"> Details  </a>';
         						},"aTargets": [7]},
								{"sName" : "history" , "bSortable": false,
          						 	"fnRender": function ( oObj ) {
         							 return '<a href="' + addHistoryLink(oObj.aData[0])+ '"> History</a>';
         						}, "aTargets": [8]}         						
				     		]
		});
	});
	
</script>
<form id="alepo-audittrail-list" name="<portlet:namespace/>fm" action="" method="post">
	<div class="actions">
		<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#auditTrailSearchForm','#alepo-audittrail-list');" />
	</div>
<table id="alepo-audittrail-table" class="display">
	<thead>
		<tr class="portlet-section-header results-header">
			<th><liferay-ui:message key="AUDIT_TRAIL_INDEX"/></th>
			<th><liferay-ui:message key="AUDIT_TRAIL_ACTION_TIME"/></th>
			<th><liferay-ui:message key="AUDIT_TRAIL_USERID"/></th>
			<th><liferay-ui:message key="AUDIT_TRAIL_OPERATION"/></th>
			<th><liferay-ui:message key="AUDIT_TRAIL_TABLE_NAME"/></th>
			<th><liferay-ui:message key="AUDIT_TRAIL_RECORD_ID"/></th>
			<th><liferay-ui:message key="AUDIT_TRAIL_IP"/></th>
			<th><liferay-ui:message key="AUDIT_TRAIL_DETAILS"/></th>
			<th><liferay-ui:message key="AUDIT_TRAIL_HISTORY"/></th>
			
		</tr>
	</thead>
	<tbody>
		<tr>
			<td colspan="8" class="dataTables_empty">Loading data from server</td>
		</tr>
	</tbody>
</table>
</form>
