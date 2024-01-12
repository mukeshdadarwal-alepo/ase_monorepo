<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.service.UserLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.model.TTStandardReply"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.alepo.product.ase.service.AffiliatesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.Affiliates"%>
<%@page import="org.apache.commons.lang.StringUtils"%>

<jsp:directive.page import= "com.alepo.product.ase.common.utils.LiferayExtensionHelper"/>
<%@ include file="../init.jsp"%>
<%
	long loggedInAffiliateIndex = 0;
	String affiliateName="";
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
		loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
		Affiliates affiliate=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex());
	    affiliateName=affiliate.getAffiliateName();
	}
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"troubleticketutils_WAR_troubleticket5231");
	long plidVal1=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket5231");

	String strutsPath = "/ase/troubleticket_action";
	PortletURL searchURL = new PortletURLImpl(request, "troubleticket_WAR_troubleticket5231", plidVal1, PortletRequest.RENDER_PHASE);
	searchURL.setParameter("struts_action", strutsPath);
	searchURL.setParameter("CMD", "view");
	
	ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
	
	Map<String, String> ticketTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTType");
	
%>
<alepo-core:help name="ticketSummary-guide"/>
<script type="text/javascript">
	var loggedInAffiliateIndex = '<%= loggedInAffiliateIndex %>';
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
	var filterSearch ='';
	jQuery(document).ready(function() {
		if(loggedInAffiliateIndex>0){
			$('#assignee').css('display','none');
		}
		$('#searchTicketSummary').css('display','none');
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
				var type= document.getElementById("ticketType").value?document.getElementById("ticketType").value:0;
				var assignedTo = document.getElementById("assignedTo").value?document.getElementById("assignedTo").value:'';
				filterSearch='';
				if( type != 0){
					 filterSearch=('table.T.TROUBLETICKETTYPE:'+type);
				}
				if(assignedTo == 0){
					filterSearch = filterSearch +(',table.T.ASSIGNEDAFFILIATEINDEX:'+assignedTo);
				}	
				if(assignedTo == 1 ){

					filterSearch = filterSearch +(',table.T.ASSIGNEDAFFILIATEINDEX:'+assignedTo+':>');
				}
				if(loggedInAffiliateIndex>0) {
					filterSearch = filterSearch +(',table.T.ASSIGNEDAFFILIATEINDEX:'+loggedInAffiliateIndex);
				}
				openIssueCount = 0;
				resolvedIssueCount = 0;
				inprogressIssueCount = 0;
				verifiedIssueCount = 0;
				closedIssueCount = 0;
				overdueIssueCount = 0;
				aoData.push( 
						{ "name": "processorType", 	"value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",			"value": "TROUBLETICKET.SUMMARY"},   						
						{ "name": "appFilter", 		"value": filterSearch},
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
										let tempValue = oObj.aData[0];
										let tempKey = 'department';
										if(tempValue.startsWith('AFF@')){
											tempKey='assignedaffiliateindex';
										}
										let assignedTo = tempValue.replace('AFF@','');
										return '<a href="<%=searchURL.toString()%>&'+tempKey+'='+escape(assignedTo)+'">'+assignedTo+'</a>';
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
	function hideSearch(){
		$('#searchTicketSummary').css('display','none');
		$('#show').css('display','');
	}
	function showSearch(){
		$('#searchTicketSummary').css('display','');
		$('#show').css('display','none');
	}
</script>

<div id="show" class="actions">
	<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="showSearch();" />
</div>
<form id="searchTicketSummary">
	<legend><liferay-ui:message key="Filters" /></legend>
	<table class="taglib-search-iterator" id="alepo-searchTroubleTicket">
		<tr>
			<alepo-core:td>
					<tr>
						<alepo-core:td dependson="assignedTo" id="assignee">
							<label><liferay-ui:message key="Assigned To"  /></label>

							<select class="search" name="table.TROUBLETICKETS.ASSIGNEDAFFILIATEINDEX" id="assignedTo"style="width:110px" searchCondition="assignedaffiliateindex">
								<% if(affiliateName != null && !StringUtils.isEmpty(affiliateName)) { %>
									<option value="" selected="selected"><%=affiliateName%></option>
								<%}else{%>
									<option value="" selected="selected">Both</option>
									<option value="0" >Department</option>
									<option value="1" >Affiliate</option>
								<%}%>
							</select>							
						</alepo-core:td>

						<alepo-core:td dependson="TICKETTYPE">
							<label><liferay-ui:message key="TROUBLE_TICKET_TYPE"></liferay-ui:message></label>
							<select class="search" name="table.TROUBLETICKETS.TROUBLETICKETTYPE" id="ticketType" style="width: 110px;" searchCondition="troubletickettype">
								<option value="0"selected="selected">Both</option>
								<%
									Iterator<Map.Entry<String, String>> itr = ticketTypeMap.entrySet().iterator(); 
									while (itr.hasNext())
									{
										Map.Entry<String, String> e = itr.next();
										%>
								<option value="<%=e.getKey()%>"><%=e.getValue()%></option>
								<%
									}
								%>
							</select>
						</alepo-core:td>
					</tr>
					<tr id="ticketDetails">
						<td colspan="3">
							<br/>
								<br/>
								<hr>
								<br/>
								<input id="search-button" class="search-button" TYPE="submit" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTableTickets,'searchTicketSummary');  return false;"/>
								<input class="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableTickets,'searchTicketSummary');oTableTickets.fnDraw(true);"/>
								<input class="hide-search" type="button" onclick="hideSearch();" value="<liferay-ui:message key="HIDE_SEARCH"/>">
							<br>
						</td>
					</tr>
			</alepo-core:td>
		</tr>
	</table>
</form>

<fieldset>
	<legend><liferay-ui:message key="TROUBLE_TICKET_SUMMARY" /></legend>
	<table id="alepo-troubletickets-summary-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th>
					<liferay-ui:message key="Assigned To" />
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
