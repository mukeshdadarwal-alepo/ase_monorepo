<%@page import="java.util.Map.Entry"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>
<%@page import="com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.rc.model.BankTypes"%>
<%
	//read values from system configurations for Time, volume and Event
	Map<String, String> timeObjMap = ConfUtil.getInstance().getKeyValues( "[Time]","admin.conf");
	Map<String, String> volumeObjMap = ConfUtil.getInstance().getKeyValues( "[Volume]","admin.conf");
	Map<String, String> eventObjMap = ConfUtil.getInstance().getKeyValues( "[Event]","admin.conf");
	
	List<BankTypes> objBankTypesList1=BankTypesLocalServiceUtil.getBankTypeses(0,BankTypesLocalServiceUtil.getBankTypesesCount());
 %>
 
<script type="text/javascript">

	function chkOptions(selectedClass, quotaUnitClass, banksToDeduct, banksToDeduct1)
	{
		//set time, volume and event options
		var evenOptions = "";
		var timeOptions = "";
		var volumeOptions = "";
		var eventBankOptions = "";
		var timeBankOptions = "";
		var volumeBankOptions = "";
	
	<%	for(BankTypes obBankTypes1 : objBankTypesList1) 
		{
			if(obBankTypes1.getIsActive() == 1)
			{
				if(obBankTypes1.getServiceUnitType().equals("Time") ||  obBankTypes1.getServiceUnitType().equals("Money"))
				{
	 %>
	 				timeBankOptions += "<option value='<%=obBankTypes1.getBankTypeIndex()%>'>"+"<%=obBankTypes1.getBankName()%>"+"</option>"
	<% 			}
			}
		}	%>
	
	<% 	for(BankTypes obBankTypes2 : objBankTypesList1) 
		{
			if(obBankTypes2.getIsActive() == 1)
			{
				if(obBankTypes2.getServiceUnitType().equals("Event") ||  obBankTypes2.getServiceUnitType().equals("Money"))
				{
	 %>
	 				eventBankOptions += "<option value='<%=obBankTypes2.getBankTypeIndex()%>'>"+"<%=obBankTypes2.getBankName()%>"+"</option>"
	<%			}
			}
		}	%>
	
	<% 	for(BankTypes obBankTypes3 : objBankTypesList1) 
		{
			if(obBankTypes3.getIsActive() == 1)
			{
				if(obBankTypes3.getServiceUnitType().equals("Downlink Volume") || obBankTypes3.getServiceUnitType().equals("Total Volume") || obBankTypes3.getServiceUnitType().equals("Uplink Volume") || obBankTypes3.getServiceUnitType().equals("UplinkDownlink Volume") || obBankTypes3.getServiceUnitType().equals("Money"))
				{
	 %>
	 				volumeBankOptions += "<option value='<%=obBankTypes3.getBankTypeIndex()%>'>"+"<%=obBankTypes3.getBankName()%>"+"</option>"
	<% 			}
			}
		}	%>
	
	
	<%	for(Entry e: eventObjMap.entrySet()) { %>
			evenOptions += "<option value='<%=e.getKey()%>'>"+"<%=e.getValue()%>"+"</option>" 
	<%	} %>
	
	<%	for(Entry t: timeObjMap.entrySet()) { %>
			timeOptions += "<option value='<%=t.getKey()%>'>"+"<%=t.getValue()%>"+"</option>" 
	<%	} %>
	
	<%	for(Entry v: volumeObjMap.entrySet()) { %>
			volumeOptions += "<option value='<%=v.getKey()%>'>"+"<%=v.getValue()%>"+"</option>" 
	<%	} %>
	
		//chk the selected serviceunittype value
		var value = jQuery("."+selectedClass).val();
		//create quotaunit, quotathresholdunit and ratedisplayunit variables.
		var $qUnitType = jQuery("."+quotaUnitClass);
		var $qUnitType1 = jQuery("."+quotaUnitClass+"1");
		
		var $banksToDeduct = jQuery("."+banksToDeduct);
		var $banksToDeduct1 = jQuery("."+banksToDeduct1);
		//check the serviceunittype selected and append the options for all 3 respectively
		//(quotaunit, quotathresholdunit, ratedisplayunit).
		if	(value == 'Uplink Volume' || value == 'Downlink Volume' || value == 'Total Volume' || value == 'UplinkDownlink Volume')
		{
			jQuery(".showhidecallratesedit").show();
			$qUnitType.empty(); // remove old options
			$qUnitType.html(volumeOptions);
			$qUnitType1.empty();
			$qUnitType1.html('<option value=\'3\'>KB</option>');
			$banksToDeduct.empty();
			$banksToDeduct1.empty();
			$banksToDeduct.html(volumeBankOptions);
		}
		else if(value == 'Time')
		{ 
			jQuery(".showhidecallratesedit").show();
			$qUnitType.empty(); // remove old options
			$qUnitType.html(timeOptions);
			$qUnitType1.empty();
			$qUnitType1.html('<option value=\'1\'>Minute</option><option value=\'2\'>Sec</option>');
			$banksToDeduct.empty();
			$banksToDeduct1.empty();
			$banksToDeduct.html(timeBankOptions);
		}
		else if(value == 'Event')
		{
			jQuery(".showhidecallratesedit").show();
			$qUnitType.empty(); // remove old options
			$qUnitType.html(evenOptions);
			$qUnitType1.empty();
			$qUnitType1.html('<option value=\'5\'>Event</option>');
			$banksToDeduct.empty();
			$banksToDeduct1.empty();
			$banksToDeduct.html(eventBankOptions);
		}
	}

	function removeDisabled(objremoveDisabled)
	{
		jQuery('.'+objremoveDisabled).val('').empty();
		jQuery("."+objremoveDisabled).removeAttr("readonly");
	}
	
	function makeDisabled(objDisabled)
	{
		jQuery("."+objDisabled).val('').empty();
		jQuery("."+objDisabled).attr('readonly', true);
	}
	
	function removeMandatory(objForName)
	{
		if(jQuery("."+objForName).hasClass('required'))
		{	//has class required then remove
			jQuery("."+objForName).removeClass("required");
			jQuery("[for="+objForName+"]").html(jQuery("[for="+objForName+"]").html().replace(/<font[^>]+>\*<\/font>/ig,''));	
		}
	    
	}
	
	function makeMandatory(objForName)
	{		
		if(jQuery("."+objForName).hasClass('required'))
		{	//has class required then remove
			jQuery("[for="+objForName+"]").html(jQuery("[for="+objForName+"]").html().replace(/<font[^>]+>\*<\/font>/ig,''));	
			jQuery("[for="+objForName+"]").html(jQuery("[for="+objForName+"]").html()+'<font color="red">*</font>');
			jQuery("."+objForName).removeClass("required");
			jQuery("."+objForName).addClass("required");
		}
		else
		{
			jQuery("."+objForName).addClass("required");
			jQuery("[for="+objForName+"]").html(jQuery("[for="+objForName+"]").html()+'<font color="red">*</font>');
		}		
		
	}

	function showRating(ratingmethod, bankstodeduct)
	{
		var rMethod=jQuery("."+ratingmethod).val();
		if(rMethod == 0)
		{			
			//removeMandatory(bankstodeduct);
			jQuery(".showhidelist").hide();
			jQuery(".nontimebandbasedsection").hide();
		}
		else if(rMethod == 1)
		{
			//removeMandatory(bankstodeduct);
			jQuery(".nontimebandbasedsection").hide();
			jQuery(".showhidelist").show();			
		}
		else if(rMethod == 2)
		{
			jQuery(".nontimebandbasedsection").show();
			jQuery(".showhidelist").hide();
			//makeMandatory(bankstodeduct);
		}
	}
	
	function chkRuleID(rRuleRB, rIdRB, rRule, rId)
	{	
		if(jQuery('.'+rRuleRB).is(':checked')) 
		{	
			removeMandatory(rId);
			makeMandatory(rRule);
			jQuery("."+rId).val(" ");
			jQuery("."+rId).attr("disabled","disabled");
			jQuery("."+rRule).removeAttr("disabled");
		}
		
		if(jQuery('.'+rIdRB).is(':checked')) 
		{	
			removeMandatory(rRule);
			makeMandatory(rId);
			jQuery("."+rId).removeAttr("disabled");
			jQuery("."+rRule).val(" ");
			jQuery("."+rRule).attr("disabled","disabled");
		}
	}

	function chkBalanceExpiryActionCommon(terminatesessionRB, redirectRB, restrictedaccessRB, redirectAddressType, redirectAddress, rRuleRB, rIdRB, rRule, rId)
	{
		if(jQuery('.'+terminatesessionRB).is(':checked')) 
		{	
			removeMandatory(redirectAddress);
			removeMandatory(rRule);
			removeMandatory(rId);
		    jQuery("."+rId).val(" ");
			jQuery("."+rRule).val(" ");
			jQuery("."+redirectAddress).val(" ");
			jQuery("."+redirectAddressType).val("  ");
			jQuery('.'+rRuleRB).val(' ');
			jQuery('.'+rIdRB).val(' '); 	
			jQuery("."+rId).attr("disabled","disabled");
			jQuery("."+rRule).attr("disabled","disabled");
			jQuery("."+redirectAddress).attr("disabled","disabled");
			jQuery("."+redirectAddressType).attr("disabled","disabled");
			jQuery('.'+rRuleRB).attr('disabled', 'disabled');
			jQuery('.'+rIdRB).attr('disabled', 'disabled');
		}
		
		if(jQuery('.'+redirectRB).is(':checked')) 
		{
			removeMandatory(rRule);
			removeMandatory(rId);
			makeMandatory(redirectAddress);
			jQuery('.'+rRuleRB).val('');
			jQuery('.'+rIdRB).val('');
			jQuery("."+rId).val(" ");
			jQuery("."+rRule).val(" ");	
			jQuery("."+redirectAddress).removeAttr("disabled");
			jQuery("."+redirectAddressType).removeAttr("disabled");
			jQuery('.'+rRuleRB).attr('disabled', 'disabled');
			jQuery('.'+rIdRB).attr('disabled', 'disabled');
			jQuery("."+rId).attr("disabled","disabled");
			jQuery("."+rRule).attr("disabled","disabled");
		}
		
		if(jQuery('.'+restrictedaccessRB).is(':checked')) 
		{
			removeMandatory(redirectAddress);
			jQuery("."+rRuleRB).attr("checked", true);
			//jQuery("."+rIdRB).attr("checked", false);
			jQuery("."+redirectAddress).val(" ");
			jQuery("."+redirectAddressType).val(" ");
			jQuery("."+redirectAddress).attr("disabled","disabled");
			jQuery("."+redirectAddressType).attr("disabled","disabled");
			jQuery("."+rRuleRB).removeAttr("disabled");
			jQuery("."+rRule).removeAttr("disabled");
			jQuery("."+rIdRB).removeAttr("disabled");
			chkRuleID(rRuleRB, rIdRB, rRule, rId)
		}
	}
	
	function chkchargingMonetaryBalanceCommon(ratebuttonselect, callratebuttonselected, rate, rateunit, callrate, enablePulseRating, pulseUnit)
	{		
		if($('.'+ratebuttonselect).is(':checked')) 
		{
			//makeMandatory(rate);
			$('.'+ratebuttonselect).attr('checked', true);
			jQuery("."+rate).removeAttr("disabled");
			jQuery("."+rateunit).removeAttr("disabled");
			jQuery("#"+enablePulseRating).removeAttr("disabled");
			jQuery("#"+pulseUnit).removeAttr("disabled");
			jQuery("."+callrate).attr("disabled", "disabled");
			jQuery("#zoneRateID").val("None");			
			jQuery("#zoneRateID1").val("None");			
			jQuery("."+enablePulseRating).val(0);
			jQuery("#"+enablePulseRating).attr('checked', false);
			jQuery("#"+pulseUnit).val(1);
			convertPulseUnit();			
			$("#ratespecifiedasValue").val("1");
			$('#view').hide();
		//});
		}
		
		if($('.'+callratebuttonselected).is(':checked')) 
		{			
			//removeMandatory(rate);			
			$('.'+ratebuttonselect).attr('checked', false);
			jQuery("."+rate).attr("disabled", "disabled");
			jQuery("."+rateunit).attr("disabled", "disabled");
			jQuery("."+callrate).removeAttr("disabled");
			jQuery("#"+enablePulseRating).attr("disabled", "disabled");
			jQuery("#"+pulseUnit).attr("disabled", "disabled");
			jQuery("#rate").val("");			
			jQuery("#rate1").val(""); 			
			jQuery("."+enablePulseRating).val(0);
			jQuery("#"+enablePulseRating).attr('checked', false);
			jQuery("."+pulseUnit).val(0);
			jQuery("#"+pulseUnit).val(0);
			$("#ratespecifiedasValue").val("2");
			$('#view').show();
		}
		
	}
</script>