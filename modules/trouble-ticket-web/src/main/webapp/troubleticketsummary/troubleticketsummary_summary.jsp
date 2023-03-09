<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.service.UserLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.model.TTStandardReply"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@ include file="../init.jsp"%>
<%

	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"troubleticketutils_WAR_troubleticket5231");
	long plidVal1=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket5231");

	String strutsPath = "/ase/troubleticket_action";
	PortletURL searchURL = new PortletURLImpl(request, "troubleticket_WAR_troubleticket5231", plidVal1, PortletRequest.RENDER_PHASE);
	searchURL.setParameter("struts_action", strutsPath);
	searchURL.setParameter("CMD", "view");
	
	ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
	
	
%>
<alepo-core:help name="ticketSummary-guide"/>
<script type="text/javascript">
	
	var oTableTickets;
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	var openIssueCount = 0;
	var resolvedIssueCount = 0;
	var inprogressIssueCount = 0;
	var verifiedIssueCount = 0;
	var closedIssueCount = 0;
	var overdueIssueCount = 0;
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableTickets = jQuery('#alepo-troubletickets-summary-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"serverProcessing": true,
			"sAjaxSource": "<%=resourceURL.toString() %>",
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				getSearchCriteria('searchTicket');
				openIssueCount = 0;
				resolvedIssueCount = 0;
				inprogressIssueCount = 0;
				verifiedIssueCount = 0;
				closedIssueCount = 0;
				overdueIssueCount = 0;
				aoData.push( 
						{ "name": "queryId",			"value": "TROUBLETICKET.SUMMARY"},   						
						{ "name": "searchColumns", 		"value": searchColumns},
						{ "name": "searchValues", 		"value": searchValues},
						{ "name": "searchConditions", 	"value": searchConditions},
						{ "name": "ADD_NO_SELECT", 	"value": "ADD_NO_SELECT"}
						);
				jQuery.getJSON( sSource, aoData, function (json) { 
					fnCallback(json);
				} );
			},
			"fnHeaderCallback": function( nHead, aData, iStart, iEnd, aiDisplay ) {
			      $('#openIssueCount').text(' (' + openIssueCount + ')');
			      $('#resolvedIssueCount').text(' (' + resolvedIssueCount + ')');
			      $('#inprogressIssueCount').text(' (' + inprogressIssueCount + ')');
			      $('#verifiedIssueCount').text(' (' + verifiedIssueCount + ')');
			      $('#closedIssueCount').text(' (' + closedIssueCount + ')');
			      $('#overdueIssueCount').text(' (' + overdueIssueCount + ')');
			 },
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.department" , "bVisible": true , "bSortable": true , "aTargets": [0],
								    "fnRender": function ( oObj ) {		
			                			return '<a href="<%=searchURL.toString()%>&department='+escape(oObj.aData[0])+'">'+oObj.aData[0]+'</a>';
								}},
								{"sName" : "table.open" , "bVisible": true , "bSortable": false , "aTargets": [1],
								    "fnRender": function ( oObj ) {
										openIssueCount = parseInt(openIssueCount) + parseInt(oObj.aData[1]);								
			                			return oObj.aData[1];
									}
								},
								{"sName" : "table.resolved" , "bVisible": true , "bSortable": false , "aTargets": [2],
								    "fnRender": function ( oObj ) {
										resolvedIssueCount = parseInt(resolvedIssueCount) + parseInt(oObj.aData[2]);								
		                				return oObj.aData[2];
									}
								},
								{"sName" : "table.inprogress" , "bVisible": true , "bSortable": false , "aTargets": [3],
								    "fnRender": function ( oObj ) {
										inprogressIssueCount = parseInt(inprogressIssueCount) + parseInt(oObj.aData[3]);								
		                				return oObj.aData[3];
									}
								},
								{"sName" : "table.verified" , "bVisible": true , "bSortable": false , "aTargets": [4],
								    "fnRender": function ( oObj ) {
										verifiedIssueCount = parseInt(verifiedIssueCount) + parseInt(oObj.aData[4]);								
		                				return oObj.aData[4];
									}
								},
								{"sName" : "table.closed" , "bVisible": true , "bSortable": false , "aTargets": [5],
								    "fnRender": function ( oObj ) {
										closedIssueCount = parseInt(closedIssueCount) + parseInt(oObj.aData[5]);								
		                				return oObj.aData[5];
									}
								},					
								{"sName" : "table.overdue" , "bVisible": true , "bSortable": false , "aTargets": [6],
								    "fnRender": function ( oObj ) {
										overdueIssueCount = parseInt(overdueIssueCount) + parseInt(oObj.aData[6]);								
		                				return oObj.aData[6];
									}
								}					
				     		]
		});
	});
</script>

	<fieldset>
		<legend><liferay-ui:message key="TROUBLE_TICKET_SUMMARY" /></legend>
		<table id="alepo-troubletickets-summary-table" class="display">
			<thead>
				<tr class="portlet-section-header results-header">
					<th>
						<liferay-ui:message key="DEPARTMENT" />
					</th>
					<th>
						<liferay-ui:message key="OPEN_ISSUES" /><span id="openIssueCount"></span>
					</th>
					<th>
						<liferay-ui:message key="RESOLVED_ISSUES" /><span id="resolvedIssueCount"></span>
					</th>
					<th>
						<liferay-ui:message key="INPROGRESS_ISSUES" /><span id="inprogressIssueCount"></span>
					</th>
					<th>
						<liferay-ui:message key="VERIFIED_ISSUES" /><span id="verifiedIssueCount"></span>
					</th>
					<th>
						<liferay-ui:message key="CLOSED_ISSUES" /><span id="closedIssueCount"></span>
					</th>
					<th>
						<liferay-ui:message key="OVERDUE_ISSUES" /><span id="overdueIssueCount"></span>
					</th>
				</tr>
			</thead>
			<tbody>
				<tr>
					<td colspan="6" class="dataTables_empty">
						Loading data from server
					</td>
				</tr>
			</tbody>
		</table>
	</fieldset>


<style>
.datetimepicker {

}
.taglib-search-iterator{
width : 40%
}
</style>
