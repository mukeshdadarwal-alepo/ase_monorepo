// LUA mode condition builder

function getCondition(condition,selecteColumn,inputValue){
		 if(condition=='notEquals')return '\n \t \t (Subscription["'+selecteColumn+'"]~='+inputValue+')';
		 if(condition=='equals')return '\n \t \t (Subscription["'+selecteColumn+'"]=='+inputValue+')';
		 if(condition=='lessThan')return '\n \t \t (Subscription["'+selecteColumn+'"] < '+inputValue+')';
		 if(condition=='greaterThan')return '\n \t \t (Subscription["'+selecteColumn+'"] > '+inputValue+')';
		 if(condition=='greaterThanEquals')return '\n \t \t (Subscription["'+selecteColumn+'"]>='+inputValue+')';
		 if(condition=='lessThanEquals')return '\n \t \t (Subscription["'+selecteColumn+'"]<='+inputValue+')';;
		 if(condition=='contains')return '\n \t \t (string.find(Subscription["'+selecteColumn+'"],'+inputValue+'))';
		 if(condition=='doesNotContains')return '\n \t \t (not string.find(Subscription["'+selecteColumn+'"],'+inputValue+'))';
}

function getBalanceCondition(condition,selectedBankIndex,usageBalance,inputValue){
		 return '\n \t \t (Util.CheckBankInstance("'+usageBalance+'",BankInstance,'+selectedBankIndex+',"'+condition+'",'+inputValue+'))';
}

function getPolicyRequestCondition(requestTypeName){
	if(requestTypeName=='ANY'){
		return '\n \t \t (RequestType == Util.Any())';
	}else{
	 return '\n \t \t ( RequestType == "'+requestTypeName+'" )';
	}
}

function getRequestCondition(condition,attr, attrValue){
	if(condition=='notequals')return '\n \t \tand (RequestList["'+attr+'"]~='+attrValue+')';
	if(condition=='equals')return '\n \t \tand (RequestList["'+attr+'"]=='+attrValue+')';
	if(condition=='contains')return '\n \t \tand (string.find(RequestList["'+attr+'"],'+attrValue+'))';
	if(condition=='notcontains')return '\n \t \tand (not string.find(RequestList["'+attr+'"],'+attrValue+'))';
	if(condition=='TRIGGER')return '\n \t \tand (Util.GetEventTrigger('+attrValue.replace(/["']/g, "")+',RequestList))';
}

function getEventAVPCondition(condition,attr, attrValue){
	if(condition=='notequals')return '\n \t \tand (OCSF.MessageAttribute["'+attr+'"]~='+attrValue+')';
	if(condition=='equals')return '\n \t \tand (OCSF.MessageAttribute["'+attr+'"]=='+attrValue+')';
	if(condition=='contains')return '\n \t \tand (string.find(OCSF.MessageAttribute["'+attr+'"],'+attrValue+'))';
	if(condition=='notcontains')return '\n \t \tand (not string.find(OCSF.MessageAttribute["'+attr+'"],'+attrValue+'))';
}


function getServiceType(attrValue){
	if(attrValue == '1') return 'ServiceType == "IMS_CALL"';
	if(attrValue == '2') return 'ServiceType == "IMS_MESSAGE"';
	if(attrValue == '3') return 'ServiceType == "MMS"';
	if(attrValue == '4') return 'ServiceType == "SMS"';
	if(attrValue == '5') return 'ServiceType == "GPRS_SESSION"';
	if(attrValue == '6') return 'ServiceType == "GPRS_EVENT"';
}
function getTextServiceType(attrValue){
	return 'ServiceType == "'+attrValue+'"';
}

function getTextEventCondition(serviceType,paramType,attrValue){
	if(paramType == 'DESTCATEGORY'){
		if(attrValue == '1') return 'OCSF.CallCategory() == "OnNet"';
		if(attrValue == '2') return 'OCSF.CallCategory() == "Local"';
		if(attrValue == '3') return 'OCSF.CallCategory() == "National"';
		if(attrValue == '4') return 'OCSF.CallCategory() == "International"';
		if(attrValue == '5') return 'OCSF.CallCategory() == "TOLL_FREE"';
		if(attrValue == '6') return 'OCSF.CallCategory() == "PREMIUM_NUMBERS"';
	}else if(paramType == 'LOCATION'){
		if(attrValue == '1') return 'OCSF.CallLocation() == "Home"';
		if(attrValue == '2') return 'OCSF.CallLocation() == "Roaming"';
	}
}

function getEventCondition(serviceType,paramType,attrValue){
	
	if(serviceType == '1' || serviceType == '2'){
		if(paramType == 'CALLDIRECTION'){
			if(attrValue == '1') return 'OCSF.IMSCallDirection() == "Incoming"';
			if(attrValue == '2') return 'OCSF.IMSCallDirection() == "Outgoing"';
		}else if(paramType == 'DESTCATEGORY'){
			if(attrValue == '1') return 'OCSF.IMSCallCategory() == "OnNet"';
			if(attrValue == '2') return 'OCSF.IMSCallCategory() == "Local"';
			if(attrValue == '3') return 'OCSF.IMSCallCategory() == "National"';
			if(attrValue == '4') return 'OCSF.IMSCallCategory() == "International"';
			if(attrValue == '5') return 'OCSF.IMSCallCategory() == "TOLL_FREE"';
			if(attrValue == '6') return 'OCSF.IMSCallCategory() == "PREMIUM_NUMBERS"';
		}else if(paramType == 'LOCATION'){
			if(attrValue == '1') return 'OCSF.IMSCallLocation() == "Home"';
			if(attrValue == '2') return 'OCSF.IMSCallLocation() == "Roaming"';
		}
	}else if(serviceType == '3'){
		if(paramType == 'MESSAGETYPE'){
			if(attrValue == '1') return 'OCSF.MMSMsgType() == "Msg_Send_Req"';
			if(attrValue == '2') return 'OCSF.MMSMsgType() == "Msg_Send_Conf"';
			if(attrValue == '3') return 'OCSF.MMSMsgType() == "Msg_Notif_Ind"';
			if(attrValue == '4') return 'OCSF.MMSMsgType() == "Msg_Resp_Ind"';
			if(attrValue == '5') return 'OCSF.MMSMsgType() == "Msg_Retr_Conf"';
			if(attrValue == '6') return 'OCSF.MMSMsgType() == "Msg_Ack_Ind"';
			if(attrValue == '7') return 'OCSF.MMSMsgType() == "Msg_Deliver_Ind"';
			if(attrValue == '8') return 'OCSF.MMSMsgType() == "Msg_Read_Rec_Ind"';
			if(attrValue == '9') return 'OCSF.MMSMsgType() == "Msg_Read_Orig_Ind"';
			if(attrValue == '10') return 'OCSF.MMSMsgType() == "Msg_Fwd_Req"';
			if(attrValue == '11') return 'OCSF.MMSMsgType() == "Msg_Fwd_Conf"';
			if(attrValue == '12') return 'OCSF.MMSMsgType() == "Msg_Mbox_Store_Conf"';
			if(attrValue == '13') return 'OCSF.MMSMsgType() == "Msg_Mbox_View_Conf"';
			if(attrValue == '14') return 'OCSF.MMSMsgType() == "Msg_Mbox_Upload_Conf"';
			if(attrValue == '15') return 'OCSF.MMSMsgType() == "Msg_Mbox_Delete_Conf"';
		}else if(paramType == 'MESSAGECLASS'){
			if(attrValue == '1') return 'OCSF.MMSMsgClass() == "Personal"';
			if(attrValue == '2') return 'OCSF.MMSMsgClass() == "Advertisement"';
			if(attrValue == '3') return 'OCSF.MMSMsgClass() == "Informational"';
			if(attrValue == '4') return 'OCSF.MMSMsgClass() == "Auto"';
		}else if(paramType == 'DESTCATEGORY'){
			if(attrValue == '1') return 'OCSF.MMSCallCategory() == "OnNet"';
			if(attrValue == '2') return 'OCSF.MMSCallCategory() == "Local"';
			if(attrValue == '3') return 'OCSF.MMSCallCategory() == "National"';
			if(attrValue == '4') return 'OCSF.MMSCallCategory() == "International"';
		}else if(paramType == 'LOCATION'){
			if(attrValue == '1') return 'OCSF.MMSCallLocation() == "Home"';
			if(attrValue == '2') return 'OCSF.MMSCallLocation() == "Roaming"';
		}
	}else if(serviceType == '4'){
		if(paramType == 'MESSAGETYPE'){
			if(attrValue == '1') return 'OCSF.SMSMsgType() == "Submission"';
			if(attrValue == '2') return 'OCSF.SMSMsgType() == "Delivery_Report"';
			if(attrValue == '3') return 'OCSF.SMSMsgType() == "SM_Service_Request"';
		}else if(paramType == 'DESTCATEGORY'){
			if(attrValue == '1') return 'OCSF.SMSCallCategory() == "OnNet"';
			if(attrValue == '2') return 'OCSF.SMSCallCategory() == "Local"';
			if(attrValue == '3') return 'OCSF.SMSCallCategory() == "National"';
			if(attrValue == '4') return 'OCSF.SMSCallCategory() == "International"';
			if(attrValue == '5') return 'OCSF.SMSCallCategory() == "TOLL_FREE"';
			if(attrValue == '6') return 'OCSF.SMSCallCategory() == "PREMIUM_NUMBERS"';
		}else if(paramType == 'LOCATION'){
			if(attrValue == '1') return 'OCSF.SMSCallLocation() == "Home"';
			if(attrValue == '2') return 'OCSF.SMSCallLocation() == "Roaming"';
		}
	}else if(serviceType == '5'){
		if(paramType == 'LOCATION'){
			if(attrValue == '1') return 'OCSF.SMSCallLocation() == "Home"';
			if(attrValue == '2') return 'OCSF.SMSCallLocation() == "Roaming"';
		}
	}	
}

	function convertToBytes(bytees,type)
	{
		var value = bytees;
		var res;
		if(!isNaN(value))
		{
			if(type == "KB")
			  value = value*1024;
			else if(type == "MB")
			  value = value*[Math.pow(1024,2)];
			else if(type == "GB")
			  value = value*[Math.pow(1024,3)];
			else
			 return "error";
			 
			res = value;
			return res;
		}
		else
		{
			return "Error";
		}
	}
	function convertToSeconds(time,unit)
	{
		var value = time;
		var res;
		if(!isNaN(value))
		{
			if(unit == "HR")
				value = value * 60 * 60;
			else if(unit == "MINS")
				value = value * 60;
			else if(unit == "SEC")
				value = value;
			else
				return "error";
			res = value;
			return res;
		}
		else
		{
			return "Error";
		}
	}