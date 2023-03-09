<%@ include file="../init.jsp"%>

<%@page import="org.apache.tools.ant.types.Commandline"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<%@page import="org.apache.commons.collections.CollectionUtils"%>
<%@page import="java.util.Date"%>
<%@page import="com.alepo.product.ase.service.persistence.ProvisioningLogsPK"%>

<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.util.StringPool"%>
<%@page import="com.liferay.portal.kernel.util.StringUtil"%>
<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="java.util.Map"%>
<%@page import="com.fasterxml.jackson.databind.ObjectMapper"%>

<%

Log logger = LogFactoryUtil.getLog("PROVISIONINGLO.JSP");
String strutsActionPath = "/ase/provisioninglogs_action";
actionURL.setParameter("struts_action", strutsActionPath);
actionURL.setParameter("ENTITY", ProvisioningLogs.class.getName());
actionURL.setParameter("CMD", "provisioningCommandExecute");


ProvisioningLogs provisioningLog = null;
long recordId = ParamUtil.getLong(request,"recId");
long userIndex = ParamUtil.getLong(request,"userInd");
String _dateOfProvisioning = ParamUtil.getString(request,"dateOfProvisioning");
String provisioningTransactionId = "";
if(userIndex!=0 && null !=_dateOfProvisioning){
    provisioningLog = ProvisioningLogsLocalServiceUtil.getProvisioningLogs(recordId, AjaxHelper.convertStringToDate(_dateOfProvisioning));
	provisioningTransactionId = provisioningLog.getProvisioningTransactionId();
}else{
	provisioningLog = ProvisioningLogsLocalServiceUtil.createProvisioningLogs(new ProvisioningLogsPK());
}
Map<String, String> mapCommand = null;
try{
	ObjectMapper objectMapper = new ObjectMapper();
	String stringCommand = provisioningLog.getCommand();
	logger.info("stringCommand"+stringCommand);
	mapCommand = (Map<String, String>) objectMapper.readValue(stringCommand, Map.class);
	logger.info("mapCommand:"+mapCommand);
}catch(Exception e){
	logger.info("mapCommand error:"+e);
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
			"sDom": 'Rtip',
			"bAutoWidth": false,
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
		
		<% }} %>
		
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
		var link = "<a href='#' onclick=\"return fnRemoveRow(" + keyfieldindex + ")\"><img src='/wintersky-theme/images/ase/delete.png' /></a>";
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
</script>
<fieldset>
	<form id="provisioninglog-form" action="<%= actionURL %>" method="POST">
		
		<table class="taglib-search-iterator" width="90%">
			
			<tr style="display:none">
					<td><label><liferay-ui:message key="COMMAND" /> <font color="red">*</font></label></td>
					<td>
						<input type="text" class="required" name="commandText" id="commandText" value="<%="abc"%>"/>
					</td>
			</tr>
			<tr align="left" valign="top">
					<td colspan="2">
						<div><input type="button" value="<liferay-ui:message key="PROVISIONINGLOGS_ADD_PARAMETER" />" onclick="addparameter()" /></div>
						<table id="argument-table" class="display">
							<thead>
								<tr class="portlet-section-header results-header">
									<th><liferay-ui:message key="PROVISIONINGLOGS_KEY" /></th>
									<th><liferay-ui:message key="PROVISIONINGLOGS_VALUE" /></th>
									<th></th>
								</tr>
							</thead>
						</table>
					</td>
			</tr>
		</table>
		
		<div class="actions">
			<input class="save-button" type="submit" onclick="return buildCommand();" value="Execute" />	
			<input class="cancel-button" type="button" value="Cancel"  onclick="Liferay.Popup.close(this);" />
			<input  type="hidden" name="provisioningTransactionId" value="<%=provisioningTransactionId%>" />
			<input  type="hidden" name="provisioningDate" value="<%=_dateOfProvisioning%>" />
			<input  type="hidden" name="provisioningLogIndex" value="<%=recordId%>" />
			<input  type="hidden" name="subscriberIndex" value="<%=userIndex%>" />
			<input  type="hidden" name="executeCommand" value="" />	
		</div>
	</form>
</fieldset>

