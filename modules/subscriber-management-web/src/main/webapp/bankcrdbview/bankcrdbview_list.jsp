

<%@ include file="../init.jsp" %>





<%@include file="banktypes.js.jsp" %>

<%
	String userId="";
    if(request.getParameter("userId")!=null){
	userId = request.getParameter("userId");}
    String userType = request.getParameter("userType");
    String userIndex = request.getParameter("userIndex");
    String bankName = request.getParameter("bankName");

long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement");

Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[Misc]", "rbs.conf");
	String opearionsList = configMap.get("HideOpearionEvents");
	List<String> listOperationsEvent = new ArrayList<String>();
if(opearionsList!=null){
	listOperationsEvent = Arrays.asList(opearionsList.split(","));
}

String fieldsetInfo = layout.getTypeSettingsProperties().getProperty("meta-keywords_en_US");
	
	String searchTransactionType = "";
	String listName = "BANK_TRANS";
	if(fieldsetInfo != null)
	{
		String[] info = fieldsetInfo.split("=", - 1);
		
		if (info.length == 2 && info[0].equalsIgnoreCase("TRANSACTIONTYPE"))
		{
			searchTransactionType = info[1].trim();
			listName="BANK_CR_DB";
		}
	}
%>
<script type="text/javascript">


	function renderURL(userId,userIndex){
		<%
		String pName = "customerview_WAR_subscribermanagement";
		PortletURL pUsersURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.RENDER_PHASE);
		pUsersURL.setWindowState(LiferayWindowState.NORMAL);
		pUsersURL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
		pUsersURL.setParameter("CMD", "view");
		String currentTime=String.valueOf(System.currentTimeMillis());
		%>
		var encodedUserIndex = base64EncodeUTF8(userIndex);
		var encodedUserId = base64EncodeUTF8(userId);
		var url = '<%=pUsersURL%>' + 
					'&userIndex=' +  encodedUserIndex + 
					'&_' + '<%=pName%>' + 
					'_recId=' + encodedUserIndex + 
					'&userId=' + encodedUserId + 
					'&refreshTime=<%=currentTime%>';
		return '<a href="' + url + '">' + userId + '</a>'
	}

	jQuery(document).ready(function() {
		$('[name="table.BANKCATEGORY.CONFIGVALUE"]').attr('style','width:245px;');
		var userId="<%=userId%>";
		if(userId!=""){
			$("[name='table.USERS.USERID']").val(userId);
		}
		<%if(searchTransactionType.equals("2")){ %>		
			$("#USERBANKLOG_TYPE").attr('disabled','disabled');		
			$("[name='table.USERBANKLOG.type']").attr('disabled','disabled');
		<%}%>
		<% if(StringUtils.isNotEmpty(bankName)) { %>
			$("input[name='table.BANKTYPES.BANKNAME']").val('<%=bankName%>');
			$("input[name='table.BANKTYPES.BANKNAME']").attr('readOnly',true);
		<% }%>	
		
		
	});
	
	function pushfunction(searchFormId,aoData)
	{
		var userId="<%=userId%>";
		var bankName = $('select[name="table.BANKTYPES.BANKNAME"]').val();
		aoData['appFilter']="table.USERS.USERID:"+ userId+",table.BANKTYPES.BANKNAME:"+bankName;
	}
</script>

     <alepo-datatable:datatable tableIdentifier="oTableBL"	
	datatableColumns="
	        table.USERS.USERID,
			table.BANKTYPES.BANKNAME,
			table.BANKCATEGORY.CONFIGVALUE@BANKCATEGORY,
	        [d]table.USERBANKLOG.CREATEDATE,
			table.USERBANKLOG.type,
	        table.USERBANKLOG.TRANSACTIONVALUE,
		    table.USER_.SCREENNAME,
		    table.USERS.USERINDEX,
			table.USERBANKLOG.remark,
			table.OPERATIONSEVENT.COMMANDNAME"
			
	searchColumns="
	        table.USERS.USERID=userId,
            table.BANKTYPES.BANKNAME,
			table.BANKCATEGORY.CONFIGVALUE,
			[d]table.USERBANKLOG.CREATEDATE,
			table.OPERATIONSEVENT.operationsEventIndex"
		    
	queryId="USERBANKLOG"	
	
	languageKeyPrefix="<%=listName%>"
    addVisible="false"
	entityClass="<%=UserBankLog.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
    hiddenColumnsIndex="6,7,8"
    beforecallbackfunction="pushfunction"
    sortedColumnIndex="3"
	aaSorting="[[ 3, 'asc' ]]" defaultDate="1" dataColumnToAddDefaultDateSearch="table.USERBANKLOG.CREATEDATE">
	
	<searchColumnCriterias columnName="table.USERBANKLOG.TRANSACTIONVALUE">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
		
	<searchColumnCriterias columnName="table.BANKTYPES.BANKNAME">
            eq=Is
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.BANKCATEGORY.CONFIGVALUE">
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.BANKTYPES.BANKNAME">
	=All,
	<%List<BankTypes> banktypeList = BankTypesLocalServiceUtil.getBankTypeses(0, BankTypesLocalServiceUtil.getBankTypesesCount());
		int count2=0;
		for (Object obj : banktypeList) 
		{
			BankTypes banktypeObj = (BankTypes) obj;
			String key=Long.toString(banktypeObj.getBankTypeIndex());
			String value=banktypeObj.getBankName();
			Integer isExternalBank=banktypeObj.getIsExternalBank();
			
		 count2++;
		 
		%>
		<% if(isExternalBank != 2){%>
		<%=value%>=<%=value%><%} %>
		<%if(count2!=banktypeList.size()) {%>,<%}%>
		<%          
		 }
		%> 
		
	</searchColumnValues>
	
	<searchColumnCriterias columnName="table.BANKCATEGORY.CONFIGVALUE">
            eq=Is
	</searchColumnCriterias>
	<searchColumnValues columnName="table.BANKCATEGORY.CONFIGVALUE">
      =All,
		<%
		   Map<String,String> bankCategoryValues=ConfUtil.getInstance().getKeyValues("[BankCategory]","admin.conf");
		   Set<String> keySet1=bankCategoryValues.keySet();
		   int count1=0;
		   for(Iterator<String> iterator=keySet1.iterator();iterator.hasNext();)
		   {
			String key=iterator.next();
			String value=bankCategoryValues.get(key);
		 count1++;
		%>
		<%=value%>=<%=value%>
		<%if(count1!=keySet1.size()) {%>,<%}%>
		<%          
		 }
		%> 
	</searchColumnValues>
	
	<searchColumnCriterias columnName="table.OPERATIONSEVENT.operationsEventIndex">
            eq=Is
	</searchColumnCriterias>
	<searchColumnValues columnName="table.OPERATIONSEVENT.operationsEventIndex">
      =All,
		<%
		List<OperationsEvent> operationEventList = OperationsEventLocalServiceUtil.getOperationsEvents(0,OperationsEventLocalServiceUtil.getOperationsEventsCount());
		Map<String, Long> operationEventMap = new TreeMap<String, Long>();
		for(OperationsEvent operationEvent:operationEventList){
			if(!(listOperationsEvent.contains(operationEvent.getCommandName()))){
					operationEventMap.put(operationEvent.getDisplayEventName()+" ["+operationEvent.getCommandName()+"]",operationEvent.getOperationsEventIndex());
			}
			
		}
		 int count11=0;
		for(String eventName:operationEventMap.keySet()){
		    count1++;
		  %>
			<%=operationEventMap.get(eventName)%>=<%=eventName%>
		<%if(count1!=keySet1.size()) {%>,<%}%>
			
	<%} %>
		  
		
	</searchColumnValues>
	
	<searchColumnCriterias columnName="table.USER_.SCREENNAME">
            eq=Is
	</searchColumnCriterias>
		
	<searchColumnCriterias columnName="table.USERS.USERINDEX">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	
	  
	<fnrender columnIndex="0"> 
		return renderURL(row['USERID'],row['USERINDEX']) ;
	</fnrender>
    <fnrender columnIndex="4"> 
      if(row['type']== "1")
	    {
	        return "Credit";
	    } 
	  else 
	    {
			return "Debit";
	    }
   </fnrender>
 	<fnrender columnIndex="5"> 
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
			var convertedValue = convertSmallUnitToBigUnit(row['CONFIGVALUE'], transactionValue);
			var unitValue = getBankTypeUnitAndValue(row['CONFIGVALUE'])[0];

			return convertedValue + " " +unitValue;
		} else 
		{
			return "0";
		}
									
  </fnrender>   
 </alepo-datatable:datatable>
