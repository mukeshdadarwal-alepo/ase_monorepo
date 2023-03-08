<%@page import="com.liferay.portal.kernel.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@ include file="../init.jsp" %>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.product.ase.model.BankInstances"%>
<%@page import="com.alepo.se.crm.rc.model.BankTypes"%>
<%@page import="com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil"%>
<%@include file="banktypes.js.jsp" %>

<%

	Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[Misc]", "rbs.conf");
		
	String userId = "";
	
	if (request.getParameter("userId") != null && !request.getParameter("userId").equals("")){
		userId = request.getParameter("userId");
	}	

%>

<script type="text/javascript">
	function pushfunction(searchFormId,aoData)
	{
		
		var userId="<%=userId%>";
		if(userId != ''){
			aoData.push({ 'name':'appFilter','value':'table.USERS.USERID:'+userId});
			
		}
	}
	function excludeReset()
	{
		<%if(StringUtils.isNotEmpty(userId)){%>
			$('[name=table.USERS.USERID]').val('<%=userId%>');    
			oTableBL.fnDraw(true);
		<%}%>
	}
	jQuery(document).ready(function() {
		<%if(StringUtils.isNotEmpty(userId)){%>
			$('[name=table.USERS.USERID]').val('<%=userId%>'); 
			$('[name=table.USERS.USERID]').attr('readonly', 'readonly');				
		<%}%>		
	});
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
			table.USER_.SCREENNAME"
		    
	queryId="USERBANKLOG"	
	
	languageKeyPrefix="BANK_TRANS"
    addVisible="false"
	entityClass="<%=UserBankLog.class.getName() %>"	
    hidddenColumnsIndex="6,7,8"
	aaSorting="[[ 3, 'asc' ]]" 
	beforecallbackfunction="pushfunction" 
	defaultDate="1" 
	dataColumnToAddDefaultDateSerach="table.USERBANKLOG.CREATEDATE">
	
	<searchColumnCriterias columnName="table.USERBANKLOG.TRANSACTIONVALUE">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
		
	<searchColumnCriterias columnName="table.BANKTYPES.BANKNAME">
          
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
	
	<searchColumnCriterias columnName="table.USER_.SCREENNAME">
            eq=Is
	</searchColumnCriterias>
		
	<searchColumnCriterias columnName="table.USERS.USERINDEX">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	
	  
	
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