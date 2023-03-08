<jsp:directive. include file="../init.jsp" />
<jsp:directive.page import="com.alepo.se.crm.billing.model.SystemActionHistory"/>
<alepo-core:help name="billRunLog-guide"/>
<script type="text/javascript">
	function renderAction(action)
	{
				if (action==1)
				return "Billing";
				else
				return "Proccessing";
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableBillingLogs"	
	datatableColumns="
		table.systemactionhistory.actionType,
		[d]table.systemactionhistory.actionDate,
		[d]table.systemactionhistory.startTime, 
		[d]table.systemactionhistory.endTime,
		table.systemactionhistory.status"
	searchColumns="
	    [d]table.systemactionhistory.actionDate,
	    [d]table.systemactionhistory.startTime, 
		[d]table.systemactionhistory.endTime"	
	queryId="billinglog.list" 	
	languageKeyPrefix="BILLING LOGS LIST"
	entityClass="<%=SystemActionHistory.class.getName()%>" 
	addVisible="false" 
	autoAlignDates="false"
	sortedColumnIndex="0,1,2,3,4"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">
	
	<fnrender columnIndex="0"> 
	  	return renderAction(oObj.aData[0]) ;
	</fnrender>
</alepo-datatable:datatable>