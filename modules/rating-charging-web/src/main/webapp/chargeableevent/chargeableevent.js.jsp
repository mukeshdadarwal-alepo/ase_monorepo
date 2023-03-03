
<%!
	Map<String,String> interfaceValues = ConfUtil.getInstance().getKeyValues("[ApplicationInterface]","admin.conf");
	Map<String,String> gppServiceValue = ConfUtil.getInstance().getKeyValues("[3GPP_SystemType]","admin.conf");
	Map<String,String> textServiceValue = ConfUtil.getInstance().getKeyValues("[TEXT_SystemType]","admin.conf");
	Map<String,String> destCategoryValue = ConfUtil.getInstance().getKeyValues("[DestCategory]","admin.conf");
	Map<String,String> subscriberLocationValue = ConfUtil.getInstance().getKeyValues("[SubscriberLocation]","admin.conf");
	Map<String,String> commandValue = ConfUtil.getInstance().getKeyValues("[Command]","admin.conf");
	Map<String, String> directionValue = ConfUtil.getInstance().getKeyValues("[Direction]", "admin.conf");
	Map<String, String> mmsMessageTypeValue = ConfUtil.getInstance().getKeyValues("[MMS_MessageType]", "admin.conf");
	Map<String, String> smsMessageTypeValue = ConfUtil.getInstance().getKeyValues("[SMS_MessageType]", "admin.conf");
	Map<String, String> messageClassValue = ConfUtil.getInstance().getKeyValues("[MessageClass]", "admin.conf");
%>

<script type="text/javascript">
	var applicationInterface = new Map();
	
	<%	for(Object key : interfaceValues.keySet().toArray()) { %>
			applicationInterface.set('<%= key.toString()%>','<%= interfaceValues.get(key)%>');
	<% 	} %>
	
	var gppService = new Map();
	<%	for(Object key : gppServiceValue.keySet().toArray()) { %>
			gppService.set('<%= key.toString()%>','<%= gppServiceValue.get(key)%>');
	<% 	} %>
	
	var textService = new Map();
	<%	for(Object key : textServiceValue.keySet().toArray()) { %>
			textService.set('<%= key.toString()%>','<%= textServiceValue.get(key)%>');
	<% 	} %>
	
	var destCategory = new Map();
	<%	for(Object key : destCategoryValue.keySet().toArray()) { %>
			destCategory.set('<%= key.toString()%>','<%= destCategoryValue.get(key)%>');
	<% 	} %>
	
	var subscriberLocation = new Map();
	<%	for(Object key : subscriberLocationValue.keySet().toArray()) { %>
			subscriberLocation.set('<%= key.toString()%>','<%= subscriberLocationValue.get(key)%>');
	<% 	} %>
	var directionValue = new Map();
	<%	for(Object key : directionValue.keySet().toArray()) { %>
			directionValue.set('<%= key.toString()%>','<%= directionValue.get(key)%>');
	<% 	} %>
	var mmsMessageTypeValue = new Map();
	<%	for(Object key : mmsMessageTypeValue.keySet().toArray()) { %>
			mmsMessageTypeValue.set('<%= key.toString()%>','<%= mmsMessageTypeValue.get(key)%>');
	<% } %>
	var smsMessageTypeValue = new Map();
	<%	for(Object key : smsMessageTypeValue.keySet().toArray()) { %>
			smsMessageTypeValue.set('<%= key.toString()%>','<%= smsMessageTypeValue.get(key)%>');
	<% 	} %>
	var messageClassValue = new Map();
	<%	for(Object key : messageClassValue.keySet().toArray()) { %>
			messageClassValue.set('<%= key.toString()%>','<%= messageClassValue.get(key)%>');
	<% } %>
	
	
	var gppServiceOption='';
	<%	for (Object serviceKey : gppServiceValue.keySet().toArray()) { %>
             gppServiceOption += '<option value="<%=serviceKey%>"><%=gppServiceValue.get((String) serviceKey)%></option>';
	<%	} %>
	
	var textServiceOption='';
	<%	if(textServiceValue.get("TEXT_Services") != null) {
			String [] textServices = textServiceValue.get("TEXT_Services").split(",");
			for (Object textKey : textServices) {
		    	String index  = textKey.toString().split(":")[0];
			    String key  = textKey.toString().split(":")[1];
			    String value  = textKey.toString().split(":")[2];
	%>
	            textServiceOption += '<option  label="<%=value%>"  value="<%=index%>"><%=key%></option>';
	<%		}
		} %>
	
	var directionOption='<option value="0">--Select--</option>';
	<%	for (Object directionKey : directionValue.keySet().toArray()) { %>
			directionOption+='<option value="<%=directionKey%>"><%=directionValue.get((String) directionKey)%></option>';
	<%	} %>
	
	// Set Message Class
	var mmsClassOption='<option value="0">--Select--</option>';
	<%	for (Object msgClassKey : messageClassValue.keySet().toArray()) { %>
			mmsClassOption += '<option value="<%=msgClassKey%>"><%=messageClassValue.get((String) msgClassKey)%></option>';
	<%	} %>
	
	// Set MMS Type	
	var mmsTypeOption='<option value="0">--Select--</option>';
	<%	for (Object mmsMsgTypeKey : mmsMessageTypeValue.keySet().toArray()) { %>
			mmsTypeOption += '<option value="<%=mmsMsgTypeKey%>"><%=mmsMessageTypeValue.get((String) mmsMsgTypeKey)%></option>';
	<%	} %>
	
	// Set SMS Type	
	var sms_msgTypeOption='<option value="0">--Select--</option>';
	<%	for (Object smsMsgTypeKey : smsMessageTypeValue.keySet().toArray()) { %>
        	sms_msgTypeOption += '<option value="<%=smsMsgTypeKey%>"><%=smsMessageTypeValue.get((String) smsMsgTypeKey)%></option>';
	<%	} %>
	
	// Set Destincation Category
	var categoryOption='<option value="0">--Select--</option>';
	<%	for (Object destCategoryKey : destCategoryValue.keySet().toArray()) { %>
             categoryOption += '<option value="<%=destCategoryKey%>"><%=destCategoryValue.get((String) destCategoryKey)%></option>';
	<% 	} %>
	
	// Set Subscriber Location
	var locationOption='<option value="0">--Select--</option>';
	<%	for (Object subLocationKey : subscriberLocationValue.keySet().toArray()) { %>
			locationOption+='<option value="<%=subLocationKey%>"><%=subscriberLocationValue.get((String) subLocationKey)%></option>';
	<%	} %>
	
	
	function preSubmitActions() 
	{
		var regEx = new RegExp('\nthen.*\n.*return.*\nend.*');
		var eventFooter = '\nthen\n\treturn  ';
		var script ='';
		if($('#applicationInterfacelist').val() == 5)
		{
			if($("#service").val() != '0')
			{
				var service = getTextServiceType($("#service :selected").attr("label"));
				script = 'if (('+service+')';
				script = script.replace(regEx,'');
			}
			if($("#destCategory").val() != '0')
			{
				var destCategory = getTextEventCondition($("#service").val(),'DESTCATEGORY',$("#destCategory").val());
				script = script + '\n\tand  ('+destCategory+')';
				script = script.replace(regEx,'');
			}
			if($("#subscriberLocation").val() != '0')
			{
				var location = getTextEventCondition($("#service").val(),'LOCATION',$("#subscriberLocation").val());
				script = script + '\n\tand  ('+location+')';
				script = script.replace(regEx,'');
			}
			script = script + ')';
			eventFooter = eventFooter+ '"'+ $("#chargingEventLabel").val()+'"' +'\nend';
			$('#generatedScript').val(script + eventFooter);
		}
	}
	
	var editor ;
	var editorModifiedScript;
	var ruleLastUpdatedOnFlag = 0; 	
	
		
	function setRuleLastUpdatedOnBy()
	{
		if(ruleLastUpdatedOnFlag == 1)
		{
			$('#generatedScriptUpdated').val('1');
		}
		else
		{
			$('#generatedScriptUpdated').val('0');
		}
	}
	
	function setModifiedScriptUpdatedOn()
	{
		var mScript = editorModifiedScript.getValue();
		if(mScript != $('#modifiedScript').val())
		{
			$('#modifiedScriptUpdated').val('1');
		}
		else
		{
			$('#modifiedScriptUpdated').val('0');
		}
	}

	function clearRules()
	{
		$('#ruleConditionDescription').val(''); 
		$('#generatedScript').val('');	
		editor.setValue('');
	}
		 
	function closeDialog(elem)
	{
		$( "#dialog" ).dialog( "close" );
	}

	function reloadEditors()
	{				
		editor.refresh();		
		editorModifiedScript.refresh();
	}
	
	$('#applicationInterfacelist').change(function() 
	{
		onChangeInterface($('#applicationInterfacelist').val(),'0');
		
	});
	$('#service').change(function() 
	{
		onServiceChange($('#service').val(),$('#applicationInterfacelist').val(),'0');
	});
		
	function hideDestinationCategoryEdit(service, dc)
	{	
		var serviceValue = $("."+service).val();
		if((serviceValue == 5 || serviceValue == 6) && $('#applicationInterfacelist').val() == 4)
		{
			$("."+dc).hide();
		}
		else
		{
			$("."+dc).show();
		}
	}
	
	
</script>