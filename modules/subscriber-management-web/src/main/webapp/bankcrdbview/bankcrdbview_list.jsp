<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="org.apache.commons.lang.StringUtils"%><%@ include file="../init.jsp" %>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.product.ase.model.BankInstances"%>
<%@page import="com.alepo.product.ase.model.BankTypes"%>
<%@page import="com.alepo.product.ase.service.BankTypesLocalServiceUtil"%>
<%@include file="banktypes.js.jsp" %>

<%
	String userId="";
    if(request.getParameter("userId")!=null){
	userId = request.getParameter("userId");}
    String userType = request.getParameter("userType");
    String userIndex = request.getParameter("userIndex");
    String bankName = request.getParameter("bankName");

long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement5231");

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
		String pName = "customerview_WAR_subscribermanagement5231";
		PortletURL pUsersURL = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
		pUsersURL.setWindowState(WindowState.NORMAL);
		pUsersURL.setParameter("struts_action", "/ase/customerview_action");
		pUsersURL.setParameter("CMD", "view");
		String currentTime=String.valueOf(System.currentTimeMillis());
		%>
		var url = '<%=pUsersURL%>' + 
					'&userIndex=' +  userIndex + 
					'&_' + '<%=pName%>' + 
					'_recId=' + userIndex + 
					'&userId=' + userId + 
					'&refreshTime=<%=currentTime%>';
		return '<a href="' + url + '">' + userId + '</a>'
	}

	jQuery(document).ready(function() {
	$('[name=table.BANKCATEGORY.CONFIGVALUE]').attr('style','width:245px;');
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
		aoData.push({ 'name':'appFilter','value':'table.USERS.USERID:'+userId + ',table.BANKTYPES.BANKNAME:'+bankName});
		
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
    hidddenColumnsIndex="6,7,8"
    beforecallbackfunction="pushfunction"
	aaSorting="[[ 3, 'asc' ]]" defaultDate="1" dataColumnToAddDefaultDateSerach="table.USERBANKLOG.CREATEDATE">
	
	<searchColumnCriterias columnName="table.USERBANKLOG.TRANSACTIONVALUE">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
		
	<searchColumnCriterias columnName="table.BANKTYPES.BANKNAME">
            eq=Is
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.BANKTYPES.BANKNAME">
	=All,
	<%List<BankTypes> banktypeList = BankTypesLocalServiceUtil.getBankTypeses(0, BankTypesLocalServiceUtil.getBankTypesesCount());
		int count2=0;
		for (Object obj : banktypeList) 
		{
			BankTypes banktypeObj = (BankTypes) obj;
			String key=banktypeObj.getBankTypeIndex().toString();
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
		return renderURL(oObj.aData[0],oObj.aData[7]) ;
	</fnrender>
    <fnrender columnIndex="4"> 
      if(parseFloat(oObj.aData[4]) == "1")
	    {
	        return "Credit";
	    } 
	  else 
	    {
			return "Debit";
	    }
   </fnrender>
 	<fnrender columnIndex="5"> 
	if((oObj.aData[5] != null) || (oObj.aData[5] != "")) 
		{
			var transactionValue = 0;
			if(parseFloat(oObj.aData[5]) < 0) 
			{
				transactionValue = parseFloat(oObj.aData[5]) * (-1);
			} else 
			{				
				transactionValue = parseFloat(oObj.aData[5]);
			}
			var convertedValue = convertSmallUnitToBigUnit(oObj.aData[2], transactionValue);
			var unitValue = getBankTypeUnitAndValue(oObj.aData[2])[0];

			return convertedValue + " " +unitValue;
		} else 
		{
			return "0";
		}
									
  </fnrender>   
 </alepo-datatable:datatable>



