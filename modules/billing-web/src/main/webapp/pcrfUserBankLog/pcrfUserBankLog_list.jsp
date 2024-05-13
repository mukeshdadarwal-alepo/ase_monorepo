<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.crm.subscriber.model.UserBankLog"%>


<alepo-datatable:datatable tableIdentifier="oTableBL"	
	datatableColumns="
	        table.users.userId,			
	        [d]table.USERBANKLOG.CREATEDATE,
			table.USERBANKLOG.type,
	        table.USERBANKLOG.TRANSACTIONVALUE,		  
		    table.USERS.USERINDEX,
			table.USERBANKLOG.remark"		
			
	searchColumns="
			table.users.userId,           
			[d]table.USERBANKLOG.CREATEDATE"
		    
	queryId="PCRFUSERBANKLOG"	
	
	languageKeyPrefix="BANK_TRANS"
    addVisible="false"
	entityClass="<%=UserBankLog.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"	
    hidddenColumnsIndex="4"
	aaSorting="[[ 3, 'asc' ]]" defaultDate="1" dataColumnToAddDefaultDateSearch="table.USERBANKLOG.CREATEDATE">
	
	<searchColumnCriterias columnName="table.USERBANKLOG.TRANSACTIONVALUE">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>	
		
	<searchColumnCriterias columnName="table.USERS.USERINDEX">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	
	  
	
    <fnrender columnIndex="2"> 
      if(parseFloat(row['type']) == "1")
	    {
	        return "Credit";
	    } 
	  else 
	    {
			return "Debit";
	    }
   </fnrender>
 	<fnrender columnIndex="3"> 
	if((row['TRANSACTIONVALUE'] != null) || (row['TRANSACTIONVALUE'] != "")) 
		{
			var transactionValue = 0;
			if(parseFloat(row['TRANSACTIONVALUE']) < 0) 
			{
				transactionValue = parseFloat(row['remark']) * (-1);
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
	    if (gbData   < 10) {gbData   = "0" + gbData;}
	    if (mbData   < 10) {mbData   = "0" + mbData;}
	    if (kbData < 10) {kbData = "0" + kbData;}
		
	    var data = gbData+':'+mbData +':'+kbData ;
	    return data + " (GB:MB:KB)";
	}

</script>