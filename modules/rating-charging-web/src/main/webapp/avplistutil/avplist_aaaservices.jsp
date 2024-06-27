<script>
var script='';
var treeValue = '';
var checkOrReply='';
var withConditionScript = '';

function addtext()
{

	if((document.getElementsByName("sendAVPs")[0].checked==false) && (document.getElementsByName("sendAVPs")[1].checked==false))
	{
		document.getElementsByName("sendAVPs")[1].checked=true;
	}
	
	var parentFormName = document.getElementById('formName').value;
	if(!($('#requestListSelect').is(':disabled'))) {
		if($(".nodeselected").html()==null){
			alert("Please select attribute!!!");
			return false;
		}
	}
		
	
	var fieldValList = $('#applicationInterfacelist').val();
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
	
	var attrValue = attributeString;
	
	var attrSign =$("#requestListSelect").val();
	
	
	
	if(attrValue==""){
			if(!($('#requestListSelect').is(':disabled'))) {
				alert("Please select value of attribute!!!");	
			return false;
		}
		
	}else{
		
		 if(attrtype=="OctetString"){
			 attrValue = "\""+attrValue+"\"";
		 }		
	}
	
	
	
	var replacedAttributeString = "";	
	//matched object got here... now extract index of formated string
	
	
	var allscript = $("#attributeListField").val().replace(new RegExp('#[-]?[0-9]+','g'),'');
	var test = new RegExp(attributeString,"g");
	if(allscript.match(test,'g')!=null){
		var count = allscript.match(test,'g').length + 1;
		if($("#checkInclude").val()=="true" && count>1)
		{			
			count = Math.floor(count/2)+1;
		}
		if(attributeString.indexOf(".")>0){
			attributeString = attributeString.replace('.','#'+count+'.');	
		}else{
			attributeString = attributeString+'#'+count;
		}		
	}
	replacedAttributeString = attributeString;

	
	
	treeValue = replacedAttributeString;
	var dropDnVal = treeValues(attrtype);
	
	if($("#radioButtonWithCondition").is(":checked")==true) 
	{
		if(dropDnVal=='first')
		{
			alert('Generate condition in first available row');
			return false;
		}
		
		if(dropDnVal=='second')
		{
			alert('Generate condition in second available row');
			return false;
		}
	}
	
	var condition='';
	var finalString="";
	var eventFooter = '\nthen\n\treturn  ';
	var script ='';
	
	var serviceTypeName = $("#serviceTypeName").val();
	
	setLuascript();
}


function treeValues(attrtype)
{
	var len = document.getElementsByName("sel").length;
	var radioValue='';
	for(var i=0;i<len;i++)
	{
		if(document.getElementsByName("sel")[i].checked==true)
		{
			if(document.getElementsByName("sel")[i].value==1)
			{
				
				
				if($("#requestListSelectValue").val()!=''){
					var radioValuet = $("#requestListSelectValue").val();
					if(attrtype=="OctetString"){
						radioValue = "\""+radioValuet+"\"";
					 }else{
						 radioValue= radioValuet;
					 }						
				}else
				{
					alert('Enter Fixed Value');
					$("#requestListSelectValue").focus();
					return false;
				}
					
			}
			if(document.getElementsByName("sel")[i].value==2)
			{	
				if($("#referenceField").val()!='')
				{
					radioValue = 'ReplyListScript.GetCustomReference ("'+$("#referenceField").val()+'")';
					if($("#rejectReferenceField").is(":checked"))
					{
						radioValue = radioValue+'\nif (RadiusReplyList["'+treeValue+'"] == nil) then\n';
						radioValue = radioValue+'\tReplyCode = 3\n';
						radioValue = radioValue+'\tSpecialStatus = \"Reference not found\"\n';
						radioValue = radioValue+'\treturn ReplyCode, SpecialStatus\n';
						radioValue = radioValue+'end\n'
					}
				}
				else
				{
					alert('Select reference');
					return false;
				}
			}
			if(document.getElementsByName("sel")[i].value==3)
			{
				var tableName = $("#valueFromTableField").val();
				var columnName = $("#valueFromColumnField").val();
				if(tableName!='' && columnName!='')
				{
					if(tableName=='Request')
					{
						radioValue = 'RadiusRequestList' +'["'+columnName+'"]';
					}
					else
					{
						radioValue = tableName+'["'+columnName+'"]';
					}
				}
				else
				{
					alert('Select value from and column ');
					return false;
				}
			}
			if(document.getElementsByName("sel")[i].value==4)
			{
				if($("#valueExpressionField").val()!='')
				{
					radioValue = $("#valueExpressionField").val();	
				}
				else
				{
					alert('Enter expression');
					$("#valueExpressionField").focus();
					return false;
				}
				
			}
		}
	}
	
	if($("#checkInclude").val()=="true")
	{
		var condition =$("#relate").val();
		
		
		if(condition=='CONTAINS'){
			script = "if ( RadiusRequestList[\""+treeValue+"\"] ~=  nil and  string.find(RadiusRequestList[\""+treeValue+"\"] ,"+radioValue+") )  \n then \n";
		}else if(condition=='DOESN-NOT-CONTAIN'){
			script = "if ( RadiusRequestList[\""+treeValue+"\"] ~=  nil and not string.find(RadiusRequestList[\""+treeValue+"\"] ,"+radioValue+") )  \n then \n";
		}else{
			script = "if ( RadiusRequestList[\""+treeValue+"\"] ~=  nil and RadiusRequestList[\""+treeValue+"\"]  "+condition+"  "+radioValue+" )  \n  then \n";
		}		
		script += "ReplyCode = 3 \nreturn  SpecialStatus = \"Checklist mismatch\" \nreturn ReplyCode, SpecialStatus \nend \n \n";
		
		//script = 'RadiusRequestList["'+treeValue+'"] '+$("#relate").val()+' '+radioValue;
		checkOrReply = 'RadiusRequestList';
	} 
	else 
	{
		script = 'RadiusReplyList["'+treeValue+'"] = '+radioValue;
		checkOrReply = 'RadiusReplyList';
	}
	
	
	if($("#radioButtonWithCondition").is(":checked")==true) 
	{
		if(twelveDropDownForCondition()=='first') 
		{
			return 'first';
		}
		if(twelveDropDownForCondition()=='second')
		{
			return 'second';
		}
	}	
	$("#attributeListField").val($("#attributeListField").val()+script+'\n');
	$("#generatedScript").val($("#attributeListField").val());
	return true;
}

function checkFirstButton()
{
	document.getElementById('fixedValue').checked = true;		
}

</script>
<%Map<String, String> objMap = ConfUtil.getInstance().getKeyValues( "[AAAREFERENCE]","Message.properties");%>
<script>
	var refCol =new Array();
	<%
		String reference = (String)objMap.get("AAAREFERENCEOPTIONS");
		int i=0;
		
		if(reference != null && !reference.equals(""))
		{
			String values[]=reference.split(",");
			for(String value:values)
			{
			
		%>	refCol[<%=i%>] =	'<%=value%>';
			<%i=i+1;%>
		<% }	
		%>
		
		$(document).ready(function()
		{
			var option='<option value="">Select</option>'; 
			for(var i=0;i<refCol.length;i++)
			{
				
					option = option+'<option value="'+refCol[i]+'">'+refCol[i]+'</option>';
			}
			$('#referenceField').html(option);
			
		}
		);
	<%}%>
</script>
<%if(session.getAttribute("checkInclude") != null && session.getAttribute("checkInclude").equals("true")){%>
<select id="relate" name="relate"  style="width: 90px;">
		<option value="==">EQUALS</option>
		<option value="~=">NOT EQUALS</option>
		<option value="CONTAINS">CONTAINS</option>
		<option value="DOESN-NOT-CONTAIN">DOESN NOT CONTAINS</option>
		<option value="&lt;">&lt;</option>
		<option value="&lt;=">&lt;=</option>
		<option value="&gt;">&gt;</option>
		<option value="&gt;=">&gt;=</option>		
</select>
<%}%>

<fieldset>
	<legend><liferay-ui:message key="ASSIGN_VALUE" /></legend>

	<table width="100%">
		<tbody>
			<tr>
				<td>
					&nbsp;<input type="radio" name="sel" class="valueFrom" value="1" id="fixedValue" onclick="enableField('fixedValue');"><label> <liferay-ui:message key="FIXED_VALUE" /></label>
					<div id="content" style="display:inline">
						<input type="text" size="40" name="inp1" class="valuefields" id="requestListSelectValue" onfocus="checkFirstButton();">
					</div>
				</td>
			</tr>
			<%if(session.getAttribute("checkInclude") != null && session.getAttribute("checkInclude").equals("false")){%>
			<tr>
				<td>
				&nbsp;<input type="radio" class="valueFrom" name="sel" value="2" id="reference" onclick="enableField('reference rejectReference');"> <label><liferay-ui:message key="REFERENCE" /> </label> 
				&nbsp;&nbsp;<select style="width: 85px;" class="valuefields" name="reference" id="referenceField" disabled="disabled">
						<option value="">Select</option>
					</select>
					<input type="checkbox" class="valuefields" disabled="disabled" name="rejectReference" id="rejectReferenceField"/><font style="font-weight:bold;"><liferay-ui:message key="REJECT_REFERENCE" /></font>
				</td>
			</tr>
		<%}%>															
															
			
			<tr></tr>
			<tr>
				<td>
					&nbsp;<input type="radio" class="valueFrom" name="sel" value="3" id="valueFromTable" onclick="enableField('valueFromTable valueFromColumn');"><label> <liferay-ui:message key="VALUE_FROM" /></label> 	
					<select  disabled="disabled" class="valuefields" style="width: 85px;" name="valueFromTableField" id="valueFromTableField" onchange="populateColumn(this,$('#valueFromColumnField'));">
						<option value="">Select</option>
					</select>
					<label><liferay-ui:message key="COLUMN" /></label>	
					<select name="valueFromColumnField"  disabled="disabled" class="valuefields"id="valueFromColumnField" style="width: 85px;" id="select42">
						<option value="">Select</option>
					</select>
				</td>
			</tr>
			<tr>
				<td>
					<table>
						<tbody>
							<tr>
								<td valign="baseline">	
									<input type="radio" value="4" class="valueFrom" name="sel" id="valueExpression" onclick="enableField('valueExpression');">	
								</td>
								<td valign="baseline"><label>	<liferay-ui:message key="VALUE_EXP" />	</label>	</td>
								<td><textarea class="valuefields" id="valueExpressionField" disabled="disabled" name="valueExpression" style="width: 35px; height: 70px;">				</textarea>	</td>
							</tr>
						</tbody>
					</table>
				</td>
			</tr>
			<tr>
				<td>
					 <div style="text-align: center;padding-top:20px">
						<button type="button" onclick="addtext();"><i class="fa-solid fa-plus btn-outline-icon"></i><liferay-ui:message key='ADD_TO_LIST'/></button>
					 </div>			
				</td>
			</tr>
		</tbody>
	</table>
</fieldset>