<%@ include file="../init.jsp"%>






<%
	PortletURL resetUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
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
	oTableCreditLine.draw(true);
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

function checkExpiryDate(expiry) {
    let expiryDate = new Date(expiry);
    let todayDate = new Date();
    return expiryDate > todayDate;
}
function pushfunction(searchFormId,aoData)
{
	var userIndex="<%=userIndex%>";
	if(userIndex != '')
	{
	    $("[for='table.users.userId']").parent().css("display", "none");
		aoData['appFilter']= "table.users.userIndex:<%=userIndex%>";
	}
}
function excludeReset()
{
	<%if(StringUtils.isNotEmpty(subscriberId)){%>
		$('input[name="table.users.userId"]').val('<%=subscriberId%>');
		oTableCreditLine.draw(true);
	<%}%>
}
jQuery(document).ready(function() {
	<%if(StringUtils.isNotEmpty(subscriberId)){%>
		$('input[name="table.users.userId"]').val('<%=subscriberId%>');
		$('input[name="table.users.userId"]').attr('readonly', 'readonly');
	<%}%>	
});
</script>
<style>
.portlet-body{
    overflow: scroll;
    scrollbar-width: none;
    -ms-overflow-style: none;
}
</style>
     
         <alepo-datatable:datatable tableIdentifier="oTableCreditLine"
	datatableColumns="
			  checkBox,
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
			  table.creditlinestatements.RESET"
	
	searchColumns="
	 		 table.users.userId,
	        [d]table.creditlinestatements.TRANSACTIONDATE"
	beforecallbackfunction="pushfunction"        
	queryId="creditLineStatement.list"
    languageKeyPrefix="creditlineStatement"
    usePostMethod="true"
	aaSorting="[[ 5, 'desc' ]]"
    entityClass="<%=CreditLineStatement.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
    hiddenColumnsIndex="0,1,7,3,12"
	addVisible="false" deleteVisible="false">	
	
	<actionHTML>
		<button type="button" class="delete-button" onClick='ResetCreditLine()' style='display: none;'><i class="fa-regular fa-trash-can btn-icon"></i><liferay-ui:message key='creditlineStatement_DELETE'/>
		</button>
	</actionHTML>
	<fnrender columnIndex="6">
		if(row['bankName'] == '' && row['BANKINSTANCEINDEX'] == '0' ) {
			 return 'PCRF Credit Line';
		 }
		 return row['bankName'];
	 </fnrender>
	 <fnrender columnIndex="8">
		if(row['BANKINSTANCEINDEX'] == '0' ) {
			 return convertByteToGbMbKb(row['CREDITLINE']);
		 }
		 return row['CREDITLINE'];
	 </fnrender>
	 <fnrender columnIndex="9">
		 if(parseInt(row['BALANCE'])>= 0) {
			 return  parseInt(row['CREDITLINE']);
		 }
		  if(row['BANKINSTANCEINDEX'] == '0' ) {
			 return convertByteToGbMbKb(parseInt(row['CREDITLINE'])+parseInt(row['BALANCE']));
		 }
		 return parseInt(row['CREDITLINE'])+parseInt(row['BALANCE']);
	 </fnrender>
	 <fnrender columnIndex="11">
	   var isFeeRecovered = row['FEERECOVERED'];
	   if(isFeeRecovered=='true' || isFeeRecovered=='1'){
		 return 'Yes';
	   }else{
		 return 'No';
	   }
	  </fnrender>
	  <fnrender columnIndex="14">
	   var isActive = row['RESET'];
	   if(checkExpiryDate(row['EXPIRYDATE']) && isActive=='0'){
		 return 'Yes';
	   }else{
		 return 'No';
	   }
	  </fnrender>
   
</alepo-datatable:datatable>	