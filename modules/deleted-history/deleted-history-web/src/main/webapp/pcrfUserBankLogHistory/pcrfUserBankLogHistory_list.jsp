<%@ include file="../init.jsp"%>

<script type="text/javascript">
	function convertBytesToGBMBKB(value) {
		console.log("value : ",value);
	    var bytes = parseInt(value);
	    var gigabytes = Math.floor(bytes / 1073741824);
	    var remainingBytesAfterGB = bytes - (gigabytes * 1073741824);
	    var megabytes = Math.floor(remainingBytesAfterGB / 1048576);
	    var remainingBytesAfterMB = remainingBytesAfterGB - (megabytes * 1048576);
	    var kilobytes = Math.floor(remainingBytesAfterMB / 1024);

	    if (isNaN(gigabytes)) { gigabytes = 0; }
	    if (isNaN(megabytes)) { megabytes = 0; }
	    if (isNaN(kilobytes)) { kilobytes = 0; }

	    var result = gigabytes + ':' + megabytes + ':' + kilobytes;
	    return result + " (GB:MB:KB)";
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableDataBankStatementsHistoryDetails"	
	datatableColumns="
			[d]table.UserBankLogHistory.HistoryDate,
	        table.UsersHistory.UserId,			
	        [d]table.UserBankLogHistory.CreateDate,
			table.UserBankLogHistory.Type,
	        table.UserBankLogHistory.TransactionValue,		  
		    table.UsersHistory.UserIndex,
			table.UserBankLogHistory.Remark"		
	searchColumns="
	        table.UsersHistory.UserId,	      
			[d]table.UserBankLogHistory.CreateDate"
	queryId="PCRFUSERBANKLOGHistory"	
	languageKeyPrefix="DELETEDUSERDATABANKSTATEMENT"
	addVisible="false"
	entityClass="<%=SubscriberHistory.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
    hidddenColumnsIndex="5"
	sortedColumnIndex="0,1,2,4"
	aaSorting="[[ 3, 'asc' ]]" 
	defaultDate="1" 
	dataColumnToAddDefaultDateSerach="table.UserBankLogHistory.HistoryDate">
	
	<searchColumnCriterias columnName="table.UserBankLogHistory.TransactionValue">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>	
	<searchColumnCriterias columnName="table.UsersHistory.UserIndex">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
   <fnrender columnIndex="3">
	    return parseInt(row['Type']) == 1 ? "Credit" : "Debit";
   </fnrender>
   <fnrender columnIndex="4"> 
		if (row['TransactionValue'] != null && row['TransactionValue'] !== "") 
		{
    		var transactionValue = Math.abs(parseFloat(row['TransactionValue']));
			return convertBytesToGBMBKB(transactionValue);
		} 
		else 
		{
    		return "0";
		}
	</fnrender>
</alepo-datatable:datatable>