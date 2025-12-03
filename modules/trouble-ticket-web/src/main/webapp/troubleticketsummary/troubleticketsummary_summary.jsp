<%@ include file="../init.jsp"%>
<%
	long loggedInAffiliateIndex = 0;
	String affiliateName="";
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
		loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
		Affiliates affiliate=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex());
	    affiliateName=affiliate.getAffiliateName();
	}
	
	String pName = "troubleticket_WAR_troubleticket"; 
    long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName);
	PortletURL searchURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.RENDER_PHASE);
	searchURL.setParameter("mvcPath", "/troubleticket/view.jsp");
	searchURL.setParameter("CMD", "view");
	searchURL.setParameter("fromTicketSummary", "true");
	searchURL.setWindowState(LiferayWindowState.NORMAL);
	
	Map<String, String> ticketTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTType");
%>

<script type="text/javascript">
	var loggedInAffiliateIndex = '<%= loggedInAffiliateIndex %>';
	
	var openIssueCount = 0;
	var resolvedIssueCount = 0;
	var inprogressIssueCount = 0;
	var verifiedIssueCount = 0;
	var closedIssueCount = 0;
	var overdueIssueCount = 0;
	
	var idMap = new Map();
	idMap.set('1', 'openIssueCount');
	idMap.set('2', 'resolvedIssueCount');
	idMap.set('3', 'inprogressIssueCount');
	idMap.set('4', 'verifiedIssueCount');
	idMap.set('5', 'closedIssueCount');
	idMap.set('6', 'overdueIssueCount');
	
	jQuery(document).ready(function() {
		if(loggedInAffiliateIndex>0){
			$('#assignee').css('display','none');
			$("[for='table.T.ASSIGNEDAFFILIATEINDEX']").parent().css("display", "none");
		}
	});
	
	function afterCallBackFunction()
	{
		$('#openIssueCount').text(' (' + openIssueCount + ')');
      	$('#resolvedIssueCount').text(' (' + resolvedIssueCount + ')');
      	$('#inprogressIssueCount').text(' (' + inprogressIssueCount + ')');
      	$('#verifiedIssueCount').text(' (' + verifiedIssueCount + ')');
      	$('#closedIssueCount').text(' (' + closedIssueCount + ')');
      	$('#overdueIssueCount').text(' (' + overdueIssueCount + ')');
	}

	function initCallBackFunction()
	{
		var id = '';
		var index = '';
		$('#oTableTicketsSummary-table th').each(function(){
	    	index = $(this).attr('data-column-index');
	        id=idMap.get(index);
	        if(id){
	        	$(this).append('<span id="'+id+'"></span>');
	        }
	    });
		afterCallBackFunction();
	}

	function resetCount()
	{	
		openIssueCount = 0;
		resolvedIssueCount = 0;
		inprogressIssueCount = 0;
		verifiedIssueCount = 0;
		closedIssueCount = 0;
		overdueIssueCount = 0;
		openIssueCount = 0;
	}
		
	function getAppFilter(formId, data)
	{
		resetCount();
		var assignedTo = $("#assignedTo").val()?$("#assignedTo").val():'';
		var filterSearch='';
		if(assignedTo === '0'){
			filterSearch = filterSearch +('table.T.ASSIGNEDAFFILIATEINDEX:0');
		}	
		else if(assignedTo === '1' ){
			filterSearch = filterSearch +('table.T.ASSIGNEDAFFILIATEINDEX:0:>');
		}	
		if(loggedInAffiliateIndex>0) {
			filterSearch = filterSearch +(',table.T.ASSIGNEDAFFILIATEINDEX:'+loggedInAffiliateIndex);
		}
		data['appFilter']= filterSearch;
		data['ADD_NO_SELECT']= "ADD_NO_SELECT";
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableTicketsSummary"	
	datatableColumns="
		table.department@AssignedTo,
		table.open,
		table.resolved,
		table.inprogress,
		table.verified,
		table.closed,
		table.overdue"
	searchColumns="
		table.T.ASSIGNEDAFFILIATEINDEX,
		table.T.TROUBLETICKETTYPE"
	queryId="TROUBLETICKET.SUMMARY" 	
	languageKeyPrefix="TROUBLE_TICKET_SUMMARY"
	entityClass="<%=TroubleTickets.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sortedColumnIndex="0"
	addVisible="false"
	deleteVisible="false"
	beforecallbackfunction="getAppFilter"
	initCallBackFunction="initCallBackFunction"
	afterCallBackFunction="afterCallBackFunction"
	showUpdateLink="false">
	
	<searchColumnCriterias columnName="table.T.TROUBLETICKETTYPE">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.T.TROUBLETICKETTYPE">
		<%=SearchCriteriasHelper.getCriteriaByMap(ticketTypeMap, true) %>			
	</searchColumnValues>
	
	<searchFieldHTML columnName="table.T.ASSIGNEDAFFILIATEINDEX">
	<alepo-core:div dependson="assignedTo" id="assignee">
		<select name="table.T.ASSIGNEDAFFILIATEINDEX" id="assignedTo" searchCondition="assignedaffiliateindex">
			<% if(affiliateName != null && !StringUtils.isEmpty(affiliateName)) { %>
				<option value="" selected="selected"><%=affiliateName%></option>
			<%}else{%>
				<option value="" selected="selected">All</option>
				<option value="0" >Department</option>
				<option value="1" >Affiliate</option>
			<%}%>
		</select>	
	</alepo-core:div>
    </searchFieldHTML>
    
	<fnrender columnIndex="0">
		let tempValue = row['department@AssignedTo'];
		let tempKey = 'department';
		if(tempValue.startsWith('AFF@')){
			tempKey='assignedaffiliateindex';
		}
		let assignedTo = tempValue.replace('AFF@','');
		return '<a href="<%=searchURL.toString()%>&'+tempKey+'='+escape(assignedTo)+'">'+assignedTo+'</a>';
	</fnrender>
	<fnrender columnIndex="1">
		openIssueCount = parseInt(openIssueCount) + parseInt(row['open']);								
    	return row['open'];
	</fnrender>
	<fnrender columnIndex="2">
		resolvedIssueCount = parseInt(resolvedIssueCount) + parseInt(row['resolved']);								
		return row['resolved'];
	</fnrender>
	<fnrender columnIndex="3">
		inprogressIssueCount = parseInt(inprogressIssueCount) + parseInt(row['inprogress']);								
		return row['inprogress'];
	</fnrender>
	<fnrender columnIndex="4">
		verifiedIssueCount = parseInt(verifiedIssueCount) + parseInt(row['verified']);								
		return row['verified'];
	</fnrender>
	<fnrender columnIndex="5">
		closedIssueCount = parseInt(closedIssueCount) + parseInt(row['closed']);								
		return row['closed'];
	</fnrender>
	<fnrender columnIndex="6">
		overdueIssueCount = parseInt(overdueIssueCount) + parseInt(row['overdue']);								
		return row['overdue'];
	</fnrender>
</alepo-datatable:datatable>