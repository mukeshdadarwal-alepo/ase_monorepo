<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.Set"%>

<%@page import="com.alepo.product.ase.service.BankTypesLocalServiceUtil"%>
<%@page import="com.alepo.util.tools.ajax.GenericAjaxProcessor"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.product.ase.model.BankTypes"%>

<%
	//read values from system configurations for Time volume and Event
	
	Map<String, String> bankCategoryMap = ConfUtil.getInstance().getKeyValues("[BankCategory]", "admin.conf");
	
	Map<String, String> timeObjMap = ConfUtil.getInstance().getKeyValues("[TimeBankCategory]", "admin.conf");
	Map<String, String> walletObjMap = ConfUtil.getInstance().getKeyValues("[Wallet]", "admin.conf");
	Map<String, String> volumeObjMap = ConfUtil.getInstance().getKeyValues("[DataVolume]", "admin.conf");
	Map<String, String> eventRTObjMap = ConfUtil.getInstance().getKeyValues("[RingTones]", "admin.conf");
	Map<String, String> eventSMSObjMap = ConfUtil.getInstance().getKeyValues("[SMS]", "admin.conf");
	Map<String, String> eventMMSObjMap = ConfUtil.getInstance().getKeyValues("[MMS]", "admin.conf");
	Map<String, String> eventCallerTuneObjMap = ConfUtil.getInstance().getKeyValues("[CallerTune]", "admin.conf");
	Map<String, String> eventBonusPointsObjMap = ConfUtil.getInstance().getKeyValues("[BonusPointsBankCategory]", "admin.conf");
%>

<script type="text/javascript">
	var bankTypesMap = new Map();
	var bankTypesNameMap = new Map();
	var bankTypesServiceUnitMap = new Map();
	var bankCategoryMap = new Map();
	var timeMap = new Map();
	var walletMap = new Map();
	var volumeMap = new Map();
	var eventRTMap = new Map();
	var eventSMSMap = new Map();
	var eventMMSMap = new Map();
	var eventCTuneMap = new Map();
	var eventBPointsMap = new Map();
	
	
	$(document).ready(function(){
		<%
			List<BankTypes> bankTypeList = BankTypesLocalServiceUtil.getBankTypeses(0,BankTypesLocalServiceUtil.getBankTypesesCount());
			for(BankTypes objBankTypes:bankTypeList)
			{
		%>
				bankTypesNameMap.set('<%=objBankTypes.getBankTypeIndex()%>','<%= objBankTypes.getBankName()%>');
	 			bankTypesMap.set('<%=objBankTypes.getBankTypeIndex()%>','<%= objBankTypes.getBankCategory()%>');
				bankTypesServiceUnitMap.set('<%=objBankTypes.getBankTypeIndex()%>','<%= objBankTypes.getServiceUnitType()%>');
		<% 	} %>

		<%
			Set<String> bankCategoryKeySet = bankCategoryMap.keySet();
			Iterator<String> setIterator = bankCategoryKeySet.iterator();
			while(setIterator.hasNext()) 
			{
			    String key = setIterator.next();
			    String value = bankCategoryMap.get(key);
		%>
				bankCategoryMap.set('<%=key%>','<%=value %>');
		<% 	} %>

		<%
			Set<String> timeKeySet = timeObjMap.keySet();
			Iterator<String> setTimeIterator = timeKeySet.iterator();
			while(setTimeIterator.hasNext()) 
			{
			    String key = setTimeIterator.next();
			    String value = timeObjMap.get(key);
		%>
				timeMap.set('<%=key%>','<%=value %>');
		<% 	} %>
		
		<%
			Set<String> walletKeySet = walletObjMap.keySet();
			Iterator<String> setWIterator = walletKeySet.iterator();
			while(setWIterator.hasNext()) 
			{
			    String key = setWIterator.next();
			    String value = walletObjMap.get(key);
		%>
				walletMap.set('<%=key%>','<%=value %>');
		<% 	} %>

		<%
			Set<String> volumeKeySet = volumeObjMap.keySet();
			Iterator<String> setVIterator = volumeKeySet.iterator();
			while(setVIterator.hasNext()) 
			{
			    String key = setVIterator.next();
			    String value = volumeObjMap.get(key);
		%>
				volumeMap.set('<%=key%>','<%=value %>');
		<% 	} %>

		<%
			Set<String> eventRTKeySet = eventRTObjMap.keySet();
			Iterator<String> setERTIterator = eventRTKeySet.iterator();
			while(setERTIterator.hasNext()) 
			{
			    String key = setERTIterator.next();
			    String value = eventRTObjMap.get(key);
		%>
			eventRTMap.set('<%=key%>','<%=value %>');
		<% 	} %>
		
		<%
			Set<String> eventSMSKeySet = eventSMSObjMap.keySet();
			Iterator<String> setSMSIterator = eventSMSKeySet.iterator();
			while(setSMSIterator.hasNext()) 
			{
			    String key = setSMSIterator.next();
			    String value = eventSMSObjMap.get(key);
		%>
			eventSMSMap.set('<%=key%>','<%=value %>');
		<% 	} %>
		
		<%
			Set<String> eventMMSKeySet = eventMMSObjMap.keySet();
			Iterator<String> setMMSIterator = eventMMSKeySet.iterator();
			while(setMMSIterator.hasNext()) 
			{
			    String key = setMMSIterator.next();
			    String value = eventMMSObjMap.get(key);
		%>
			eventMMSMap.set('<%=key%>','<%=value %>');
		<% 	} %>

		<%
		Set<String> eventCTuneKeySet = eventCallerTuneObjMap.keySet();
		Iterator<String> setCTuneIterator = eventCTuneKeySet.iterator();
		while(setCTuneIterator.hasNext()) 
		{
		    String key = setCTuneIterator.next();
		    String value = eventCallerTuneObjMap.get(key);
	%>
		eventCTuneMap.set('<%=key%>','<%=value %>');
	<% 	} %>

	<%
		Set<String> eventBPointsKeySet = eventBonusPointsObjMap.keySet();
		Iterator<String> setBPointsIterator = eventBPointsKeySet.iterator();
		while(setBPointsIterator.hasNext()) 
		{
		    String key = setBPointsIterator.next();
		    String value = eventBonusPointsObjMap.get(key);
	%>
		eventBPointsMap.set('<%=key%>','<%=value %>');
	<% 	} %>
	});

	
	function getBankTypeName(bankTypeIndex) {

		var bankTypeName = "";
		try {
			bankTypeName = bankTypesNameMap.get(bankTypeIndex);
		} catch(err) {
			console.log(err.message);
		}
		return bankTypeName;
	}

	
	function getCategoryKey(selectedBankType) {

		var categoryKey = "";
		try {
			categoryKey = bankTypesMap.get(selectedBankType);
		} catch(err) {
			console.log(err.message);
		}
		return categoryKey;
	}

	
	function getCategoryValue(categoryKey) {

		var categoryValue = "";
		try {
			categoryValue = bankCategoryMap.get(categoryKey);
		} catch(err) {
			console.log(err.message);
		}
		return categoryValue;
	}

	
	function removeSpace(str) {

		var newStr = "";
		try {
			var newStr = str.replace(/\s+/g, "");
		} catch(err) {
			console.log(err.message);
		}
		return newStr;
	}
	
	// In this Array : [0] - Unit and [1] - Default Value
	function getBankTypeUnitAndValue(categoryValue) {

		var unitValue = [];
		unitValue[0] = "";
		unitValue[1]  = "0";
		try {
			var newStr = removeSpace(categoryValue); 
			
			switch (newStr){
				case "Time":
						unitValue[0] = "(DD:HH:MM)";
						unitValue[1]  = "00:00:00";
						break;
				case "Wallet":
						unitValue[0] = "";
						unitValue[1]  = "0";
						break;
				case "DataVolume":
						unitValue[0] = "(GB:MB:KB)";
						unitValue[1]  = "00:00:00";
						break;
				case "RingTones":
						unitValue[0] = "";
						unitValue[1]  = "0";
						break;
				case "SMS":
						unitValue[0] = "";
						unitValue[1]  = "0";
						break;
				case "MMS":
						unitValue[0] = "";
						unitValue[1]  = "0";
						break;
				case "CallerTune":
						unitValue[0] = "";
						unitValue[1]  = "0";
						break;
				case "BonusPoints":
						unitValue[0] = "";
						unitValue[1]  = "0";
						break;
				default : 
						unitValue[0] = "";
						unitValue[1]  = "0";
						break;
			}
		} catch(err) {
			console.log(err.message);
		}
		return unitValue;
	}

	
	function getServiceUnitTypeValue(categoryValue, serviceUnitKey) {

		var serviceUnitValue = "";
		try {
			var newStr = removeSpace(categoryValue); 
			switch (newStr){
				case "Time":
						serviceUnitValue = timeMap.get(serviceUnitKey);
						break;
				case "Wallet":
						serviceUnitValue = walletMap.get(serviceUnitKey);
						break;
				case "DataVolume":
						serviceUnitValue = volumeMap.get(serviceUnitKey);
						break;
				case "RingTones":
						serviceUnitValue = eventRTMap.get(serviceUnitKey);
						break;
				case "SMS":
						serviceUnitValue = eventSMSMap.get(serviceUnitKey);
						break;
				case "MMS":
						serviceUnitValue = eventMMSMap.get(serviceUnitKey);
						break;
				case "CallerTune":
						serviceUnitValue = eventCTuneMap.get(serviceUnitKey);
						break;
				case "BonusPoints":
						serviceUnitValue = eventBPointsMap.get(serviceUnitKey);
						break;
				default : 
						break;
			}
		} catch(err) {
			console.log(err.message);
		}
		return serviceUnitValue;
	}

	
	function categoryUnitType(categoryValue) {

		var unitType = "";
		try {
			var newStr = removeSpace(categoryValue);
			switch (newStr){
				case "Time":
						unitType = "(DD:HH:MM)";
						break;
				case "Wallet":
						unitType = "";
						break;
				case "DataVolume":
						unitType = "(GB:MB:KB)";
						break;
				case "RingTones":
						unitType = "";
						break;
				case "SMS":
						unitType = "";
						break;
				case "MMS":
						unitType = "";
						break;
				case "CallerTune":
						unitType = "";
						break;
				case "BonusPoints":
						unitType = "";
						break;
				default : 
						unitType = "";
						break;
			}
		} catch(err) {
			console.log(err.message);
		}
		return unitType;
	}

	
	function convertBigUnitToSmallUnit(categoryValue, value) {

		var convertedValue = 0;
		try {
			var newStr = removeSpace(categoryValue);
			switch (newStr){
				case "Time":
						convertedValue = convertDdHhMmToSecond(value);
						break;
				case "Wallet":
						convertedValue = value;
						break;
				case "DataVolume":
						convertedValue = convertGbMbKbToByte(value);
						break;
				case "RingTones":
						convertedValue = value;
						break;
				case "SMS":
						convertedValue = value;
						break;
				case "MMS":
						convertedValue = value;
						break;
				case "CallerTune":
						convertedValue = value;
						break;
				case "BonusPoints":
						convertedValue = value;
						break;
				default : 
						convertedValue = value;
						break;
			}
		} catch(err) {
			console.log(err.message);
		}
		return convertedValue;
	}

	
	function convertSmallUnitToBigUnit(categoryValue, value) {

		var convertedValue = 0;
		try {
			var newStr = removeSpace(categoryValue);
			switch (newStr){
				case "Time":
						convertedValue = convertSecondToDdHhMm(value);
						break;
				case "Wallet":
						convertedValue = value;
						break;
				case "DataVolume":
						convertedValue = convertByteToGbMbKb(value);
						break;
				case "RingTones":
						convertedValue = value;
						break;
				case "SMS":
						convertedValue = value;
						break;
				case "MMS":
						convertedValue = value;
						break;
				case "CallerTune":
						convertedValue = value;
						break;
				case "BonusPoints":
						convertedValue = value;
						break;
				default : 
						convertedValue = value;
						break;
			}
		} catch(err) {
			console.log(err.message);
		}
		return convertedValue;
	}	

	
	function onChangeBigUnitToSmallUnit(fieldValue, hiddenField) {
		var categoryValue = $("label[for=lblBankCategory]").text();
		var convertedValue = "";

		var value = $("#"+fieldValue).val();
		
		convertedValue = convertBigUnitToSmallUnit(categoryValue, value);
		$("#"+hiddenField).val(convertedValue);
	}


	function onLoadSmallUnitToBigUnit(hiddenField, fieldValue) {
		var categoryValue = $("label[for=lblBankCategory]").text();
		var convertedValue = "";

		var value = $("#"+hiddenField).val();
		
		convertedValue = convertSmallUnitToBigUnit(categoryValue, value);
		$("#"+fieldValue).val(convertedValue);
	}


    /*
    * Data Conversion Function 
    */
	function convertSecondToDdHhMm(secondNo)
	{
		var sec_numb    = parseInt(secondNo);
	    var days    = Math.floor(sec_numb / 86400);
	    var hours   = Math.floor((sec_numb -  (days * 86400))/ 3600);
	    var minutes = Math.floor((sec_numb - (days * 86400) - (hours * 3600)) / 60);
	   
	    if (hours   < 10) {hours   = "0" + hours;}
	    if (minutes < 10) {minutes = "0" + minutes;}
	   
	    var time    = days+':'+hours+':'+minutes;
	    return time;
	}

	function convertDdHhMmToSecond(inputTime)
	{
	    var days    = 0;
	    var hours   = 0;
	    var minutes = 0;
	    var pieces = [];
		
	    pieces  = inputTime.split(':');
	    days    = parseInt(pieces[0]) * 86400;
	    hours   = parseInt(pieces[1]) * 3600;
	    minutes = parseInt(pieces[2]) * 60;
		
		if(isNaN(days)) { days = 0;}
		if(isNaN(hours)) { hours = 0;}
		if(isNaN(minutes)) { minutes = 0;}
		
	    var second    = minutes + hours + days;
	    
	    return second;
	}

	function convertByteToGbMbKb(byteData)
	{
		var byte_data   = parseInt(byteData);
		var gbData = Math.floor(byte_data / 1073741824);
		var mbData = Math.floor((byte_data - (gbData * 1073741824)) / 1048576);
		var kbData = Math.floor((byte_data - (gbData * 1073741824) - (mbData * 1048576)) / 1024);
		
	    if(isNaN(gbData)) { gbData = 0;}
	    if(isNaN(mbData)) { mbData = 0;}
	    if(isNaN(kbData)) { kbData = 0;}
		
	    var data = gbData+':'+mbData +':'+kbData ;
	    return data;
	}
	
	function convertGbMbKbToByte(inputVolume)
	{
		var gbData  = 0;
	    var mbData  = 0;
	    var kbData  = 0;
	    var pieces = [];

	    pieces = inputVolume.split(':');
	    gbData = parseInt(pieces[0]) * 1024 * 1024 * 1024;
	    mbData = parseInt(pieces[1]) * 1024 * 1024;
	    kbData = parseInt(pieces[2]) * 1024;
		
	    if(isNaN(gbData)) { gbData = 0;}
	    if(isNaN(mbData)) { mbData = 0;}
	    if(isNaN(kbData)) { kbData = 0;}
		
	    var byteData = kbData + mbData + gbData;

	    return byteData;
	}
</script>