<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@page import="com.liferay.petra.string.StringPool"%>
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
%>
<script type="text/javascript">
	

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
	}
	function checkDeleteAll() 
	{
		var items = document.getElementsByName("deleteItem");
		checkedCount = 0;
		for (i = 0; i < items.length; i++)
		{
	        if(items[i].checked)
	        {
	            checkedCount += 1;
	        }
		}
       	if(checkedCount >= 1)
       	{
			$('#execute').css("display","");
			$('.execute').css("display","");
       	}
       	else
       	{
       		$('#execute').css("display","none");
       		$('.execute').css("display","none");
       	}
		return false;
	}
	function wrapFunction(){
		checkAllRev(undefined,undefined,undefined,'oTableProvisioningLogs');
		checkDeleteAll();
	}
	function checkAllRev(elementName, checkBoxName, buttonIdToHideShow,tableId) {
		if (typeof(elementName) == "undefined" || typeof(elementName) != "string"){
			elementName = "deleteItem";
			}
		if(typeof(checkBoxName) == "undefined"){
				checkBoxName = "check";
		}
		
		var items = document.getElementsByName(elementName);
		size = items.length;
		
		if(size == getCheckedCount(elementName)) 
		{
			$('[name="'+checkBoxName+'"]').prop('checked', true);
		} 
		else 
		{    
			$('[name="'+checkBoxName+'"]').prop('checked', false);
		}
		
		checkDeleteAll(elementName,buttonIdToHideShow);
	}
</script>
<alepo-datatable:datatable tableIdentifier="oTableProvisioningLogs"	
	datatableColumns="
		checkbox,
		table.ProvisioningLogs.provisioningLogIndex,
		table.ProvisioningLogs.provisioningLogIdentifier,
		table.userId,
		table.ProvisioningLogs.operationName,
		table.ProvisioningLogs.jobName,
		table.ProvisioningLogs.command,
		table.ProvisioningLogs.command,
		table.ProvisioningLogs.errorCode,
		table.ProvisioningLogs.errorMessage,
		table.ProvisioningLogs.errorMessage,
		table.ProvisioningLogs.retryCount,
		table.ProvisioningLogs.retryCount,
		[d]table.ProvisioningLogs.dateOfProvisioning,
		[d]table.ProvisioningLogs.dateOfProvisioning,
		[d]table.ProvisioningLogs.lastProvisionedDate,
		[d]table.ProvisioningLogs.lastProvisionedDate,
		table.ProvisioningLogs.errorCode,
		table.ProvisioningLogs.commandName,
		table.ProvisioningLogs.commandName,
		table.ProvisioningLogs.serviceTransactionIndex,
		table.ProvisioningLogs.serviceTransactionIndex,
		table.ProvisioningLogs.PROVISIONINGTARGETNAME,
		table.ProvisioningLogs.PROVISIONINGTARGETNAME,
		table.ProvisioningLogs.provisioningTransactionId,
		table.ProvisioningLogs.userIndex,
		table.ProvisioningLogs.userIndex"
		table.ProvisioningLogs.jobName,
		table.ProvisioningLogs.provisioningTransactionId"
	searchColumns="<%=searchColumns %>"
	searchColumns="<%=searchColumns %>"
	queryId="PROVISIONINGLOG.LIST" 	
	queryId="PROVISIONINGLOG.LIST" 	
	languageKeyPrefix="PROVISIONING"
	languageKeyPrefix="PROVISIONING"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=ProvisioningLogs.class.getName()%>"
	entityClass="<%=ProvisioningLogs.class.getName()%>"
	hidddenColumnsIndex="1,2,6,7,8,9,13,15,16"
	hidddenColumnsIndex="1,2,3,4,10,12,14,15,16"
	sortedColumnIndex="2,3,4,5,6,7,8,9,10,11,12,16" 
	sortedColumnIndex="1,2,3,4,5,6,7,8,9,10"
	addVisible="false"
	updateMvcPath="/provisioninglogs/provisioninglogs_form.jsp"
	aaSorting="[[ 1, 'desc' ]]"
	deleteVisible="false" showUpdateLink="true"
	addUpdateWithPopup="true" 
	popupWidthHeight = "650,450"
	usePostMethod="true"
	defaultDate="0"
	dataColumnToAddDefaultDateSerach="table.ProvisioningLogs.dateOfProvisioning"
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
    <fnrender columnIndex="0">
    	if(row['errorCode'] == 0){
    		return '';
    	}else{
    		return '<input type="checkbox" name="deleteItem"' + ' value="'+ row['provisioningLogIndex'] +'@'+ row['dateOfProvisioning'] +'@'+ row['userIndex'] + '" onClick="wrapFunction()" />';
    	}
    </fnrender>
    <fnrender columnIndex="3">
		if(row['errorCode'] == 0){
			return '<div style="width:250px;word-wrap:break-word"> Provisioning Successful - Subscriber :'+ row['userId']+'</div>';
		}
		return '<a href="#" onclick="return editURL(\''+row['provisioningLogIndex']+'\',\''+ row['dateOfProvisioning'] +'\',\''+ row['userIndex'] +'\')"><div style="width:320px;word-wrap:break-word"> Retry Failed Provisioning - Subscriber :'+ row['userId']+ '</div></a>';
	</fnrender>
	<fnrender columnIndex="6">
		if(row['userId']==""){
			return 'Manual Provisioning';
		}
		return 'UserId : '+row['userId'];
	</fnrender>
	<fnrender columnIndex="5">
		if(row['errorCode'] == 0){
			return '<div style="width:320px;word-wrap:break-word">'+row['command']+'</div>';
		}
		return '<a href="#" onclick="return editURL(\''+row['provisioningLogIndex']+'\',\''+ row['dateOfProvisioning'] +'\',\''+ row['userIndex'] +'\')"><div style="width:320px;word-wrap:break-word">'+row['command'] + '</div></a>';
	</fnrender>
	<fnrender columnIndex="6">
		return provisioningStatus(row['errorCode']);
	</fnrender>	
	<rowGroupingJS columnName="userId">
			return group +' ('+rows.count()+')' ;
	</rowGroupingJS>
	<actionHTML>
		<div  id="execute-button">
			<span class="actions">
				<input id="save-button" class="execute float-right" type="Button" value="<liferay-ui:message key="PROVISIONINGLOGS_EXECUTE"/>"
				onClick="javascript:confirmDelRecords('delmultiple','<%=actionURL.toString()%>',oTableProvisioningLogs,'#alepo-provisioninglog-fm','Are you sure you want to execute selected provisionig commands?','json');" style="display:none"/>
			</span>
		</div>
	</actionHTML>
</alepo-datatable:datatable>