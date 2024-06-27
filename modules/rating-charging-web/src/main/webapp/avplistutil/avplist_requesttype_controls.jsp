<div class="container-fluid">	
<alepo-core:div class="row px-4 pt-6">
	<alepo-core:div class="col-md-12 pb-2">
		<alepo-core:div class="row" dependson="requestListSelect">
				<select id="requestListSelect" style="width: 100%;">
					<option value="equals">Equals</option>
					<option value="notequals">Not Equals</option>
					<option value="contains">Contains</option>
					<option value="notcontains">Not Contains</option>
				</select>

		</alepo-core:div>
		<alepo-core:div class="row" id="treecontent" dependson="requestListSelectValue">
				<input type="text" size="35" id="requestListSelectValue" style="width: 100%">
		</alepo-core:div>
	</alepo-core:div>
		
	<alepo-core:div class="col-md-12" dependson="addToList">
			<alepo-core:div class="row float-right">
				<button type="button" id="addToList" class="btn btn-outline-secondary" onclick="addtext();"><i class="fa-solid fa-plus btn-outline-icon"></i><liferay-ui:message key='ADD_TO_LIST'/></button>
			</alepo-core:div>
	</alepo-core:div>
	
</alepo-core:div>

</div>

<script>
function addtext(){

	var parentFormName = document.getElementById('formName').value;

		if(parentFormName=='requestType'){
			if($('#requestName').val()==""){
				alert("Please specify the Request Type Name !!");
				return false;
			}
		}else if(parentFormName=='chargeableEventForm'){
			if($('#chargingEventLabel').val()==""){
				alert("Please specify the Charging Event Label !!");
				$('#chargingEventLabel').focus();
				return false;
			}
			if($("#service").val() == '0'){
				alert("Please select Service Type !!");
				return false;
			}
		}
		if(parentFormName !='chargeableEventForm'){
			if(!($('#requestListSelect').is(':disabled'))) {
				if($(".nodeselected").html()==null){
					alert("Please select attribute !!");
					return false;
				}
			}
		}
		
	
	var fieldValList = $('#applicationInterfacelist').val();
	if($('#formName').val()!=null && $('#formName').val()=='requestType' && fieldValList=="2" ){
		var script = 'if(RequestList["Command"] == "ChangeActiveSessionPolicy" ) then\n \tRequestType = "'+$('#requestName').val()+'"\nreturn RequestType\nend';
		$('#generatedScript').val(script);
		$("#attributeListField").val(script);
		return true;
	}
	var parent = $(".nodeselected").parents("li");	
	var attrtype = $(".attributenode:first",parent).attr("attrtype");
	
	
	var attributeString ="";
	while(parent.html()!=null){					
		var attrNode = $(".attributenode:first",parent);
		var appendNode = $(".duplicatenode",attrNode.next());
		var appendStr = "";			
		if(appendNode.attr("append")=="1")appendStr="#";
		if(attributeString=="")attributeString=$.trim(attrNode.html())+appendStr+attributeString;
		else attributeString=$.trim(attrNode.html())+appendStr+"."+attributeString;
		parent = parent.parents("li");			
	}
	
	// populate array from textarea...
	//vendor id	
	
	var attrValue =$("#requestListSelectValue").val();
	
	var attrSign =$("#requestListSelect").val();
	
	if(attrValue==""){
		if(parentFormName !='chargeableEventForm'){
			if(!($('#requestListSelect').is(':disabled'))) {
				alert("Please select value of attribute!!!");	
			return false;
			}
		}
		
	}else{
		 if(attrtype=="OctetString"){
			 attrValue = "\""+attrValue+"\"";
		 }		
	}
	
	
	var vendorId = $("#avpvendor").val();
	var condition='';	
	// parse string...
	var attributeStringCompare = attributeString.replace(/#/g, "#(.*?)");
	
	var attributeNormalStringCompare = attributeString.replace(/#/g, "");	
	var attrArray =[];
	var attrTextVal = $("#attributeListField").val().split("\n");
	var j = 0;
	for (var i = 0; i < attrTextVal.length; i++){ 
		var testRE = attrTextVal[i].match(/\[(.*?)\]\[\"(.*?)\"\]/);
		if(testRE!=null){
			if(testRE[1]==vendorId){
				var re = new RegExp("^"+attributeStringCompare+"$","");
				if(testRE[2].match(re)){					
					attrArray[j++]={"vendor":testRE[1],"attribute":testRE[2]};						
				}	
				re = new RegExp("^"+attributeNormalStringCompare+"$","");
				if(testRE[2].match(re)){					
					attrArray[j++]={"vendor":testRE[1],"attribute":testRE[2]};						
				}
			}
		}			
	} 
	var replacedAttributeString = "";
	//matched object got here... now extract index of formated string
	if(attributeString.match(/#/g) == null && attrArray.length>0){
		var allscript = $("#attributeListField").val().replace(new RegExp('#[-]?[0-9]+','g'),'');
		var test = new RegExp(attributeString,"g");
		var count = allscript.match(test,'g').length + 1;
		attributeString = attributeString.replace('.','#'+count+'.');
		if(!confirm("Duplicate Attribute Entry, Do you want to continue?")){
			return false;
		}
		replacedAttributeString = attributeString;
		
	}else{
		//spit formatted with .
		var spitArrayAttr = attributeString.split("\.");
		for(var i=0;i<spitArrayAttr.length;i++){
			if(replacedAttributeString!="")replacedAttributeString+=".";
			if(spitArrayAttr[i].match(/#/g) == null){					
				replacedAttributeString+=spitArrayAttr[i];
			}else{
				var  attrVal = 0;
				for(var j =0;j<attrArray.length;j++){
					var innerAttr = attrArray[j].attribute;
					var spitInnerArrayAttr = innerAttr.split("\.");
					var testRE = spitInnerArrayAttr[i].match(/\#([\d]+)/);
					if(testRE != null){
						if(attrVal <= parseInt(testRE[1]))attrVal =parseInt(testRE[1]) + 1;
					}else{
						attrVal = 1;
					}
				}
				if(attrVal >0)
					replacedAttributeString+=spitArrayAttr[i].replace(/#/g, "#"+(attrVal));		
				else
					replacedAttributeString+=spitArrayAttr[i].replace(/#/g, "");	
			}
		}
	}
	
	var finalString="";
	var eventFooter = '\nthen\n\treturn  ';
	var script =$('#generatedScript').val();
	if(parentFormName=='requestType'){
		finalString = "["+vendorId+"][\""+replacedAttributeString+"\"] "+attrSign+" "+attrValue;
		condition = $("#requestListSelect").val();
		var footer = '\nthen\n \t \tRequestType = "'+$('#requestName').val()+'"\nreturn RequestType\nend' 
		var regEx = new RegExp('\nthen.*\n.*RequestType.*\nreturn.*RequestType.*\nend.*');
		if($("#attributeListField").val()==""){	
			$("#attributeListField").val(finalString);
			//special case for Event-Trigger 
			if(replacedAttributeString =='Event-Trigger'){
				condition = 'TRIGGER';
				}
			if($('#applicationInterfacelist').val()==1){
				if($('#commandlist').val()==1){
					script = 'if (RequestList["Auth-Application-Id"] == 16777238) and (RequestList["Command-Code"] == 272) and (RequestList["CC-Request-Type"] == 1)'+ getRequestCondition(condition,replacedAttributeString,attrValue);
					script = script.replace(regEx,'');
				}
				if($('#commandlist').val()==2){
					script = 'if (RequestList["Auth-Application-Id"] == 16777238) and (RequestList["Command-Code"] == 272) and (RequestList["CC-Request-Type"] == 2)'+ getRequestCondition(condition,replacedAttributeString,attrValue);
					script = script.replace(regEx,'');
				}
				if($('#commandlist').val()==3){
					script = 'if (RequestList["Auth-Application-Id"] == 16777238) and (RequestList["Command-Code"] == 272) and (RequestList["CC-Request-Type"] == 3)'+ getRequestCondition(condition,replacedAttributeString,attrValue);
					script = script.replace(regEx,'');
				}
			}else if($('#applicationInterfacelist').val()==2){
				script = 'if(RequestList["Command"] == "ChangeActiveSessionPolicy" ) then\n \tRequestType = "'+$('#requestName').val()+'"\return RequestType\nend';
			}else if($('#applicationInterfacelist').val()==3){
				if($('#commandlist').val()==5){
					script = 'if (RequestList["Acct-Status-Type"] == 1)'+ getRequestCondition($("#requestListSelect").val(),replacedAttributeString,attrValue);
					script = script.replace(regEx,'');
				}else if($('#commandlist').val()==6){
					script = 'if (RequestList["Acct-Status-Type"] == 2)'+ getRequestCondition($("#requestListSelect").val(),replacedAttributeString,attrValue);
					script = script.replace(regEx,'');
				}
			}
		}else{
			if (finalString.length > 0) {
				finalString = " and " + finalString;
				if(replacedAttributeString =='Event-Trigger'){
					condition = 'TRIGGER';
					}
				script = script + getRequestCondition(condition,replacedAttributeString,attrValue);
				script = script.replace(regEx,'');
			}
			$("#attributeListField").val($("#attributeListField").val()+"\n"+finalString);
		}
		ruleLastUpdatedOnFlag=1;
		$('#generatedScript').val(script+footer);
		
	}else if(parentFormName=='chargeableEventForm'){
		var regEx = new RegExp('\nthen.*\n.*return.*\nend.*');
		var regEx12 = new RegExp('\\)\nthen.*\n.*return.*\nend.*');
		var conditionEvent = $("#requestListSelect").val();
		if($("#attributeListField").val()== ''){
			if($("#service").val() != '0'){
				var service = getServiceType($("#service").val());
				finalString = finalString + service;
				script = 'if (('+service+')';
				script = script.replace(regEx,'');
			}
			if($("#direction").css('display') != 'none' && $("#direction").val()!= '0'){
				var direction = getEventCondition($("#service").val(),'CALLDIRECTION',$("#direction").val());
				finalString = finalString + direction;
				script = script + '\n\tand  ('+direction+')';
				script = script.replace(regEx,'');
			}
			if($("#destCategory").val()!= '0'){
				var destCategory = getEventCondition($("#service").val(),'DESTCATEGORY',$("#destCategory").val());
				finalString = finalString + destCategory;
				script = script + '\n\tand  ('+destCategory+')';
				script = script.replace(regEx,'');
			}
			if($("#subscriberLocation").val()!= '0'){
				var location = getEventCondition($("#service").val(),'LOCATION',$("#subscriberLocation").val());
				finalString = finalString + location;
				script = script + '\n\tand  ('+location+')';
				script = script.replace(regEx,'');
			}
			
			if($("#messageType").css('display') != 'none' && $("#messageType").val() !='0'){
				var msgType = getEventCondition($("#service").val(),'MESSAGETYPE',$("#messageType").val());
				finalString = finalString + msgType;
				script = script + '\n\tand  ('+msgType+')';
				script = script.replace(regEx,'');
			}
				
			if($("#messageClass").css('display') != 'none' && $("#messageClass").val()!= '0'){
				var messageClass = getEventCondition($("#service").val(),'MESSAGECLASS',$("#messageClass").val());
				finalString = finalString + messageClass;
				script = script + '\n\tand  ('+messageClass+')';
				script = script.replace(regEx,'');
			}

			if(!($('#requestListSelect').is(':disabled'))) {
				if($(".nodeselected").html()!=null){
					if(attrValue==""){
						alert("Please select value of attribute!!!");
						return false;
					}
					if(replacedAttributeString =='Service-Type'){
						conditionEvent = 'Service-Type';
						}
					if(replacedAttributeString =='Content-Class'){
						conditionEvent = 'Content-Class';
						}
					finalString = finalString+ "\n" + "["+vendorId+"][\""+replacedAttributeString+"\"] "+attrSign+" "+attrValue;
					script = script + getRequestCondition(conditionEvent,replacedAttributeString,attrValue);
					script = script.replace(regEx12,'');
				}
			}
		}else{
				if(!($('#requestListSelect').is(':disabled'))) {
					if($(".nodeselected").html()==null){
						alert("Please select attribute!!!");
						return false;
					}
				}
				if(attrValue==""){
					if(!($('#requestListSelect').is(':disabled'))) {
						alert("Please select value of attribute!!!");	
					return false;
				}
				}else{
					 if(attrtype=="OctetString"){
						 attrValue = ""+attrValue+"";
					 }		
				}
			script = script.replace(regEx12,'');
			script = script + getRequestCondition($("#requestListSelect").val(),replacedAttributeString,attrValue);
			finalString = finalString + "["+vendorId+"][\""+replacedAttributeString+"\"] "+attrSign+" "+attrValue ;
		}

		script = script + ')';
		eventFooter = eventFooter+ '"'+ $("#chargingEventLabel").val()+'"' +'\nend';
		$('#generatedScript').val(script + eventFooter);
	}
	
	$("#attributeListField").val($("#attributeListField").val()+finalString+"\n");
	$('#generatedScriptUpdated').val('1');
}

function loadAvpList(avplistData){
	$("#attributeListField").val(avplistData);
	var View_mode ="<%=request.getParameter("View_mode")%>";
	
	if(avplistData!=""){
	var attrTextVal = $("#attributeListField").val().split("\n");
	
	if(attrTextVal.length>0){
		var testRE = attrTextVal[0].match(/\[(.*?)\]\[\"(.*?)\"\]/);
		var vendorId = testRE[1];		
		$("#avpvendor").val(vendorId);
		loadVendorAttributes($("#avpvendor").val());
	}
	}else{
		if(View_mode != "readonly") loadVendorAttributes($("#avpvendor").val());	
	}			
}

</script>