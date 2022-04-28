<jsp:directive.include file="../init.jsp" />
<alepo-datatable:datatable tableIdentifier="oTableOperationEvents"
	datatableColumns="
		table.operationsevent.OPERATIONSEVENTINDEX,
		table.operationsevent.COMMANDNAME,
		table.operationsevent.DISPLAYEVENTNAME,
		table.operationsevent.FIELDSUPDATED,
		table.operationsevent.ENTITYCLASS,
		table.operationsevent.FIELDPERMISSIONKEY,
		table.operationsevent.ROLLBACKSUPPORTED,
		table.operationsevent.OPERATIONHISTORYSUPPORTED,
		table.operationsevent.RELATIVE"
	searchColumns="
		table.operationsevent.COMMANDNAME,
		table.operationsevent.DISPLAYEVENTNAME,
		table.operationsevent.ROLLBACKSUPPORTED,
		table.operationsevent.OPERATIONHISTORYSUPPORTED"
	queryId="operationevent.list"
	languageKeyPrefix="OPERATIONEVENT"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=OperationsEvent.class.getName()%>"
	hidddenColumnsIndex="0,3,4" 
	addVisible="false" 
	addMvcPath="/imposerestriction/imposerestriction_form.jsp"
	updateMvcPath="/imposerestriction/imposerestriction_form.jsp"
	deleteVisible="false" showUpdateLink="true" addUpdateWithPopup="false">	
	
	<searchColumnCriterias columnName="table.operationsevent.ROLLBACKSUPPORTED">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.operationsevent.ROLLBACKSUPPORTED">
          =All,1=Yes,0=No
	 </searchColumnValues>
	 
	 <searchColumnCriterias columnName="table.operationsevent.OPERATIONHISTORYSUPPORTED">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.operationsevent.OPERATIONHISTORYSUPPORTED">
          =All,1=Yes,0=No
	 </searchColumnValues>
		
	<fnrender columnIndex="6">
		 if(row['ROLLBACKSUPPORTED'] == '1') {
			return 'Yes';
		} else {
			return 'No';
		}
		</fnrender>
		<fnrender columnIndex="7">
		 if(row['OPERATIONHISTORYSUPPORTED'] == '1') {
			return 'Yes';
		} else {
			return 'No';
		}
		</fnrender>
		<fnrender columnIndex="8">
		 if(row['RELATIVE'] == '1') {
			return 'The time of event';
		} else {
			return 'Start of the Day/Week/Month';
		}
		</fnrender>
</alepo-datatable:datatable>