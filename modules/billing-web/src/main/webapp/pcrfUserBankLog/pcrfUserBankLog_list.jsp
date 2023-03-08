<%@page import="com.liferay.portal.kernel.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="org.apache.commons.lang.StringUtils"%><%@ include file="../init.jsp" %>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.product.ase.model.BankInstances"%>
<%@page import="com.alepo.se.crm.rc.model.BankTypes"%>
<%@page import="com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil"%>


<alepo-datatable:datatable tableIdentifier="oTableBL"	
	datatableColumns="
	        table.USERS.USERID,			
	        [d]table.USERBANKLOG.CREATEDATE,
			table.USERBANKLOG.type,
	        table.USERBANKLOG.TRANSACTIONVALUE,		  
		    table.USERS.USERINDEX,
			table.USERBANKLOG.remark"		
			
	searchColumns="
	        table.USERS.USERID=subscriberId,           
			[d]table.USERBANKLOG.CREATEDATE"
		    
	queryId="PCRFUSERBANKLOG"	
	
	languageKeyPrefix="BANK_TRANS"
    addVisible="false"
	entityClass="<%=UserBankLog.class.getName() %>"	
    hidddenColumnsIndex="4"
	aaSorting="[[ 3, 'asc' ]]" defaultDate="1" dataColumnToAddDefaultDateSerach="table.USERBANKLOG.CREATEDATE">
	
	<searchColumnCriterias columnName="table.USERBANKLOG.TRANSACTIONVALUE">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>	
		
	<searchColumnCriterias columnName="table.USERS.USERINDEX">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	
	  
	
    <fnrender columnIndex="2"> 
      if(parseFloat(oObj.aData[2]) == "1")
	    {
	        return "Credit";
	    } 
	  else 
	    {
			return "Debit";
	    }
   </fnrender>
 	<fnrender columnIndex="3"> 
	if((oObj.aData[3] != null) || (oObj.aData[3] != "")) 
		{
			var transactionValue = 0;
			if(parseFloat(oObj.aData[3]) < 0) 
			{
				transactionValue = parseFloat(oObj.aData[5]) * (-1);
			} else 
			{				
				transactionValue = parseFloat(oObj.aData[3]);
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
	select[name="table.BANKCATEGORY.CONFIGVALUE"], select[name="table.BANKTYPES.BANKNAME"], select[name="table.OPERATIONSEVENT.operationsEventIndex"] {
		max-width:245px;
		min-width:223px;
		width:222px;
	}
	
	
	select {	
		width:60px;
	}
	

</style>