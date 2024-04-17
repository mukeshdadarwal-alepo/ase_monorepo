












<%@ include file="../init.jsp"%>
<%
	long loggedInAffiliateIndex = 0;
	String affiliateName="";
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
		loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
		Affiliates affiliate=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex());
	    affiliateName=affiliate.getAffiliateName();
	}
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"troubleticketutils_WAR_troubleticket");
	long plidVal1=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket");

	String strutsPath = "/ase/troubleticket_action";
	PortletURL searchURL = new PortletURLImpl(request, "troubleticket_WAR_troubleticket", plidVal1, PortletRequest.RENDER_PHASE);
	searchURL.setParameter("mvcPath", "/troubleticket/view.jsp");
	searchURL.setParameter("CMD", "view");
	
	ResourceURL resourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	resourceURL.setParameter("BLOCK_MODE", "true");
	
	Map<String, String> ticketTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTType");
	
%>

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
										let tempValue = row[0];
										let tempKey = 'department';
										if(tempValue.startsWith('AFF@')){
											tempKey='assignedaffiliateindex';
										}
										let assignedTo = tempValue.replace('AFF@','');
										return '<a href="<%=searchURL.toString()%>&'+tempKey+'='+escape(assignedTo)+'">'+assignedTo+'</a>';
								}},
								{"sName" : "table.open" , "bVisible": true , "bSortable": false , "aTargets": [1],
								    "fnRender": function ( oObj ) {
										openIssueCount = parseInt(openIssueCount) + parseInt(row[1]);								
			                			return row[1];
									}
								},
								{"sName" : "table.resolved" , "bVisible": true , "bSortable": false , "aTargets": [2],
								    "fnRender": function ( oObj ) {
										resolvedIssueCount = parseInt(resolvedIssueCount) + parseInt(row[2]);								
		                				return row[2];
									}
								},
								{"sName" : "table.inprogress" , "bVisible": true , "bSortable": false , "aTargets": [3],
								    "fnRender": function ( oObj ) {
										inprogressIssueCount = parseInt(inprogressIssueCount) + parseInt(row[3]);								
		                				return row[3];
									}
								},
								{"sName" : "table.verified" , "bVisible": true , "bSortable": false , "aTargets": [4],
								    "fnRender": function ( oObj ) {
										verifiedIssueCount = parseInt(verifiedIssueCount) + parseInt(row[4]);								
		                				return row[4];
									}
								},
								{"sName" : "table.closed" , "bVisible": true , "bSortable": false , "aTargets": [5],
								    "fnRender": function ( oObj ) {
										closedIssueCount = parseInt(closedIssueCount) + parseInt(row[5]);								
		                				return row[5];
									}
								},					
								{"sName" : "table.overdue" , "bVisible": true , "bSortable": false , "aTargets": [6],
								    "fnRender": function ( oObj ) {
										overdueIssueCount = parseInt(overdueIssueCount) + parseInt(row[6]);								
		                				return row[6];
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
<div class="card">
	<form id="searchTicketSummary">
		<h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="Filters" /></h4>
		<div class="alepo-card-body">
			<div class="row px-4 taglib-search-iterator" id="alepo-searchTroubleTicket">
				<div class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<div class="col-md-6 pb-2">
							<alepo-core:div dependson="assignedTo" id="assignee" class="row">
								<label><liferay-ui:message key="Assigned To"  /></label>
								<select class="search" name="table.TROUBLETICKETS.ASSIGNEDAFFILIATEINDEX" id="assignedTo" searchCondition="assignedaffiliateindex">
									<% if(affiliateName != null && !StringUtils.isEmpty(affiliateName)) { %>
										<option value="" selected="selected"><%=affiliateName%></option>
									<%}else{%>
										<option value="" selected="selected">Both</option>
										<option value="0" >Department</option>
										<option value="1" >Affiliate</option>
									<%}%>
								</select>							
							</alepo-core:div>
							<alepo-core:div dependson="TICKETTYPE" class="row">
								<label><liferay-ui:message key="TROUBLE_TICKET_TYPE"></liferay-ui:message></label>
								<select class="search" name="table.TROUBLETICKETS.TROUBLETICKETTYPE" id="ticketType" searchCondition="troubletickettype">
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
							</alepo-core:div>
						</div>
						<div class="col-md-6 pb-2" id="ticketDetails">
							<div class="row" colspan="3">
								<br/>
									<br/>
									<hr>
									<br/>
									<input id="search-button" class="search-button" TYPE="submit" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTableTickets,'searchTicketSummary');  return false;"/>
									<input class="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableTickets,'searchTicketSummary');oTableTickets.draw(true);"/>
									<input class="hide-search" type="button" onclick="hideSearch();" value="<liferay-ui:message key="HIDE_SEARCH"/>">
								<br>
							</div>
						</div>
					</alepo-core:div>
				</div>
			</div>
		</div>
		<div class="actions alepo-card-footer p-3 mx-2">
		</div>
	</form>
</div>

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