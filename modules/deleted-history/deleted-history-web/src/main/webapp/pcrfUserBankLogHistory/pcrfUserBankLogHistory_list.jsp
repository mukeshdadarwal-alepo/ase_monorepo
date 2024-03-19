

<%@ include file="../init.jsp" %>







<alepo-datatable:datatable tableIdentifier="oTableBL"	
	datatableColumns="
			[d]table.ublh.historydate,
	        table.USERSHISTORY.USERID,			
	        [d]table.ublh.CREATEDATE,
			table.ublh.type,
	        table.ublh.TRANSACTIONVALUE,		  
		    table.USERSHISTORY.USERINDEX,
			table.ublh.remark"		
			
	searchColumns="
	        table.USERSHISTORY.USERID=subscriberId,           
			[d]table.ublh.CREATEDATE"
		    
	queryId="PCRFUSERBANKLOGHistory"	
	languageKeyPrefix="BankCrDbHistory"
	addVisible="false"
	entityClass="<%=UserBankLog.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""	
    hidddenColumnsIndex="5"
	sortedColumnIndex="0,1,2,4"
	aaSorting="[[ 3, 'asc' ]]" 
	defaultDate="1" 
	dataColumnToAddDefaultDateSerach="table.ublh.historydate">
	
	<searchColumnCriterias columnName="table.ublh.TRANSACTIONVALUE">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>	
		
	<searchColumnCriterias columnName="table.USERSHISTORY.USERINDEX">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	
	  
	
    <fnrender columnIndex="3"> 
      if(parseFloat(row['type']) == "1")
	    {
	        return "Credit";
	    } 
	  else 
	    {
			return "Debit";
	    }
   </fnrender>
 	<fnrender columnIndex="4"> 
	if((row['TRANSACTIONVALUE'] != null) || (row['TRANSACTIONVALUE'] != "")) 
		{
			var transactionValue = 0;
			if(parseFloat(row['TRANSACTIONVALUE']) < 0) 
			{
				transactionValue = parseFloat(row['TRANSACTIONVALUE']) * (-1);
			} else 
			{				
				transactionValue = parseFloat(row['TRANSACTIONVALUE']);
			}
			var convertedValue = convertByteToGbMbKb(transactionValue);
			return convertedValue;
		} else 
		{
			return "0";
		}
									
  </fnrender>   
 </alepo-datatable:datatable>


<script type="text/javascript">


	function convertByteToGbMbKb(value)
	{
		var byte_data   = parseInt(value);
		var gbData = Math.floor(byte_data / 1073741824);
		var mbData = Math.floor((byte_data - (gbData * 1073741824)) / 1048576);
		var kbData = Math.floor((byte_data - (gbData * 1073741824) - (mbData * 1048576)) / 1024);
		
	    if(isNaN(gbData)) { gbData = 0;}
	    if(isNaN(mbData)) { mbData = 0;}
	    if(isNaN(kbData)) { kbData = 0;}
		
	    var data = gbData+':'+mbData +':'+kbData ;
	    return data + " (GB:MB:KB)";
	}

</script>

<style type="text/css">
	select[name="table.BANKCATEGORY.CONFIGVALUE"], select[name="table.BANKTYPES.BANKNAME"], 	
	select {	
		width:60px;
	}
	

</style>