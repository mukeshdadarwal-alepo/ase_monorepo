







<%@ include file="../init.jsp" %>

<%
	int affIndex = 0;
	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null)
		affIndex = (Integer) session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
	
	String sessionListDays = "5";
	if(ConfUtil.getInstance().getKeyValue("SECONDARY_DATA_SOURCE", "sessionListDays", "") != null && !StringUtils.isEmpty(ConfUtil.getInstance().getKeyValue("SECONDARY_DATA_SOURCE", "sessionListDays", "")))
	{
	    sessionListDays = ConfUtil.getInstance().getKeyValue("SECONDARY_DATA_SOURCE", "sessionListDays", "");
	}
%>

<script type="text/javascript">
	function renderURL(userId, userIndex) {
	<%
		long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerviewhistory_WAR_deletedhistory");
		String pName = "customerviewhistory_WAR_deletedhistory";
		PortletURL pURL = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
		pURL.setWindowState(WindowState.NORMAL);
		pURL.setParameter("mvcpath", "/360customerviewhistory/viewHistory.jsp");
		pURL.setParameter("CMD", "view");
		String currentTime = String.valueOf(System.currentTimeMillis());
	%>
		var url = '<%=pURL%>'+ 
				'&userIndex=' +  userIndex + 
				'&_' + '<%=pName%>' + 
				'_recId=' + userIndex + 
				'&userId=' + userId + 
				'&refreshTime=<%=currentTime%>';
		return '<a href="' + url + '">' + userId + '</a>'
	}
</script>
<script type="text/javascript">

	var oTableUsersHistory;
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	jQuery(document).ready(function() {
		$(".search-button").hide();
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableCustomerDetails = jQuery('#alepo-usershistory-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var search = validateAndGetSearchData('searchCustomerDetails','fromUserDateCheck','toUserDateCheck','<%=sessionListDays%>');
				aoData.push( 
						{ "name": "processorType",		"value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
   						{ "name": "queryId",			"value": "deletedhistory.usershistory"},
   						{ "name": "DISPLAY_ALL", 		"value":  false},
   						{ "name": "searchColumns", 		"value": search['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": search['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": search['SEARCH_CONDITIONS']}
						<%	if(affIndex != 0) { %>
						,{ "name": "appFilter", 		"value": 'table.userdetails.affiliateIndex:'+'<%=affIndex%>' }
						<%	}	%>
						);
				jQuery.getJSON( sSource, aoData, function (json) { 
					fnCallback(json)
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.Users.UserID", "bVisible": true, "bSortable": true ,"aTargets": [0],
								    "fnRender": function ( oObj ) {									
										return renderURL(oObj.aData[0], oObj.aData[6]) ;
									}
								},
								{"sName" : "[d]table.Users.HistoryDate", "bVisible": true, "bSortable": true,  "aTargets": [1],
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[1]);
									}
								
								},
								{"sName" : "table.UserDetails.FirstName", "bVisible": true, "bSortable": true,  "aTargets": [2],
									"fnRender": function ( oObj ) {
										return oObj.aData[2] +" " + oObj.aData[4];
									}
								},
								
								{"sName" : "table.UserDetails.MiddleName" , "bVisible": false, "bSortable": true,  "aTargets": [3]},
								{"sName" : "table.UserDetails.LastName", "bVisible": false, "bSortable": true,  "aTargets": [4]},
								{"sName" : "table.billingpolicies.BILLINGPOLICYNAME" ,"bVisible": true, "bSortable": true,  "aTargets": [5]},
								{"sName" : "table.Users.UserIndex" ,"bVisible": false, "bSortable": false,  "aTargets": [6]},
								{"sName" : "table.plans.PLANNAME" ,"bVisible": true, "bSortable": false,  "aTargets": [7]},
								{"sName" : "table.Users.comments" ,"bVisible": true, "bSortable": false,  "aTargets": [8]},
								{"sName" : "table.s.configvalue" ,"bVisible": true, "bSortable": true,  "aTargets": [9]},
								{"sName" : "table.Users.source" ,"bVisible": false, "bSortable": false,  "aTargets": [10]},
								{"sName" : "table.Users.operatorid" ,"bVisible": true, "bSortable": false,  "aTargets": [11]}
				     		]
		});
	});
	
</script>

<form id="alepo-usershistory-list" name="<portlet:namespace/>fm" action="" method="post">
	<div class="actions">
		<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchCustomerDetails','#alepo-usershistory-list');" />
	</div>
	<br/>
	<table id="alepo-usershistory-table" class="display">
	
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="USER_ID" /></th>
				<th><liferay-ui:message key="HISTORY_DATE" /></th> 
				<th><liferay-ui:message key="CUSTOMER_Name" /></th> 
				<th><liferay-ui:message key="MIDDLE_NAME" /></th> 
				<th><liferay-ui:message key="LAST_NAME" /></th> 
				<th><liferay-ui:message key="ACCOUNT_NAME" /></th>
				<th><liferay-ui:message key="USER_INDEX" /></th> 
				<th><liferay-ui:message key="DATAPASS_NAME" /></th>
				<th><liferay-ui:message key="USERHISTORY_COMMENTS" /></th> 
				<th><liferay-ui:message key="CUSTOMER_TYPE" /></th>
				<th><liferay-ui:message key="ACC_HISTORY_SOURCE" /></th>
				<th><liferay-ui:message key="ACC_HISTORY_WHO" /></th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="4" class="dataTables_empty">Loading data from server</td>
			</tr>
		</tbody>
	</table>
</form>