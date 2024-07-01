<%@page import="com.alepo.se.crm.provisioning.web.Commandline"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.fasterxml.jackson.databind.ObjectMapper"%>
<%@ include file="../init.jsp"%>
<%
Log logger = LogFactoryUtil.getLog("PROVISIONINGLO.JSP");
actionURL.setParameter("ENTITY", ProvisioningLogs.class.getName());
actionURL.setParameter("CMD", "provisioningCommandExecute");
ProvisioningLogs provisioningLog = null;
long recordId = ParamUtil.getLong(request,"recId");
long userIndex = ParamUtil.getLong(request,"userInd");
String _dateOfProvisioning = ParamUtil.getString(request,"dateOfProvisioning");
String provisioningTransactionId = "";
if(userIndex!=0 && null !=_dateOfProvisioning){
    provisioningLog = ProvisioningLogsLocalServiceUtil.getProvisioningLogs(recordId);
	provisioningTransactionId = provisioningLog.getProvisioningTransactionId();
}else{
	provisioningLog = ProvisioningLogsLocalServiceUtil.createProvisioningLogs(0);
}
Map<String, String> mapCommand = null;
String[] paramArray = null;
String commandString = null;
String command = "";
boolean containsSemiColon = false;
try{
    ObjectMapper objectMapper = new ObjectMapper();
    commandString = provisioningLog.getCommand();
	logger.info("commandString"+commandString);
	mapCommand = (Map<String, String>) objectMapper.readValue(commandString, Map.class);
	logger.info("mapCommand:"+mapCommand);
}catch(Exception e){
	if(commandString.indexOf(StringPool.SPACE)!=-1)
    {
        command += commandString.substring(0, commandString.indexOf(StringPool.SPACE)).trim();
        if (commandString.length() > commandString.indexOf(StringPool.SPACE) + 1)
        {
            commandString = commandString.substring(commandString.indexOf(StringPool.SPACE) + 1).trim();
            if (commandString.substring(commandString.length() - 1).equals(StringPool.SEMICOLON))
            {
                commandString = commandString.substring(0, commandString.length() - 1);
                containsSemiColon = true;
            }
            paramArray = Commandline.translateCommandline(commandString);
        }
    }
}
%>
<script>
var oTableVariableTable;
var keyfieldindex = 0;
	jQuery(document).ready(function() {	
		makeAjaxSubmit('provisioninglog-form',false,true);
		//Table rendering
		oTableVariableTable = jQuery('#argument-table').dataTable({
			bSort:false,
			"sDom": '<\"alptabletop\"><\"alptablewrapper\"t><\"alptablebottom\">',
			"bAutoWidth": true,
			"sPaginationType": "full_numbers",
			"iDisplayLength" : 100
		});
		<% 
		if(mapCommand!=null){
			for (Map.Entry<String, String> entry : mapCommand.entrySet())
			{ 
				String key = entry.getKey(); 
				String value = entry.getValue();
				%>
				addparameter('<%=key %>','<%=StringEscapeUtils.escapeJavaScript( value ) %>');
			<% }
		}else if(paramArray != null){
		    for(String param : paramArray)
			{ 
				if(param!=null && !param.equals(""))
				{
					String key = param.substring(0, param.indexOf(StringPool.EQUAL)); 
					String value = param.substring(param.indexOf(StringPool.EQUAL) + 1);
			%>
					addparameter('<%=key %>','<%=StringEscapeUtils.escapeJavaScript( value ) %>');
			<%}
			}
		} %>
		jQuery.validator.addMethod("noSpace", function(value, element) { 
			  return this.optional(element) || $.trim(value).indexOf(" ") < 0; 
			}, "<br />Space is not allowed in key");
		jQuery.validator.addClassRules("noSpace", {
			noSpace: true
		});		
	});
	function addparameter(key,value){
		if(key ==null){
			key ="";
		}
		if(value ==null){
			value ="";
		}	
		value = value.replace(/(&quot;)/g, "");
		var keyfield = "<input type='text' class='keyfield noSpace' value='"+key+"' name='keyfield"+keyfieldindex+"' size='45' />";
		var valuefield = "<input type='text' class='valuefield' value='"+value+"' name='valuefield"+keyfieldindex+"' size='45' />";
		var link = "<a href='#' onclick=\"return fnRemoveRow(" + keyfieldindex + ")\"><img src='/o/alepo-theme/images/ase/delete.png' /></a>";
		var newRow = oTableVariableTable.fnAddData([keyfield,valuefield,link]);
		var thenode = oTableVariableTable.fnSettings().aoData[ newRow[0] ].nTr;
		thenode.setAttribute('id',keyfieldindex);
		keyfieldindex++;
	}
	function fnRemoveRow(idrow)
	{                       
		oTableVariableTable.fnDeleteRow($('#'+idrow)[0]);  
		return false;
	}
	function onSuccessExecute(data){
		parent.oTableProvisioningLogs.draw(true);
		Liferay.Popup.close(this);
	}
</script>
<alepo-core:div class="card" style="box-shadow: none;">
	<form id="provisioninglog-form" action="<%= actionURL %>" method="POST">
	<alepo-core:div class="card-body" >
		<alepo-core:div class="actions">
			<alepo-core:div>
				<button class="cancel-button float-right" type="button" onclick="addparameter()">
					<i class="fa-solid fa-plus btn-icon"></i> 
					<liferay-ui:message key="PROVISIONINGLOGS_ADD_PARAMETER"/>
				</button>
			</alepo-core:div>
		</alepo-core:div>
		
		<alepo-core:div class="taglib-search-iterator" style="height: 330px;overflow-y: scroll;">
			  <alepo-core:div style="display: none;">
			        <alepo-core:div>
			            <label><liferay-ui:message key="COMMAND" /> <font color="red">*</font></label>
			        </alepo-core:div>
			        <alepo-core:div>
			            <alepo-core:input type="text" class="required" name="commandText" id="commandText" value="<%="abc"%>"/>
			        </alepo-core:div>
			   </alepo-core:div>
			   <alepo-core:div>
			            
			            <alepo-core:div>
			               <table id="argument-table" class="display">
							<thead>
								<tr class="portlet-section-header results-header">
									<th style="width: 350px"><liferay-ui:message key="PROVISIONINGLOGS_KEY" /></th>
									<th style="width: 250px"><liferay-ui:message key="PROVISIONINGLOGS_VALUE" /></th>
									<th></th>
								</tr>
							</thead>
						</table>
			            </alepo-core:div>
			   </alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>
	<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
			<button class="save-button" type="submit"><i class="fa-solid fa-play btn-icon"></i><alepo-core:message key="EXECUTE"/>
			</button>	
			<button class="cancel-button" type="button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><alepo-core:message key="CANCEL"/>
			</button>
			<input  type="hidden" name="provisioningTransactionId" value="<%=provisioningTransactionId%>" />
			<input  type="hidden" name="provisioningDate" value="<%=_dateOfProvisioning%>" />
			<input  type="hidden" name="provisioningLogIndex" value="<%=recordId%>" />
			<input  type="hidden" name="subscriberIndex" value="<%=userIndex%>" />
			<input  type="hidden" name="executeCommand" value="" />	
	</alepo-core:div>
		
	</form>
</alepo-core:div>