<table width="100%">
	<tr>		
		<td><input type="radio" name="sel" class="valueFrom" value="1" id="fixedValue" onclick="enableField('fixedValue');"> <label><liferay-ui:message key="AVP_FIXED_VALUE" /></label> </td>
	</tr>	
	<tr>
		<td>
			 <input type="text" size="40" name="inp1" class="valuefields" id="fixedValueField" disabled="disabled" style="margin-left:15px;">
		
		</td>
	</tr>	
	<tr>		
		<td> &nbsp; </td>
	</tr>
	<tr>		
		<td> <input type="radio" name="sel" class="valueFrom" value="2" id="expressionField" onclick="enableField('expressionField');"> <label><liferay-ui:message key="AVP_VALUE_FROM_EXPR" /></label>  </td>
	</tr>	
	<tr>
		<td>
			 <input type="text" size="40" name="inp1" class="valuefields" id="expressionFieldField" disabled="disabled" style="margin-left:15px;">						
		</td>
	</tr>	
	<tr>		
		<td> &nbsp; </td>
	</tr>
	<tr>		
		<td> <input type="radio" name="sel" class="valueFrom" value="3" id="tableList" onclick="enableField('tableList');"> <label><liferay-ui:message key="AVP_VALUE_FROM" /></label></td>
	</tr>	
	<tr>		
		<td> 
		<div style="margin-left:24px;">
			<select name="valuefrom" class="valuefields" onchange="getColumnNames(this)" id="tableListField" disabled="disabled" style='width: 160px;'>
				<option value="" selected="selected">Select</option>
				<option value="Session" attrTableName="Session"><liferay-ui:message key="SESSION" /></option>
				<option value="RequestList" attrTableName="RequestList"><liferay-ui:message key="REQUEST" /></option>
				<option value="Subscription" attrTableName="Subscription"><liferay-ui:message key="SUBSCRIPTION" /></option>
			</select>
		</div>	
		</td>
	</tr>	
	<tr>
		<td>
			 <div style="margin-left:24px;">
			 		<label>Field Value</label> 
			 			<select name="field" class="valuefields" id="fieldColumnList" style='width: 160px;' disabled="disabled" >
						</select>	
			 </div>			
		</td>
	</tr>	
	<tr>
		<td>
			 <div style="text-align: center;padding-top:20px">
				<button type="button" onclick="addtext();"><i class="fa-solid fa-plus btn-outline-icon"></i><liferay-ui:message key='ADD_TO_LIST'/></button>	
			 </div>			
		</td>
	</tr>						
</table>
<script>

function addtext(){
	var parent = $(".nodeselected").parents("li");	
	var attrtype = $(".attributenode:first",parent).attr("attrtype");
	var parentFormName = document.getElementById('formName').value;

	if($('#avpName').val()==""){
		if(parentFormName=='nestedavplist'){
			alert("Please specify the Nested Request List Name!!");
		}else{
			alert("Please specify the ReplyList Name!!");
		}
		return false;
	}else if($(".nodeselected").html()==null){
		alert("Please select attribute!!!");
		return false;
	}

	if($(".nodeselected").html()==null){
		alert("Please select attribute!!!");
		return false;
	}
	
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
	
	var attrValue ="";
	// value form
	if($(".valueFrom:checked").attr("id")!=null){
		 
		 if($("#"+$(".valueFrom:checked").attr("id")+"Field").val()==""){
			 alert("Invalid Attribute Value!!!");
			 return false;
		 }			 
		 if($(".valueFrom:checked").attr("id")=="tableList"){
			 attrValue = $("#tableListField option:selected").attr("attrTableName");
			 attrValue += "[\""+$("#fieldColumnList").val()+"\"]";
		 }else{
			 if($(".valueFrom:checked").attr("id")=="fixedValue"){
				 if(attrtype=="OctetString"){
					 attrValue = "\""+$("#"+$(".valueFrom:checked").attr("id")+"Field").val()+"\"";
				 }else{
				 	attrValue = $("#"+$(".valueFrom:checked").attr("id")+"Field").val();
				 }
			 }else{
				 attrValue = $("#"+$(".valueFrom:checked").attr("id")+"Field").val(); 
			 }
		 }
	}else{
		alert("Please select value of attribute!!!");
		return false;
	}
	var vendorId = $("#avpvendor").val();
	//alert(attributeString);
	// parse string...
	var attributeStringCompare = attributeString.replace(/#/g, "#(.*?)");
	//alert(attributeString);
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
	//console.debug(attrArray);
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
	
	//alert(attrArray);
	// disable vendor...
	//$("#avpvendor").attr("disabled","disabled");	
	
	var finalString = "["+vendorId+"][\""+replacedAttributeString+"\"]="+attrValue;
	
	var finalScript = ''
	var regEx = null;
	var header = '';
	var footer = '';
	if(parentFormName=='replyavplists'){
		var script = 'Replylist["'+replacedAttributeString+'"]='+attrValue;
		regEx = new RegExp('\n.*return.*Replylist.*\nend.*');
		finalScript = script;
		header = 'if(ReplyListName == "'+$('#avpName').val()+'" ) then';
		footer = '\nreturn Replylist\nend'
	}else if(parentFormName=='nestedavplist'){
		var script = 'NestedRequestList["'+replacedAttributeString+'"]='+attrValue;
		regEx = new RegExp('\n.*return.*NestedRequestList.*\nend.*');
		finalScript = script;
		header = 'if(NestedRequestName == "'+$('#avpName').val()+'" ) then';
		footer = '\nreturn NestedRequestList\nend'
	}
	
	if($("#attributeListField").val()==""){
		finalString = finalString;
		$("#generatedScript").val(header);
		finalScript = $("#generatedScript").val()+'\n'+finalScript;
		finalScript = finalScript.replace(regEx,'');
		
	}else{
		finalString = $("#attributeListField").val()+"\n"+finalString;
		finalScript = $("#generatedScript").val()+'\n'+finalScript;
		finalScript = finalScript.replace(regEx,'');
	}
	$("#attributeListField").val(finalString);
	$("#generatedScript").val(finalScript+footer);
	ruleLastUpdatedOnFlag=1;
	$('#generatedScriptUpdated').val('1');
	
	return false;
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
		//$("#avpvendor").attr("disabled","disabled");	
	}
	}else{
		if(View_mode != "readonly") loadVendorAttributes($("#avpvendor").val());	
	}
}
function getColumnNames(field){
	var entityName = $(field).val();
	$("#fieldColumnList").removeAttr("disabled");
	$('#fieldColumnList option').remove();
	if(entityName!=""){
	var dataArr = [];
	$.ajax({
		  url: "<liferay-portlet:actionURL windowState="<%= LiferayWindowState.EXCLUSIVE.toString() %>" portletName="avputil_WAR_ocsbusinessconfig">
							<portlet:param name="struts_action" value="/ase/avputil_action" />
							<portlet:param name="CMD" value="getcolumnnames" />
			</liferay-portlet:actionURL>",  
		  type: "POST",  
		  dataType: "json",  
		  data: {'ENTITY':entityName},  
		  success: function(data){
		    if(data.statusCode==0){
					var length = data.methods.length;
					//alert(length);
					for(var i=0;i<length;i++){
						dataArr[i]= {'value':data.methods[i].name,'text':data.methods[i].name};
					}
					$.each(dataArr, function(i){
						$('#fieldColumnList').append($("<option></option>")
										.attr("value",dataArr[i]['value'])
										.text(dataArr[i]['text']));
					});
				}else{
					alert("Error while fetching column names, please try again.");
					$(field).val("");
				}		
		  },  
		  error: function(ex){  
			  alert("Error while fetching column names, please try again.");
			 $(field).val("");
		  }  
	});		
	}
}

</script>						