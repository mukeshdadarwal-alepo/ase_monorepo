<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="org.apache.commons.lang.StringUtils"%><%@ include file="../init.jsp" %>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.product.ase.model.BankInstances"%>
<%@page import="com.alepo.product.ase.model.BankTypes"%>
<%@page import="com.alepo.product.ase.service.BankTypesLocalServiceUtil"%>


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
    hidddenColumnsIndex="5"
	sortedColumnIndex="0,1,2,4"
	aaSorting="[[ 3, 'asc' ]]" defaultDate="1" dataColumnToAddDefaultDateSerach="table.ublh.historydate">
	
	<searchColumnCriterias columnName="table.ublh.TRANSACTIONVALUE">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>	
		
	<searchColumnCriterias columnName="table.USERSHISTORY.USERINDEX">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	
	  
	
    <fnrender columnIndex="3"> 
      if(parseFloat(oObj.aData[3]) == "1")
	    {
	        return "Credit";
	    } 
	  else 
	    {
			return "Debit";
	    }
   </fnrender>
 	<fnrender columnIndex="4"> 
	if((oObj.aData[4] != null) || (oObj.aData[4] != "")) 
		{
			var transactionValue = 0;
			if(parseFloat(oObj.aData[4]) < 0) 
			{
				transactionValue = parseFloat(oObj.aData[4]) * (-1);
			} else 
			{				
				transactionValue = parseFloat(oObj.aData[4]);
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