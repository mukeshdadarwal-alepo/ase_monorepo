<%@page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.se.administrator.processor.ajax.GenericAjaxProcessor"%>
<%@page import="java.util.Map.Entry"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>
<%@page import="java.util.Map"%>
<%@page import="com.alepo.se.crm.rc.model.BankTypes"%>
<%@page import="com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil"%>
<%@page import="java.util.List"%>
<%
 	List<BankTypes> objBankTypesList1=BankTypesLocalServiceUtil.getBankTypeses(0,BankTypesLocalServiceUtil.getBankTypesesCount());
 %>
<script>

	function showBanks(selectedClass, banksToDeduct)
	{
		var eventBankOptions = "";
		var timeBankOptions = "";
		var volumeBankOptions = "";
		<% for(BankTypes obBankTypes1 : objBankTypesList1) 
		{
			if(obBankTypes1.getIsActive() == 1)
			{
				if(obBankTypes1.getServiceUnitType().equals("Time") ||  obBankTypes1.getServiceUnitType().equals("Money"))
				{%>
				 	timeBankOptions = timeBankOptions+"<option value='<%=obBankTypes1.getBankTypeIndex()%>'>"+"<%=obBankTypes1.getBankName()%>"+"</option>" 
			  <%} 
			}
		}%>
		
		<% for(BankTypes obBankTypes2 : objBankTypesList1) 
		{
			if(obBankTypes2.getIsActive() == 1)
			{
				if(obBankTypes2.getServiceUnitType().equals("Event") ||  obBankTypes2.getServiceUnitType().equals("Money"))
				{%>
				 	eventBankOptions = eventBankOptions+"<option value='<%=obBankTypes2.getBankTypeIndex()%>'>"+"<%=obBankTypes2.getBankName()%>"+"</option>" 
				<%} 
			}
		}%>
		
		<% for(BankTypes obBankTypes3 : objBankTypesList1) 
		{
			if(obBankTypes3.getIsActive() == 1)
			{
				if(obBankTypes3.getServiceUnitType().equals("Downlink Volume") || obBankTypes3.getServiceUnitType().equals("Total Volume") || obBankTypes3.getServiceUnitType().equals("Uplink Volume") ||  obBankTypes3.getServiceUnitType().equals("Money"))
				{%>
				 	volumeBankOptions = volumeBankOptions+"<option value='<%=obBankTypes3.getBankTypeIndex()%>'>"+"<%=obBankTypes3.getBankName()%>"+"</option>" 
			    <%} 
			}
		}%>
		//chk the selected serviceunittype value
		var value=$("."+selectedClass).val();
		var $banksToDeduct = $("."+banksToDeduct);
		//check the serviceunittype selected and append the options for all 3 respectively
		//(quotaunit, quotathresholdunit, ratedisplayunit).		
		if(value == 'Uplink Volume' || value == 'Downlink Volume' || value == 'Total Volume')
		{
			$banksToDeduct.empty();
			$banksToDeduct.html(volumeBankOptions);
		}
		else if(value == 'Time')
		{
			$banksToDeduct.empty();
			$banksToDeduct.html(timeBankOptions);
		}
		else if(value == 'Event')
		{
			$banksToDeduct.empty();
			$banksToDeduct.html(eventBankOptions);
		}
	}	
</script>