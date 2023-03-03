<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<jsp:directive.page import="com.alepo.product.ase.service.BankTypesLocalServiceUtil"/>
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="java.util.Iterator"/>
<jsp:directive.page import="java.util.Set"/>
<jsp:directive.page import="com.alepo.se.crm.rc.utils.tools.ajax.GenericAjaxProcessor"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.BankTypes"/>
<jsp:directive.page import="javax.portlet.PortletURL"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="java.util.Map.Entry"/>
<jsp:directive.page import="java.util.Map"/>

<%
	//read values from system configurations for Time, volume and Event
	Log logger = LogFactoryUtil.getLog("banktypes.js.jsp");
	Map<String, String> bankCategoryMap = ConfUtil.getInstance().getKeyValues("[BankCategory]", "admin.conf");
	
	Map<String, String> timeObjMap = ConfUtil.getInstance().getKeyValues("[TimeBankCategory]", "admin.conf");
	Map<String, String> walletObjMap = ConfUtil.getInstance().getKeyValues("[Wallet]", "admin.conf");
	Map<String, String> volumeObjMap = ConfUtil.getInstance().getKeyValues("[DataVolume]", "admin.conf");
	Map<String, String> eventRTObjMap = ConfUtil.getInstance().getKeyValues("[RingTones]", "admin.conf");
	Map<String, String> eventSMSObjMap = ConfUtil.getInstance().getKeyValues("[SMS]", "admin.conf");
	Map<String, String> eventMMSObjMap = ConfUtil.getInstance().getKeyValues("[MMS]", "admin.conf");
	Map<String, String> eventCallerTuneObjMap = ConfUtil.getInstance().getKeyValues("[CallerTune]", "admin.conf");
	Map<String, String> eventBonusPointsObjMap = ConfUtil.getInstance().getKeyValues("[BonusPointsBankCategory]", "admin.conf");
	
	PortletURL activateDeActivateBankURL = renderResponse.createActionURL();
	activateDeActivateBankURL.setParameter("struts_action", "/ase/banktypes_action");
	activateDeActivateBankURL.setParameter("ENTITY", BankTypes.class.getName());
	activateDeActivateBankURL.setWindowState(LiferayWindowState.EXCLUSIVE);

	
	request.setAttribute("timeObjMap",timeObjMap);
	request.setAttribute("walletObjMap",walletObjMap);
	request.setAttribute("volumeObjMap",volumeObjMap);
	request.setAttribute("eventRTObjMap",eventRTObjMap);
	request.setAttribute("eventSMSObjMap",eventSMSObjMap);
	request.setAttribute("eventMMSObjMap",eventMMSObjMap);
	request.setAttribute("eventCallerTuneObjMap",eventCallerTuneObjMap);
	request.setAttribute("eventBonusPointsObjMap",eventBonusPointsObjMap);

%>


<script type="text/javascript">

	var bankTypesMap = new Map();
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
		try{
		    logger.info("getting BankTypes ....");	
			List<BankTypes> bankTypeList = BankTypesLocalServiceUtil.getBankTypeses(0,BankTypesLocalServiceUtil.getBankTypesesCount());
			for(BankTypes objBankTypes:bankTypeList)
			{
				if(objBankTypes.getIsActive() == 1){
				%>
					bankTypesMap.set('<%=objBankTypes.getBankTypeIndex()%>','<%= objBankTypes.getBankCategory()%>');
					bankTypesServiceUnitMap.set('<%=objBankTypes.getBankTypeIndex()%>','<%= objBankTypes.getServiceUnitType()%>');
				<% }
			}
		}catch(Exception e){
		    logger.info("Error occured"+e);
		}	
			 
		%>

		<%
			Set<String> bankCategoryKeySet = bankCategoryMap.keySet();
			Iterator<String> setIterator = bankCategoryKeySet.iterator();
			while(setIterator.hasNext()) 
			{
			    String key = setIterator.next();
			    String value = bankCategoryMap.get(key);
		%>
				bankCategoryMap.set('<%=key%>','<%=value %>');
		<%}%>

		<%
			Set<String> timeKeySet = timeObjMap.keySet();
			Iterator<String> setTimeIterator = timeKeySet.iterator();
			while(setTimeIterator.hasNext()) 
			{
			    String key = setTimeIterator.next();
			    String value = timeObjMap.get(key);
		%>
				timeMap.set('<%=key%>','<%=value %>');
		<%}%>
		
		<%
			Set<String> walletKeySet = walletObjMap.keySet();
			Iterator<String> setWIterator = walletKeySet.iterator();
			while(setWIterator.hasNext()) 
			{
			    String key = setWIterator.next();
			    String value = walletObjMap.get(key);
		%>
				walletMap.set('<%=key%>','<%=value %>');
		<%}%>

		<%
			Set<String> volumeKeySet = volumeObjMap.keySet();
			Iterator<String> setVIterator = volumeKeySet.iterator();
			while(setVIterator.hasNext()) 
			{
			    String key = setVIterator.next();
			    String value = volumeObjMap.get(key);
		%>
				volumeMap.set('<%=key%>','<%=value %>');
		<%}%>

		<%
			Set<String> eventRTKeySet = eventRTObjMap.keySet();
			Iterator<String> setERTIterator = eventRTKeySet.iterator();
			while(setERTIterator.hasNext()) 
			{
			    String key = setERTIterator.next();
			    String value = eventRTObjMap.get(key);
		%>
			eventRTMap.set('<%=key%>','<%=value %>');
		<%}%>
		
		<%
			Set<String> eventSMSKeySet = eventSMSObjMap.keySet();
			Iterator<String> setSMSIterator = eventSMSKeySet.iterator();
			while(setSMSIterator.hasNext()) 
			{
			    String key = setSMSIterator.next();
			    String value = eventSMSObjMap.get(key);
		%>
			eventSMSMap.set('<%=key%>','<%=value %>');
		<%}%>
		
		<%
			Set<String> eventMMSKeySet = eventMMSObjMap.keySet();
			Iterator<String> setMMSIterator = eventMMSKeySet.iterator();
			while(setMMSIterator.hasNext()) 
			{
			    String key = setMMSIterator.next();
			    String value = eventMMSObjMap.get(key);
		%>
			eventMMSMap.set('<%=key%>','<%=value%>');
		<%}%>

		<%
		Set<String> eventBPointsKeySet = eventBonusPointsObjMap.keySet();
		Iterator<String> setBPointsIterator = eventBPointsKeySet.iterator();
		while(setBPointsIterator.hasNext()) 
		{
		    String key = setBPointsIterator.next();
		    String value = eventBonusPointsObjMap.get(key);
		%>
			eventBPointsMap.set('<%=key%>','<%=value%>');
		<%}%>

		<%
			Set<String> eventCTuneKeySet = eventCallerTuneObjMap.keySet();
			Iterator<String> setCTuneIterator = eventCTuneKeySet.iterator();
			while(setCTuneIterator.hasNext()) 
			{
			    String key = setCTuneIterator.next();
			    String value = eventCallerTuneObjMap.get(key);
		%>
			eventCTuneMap.set('<%=key%>','<%=value%>');
		<%}%>
	});

	function onChangeBankTypeLbl(selectedClass){
	//set time, volume and event options Default State
		var evenOptions = "";
		var timeOptions = "";
		var volumeOptions = "";
		
		var selectedValue = "";
		
		var categoryKey = "";
		var categoryValue = "";
		var serviceUnitKey = "";
		var serviceUnitValue = "";
		var serviceUnitBalanceLable = "Balance";
		var serviceUnitUsageLabel = "Usage";
		var serviceUnitBalanceValue = "";
		var serviceUnitUsageValue = "";
		
		var newStr = "";
		
		selectedValue = $("."+selectedClass).val();
		
		categoryKey = bankTypesMap.get(selectedValue);
		serviceUnitKey = bankTypesServiceUnitMap.get(selectedValue);
		categoryValue = bankCategoryMap.get(categoryKey);
			
		$("label[for=lblBankCategory]").html(categoryValue);
		$("#bankCategory").val(categoryKey);
		
		newStr = removeSpace(categoryValue); 
				
		switch (newStr){
			case "Time":
					serviceUnitValue = timeMap.get(serviceUnitKey);
					serviceUnitBalanceLable = "Balance (DD:HH:MM)";
					serviceUnitUsageLabel  = "Usage (DD:HH:MM)";
					serviceUnitBalanceValue = "00:00:00";
					serviceUnitUsageValue = "00:00:00";
					break;
			case "Wallet":
					serviceUnitValue = walletMap.get(serviceUnitKey);
					serviceUnitBalanceLable = "Balance";
					serviceUnitUsageLabel  = "Usage";
					serviceUnitBalanceValue = 0;
					serviceUnitUsageValue = 0;
					break;
			case "DataVolume":
					serviceUnitValue = volumeMap.get(serviceUnitKey);
					serviceUnitBalanceLable = "Balance (GB:MB:KB)";
					serviceUnitUsageLabel  = "Usage (GB:MB:KB)";
					serviceUnitBalanceValue = "00:00:00";
					serviceUnitUsageValue = "00:00:00";
					break;
			case "RingTones":
					serviceUnitValue = eventRTMap.get(serviceUnitKey);
					serviceUnitBalanceLable = "Balance";
					serviceUnitUsageLabel  = "Usage";
					serviceUnitBalanceValue = 0;
					serviceUnitUsageValue = 0;
					break;
			case "SMS":
					serviceUnitValue = eventSMSMap.get(serviceUnitKey);
					serviceUnitBalanceLable = "Balance";
					serviceUnitUsageLabel  = "Usage";
					serviceUnitBalanceValue = 0;
					serviceUnitUsageValue = 0;
					break;
			case "MMS":
					serviceUnitValue = eventMMSMap.get(serviceUnitKey);
					serviceUnitBalanceLable = "Balance";
					serviceUnitUsageLabel  = "Usage";
					serviceUnitBalanceValue = 0;
					serviceUnitUsageValue = 0;
					break;
			case "CallerTune":
					serviceUnitValue = eventCTuneMap.get(serviceUnitKey);
					serviceUnitBalanceLable = "Balance";
					serviceUnitUsageLabel  = "Usage";
					serviceUnitBalanceValue = 0;
					serviceUnitUsageValue = 0;
					break;
			case "BonusPoints":
					serviceUnitValue = eventBPointsMap.get(serviceUnitKey);
					serviceUnitBalanceLable = "Balance";
					serviceUnitUsageLabel  = "Usage";
					serviceUnitBalanceValue = 0;
					serviceUnitUsageValue = 0;
					break;
			default : 
					$("label[for=lblBankServiceUnit]").html("");
					break;
		}
		$("label[for=lblBankServiceUnit]").html(serviceUnitValue);
		$("#bankServiceUnit").val(serviceUnitKey);
		$("label[for=lblBalance]").html(serviceUnitBalanceLable);
		$("label[for=lblUsage]").html(serviceUnitUsageLabel);
		$("#bankBalance").val(serviceUnitBalanceValue);
		$("#bankUsageBalance").val(serviceUnitUsageValue);
	}

	function removeSpace(str) {

		var newStr = str.replace(/\s+/g, "");
		return newStr;
	}
	
	function getCategoryValue(categoryKey) {
		var categoryValue = "";
		categoryValue = bankCategoryMap.get(categoryKey);
		return categoryValue;
	}

	function getServiceUnitTypeValue(categoryValue, serviceUnitKey) {
		var serviceUnitValue = "";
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
		return serviceUnitValue;
	}

	function categoryUnitType(categoryValue) {
		var unitType = "";
		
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
		return unitType;
	}
	
	function convertBigUnitToSmallUnit(categoryValue, value) {
		var convertedValue = 0;
		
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
		return convertedValue;
	}
	
	function convertSmallUnitToBigUnit(categoryValue, value) {
		var convertedValue = 0;
		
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
		
		convertedValue = convertSmallUnitToBigUnit(categoryValue, parseFloat(value));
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

	function checksAllRev() 
	{	
		var items = document.getElementsByName("deleteItem");
		size = items.length;
		if(size == getCheckedCounts()) 
		{
			document.getElementsByName("check")[0].checked = true;
		}
		else 
		{
			document.getElementsByName("check")[0].checked = false;
		}
		checkDeleteModifyAll();
	}

	function checksAll(obj) 
	{
		var items = document.getElementsByName("deleteItem");
		for (var i = 0; i < items.length; i++) 
		{
			items[i].checked = obj.checked;
		}
		checkDeleteModifyAll();
	}
	
	
	function getCheckedCounts() 
	{
		var items = document.getElementsByName("deleteItem");
		checkedCount = 0;
		for (i = 0; i < items.length; i++)
		{
	        if(items[i].checked)
	        {
	        	checkedCount += 1;
	        }
		}
		return checkedCount;
	}
	
	
	function checkDeleteModifyAll() 
	{
		var activaCount = 0;
		var inActivaCount = 0;
		
		var items = document.getElementsByName("deleteItem");
          		
		checkedCount = 0;
		for (i = 0; i < items.length; i++)
		{			
	        if(items[i].checked)
	        { 
	        	var src = items[i].value.split("-");
				 
	        	if(src[1] == 'No')
	        	{
	        		inActivaCount++;
			    }
	        	else if(src[1] == 'Yes')
	        	{
	        		activaCount++;
				}
	        	
	        }
		}
		 
		if(activaCount == 0 && inActivaCount == 0) 
		{
			
		      		document.getElementById("activate-button").style.display = 'none';
		  
			
		    		document.getElementById("deactivate-button").style.display = 'none';
			
		}
		else if (activaCount > 0)
		{
			
			       document.getElementById("deactivate-button").style.display = '';
			
			if( inActivaCount == 0 )
			{
				
			       document.getElementById("activate-button").style.display = 'none';
				
			}
		}
		else if(inActivaCount > 0)
		{
			
					document.getElementById("activate-button").style.display = '';
			
			if(activaCount == 0)
			{
				
			    		document.getElementById("deactivate-button").style.display = 'none';
				
			}
		}
		if(activaCount > 0 && inActivaCount > 0) 
		{
			
		      		document.getElementById("activate-button").style.display = '';
		  
			
		    		document.getElementById("deactivate-button").style.display = '';
			
		}
		return false;
	}
	
	function activateDeActivateBankTypes(command)
	{
		var bankTypeIndexArray = new Array();
		var msg='';
		$(".response").remove();
		if(command == 'activateBank'){
			bankTypeIndexArray = getDeActivatedBankList();
		}else{
			bankTypeIndexArray = getActivatedBankList();
		}
		
		
		if(bankTypeIndexArray !== false) 
		{
			if(command == 'activateBank'){
				msg ="<liferay-ui:message key='ACTIVATE_BANK_MESSAGE'/>";
			}else{
				msg ="<liferay-ui:message key='DEACTIVATE_BANK_MESSAGE'/>";
			}
			
			if(confirm(msg)) 
			{
				var boundary = $(oTableBankTypes).parent().parent();
				
				$.ajax({
					url: '<%= activateDeActivateBankURL%> ',
					type: 'POST',
					dataType: 'json',
					data: {"activateDeActiveBankTypeIndex":bankTypeIndexArray,'CMD':command},
					beforeSend: function(){
						$('.response').remove();
						actionHTML = $(boundary).find('.actions').html();
						$(boundary).find('.actions').html('<span class="processing">&nbsp;</span>');
						return true;
					},
					success:    function(data) {
						if(data.statusCode == 0)
						{
							$(boundary).before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
							oTableBankTypes.fnDraw(true);
						}
						else
						{
							$(boundary).before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');							
						}	
						$(boundary).find('.actions').html(actionHTML);
					},
					error: function(data)
					{
						$(boundary).before('<span class="response portlet-msg-error"> Unkown Error </span>');
						$(boundary).find('.actions').html(actionHTML);
					}
					
				});
			}
		}
		resetChekBox();
	}
	
	function resetChekBox()
	{
		var items = document.getElementsByName("deleteItem");
		for (i = 0; i < items.length; i++)
		{
	        if(items[i].checked)
	        {
	        	$(items[i]).attr('checked', false);
	        }
		}
		checkDeleteModifyAll();
	}
	
	function getDeActivatedBankList()
	{
		var tempArray = new Array();
		var index = 0;
		
		var items = document.getElementsByName("deleteItem");
		
		for (i = 0; i < items.length; i++)
		{
	        if(items[i].checked)
	        {
	        	var src = items[i].value.split("-");
	        	if(src[1] != 'No')
	        	{
	        		alert("Status of bank defination should be 'InActive'");
	        		return false;
	        	}
	        	tempArray[index++] = src[0];
	        }
		}
		return tempArray;
	}
	
	function createDialogData(strBankName, json)
	{
		var contentsObj = json;
		
		if(contentsObj != null || contentsObj != "")
		{
			var htmlContent = "<fieldset><legend><liferay-ui:message key='REFERENCES_DETAILS'/></legend>";
			htmlContent +="<label><b>Bank name : </b></label> " + strBankName;
			htmlContent +="<br/><br/>";
			htmlContent +="<table class='taglib-search-iterator' width='90%' border='1'>";
			for (var i = 0; i < contentsObj.length; i++)
			{
				var data = 	contentsObj[i].split(":");
				htmlContent +="<tr>";
				htmlContent +="<td style='background-color: #c2e0ff; width:40%;' nowrap=\"nowrap\">" + data[0] + "</td>";
				htmlContent +="<td >" + data[1] + "</td>";
				htmlContent +="</tr>";
			}
			htmlContent +="</table></fieldset>";
			$("#nfcontents").html(htmlContent);	
		}
	}
	
	
	function openDialog()
	{
		$(".response").remove();
		$( "#dialog" ).dialog( "open" );
	}
	
	function closeDialog(elem)
	{
		$( "#dialog" ).dialog( "close" );
	}
	
	function getActivatedBankList()
	{
		var tempArray = new Array();
		var index = 0;
		var checkedCount = 0;
		
		var items = document.getElementsByName("deleteItem");
		
		for (i = 0; i < items.length; i++)
		{
	        if(items[i].checked)
	        {
				checkedCount++;
				if(checkedCount > 1)
				{
					alert("Select only 1 bank defination to deactivate and status of bank defination should be 'Active'");
					return false;
				}
				else
				{
					var src = items[i].value.split("-");
					if(src[1] != 'Yes')
					{
						alert("Status of bank defination should be 'Active'");
						return false;
					}
					tempArray[index++] = src[0];
				}
			}
		}
		return tempArray;
	}

	function setCrLimitToken_GlCode()
	{	
		var credit = document.getElementById("creditLimitTokenId").value;
		$( ".creditLimitTokenLabel" ).val(credit);
		var glcodedata = document.getElementById("glCode").value;
		$( ".glCodeForOverageUsage" ).val(glcodedata);
					
	}
	function hideCrLimitTokenAndGlCode()
	{		
		$("#creditLimitTokenIdHidden").val('');
		$("#creditLimitTokenId").attr('disabled','disabled');
		$("#glCodeHidden").val('');
		$("#glCode").attr('disabled','disabled');
	}
	function onSuccessExecute(data) {
		oTableBankTypes.fnDraw(true);
		setDefaultValues();
	}	

	function chkIsExternalBank(objForName){
			$("#glCodeForOverageUsage").enable();
			var glValue = $("#glCodeForOverageUsage").val();
			
			if(glValue==null || glValue == ''){
				$("#glCodeForOverageUsage").val(529);
			}
			$("#creditLimitTokenId").enable();
			$('[name=creditLimitToken]').removeAttr('readonly');			
	}
	
	function onChangeBankCategory() 
	{

		var categoryKey = "";
		var categoryValue = "";
		var curOption = "";
		categoryKey = $("#bankCategory").val();
		$("#externalWallet").hide();
		categoryValue = getCategoryValue(categoryKey)
		newStr = removeSpace(categoryValue); 
		switch (newStr)
		{
			case "Time":
					
					$('.sUnitType').attr("disabled","disabled");
					$('.sUnitType').hide();
					$('.sUnitType.Time').show();
					$('.sUnitType.Time').removeAttr("disabled");
					$("#externalWallet").hide();
					break;
			case "Wallet":
					$('.sUnitType').attr("disabled","disabled");
					$('.sUnitType').hide();
					$('.sUnitType.Wallet').show();
					$('.sUnitType.Wallet').removeAttr("disabled");
					$("#externalWallet").show();
					break;
			case "DataVolume":
					$('.sUnitType').attr("disabled","disabled");
					$('.sUnitType').hide();
					$('.sUnitType.DataVolume').show();
					$('.sUnitType.DataVolume').removeAttr("disabled");
					$("#externalWallet").hide();
					break;
			case "RingTones":
					$('.sUnitType').attr("disabled","disabled");
					$('.sUnitType').hide();
					$('.sUnitType.RingTones').show();
					$('.sUnitType.RingTones').removeAttr("disabled");
					$("#externalWallet").hide();
					break;
			case "SMS":
					$('.sUnitType').attr("disabled","disabled");
					$('.sUnitType').hide();
					$('.sUnitType.SMS').show();
					$('.sUnitType.SMS').removeAttr("disabled");
					$("#externalWallet").hide();
					break;
			case "MMS":
					$('.sUnitType').attr("disabled","disabled");
					$('.sUnitType').hide();
					$('.sUnitType.MMS').show();
					$('.sUnitType.MMS').removeAttr("disabled");
					$("#externalWallet").hide();
					break;
			case "CallerTune":
					$('.sUnitType').attr("disabled","disabled");
					$('.sUnitType').hide();
					$('.sUnitType.CallerTune').show();
					$('.sUnitType.CallerTune').removeAttr("disabled");
					$("#externalWallet").hide();
					break;
			case "BonusPoints":
					$('.sUnitType').attr("disabled","disabled");
					$('.sUnitType').hide();
					$('.sUnitType.BonusPoints').show();
					$('.sUnitType.BonusPoints').removeAttr("disabled");
					$("#externalWallet").hide();
					$("#externalWallet").hide();
					break;
			default : 
					$('select#serviceUnitType').empty();
					$("#externalWallet").hide();
					break;
		}
		$('select#serviceUnitType').append(curOption);
		
	}

	function removeSpace(str) {

		var newStr = str;

		if(str != null)
			newStr = str.replace(/\s+/g, "");
		else
			newStr = "";
			
		return newStr;
	}
	
	function setDefaultValues(){
		chkIsExternalBank('creditLimitToken');
		onChangeBankCategory();
		$("[name=serviceUnitType]").val('${serviceUnitTypeIndex}')	
	}
	
</script>