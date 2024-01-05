<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />

<alepo-datatable:datatable tableIdentifier="oDunningNotificationLogs"	
	datatableColumns="
		table.dunning.notificationLogIndex,
		table.users.userId,
		table.ds.configValue,
		table.dunning.isAcknowledged,
		[d]table.dunning.timeStamp"
	searchColumns="
		table.users.userId,
		table.ds.configValue,
		[d]table.dunning.timeStamp"	 
	queryId="DUNNINGLOGS.LIST" 	
	languageKeyPrefix="DunningNotificationLogs"
	entityClass="<%= DunningNotificationLogs.class.getName()%>" 		
	hidddenColumnsIndex="0" 
	addVisible="false"
	defaultDate="1"
	dataColumnToAddDefaultDateSerach="table.dunning.timeStamp">
	<fnrender columnIndex="3">
			if(oObj.aData[3]=='0'){
				return 'No';
			}else if(oObj.aData[3]=='1'){
				return 'Yes';
			}else{
				return 'Unknown';
			} 
	</fnrender>
</alepo-datatable:datatable>