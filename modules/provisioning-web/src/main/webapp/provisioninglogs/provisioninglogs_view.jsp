<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.alepo.se.taglib.datatable.*"%>
<%@ include file="../init.jsp"%>
<%

	String userIndex = ParamUtil.getString(request, "userIndex");
	boolean isFromCust360 = GetterUtil.getBoolean(ParamUtil.getString(request, "isFromCust360"),false);

	PortletURL editURL = renderResponse.createRenderURL();
	editURL.setParameter("mvcPath", "/provisioninglogs/provisioninglogs_form.jsp");
	editURL.setParameter("CMD", "edit");
	editURL.setParameter("recId", "recIdValue");
	editURL.setParameter("userInd", "userIndex");
	editURL.setParameter("dateOfProvisioning", "provisionigDate");
    editURL.setParameter("ENTITY", ProvisioningLogs.class.getName());
	editURL.setWindowState(LiferayWindowState.POP_UP);
	//	
	String searchColumns = "table.userId,table.ProvisioningLogs.errorCode,table.ProvisioningLogs.operationName,[d]table.ProvisioningLogs.dateOfProvisioning,table.ProvisioningLogs.command,table.ProvisioningLogs.provisioningLogIdentifier,table.ProvisioningLogs.provisioningTargetIndex";
	if(isFromCust360){
	    searchColumns = "table.ProvisioningLogs.errorCode,table.ProvisioningLogs.operationName,[d]table.ProvisioningLogs.dateOfProvisioning,table.ProvisioningLogs.command,table.ProvisioningLogs.provisioningLogIdentifier,table.ProvisioningLogs.provisioningTargetIndex";
	}
	
	String targetOption="=All";
	List<ProvisioningTargets> provisioningTargetsList = ProvisioningTargetsLocalServiceUtil.getActiveProvisioningTargets();
	for(ProvisioningTargets provTargets : provisioningTargetsList) 
	{
	    targetOption += ","+provTargets.getProvisioningTargetIndex() +"="+provTargets.getProvisioningTargetName();
	}
	//CRMUP-1595: Failed error code are not listing all data other than 9999.
	Set<Integer> failedValuesSet = new HashSet<>();
	List<Object> IpList = ProvisioningLogsLocalServiceUtil.dynamicQuery(ProvisioningLogsLocalServiceUtil.dynamicQuery());

	for (Object obj : IpList) {
	    ProvisioningLogs ProvisioningLogsObj = (ProvisioningLogs) obj;
	    int errorCode = ProvisioningLogsObj.getErrorCode();    
	    if (errorCode != 0 && errorCode != -1) {
	        failedValuesSet.add(errorCode);
	    }
	}
	// Build the @string of failed values as comma seperated values gets split in appFilter criteria result
	StringBuilder failedValuesBuilder = new StringBuilder();
	for (Integer value : failedValuesSet) {
	    if (failedValuesBuilder.length() > 0) {
	        failedValuesBuilder.append("@");
	    }
	    failedValuesBuilder.append(value);
	}
	// Convert StringBuilder to String for failed values and for passing it to appFilter
	String failedValues = failedValuesBuilder.toString();
	
	
	String errorCodeOption = "=All,0=Passed,-1=Pending,9999=Failed";


	String title = LanguageUtil.get(themeDisplay.getLocale(), "EXECUTE_PROVISIONING");
	//
	actionURL.setParameter("ENTITY", ProvisioningLogs.class.getName());
	actionURL.setParameter("CMD", "provisioningCommandExecute");
	actionURL.setParameter("bulkrecords", "true");
	//STCUP-1390: If limit is blank then restriction will not get applied.
	String limit = " ";
	int configuredLimit  = GetterUtil.getInteger(ConfUtil.get("ProvisioningListRecordLimit"), 0);
	if(configuredLimit  >0 ){
	    limit = "table.ProvisioningLogs.dateOfProvisioning:"+configuredLimit ;
	}

	User u = UserLocalServiceUtil.getDefaultUser(PortalUtil.getDefaultCompanyId());
%>
<script type="text/javascript">
	$(document).ready(function() {
		if(document.getElementsByName("table.USERS.userId")[0] != undefined){		
			if(<%=isFromCust360%> == true)
			{
				document.getElementsByName("table.USERS.userId")[0].setAttribute('readonly', true);
			}
			else
			{
				document.getElementsByName("table.USERS.userId")[0].setAttribute('readonly', false);
			}
		}
		if(document.getElementsByName("table.ProvisioningLogs.userIndex")[0] != undefined){
			if(<%=isFromCust360%> == true)
			{
				document.getElementsByName("table.ProvisioningLogs.userIndex")[0].setAttribute('readonly', true);
			}
			else
			{
				document.getElementsByName("table.ProvisioningLogs.userIndex")[0].setAttribute('readonly', false);
			}
		}
    		$('#oTableProvisioningLogs-table').on('click', 'td.dt-control', function() {
    			var tr = $(this).closest('tr');
    			var row = oTableProvisioningLogs.row(tr);
    			if (row.child.isShown()) {
    				row.child.hide();
    				tr.removeClass('shown');
    			} else {
    				row.child(getTable(row.data())).show();
    				tr.addClass('shown');
    				loadDataTable(row.data());
    			}
    		});
    });
    function getTable(row){
    		  var str ="";
    		  str = str+"<table id='alepo-provisioningretrylog-table-"+row['provisioningLogIndex']+"' class='display' >";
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

    function loadDataTable(row) {
            jQuery('#alepo-provisioningretrylog-table-' + row['provisioningLogIndex']).DataTable({
                'processing': true,
                'serverSide': true,
                'colReorder': true,
                'pagingType': 'full_numbers',
                'dom': '<"alptabletop">r<"alptablewrapper"t>ip<"alptablebottom">',
                'autoWidth': false,
                'sTaglibTable': 'true',
                'ajax': {
                    'url': '<%=cleanResourceURL.toString()%>',
                    'type': 'POST',
                    'data': function(data,callback) {
                        data['processorType'] = 'com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor';
                        data['queryId'] = 'provisioningretrylog.list';
                        data['appFilter'] = 'table.ProvisioningRetryLogs.provisioningLogIndex:' + row['provisioningLogIndex'];
                        return data;
                    }
                },
                'drawCallback': function(settings) {
                    var api = this.api();
                },
                'columnDefs': [{
                        'targets': 0,
                        'visible': true,
                        'orderable': true
                    },
                    {
                        'targets': 1,
                        'visible': true,
                        'orderable': true
                    },
                    {
                        'targets': 2,
                        'visible': true,
                        'orderable': true
                    }
                ],
                'columns': [
    	            {
                        'data': 'dateOfProvisioning',
                        'name': '[d]table.ProvisioningRetryLogs.dateOfProvisioning',
                        'title': 'Provisioning Date',
                        'render': function (  data, type, row  ) { return toDateTimeFormat(data); }
                    },
                    {
                        'data': 'screenName',
                        'name': 'table.user_.screenName',
                        'title': 'ScreenName',
                        'render': function (  data, type, row  ) { if(data=='<%=u.getScreenName()%>'){
                            return '<liferay-ui:message key='PROVISIONINGLOGS_SCRIPT' />';
                        }
                            return data; }
                    },
                    {
                        'data': 'command',
                        'name': 'table.ProvisioningRetryLogs.command',
                        'title': 'Command',
                        'render': function (  data, type, row  ) { return '<div style="width:700px;word-wrap:break-word">'+data+'</div>'; }
                    }

                ]
            });
        }

	function editURL(recordId,dateOfProvisioning,userIndex)
	{
		var url='<%=editURL%>';
		if(recordId!=null){
			url = url.replace("recIdValue", recordId);
			url = url.replace("provisionigDate", dateOfProvisioning);
			url = url.replace("userIndex", userIndex);
		}
		modalPopup("<%=title%>",url, 600, 580);
		return false;
	}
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
	function wrapAndShrinkWord(data){
		if(data.length>100){
			var firstPart = data.substring(0, 100);
			return '<div style="max-width:300px; word-wrap: break-word;" title="'+data+'">' + firstPart + '<a href="#" onclick="expandRow(this);return false">...</a></div>';
		}else{
			return '<div style="max-width:300px; word-wrap: break-word;">' + data + '</div>';	
		}
	}
	function pushFunctionSubscriberProvisioningLogs(formId, data){
		<%if(isFromCust360){%>
			data['appFilter']= "table.ProvisioningLogs.userIndex:<%=userIndex%>";
		<%}%>
		var errorCodeSelectEl = document.querySelector('select[name="table.ProvisioningLogs.errorCode"]');
		  var selectedErrorCodeValue = errorCodeSelectEl.value;
		  var failedValues = "<%=failedValues %>";
		  if (selectedErrorCodeValue === '9999') {
		  	  data['appFilter'] = "table.ProvisioningLogs.errorCode:("+failedValues+"):in";
		  	$('select[name="table.ProvisioningLogs.errorCode"]').removeClass('search');
		  }
	}
</script>
<alepo-datatable:datatable tableIdentifier="oTableProvisioningLogs"	
	datatableColumns="
		table.ProvisioningLogs.provisioningLogIndex,
		table.ProvisioningLogs.provisioningLogIdentifier,
		table.USERS.userId,
		table.ProvisioningLogs.operationName,
		table.ProvisioningLogs.jobName,
		table.ProvisioningLogs.command,
		table.ProvisioningLogs.errorMessage,
		table.ProvisioningLogs.retryCount,
		[d]table.ProvisioningLogs.dateOfProvisioning,
		[d]table.ProvisioningLogs.lastProvisionedDate,
		table.ProvisioningLogs.errorCode,
		table.ProvisioningLogs.commandName,
		table.ProvisioningLogs.serviceTransactionIndex,
		table.PROVISIONINGTARGETS.PROVISIONINGTARGETNAME,
		table.ProvisioningLogs.provisioningTransactionId,
		table.ProvisioningLogs.userIndex,
		null"
	searchColumns="<%=searchColumns %>"
	queryId="PROVISIONINGLOG.LIST"
	languageKeyPrefix="PROVISIONING"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=ProvisioningLogs.class.getName()%>"
	hiddenColumnsIndex="0,1,5,6,7,11,12,13,15"
	sortedColumnIndex="0,1,2,3,4,5,6,7,8,9,10,14"
	addVisible="false"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	updateMvcPath="/provisioninglogs/provisioninglogs_form.jsp"
	aaSorting="[[ 0, 'desc' ]]"
	deleteVisible="false" showUpdateLink="true"
	addUpdateWithPopup="true" 
	popupWidthHeight = "650,450"
	usePostMethod="true"
	defaultDate="0"
	dataColumnToAddDefaultDateSearch="table.ProvisioningLogs.dateOfProvisioning"
	beforecallbackfunction="pushFunctionSubscriberProvisioningLogs"
	dateRangeRestriction="<%=limit%>">
	<searchColumnValues columnName="table.ProvisioningLogs.provisioningTargetIndex">
          <%=targetOption %>
	 </searchColumnValues>
	 <searchColumnCriterias columnName="table.ProvisioningLogs.provisioningTargetIndex">
            eq=Equals
    </searchColumnCriterias>
    <searchColumnValues columnName="table.ProvisioningLogs.errorCode">
		  <%=errorCodeOption %>
	 </searchColumnValues>
	 <searchColumnCriterias columnName="table.ProvisioningLogs.errorCode">
            eq=Equals
    </searchColumnCriterias>
    <fnrender columnIndex="5">
        if(row['errorCode'] == 0){
            return '<div style="width:320px;word-wrap:break-word">'+row['command']+'</div>';
        }
        return '<a href="#" onclick="return editURL(\''+row['provisioningLogIndex']+'\',\''+ row['dateOfProvisioning'] +'\',\''+ row['userIndex'] +'\')"><i class="fa-solid fa-pen pr-1"></i><div style="width:320px;word-wrap:break-word">'+row['command'] + '</div></a>';
    </fnrender>
    <fnrender columnIndex="9">
        return toDateTimeFormat(row['lastProvisionedDate']);
    </fnrender>
    <fnrender columnIndex="10">
        return provisioningStatus(row['errorCode']);
    </fnrender>
	<rowGroupingJS columnName="userId">
			return group + ' ('+rows.count()+')' ;
	</rowGroupingJS>
</alepo-datatable:datatable>