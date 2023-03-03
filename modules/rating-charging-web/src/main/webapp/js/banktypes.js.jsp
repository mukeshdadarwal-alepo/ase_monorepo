<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.rc.utils.tools.ajax.GenericAjaxProcessor"%>
<%@page import="com.alepo.product.ase.model.BankTypes"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<%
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

<%
	Map<String, String> banksMap  = new HashMap<String, String>();
	Map<String, String> banksCategoryMap1  = new HashMap<String, String>();
	DynamicQuery Bankquery = DynamicQueryFactoryUtil.forClass(BankTypes.class);
	List<BankTypes> bankTypesList = (List) BankTypesLocalServiceUtil.dynamicQuery(Bankquery);
     for (BankTypes bankTypes : bankTypesList)
     	{
			banksMap.put(bankTypes.getBankTypeIndex()+"",bankTypes.getBankName());
			banksCategoryMap1.put(bankTypes.getBankTypeIndex()+"", bankTypes.getBankCategory()+"");
		}					                    
					                    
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
			String keyBank = "";
			String valueBank = "";
			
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
				keyBank = valueBank = "";
			    keyBank = setIterator.next();
			    valueBank = bankCategoryMap.get(keyBank);
		%>
				bankCategoryMap.set('<%=keyBank%>','<%=valueBank %>');
		<% 	} %>

		<%
			Set<String> timeKeySet = timeObjMap.keySet();
			Iterator<String> setTimeIterator = timeKeySet.iterator();
			while(setTimeIterator.hasNext()) 
			{
				keyBank = valueBank = "";
			    keyBank = setTimeIterator.next();
			    valueBank = timeObjMap.get(keyBank);
		%>
				timeMap.set('<%=keyBank%>','<%=valueBank %>');
		<% 	} %>
		
		<%
			Set<String> walletKeySet = walletObjMap.keySet();
			Iterator<String> setWIterator = walletKeySet.iterator();
			while(setWIterator.hasNext()) 
			{
				keyBank = valueBank = "";
			    keyBank = setWIterator.next();
			    valueBank = walletObjMap.get(keyBank);
		%>
				walletMap.set('<%=keyBank%>','<%=valueBank %>');
		<% 	} %>

		<%
			Set<String> volumeKeySet = volumeObjMap.keySet();
			Iterator<String> setVIterator = volumeKeySet.iterator();
			while(setVIterator.hasNext()) 
			{
				keyBank = valueBank = "";
			    keyBank = setVIterator.next();
			    valueBank = volumeObjMap.get(keyBank);
		%>
				volumeMap.set('<%=keyBank%>','<%=valueBank %>');
		<% 	} %>

		<%
			Set<String> eventRTKeySet = eventRTObjMap.keySet();
			Iterator<String> setERTIterator = eventRTKeySet.iterator();
			while(setERTIterator.hasNext()) 
			{
				keyBank = valueBank = "";
			    keyBank = setERTIterator.next();
			    valueBank = eventRTObjMap.get(keyBank);
		%>
			eventRTMap.set('<%=keyBank%>','<%=valueBank %>');
		<% 	} %>
		
		<%
			Set<String> eventSMSKeySet = eventSMSObjMap.keySet();
			Iterator<String> setSMSIterator = eventSMSKeySet.iterator();
			while(setSMSIterator.hasNext()) 
			{
				keyBank = valueBank = "";
			    keyBank = setSMSIterator.next();
			    valueBank = eventSMSObjMap.get(keyBank);
		%>
			eventSMSMap.set('<%=keyBank%>','<%=valueBank %>');
		<% 	} %>
		
		<%
			Set<String> eventMMSKeySet = eventMMSObjMap.keySet();
			Iterator<String> setMMSIterator = eventMMSKeySet.iterator();
			while(setMMSIterator.hasNext()) 
			{
				keyBank = valueBank = "";
			    keyBank = setMMSIterator.next();
			    valueBank = eventMMSObjMap.get(keyBank);
		%>
			eventMMSMap.set('<%=keyBank%>','<%=valueBank %>');
		<% 	} %>
		
		<%
			Set<String> eventCTuneKeySet = eventCallerTuneObjMap.keySet();
			Iterator<String> setCTuneIterator = eventCTuneKeySet.iterator();
			while(setCTuneIterator.hasNext()) 
			{
			    keyBank = valueBank = "";
			    keyBank = setCTuneIterator.next();
			    valueBank = eventCallerTuneObjMap.get(keyBank);
		%>
			eventCTuneMap.set('<%=keyBank%>','<%=valueBank %>');
		<% 	} %>
	
		<%
			Set<String> eventBPointsKeySet = eventBonusPointsObjMap.keySet();
			Iterator<String> setBPointsIterator = eventBPointsKeySet.iterator();
			while(setBPointsIterator.hasNext()) 
			{
			    keyBank = valueBank = "";
			    keyBank = setBPointsIterator.next();
			    valueBank = eventBonusPointsObjMap.get(keyBank);
		%>
			eventBPointsMap.set('<%=keyBank%>','<%=valueBank %>');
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
						serviceUnitValue = "";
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
	function showBanksDeducted(value){	
		var map =  new Object();
		var categoryMap =  new Object();
		<%
			Iterator<Map.Entry<String, String>>itr1 = banksMap.entrySet().iterator();
			while (itr1.hasNext())
				{
					Map.Entry<String, String> entry = itr1.next();
		%>
			map['<%=entry.getKey()%>'] = ('<%=StringEscapeUtils.escapeJavaScript(entry.getValue())%>');
		<%}%>
		<%
			Iterator<Map.Entry<String, String>>itr2 = banksCategoryMap1.entrySet().iterator();
			while (itr2.hasNext())
				{
					Map.Entry<String, String> entry1 = itr2.next();
		%>
			categoryMap['<%=entry1.getKey()%>'] = ('<%=StringEscapeUtils.escapeJavaScript(entry1.getValue())%>');
		<%}%>
		var bankDeducted = "";
		var allBankValue = [];
		if(value){
			allBankValue  = value.split(',');
			var jj = allBankValue.length;
			for(ii=0;ii<jj;ii++) {
				var banksValue = [];
				if(allBankValue[ii]){
					banksValue = allBankValue[ii].split(':');
					if(bankDeducted){
						bankDeducted = bankDeducted + "," + map[banksValue[0]] + ":" + convertCategoryValue(categoryMap[banksValue[0]], banksValue[1]);
					}else{
						bankDeducted = map[banksValue[0]] + ":" + convertCategoryValue(categoryMap[banksValue[0]], banksValue[1]);
					}
				}
			}
		}
		return bankDeducted;	
	}
	function convertCategoryValue(category, value){	
		var bankCategory = getCategoryValue(category);
		return convertSmallUnitToBigUnit(bankCategory, value) + categoryUnitType(bankCategory); 
	}
 </script>