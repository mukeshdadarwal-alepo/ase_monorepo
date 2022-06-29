<%@page import="java.util.Map.Entry"%>
<%@page import="com.alepo.aaa.ems.services.model.ServiceCheckListAVP"%>
<%@ include file="../init.jsp"%>
<%
	Log logger=LogFactoryUtil.getLog(ServiceCheckListAVP.class);

    String strutsPath = "/ase/aaaservice_action_check";
    actionURL.setParameter("mvcPath", "/service/checkList.jsp");
    actionURL.setParameter("CMD", "checkListProcess");
    actionURL.setParameter("ENTITY", ServiceCheckListAVP.class.getName());
    actionURL.setParameter("generatePrimaryKey", "true");
	String checkBox1 = "<input type='checkbox' name='check'  id='select-all' onClick='checkAll(this);'/>";
    
	PortletURL deleteURL = renderResponse.createActionURL();
    deleteURL.setParameter("CMD", "checkListDelete");
    deleteURL.setParameter("ENTITY", ServiceCheckListAVP.class.getName());
	
	
	PortletURL updateURL = renderResponse.createActionURL();
    updateURL.setParameter("CMD", "checkListEdit");
    updateURL.setParameter("ENTITY", ServiceCheckListAVP.class.getName());
	Map<String, String> objMap = ConfUtil.getInstance().getKeyValues( "[AAASERVICESTABLE]","Message.properties");
	session.setAttribute("aaaForm","5");
	session.setAttribute("checkInclude","true");
	String currentDate = AjaxHelper.formatDate(new Date());	
	
	
    PortletURL addURLChangePriority = renderResponse.createRenderURL();
    addURLChangePriority.setParameter("CMD", "changePriority");
    addURLChangePriority.setParameter("mvcPath", "/service/changePriorityAAAService.jsp");
	addURLChangePriority.setParameter("ENTITY", ServiceCheckListAVP.class.getName());
    addURLChangePriority.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL viewURL = renderResponse.createRenderURL();
	viewURL.setParameter("mvcPath", "/service/checklist_popup.jsp");
	viewURL.setParameter("CMD", "popup");
	viewURL.setWindowState(LiferayWindowState.POP_UP);
	
%>


<style type="text/css" >
.top {
    border-top:thin solid;
    border-color:black;
}

.bottom {
    border-bottom:thin solid;
    border-color:black;
}

.left {
    border-left:thin solid;
    border-color:black;
}

.right {
    border-right:thin solid;
    border-color:black;
}
</style>
<script type="text/javascript" >

function ViewScript(url) {
 popup('View Script', url, 550, 600); 
}

	var arrKey =new Array();
	var arrVal =new Array();
	<%
		int i=0;
		for(Entry<String, String> entry:objMap.entrySet())
		{
	%>	arrKey[<%=i%>] =	'<%=entry.getKey()%>';
		arrVal[<%=i%>] = '<%=entry.getValue()%>';
		<%i=i+1;%>
	<% }	
	%>
	
 function twelveDropDownForCondition() {
        var returnVal = true;
        withConditionScript = "if( ";
        $("#dynamicRuleTable tr").each(
                        function() {
                                var ruleTable = $("[name=ruleTable]", $(this)).val();
                                if (ruleTable == 'Request')
                                        ruleTable = 'RadiusRequestList';

                                var ruleColumn = $("[name=ruleColumn]", $(this)).val();
                                var ruleType = $("[name=ruleColumn] option:selected", $(this)).attr("attrtype");
                                var ruleSign = $("[name=ruleSign]", $(this)).val();
                                var ruleValue = $("[name=ruleValue]", $(this)).val();
                                var ruleCondition = $("[name=ruleCondition]", $(this)).val();
                                if(ruleTable == "RadiusRequestList"){
                                        if ($(this).is(':last-child')) {
                                                ruleCondition = "";
                                        }
                                        if (ruleSign == 'contains') {
                                                withConditionScript = withConditionScript + " "
                                                                + ' string.find(RadiusRequestList["'+ruleColumn + '"],"' + ruleValue + '") '
                                                                + ruleCondition;
                                        } else if (ruleSign == '~contains') {
                                                withConditionScript = withConditionScript + " "
                                                                + ' not string.find(RadiusRequestList["'+ruleColumn + '"],"' + ruleValue + '") '
                                                                + ruleCondition;
                                        } else if (ruleSign == 'startsWith') {
                                                withConditionScript = withConditionScript + " "
                                                                + '  UTIL.StringStart(RadiusRequestList["'+ruleColumn + '"],"' + ruleValue + '") '
                                                                + ruleCondition;
                                        }else if (ruleSign == 'endsWith') {
                                                withConditionScript = withConditionScript + " "
                                                                + '  UTIL.StringEnd(RadiusRequestList["'+ruleColumn + '"],"' + ruleValue + '") '
                                                                + ruleCondition;
                                        }else {
                                                if(ruleValue!='nil' && ruleType != 'integer' ){
                                                        ruleValue = "\""+ruleValue+"\"";
                                                }
                                                if(ruleType == 'integer' && isNaN(ruleValue)){
                                                        alert('Please enter numeric value');
                                                        $("[name=ruleValue]", $(this)).focus();
                                                        returnVal =  false;
                                                        return;

                                                }
                                                withConditionScript = withConditionScript + " " + 'RadiusRequestList["'+ruleColumn + '"] '
                                                                + ruleSign + ' ' + ruleValue + ' '
                                                                + ruleCondition;

                                        }

                                }else{
				 if ($(this).is(':last-child')) {
				                                                ruleCondition = "";
				                                        }
				                                        if (ruleSign == 'contains') {
				                                                withConditionScript = withConditionScript + " "
				                                                                + ' string.find(' + ruleTable + '["'
				                                                                + ruleColumn + '"],"' + ruleValue + '") '
				                                                                + ruleCondition;
				                                        } else if (ruleSign == '~contains') {
				                                                withConditionScript = withConditionScript + " "
				                                                                + ' not string.find(' + ruleTable + '["'
				                                                                + ruleColumn + '"],"' + ruleValue + '") '
				                                                                + ruleCondition;
				                                        } else if (ruleSign == 'startsWith') {
				                                                withConditionScript = withConditionScript + " "
				                                                                + '  UTIL.StringStart(' + ruleTable + '["'
				                                                                + ruleColumn + '"],"' + ruleValue + '") '
				                                                                + ruleCondition;
				                                        }else if (ruleSign == 'endsWith') {
				                                                withConditionScript = withConditionScript + " "
				                                                                + '  UTIL.StringEnd(' + ruleTable + '["'
				                                                                + ruleColumn + '"],"' + ruleValue + '") '
				                                                                + ruleCondition;
				                                        }else {
				                                                if(ruleValue!='nil' && ruleType != 'integer' ){
				                                                        ruleValue = "\""+ruleValue+"\"";
				                                                }
				                                                if(ruleType == 'integer' && isNaN(ruleValue)){
				                                                        alert('Please enter numeric value');
				                                                        $("[name=ruleValue]", $(this)).focus();
				                                                        returnVal =  false;
				                                                        return;
				                                                }
				                                                withConditionScript = withConditionScript + " " + ' '
				                                                                + ruleTable + '["' + ruleColumn + '"] '
				                                                                + ruleSign + ' ' + ruleValue + ' '
				                                                                + ruleCondition;
				                                        }
				
				                                }
				
				                        });
				        withConditionScript = withConditionScript+") then \n";
				
				        return returnVal;
				}
	

	function editURL(pk, conditonName, condition, priority, list, generatedScript, stopMoreRules, modifiedScript) 
	{
		renameButton('update');
		modifiedScript=decodeURI(modifiedScript);
		$("#modifiedScript").val(modifiedScript);
		
		list = decodeURI(list);
		generatedScript=decodeURI(generatedScript);
		editData(pk, conditonName, condition, priority, list, generatedScript);		
		$("#previousListInTextBox").val($("#attributeListField").val());
		if(parseInt(stopMoreRules)>0)
		{
			$("#processingCheck").attr('checked','checked');
			$("#stopMoreRules").val("1");
		}else{
			$("#processingCheck").removeAttr('checked');
			$("#stopMoreRules").val("0");
		}		
	}
      function editData(pk, conditionName, condition, priority, list, generatedScript) {
        $("#generatedScript").val(generatedScript);
        $("#attributeListField").val(list);
        document.getElementById('priority').value = priority;

        if ($("#checkInclude").val() == "true") {
                $("#checkListAVPIndex").val(pk);
        } else {
                $("#replyAVPListIndex").val(pk);
        }

        // reset table here...
        resetTableToDefault();
        setTimeout(function(){
        $("#conditionName").val("");
                if (conditionName == 'Default') {
                        $("#radioButtonAlwaysSend").attr("checked", "checked");
                } else {
                        $("#conditionName").val(conditionName);
                        $("#radioButtonWithCondition").attr("checked", "checked");
                        condition = decodeURI(condition);
                        var myregexp = /\.(.*?) /g;
                        var match = condition.match(myregexp);
                        for(var i=0;i<match.length;i++){
                                var matchString = $.trim(match[i]).substring(1);
                                var matchStringUnDoted = matchString.replace(".","[DOT]");
                                condition = condition.replace(matchString,matchStringUnDoted);
                        }
                        var selectValues = condition.match(/(?:[^\s\.()"]+|"[^"]*")+/g);
                        if (selectValues != null) {
                                populateTable(selectValues);
                        }
                }
                conditionTableEnableDisable($("[name=sendAVPs]:checked").val());

        },100);


}	
	
	function onSuccessExecute(data){
		oTableAnnouncement.fnDraw(true);
		loadVendorAttributes($("#avpvendor :selected").text());
		resetAAAForm();
	}

	function renameButton(val)
	{
		if(val!='save')
		{
			$("#scriptGeneratedBy").val('<%=user.getUserId()%>');
			$("#serviceCreatedBy").val('<%=user.getUserId()%>');
			$("#scriptGeneratedBy").val('<%=user.getUserId()%>');
			$("#serviceCreatedBy").val('<%=user.getUserId()%>');
			$("#checkListForm").attr("action", '<%=updateURL.toString()%>');
			$("#overrideManualDiv").show();
			var updateButton = document.getElementById('save-button');
			updateButton.value="Update";
		}
		else
		{
			$("#previousListInTextBox").val("");
			$("#overrideManualDiv").hide();
			$("#checkListForm").attr("action", '<%=actionURL.toString()%>');
			var updateButton = document.getElementById('save-button');
			updateButton.value="Save";
		}
	}
</script>

<div>
	<label><liferay-ui:message key="SERVICE" />  <%=request.getParameter("serviceTypeName")%></label>

	<fieldset>
		<legend><liferay-ui:message key="CHECK_LIST_AVP" /></legend>	
		<form id="alepo-check-list" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
			<div style="float:left;">
				<div class="actions">
					<input type="button" style="float:left" value="Add AVPs" id="addAvp" onclick="resetAAAForm('save')">
					<div id="delete-button" style="display: none;float:left;padding-left:10px;">
						<input type="Button" id="delete"	value="<liferay-ui:message key="DELETE"/>"
							onClick="javascript:confirmDelRecords('delmultiple','<%=deleteURL.toString()%>',oTableAnnouncement,'#alepo-check-list','','json');" />
					</div>
					<input id="send-button" type="button" value="Change Priority" onClick="modalPopup('Change Priority','<%=addURLChangePriority%>');"/>
				</div>	
			</div>
			<input class="view-button" style="float: right;" type="Button" value="View CheckList Script"  onClick="ViewScript('<%=viewURL.toString()%>');"  />
			<div style="clear:both"></div>
			<br />
			<alepo-datatable:datatable tableIdentifier="oTableAnnouncement"
				datatableColumns="
					table.chkList.checkListAVPIndex,
					label,
					table.chkList.checkListConditionName,
					table.chkList.checkListCondition,
					table.chkList.checkListAVP,
					table.chkList.priority,
					table.chkList.stopMoreRules,
					checkBox,
					table.chkList.generatedScript,
					table.chkList.modifiedScript"
				queryId="serviceCheckList.list"
				languageKeyPrefix="SEARCH_LIST"
				entityClass="<%=ServiceCheckListAVP.class.getName()%>"
				addVisible="false"
				hidddenColumnsIndex="0,8,9"
				aaSorting="[[ 1, 'asc' ],[ 3, 'asc' ],[ 4, 'asc' ],[ 5, 'asc' ],[ 6, 'asc' ]]"
				processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
				deleteVisible="false">
				
				<fnrender columnIndex="1">
				return '<%=request.getParameter("serviceTypeName")%>';
				</fnrender>
				
				<fnrender columnIndex="2">
					return '<a href="#" onClick="editURL('+row['checkListAVPIndex']+',\''+row['checkListConditionName']+'\',\''+encodeURI(row['checkListCondition'])+'\',\''+row['priority']+'\',\''+encodeURI(row['checkListAVP'])+'\',\''+encodeURI(row['generatedScript'])+'\',\''+row['stopMoreRules']+'\',\''+encodeURI(row['modifiedScript'])+'\');return false;">'+row['checkListConditionName']+'</a>';
				</fnrender>
				
				<fnrender columnIndex="3">
				return decodeURI(row['checkListCondition']);
				</fnrender>
				
				<fnrender columnIndex="6">
					var stopStatus='';
					if(row['stopMoreRules']==0)
					stopStatus = 'No';
					else
					stopStatus = 'Yes';
					return stopStatus;
				</fnrender>
				
			</alepo-datatable:datatable>
		</form>
	</fieldset>


	<br>
	<form name="checkListForm" id="checkListForm" action="<%=actionURL%>" method="post">
	<input type="hidden" id="previousListInTextBox">
	<input type="hidden" id="checkInclude" value="true">
	<input type="hidden" name="scriptGeneratedOn" id="scriptGeneratedOn">
	<input type="hidden" name="scriptGeneratedBy" id="scriptGeneratedBy">
	<input type="hidden" name="scriptModifiedOn" id="scriptModifiedOn">
	<input type="hidden" name="scriptModifiedBy" id="scriptModifiedBy">
	<input type="hidden" name="createdOn" id="createdOn">
	<input type="hidden" name="updatedOn" id="updatedOn">
	<input type="hidden" name="serviceCreatedBy" id="serviceCreatedBy">
	<input type="hidden" name="serviceUpdatedBy" id="serviceUpdatedBy">
	<input type="hidden" name="stopMoreRules" id="stopMoreRules"/>
	<input type="hidden" value="" name="checkListCondition" id="conditionList">
	<input type="hidden" name="checkListAVPIndex" value="" id="checkListAVPIndex">
	<input type="hidden" id="formName" value="aaaForm"/>
	<input type="hidden" name="serviceTypeIndex" value="<%=request.getParameter("serviceTypeIndex")%>">
	<input type="hidden" id="modifiedRequestScript" name="<portlet:namespace/>modifiedRequestScript"/>
	<input type="hidden" id="serviceTypeName" name="serviceTypeName" value="<%=request.getParameter("serviceTypeName")%>"/>
	<input type="hidden" name="checkListAVP" id="checkListAVP" value=""/>
	<input type="hidden"  id="modifiedScript" name="modifiedScript" />
	<input type="hidden"  id="modifiedScriptUpdated" name="modifiedScriptUpdated" />
<input type="hidden"  id="generatedScriptUpdated" name="generatedScriptUpdated" />
	
	<%session.setAttribute("serviceTypeIndex",request.getParameter("serviceTypeIndex"));%>
	
	<fieldset>
	
	<legend><liferay-ui:message key="ATTRIBUTE_VALUE_PAIR" /></legend>
	
	<table width="100%">
		<tr>
			<td>
				<table  width="100%">
					<tr >
						<td width="70%">
							<table  width="98%">
								<tr height="30">
									<td><input type="radio" name="sendAVPs" checked="checked" value="1" id="radioButtonAlwaysSend"> </td> 
									<td>&nbsp;<liferay-ui:message key="ALWAYS_CHECK" /> </td>
								</tr>
								<tr height="15">
									<td><input type="radio" name="sendAVPs" value="2" id="radioButtonWithCondition"> </td> 
									<td>&nbsp;<liferay-ui:message key="CHECK_AVP_WITH_CONDITION" /> </td>
								</tr>
								<tr height="40">
									<td>&nbsp;&nbsp;&nbsp;</td>
									<td>&nbsp;<liferay-ui:message key="NAME_THE_CONDITION" /><%=getRequiredFont("checkListConditionName")%>&nbsp;<input type="text"  name="<portlet:namespace/>checkListConditionName" class="<%=getRequiredClass("checkListConditionName")%>" id="conditionName" value="" size=70 /></td>
								</tr>
								<tr>
									
									<td colspan=2>
										<jsp:include page="/service/ruleConditionTree.jsp"/>
									</td>
								</tr>
							</table>									
						</td>
						<td width="30%" class="left" style="vertical-align:top">
							<table>
								<tr>
									<td><b>&nbsp;<liferay-ui:message key="CONDITION_PRIORITY" /><%=getRequiredFont("priority")%>&nbsp;&nbsp;&nbsp;&nbsp; <input type="text" name="<portlet:namespace/>priority" class="<%=getRequiredClass("priority")%>" id="priority" size="2"></b></td>
								</tr>
								<tr>
									<td><b>&nbsp;<liferay-ui:message key="STOP_RULE" /></b>&nbsp;<input type="checkbox" id="processingCheck"/></td>
									
								</tr>
							</table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td>
				<table   width="100%">
					<tr>
						<td bgcolor="#D8D8D8 ">
							<div style="padding:5px">
								<font color="#003366"><b><liferay-ui:message key="SELECT_ATTRIBUTE" /><br></b></font>
							</div>
						</td>
					</tr>
					<tr>
						<td>&nbsp;</td>
					</tr>
					<tr height="40">
						<td>
							<jsp:include page="/avplistutil/avplist_gen.jsp"/>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr height="35">
			<td>
				<div id="overrideManualDiv" style="display:none">
					<input type="checkbox" id="overrideManual" /><b> <liferay-ui:message key="OVERRIDE_MANUAL" /></b>
				</div>
			</td>
		</tr>
		<tr>
			<td>
				<input type="button" id="save-button" value="Save" onclick="return submitform1()">					
				<input type="button" class="reset-button" value="Reset" onclick="resetForm('checkListForm');resetAAAForm();">
				<input type="button" onclick="history.back();" value="Close " id="cancel-button" >
				<input type="hidden" value="" id="generatedScript"	name="<portlet:namespace/>generatedScript" />
				<input style="margin: -20px 0 10px 0;" id="view-edit-script-button" type="button" class="<%=getRequiredFont("viewEditScript")%>" value="<liferay-ui:message key='VIEW_EDIT_SCRIPT'/>" />
			</td>
		</tr>
	</table>
</fieldset>

</form>


</div>
<div style="display:none">
<div id="dialog" title="<liferay-ui:message key="VIEW_EDIT_SCRIPT"/>">
	
	<div id="tabs" style="width: 491px; height: 336px;">
	<ul class="tabs-select">
		<li><a href="#tabs-1">Generated Script</a></li>
		<li><a href="#tabs-2">Modified Script</a></li>
	</ul>
	<div id="tabs-1" style="clear: both;">
		<textarea id="luaGeneratedScriptTextArea" readonly name="policyGeneratedScriptTextArea" cols="5" rows="2" style="width: 250px; height: 200px;" class="focus" value=""></textarea>
	</div>
	<div id="tabs-2" style="clear: both;">
		<textarea id="luaModifiedScriptTextArea" name="policyModifiedScriptTextArea" cols="5" rows="2" style="width: 450px; height: 200px;" class="focus" value=""></textarea>	
	</div>
	&nbsp;&nbsp;&nbsp;
	<input type="button" class="update-button"  style="float : left;" id="update-button-script" value="<liferay-ui:message key="UPDATE"/>"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
	<input type="button" onclick="return closeDialog(this)" value="Close" id="cancel-button" style="float : left;"/>
</div>
	
</div>
</div>
<script type="text/javascript">
	var editor ;
	var editorModifiedScript;	
		function clearScriptOnChangeOption(){
			var r=confirm("This will clear current generated and modified script, Press OK to continue.");
			if(r)
			{
				$("#attributeListField").val('');
				$("#luaGeneratedScriptTextArea").val('');
				$("#luaModifiedScriptTextArea").val('');
				editor.setValue('');
				editorModifiedScript.setValue('');
				$('#generatedScript').val('');
				$('#modifiedRequestScript').val('');			
				setTimeout(reloadEditors,100);
			}
		}		
	function submitform1() {
	if($("#checkInclude").val()=="true")
	{
		checkOrReply = 'ReplyCode, SpecialStatus';
	}
	else
	{
		checkOrReply = 'RadiusReplyList, ReplyCode, SpecialStatus';
	}	
	if (!setCondition1()) {
		return false;
	}
	if (!validation()) {
		return false;
	}
	if ($("#previousListInTextBox").val() != '') {
		if ($("#previousListInTextBox").val() != $("#attributeListField").val()) {
			if ($("#overrideManual").is(':checked') == false) {
				confirm("Please select \"Override manual updates to the script\"");
				return false;
			}
		}
	}
	if(!setLuascript())
	{
		return false;
	}
	if ($("[name=sendAVPs]:checked").val() == 1) {
		$("#conditionName").val("Default");
		$("#conditionName").removeAttr("disabled");
	}
	
	if($("#checkInclude").val()=="true")
	{
		$("#checkListAVP").val($("#attributeListField").val());
		$("#checkListForm").submit();
	}
	else
	{
		$("#replyAVPList").val($("#attributeListField").val());
		$("#replyListForm").submit();
	}
	return true;
}

function setCondition1() {
        var conditionCheckSuccess = true;
        if ($("[name=sendAVPs]:checked").val() == 2) {
                var condition = '';
                $("#dynamicRuleTable tr").each(
                                function() {
                                        var ruleTable = $("[name=ruleTable]", $(this)).val();
                                        if (!checkMandatoryValue($("[name=ruleTable]", $(this)))) {
                                                conditionCheckSuccess = false;
                                                return false;
                                        }
                                        var ruleColumn = $("[name=ruleColumn]", $(this)).val();
                                        if (!checkMandatoryValue($("[name=ruleColumn]", $(this)))) {
                                                conditionCheckSuccess = false;
                                                return false;
                                        }
                                        var ruleSign = $("[name=ruleSign]", $(this)).val();
                                        if (!checkMandatoryValue($("[name=ruleSign]", $(this)))) {
                                                conditionCheckSuccess = false;
                                                return false;
                                        }
                                        var ruleValue = $("[name=ruleValue]", $(this)).val();
										var ruleType = $("[name=ruleColumn] option:selected", $(this)).attr("attrtype");												
										
											if (ruleType == 'integer' && !checkMandatoryValue($("[name=ruleValue]", $(this)))) {
												 conditionCheckSuccess = false;
                                                return false;
											
											}
											if(ruleType == 'integer'){										
										        if(/\s/g.test(ruleValue)){													
													 alert("Please configure rules properly");
												     $("[name=ruleValue]").focus();
													 conditionCheckSuccess = false;
													 return false;
												}}
                                        var ruleCondition = $("[name=ruleCondition]", $(this))
                                                        .val();
                                        if (!$(this).is(':last-child')) {
                                                if (!checkMandatoryValue($("[name=ruleCondition]",
                                                                $(this)))) {
                                                        conditionCheckSuccess = false;
                                                        return false;
                                                }												
												if ($(this).find('input:text[name=ruleValue]').val() == "") {																								
												condition = condition + " (" + ruleTable + "."
                                                                + ruleColumn + " " + ruleSign + " \""
                                                                + "\") "+ " " + ruleCondition;																
												}else{
										         condition = condition + " (" + ruleTable + "."
                                                                + ruleColumn + " " + ruleSign + " \""
                                                                + encodeURI(ruleValue) + "\") " + " " + ruleCondition;																
												}											
                                        } else {
												//if ($("[name=ruleValue]").val() == "") {
												if ($(this).find('input:text[name=ruleValue]').val() == "") {														
												condition = condition + " (" + ruleTable + "."
                                                                + ruleColumn + " " + ruleSign + " \""
                                                                + "\") ";																	
												}else{
										
                                                condition = condition + " (" + ruleTable + "."
                                                                + ruleColumn + " " + ruleSign + " \""
                                                                + encodeURI(ruleValue) + "\") ";														
												}			
                                        }
                                });
                $("#conditionList").val(condition);
        } else {
                $("#conditionName").val("Default");
                $("#conditionList").val("Default");
        }
        return conditionCheckSuccess;
}		
jQuery(document).ready(function(){	
		$("#valueFromTableField option[value='ReplyReference']").remove();
		$( "#tabs" ).tabs();
		$("#processingCheck").click(function() {
			if($("#processingCheck:checked").length==1){
				$("#stopMoreRules").val("1");
			}else{
				$("#stopMoreRules").val("0");
			}
		});

		
		$(".tabs-select li a").click(function(){
			setTimeout(reloadEditors,100);	
			});		
		$( "#dialog" ).dialog({
           	 autoOpen: false,
            	show: "blind",
            	hide: "explode",
				width:700,
				height:470,
            	resizable:true,
            	modal: true             
        	});	
		editor = CodeMirror.fromTextArea(document.getElementById("luaGeneratedScriptTextArea"), {
			matchBrackets: true,
			tabMode: "indent",
			lineNumbers: true,
			theme: "neat",
			mode: "text/x-lua",
			readOnly: true
		});

		editorModifiedScript= CodeMirror.fromTextArea(document.getElementById("luaModifiedScriptTextArea"), {
			matchBrackets: true,
			tabMode: "indent",
			lineNumbers: true,
			theme: "neat",
			mode: "text/x-lua"
		});
		   
		$('#view-edit-script-button').click(function (){
			editor.setValue($('#generatedScript').val());
			editorModifiedScript.setValue($('#modifiedScript').val());
	
			$("#dialog").dialog("open");				
			editor.refresh();
			editorModifiedScript.refresh();
		});
		
		});

		$('#update-button-script').click(function() {	
			setModifiedScriptUpdatedOn();
			$('#generatedScript').val(editor.getValue());
			$('#modifiedScript').val(editorModifiedScript.getValue());	
			Liferay.Popup.close(this);
		});
		
		function setRuleLastUpdatedOnBy()
		{
			if(ruleLastUpdatedOnFlag==1){
				$('[name=lastUpdatedOn]').val('<%=currentDate%>');
				$('[name=lastUpdatedBy]').val('<%=user.getUserId()%>');
			}
		}
		
		function setModifiedScriptUpdatedOn()
		{
			var mScript=editorModifiedScript.getValue();
			if(mScript!=$('#modifiedScript').val())
			{
				$('[name=scriptModifiedBy]').val('<%=user.getUserId()%>');
				$('[name=scriptModifiedOn]').val('<%=currentDate%>');
			}
		}
		 
		function closeDialog(elem){
			$( "#dialog" ).dialog( "close" );
		}

		function reloadEditors(){				
			editor.refresh();		
			editorModifiedScript.refresh();
		}	</script>
	<style>
.CodeMirror {
  overflow-y: auto;
  width: 600px;  
  height: 300px;  
  line-height: 1em;
  font-family: monospace;
  _position: relative;
  border: 1px solid #909090; 
  background:#FFF;
}	
#dynamicRuleTable td{
	padding:5px 0;
}
	</style>
