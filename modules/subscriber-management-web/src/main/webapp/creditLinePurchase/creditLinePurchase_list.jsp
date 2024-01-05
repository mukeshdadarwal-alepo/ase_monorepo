<%@ include file="../init.jsp"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="java.util.Date"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="java.text.DateFormat"%>
<jsp:directive.page import="com.alepo.product.ase.model.CreditLineStatement"/>
<alepo-core:help name="creditLineStatement-guide"/>
<%
	PortletURL resetUrl = renderResponse.createActionURL();
	resetUrl.setParameter("struts_action", "/ase/creditLineStatement");
	resetUrl.setParameter("CMD","ResetCreditLine");
	resetUrl.setParameter("ENTITY",CreditLineStatement.class.getName());
	String userIndex="" ;
	if( request.getParameter("subscriberIndex")!=null)
	 {
	    userIndex = (String) request.getParameter("subscriberIndex");
	 }
	String subscriberId="";
	subscriberId=request.getParameter("subscriberId");
	if(StringUtils.isNotEmpty(subscriberId)){
		resetUrl.setParameter("subscriberId",subscriberId);
	}
%>
<script type="text/javascript">
function ResetCreditLine(isReset)
{
	confirmDelRecords('delmultiple', '<%=resetUrl.toString()%>',oTableCreditLine,'','Are you sure you want to Reverse credit line(s)?','json');
	oTableCreditLine.fnDraw(true);
}  
function convertByteToGbMbKb(byteData)
{
		var byte_data   = byteData;
		var gbData = Math.floor(byte_data / 1073741824);
		var mbData = Math.floor((byte_data - (gbData * 1073741824)) / 1048576);
		var kbData = Math.floor((byte_data - (gbData * 1073741824) - (mbData * 1048576)) / 1024);
		
	    if(isNaN(gbData)) { gbData = 0;}
	    if(isNaN(mbData)) { mbData = 0;}
	    if(isNaN(kbData)) { kbData = 0;}
		
	    var data = gbData+':'+mbData +':'+kbData ;
	    return data+"(GB:MB:KB)";
}

function checkExpiryDate(expiry)
{
		var crFormat = new SimpleDateFormat('yyyy-MM-dd');
		let expiryDate = crFormat.format(Date.parse(expiry));
		let todayDate = crFormat.format(new Date());
	    return expiryDate > todayDate;
}
function pushfunction(searchFormId,aoData)
{
	var userIndex="<%=userIndex%>";
	if(userIndex != '')
	{
		aoData.push({ 'name':'appFilter','value':'table.users.userIndex:'+userIndex});
	}
}
function excludeReset()
{
	<%if(StringUtils.isNotEmpty(subscriberId)){%>
		$('[name=table.users.userId]').val('<%=subscriberId%>');    
		oTableCreditLine.fnDraw(true);
	<%}%>
}
jQuery(document).ready(function() {
	<%if(StringUtils.isNotEmpty(subscriberId)){%>
		$('[name=table.users.userId]').val('<%=subscriberId%>'); 
		$('[name=table.users.userId]').attr('readonly', 'readonly');	
	<%}%>	
});
</script>

<alepo-datatable:datatable tableIdentifier="oTableCreditLine"
	datatableColumns="
	           table.creditlinestatements.STATEMENTINDEX,
	          table.users.userId,
	          table.creditlinestatements.SUBSCRIBERINDEX,
			  table.creditlinestatements.TRANSACTIONID,
			  [d]table.creditlinestatements.TRANSACTIONDATE,
			  table.bankTypes.bankName,
			  table.creditlinestatements.BANKINSTANCEINDEX,
			  table.creditlinestatements.CREDITLINE,
			  table.bankInstances.BALANCE,
			  [cf]table.creditlinestatements.CHARGE,
			  table.creditlinestatements.FEERECOVERED,
			  table.creditlinestatements.PERFORMEDBY,		
			  [d]table.creditlinestatements.EXPIRYDATE,
			  table.creditlinestatements.RESET
			  "
	
searchColumns="
	 		 table.users.userId,
			  [d]table.creditlinestatements.TRANSACTIONDATE,
			"
	beforecallbackfunction="pushfunction"        
	queryId="creditLineStatement.list"
    languageKeyPrefix="creditlineStatement"
    entityClass="<%=CreditLineStatement.class.getName() %>"
	aaSorting = "[[ 4, \"desc\" ]]"
    hidddenColumnsIndex="0,6,2,11"
	addVisible="false" deleteVisible="false">	
	
	<actionHTML>
		<input class="delete-button" type="Button" value="<liferay-ui:message key='creditlineStatement_DELETE'/>"  onClick='ResetCreditLine()' style='display: none;' />
	</actionHTML>
	<fnrender columnIndex="5">
	   if(oObj.aData[5] == '' && oObj.aData[6] == '0' ) {
			return 'PCRF Credit Line';
		}
		return oObj.aData[5];
	</fnrender>
	<fnrender columnIndex="7">
	   if(oObj.aData[6] == '0' ) {
			return convertByteToGbMbKb(oObj.aData[7]);
		}
		return oObj.aData[7];
	</fnrender>
	<fnrender columnIndex="8">
		if(parseInt(oObj.aData[8])>= 0) {
			return  parseInt(oObj.aData[7]);
		}
		 if(oObj.aData[6] == '0' ) {
			return convertByteToGbMbKb(parseInt(oObj.aData[7])+parseInt(oObj.aData[8]));
		}
		return parseInt(oObj.aData[7])+parseInt(oObj.aData[8]);
	</fnrender>
	<fnrender columnIndex="10">
	  var isFeeRecovered = oObj.aData[10];
	  if(isFeeRecovered=='true' || isFeeRecovered=='1'){
	    return 'Yes';
	  }else{
	    return 'No';
	  }
	 </fnrender>
	 <fnrender columnIndex="13">
	  var isActive = oObj.aData[13];
	  if(checkExpiryDate(oObj.aData[12]) && isActive=='0'){
	    return 'Yes';
	  }else{
	    return 'No';
	  }
	 </fnrender>
   
</alepo-datatable:datatable>	
