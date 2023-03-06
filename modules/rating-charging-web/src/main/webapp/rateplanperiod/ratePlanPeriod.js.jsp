<%@page import="java.util.Map.Entry"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>

<%@page import="com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil"%>

<%@page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.se.administrator.processor.ajax.GenericAjaxProcessor"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>
<%@page import="com.alepo.se.crm.rc.model.BankTypes"%>


<%
	List<BankTypes> objBankTypesList1 = BankTypesLocalServiceUtil.getBankTypeses(0, BankTypesLocalServiceUtil.getBankTypesesCount());
%>
 
<script type="text/javascript">

	function showBankOptions(selectedClass, banksToDeduct, banksToDeduct1)
	{
		var eventBankOptions = "";
		var timeBankOptions = "";
		var volumeBankOptions = "";
	
	<% 	for(BankTypes obBankTypes1 : objBankTypesList1) 
		{
			if(obBankTypes1.getIsActive() == 1)
			{
				if(obBankTypes1.getServiceUnitType().equals("Time") ||  obBankTypes1.getServiceUnitType().equals("Money"))
				{
	 %>
					timeBankOptions += "<option value='<%=obBankTypes1.getBankTypeIndex()%>'>"+"<%=obBankTypes1.getBankName()%>"+"</option>" 
	<% 			}
			}
		} %>
	
	<% 	for(BankTypes obBankTypes2 : objBankTypesList1) 
		{
			if(obBankTypes2.getIsActive() == 1)
			{
				if(obBankTypes2.getServiceUnitType().equals("Event") ||  obBankTypes2.getServiceUnitType().equals("Money"))
				{
	 %>
					eventBankOptions += "<option value='<%=obBankTypes2.getBankTypeIndex()%>'>"+"<%=obBankTypes2.getBankName()%>"+"</option>" 
	<% 			}
			}
		} %>
	
	<% 	for(BankTypes obBankTypes3 : objBankTypesList1) 
		{
			if(obBankTypes3.getIsActive() == 1)
			{
				if(obBankTypes3.getServiceUnitType().contains("Volume") ||  obBankTypes3.getServiceUnitType().equals("Money"))
				{
	 %>
					volumeBankOptions += "<option value='<%=obBankTypes3.getBankTypeIndex()%>'>"+"<%=obBankTypes3.getBankName()%>"+"</option>" 
	<%			}
			}
		} %>
	
	
		var value = selectedClass;
		
		//chk the selected serviceunittype value
		var $banksToDeduct = $("."+banksToDeduct);
		var $banksToDeduct1 = $("."+banksToDeduct1);
		
		//check the serviceunittype selected and append the options for all 3 respectively
		if	(value == 'Uplink Volume' || value == 'Downlink Volume' || value == 'Total Volume' || value == 'UplinkDownlink Volume')
		{
			$(".showhidecallrates").show();
			$banksToDeduct.empty();
			$banksToDeduct1.empty();				
			$banksToDeduct.html(volumeBankOptions);
		}
		else if(value == 'Time')
		{
			$(".showhidecallrates").hide();
			$banksToDeduct.empty();
			$banksToDeduct1.empty();
			$banksToDeduct.html(timeBankOptions);
		}
		else if(value == 'Event')
		{
			$(".showhidecallrates").show();
			$banksToDeduct.empty();
			$banksToDeduct1.empty();
			$banksToDeduct.html(eventBankOptions);
		}
	}
</script>