<%@ include file="../init.jsp" %>

<p class="caption">
	<liferay-ui:message key="groupedconfiguration.caption" />
</p>

<%
	boolean addSeperator = false;
    String configuredGroups = layout.getDescription("en_US");
	String fieldsetInfo = layout.getKeywords("en_US");
	String[] keyVals = fieldsetInfo.split(",", - 1);
	String fieldset = null;
	String subsystemIndex = null;
	for(String keyVal : keyVals ){
	    String[] info = keyVal.split("=", - 1);
	    if (info.length ==2 && info[0].equalsIgnoreCase("FIELDSET")){
	        fieldset = info[1].trim();
	    }
	    if (info.length ==2 && info[0].equalsIgnoreCase("SUBSYSTEM_INDEX")){
	        subsystemIndex = info[1].trim();
	    }
	}
    String[] groups = GetterUtil.getString(configuredGroups).split(",", -1);
    actionURL.setParameter("CMD","updateGroup");
	actionURL.setParameter("generatePrimaryKey","false");
	String struts_path = "/ase/systemconfiguration_action";
	actionURL.setParameter("struts_action", struts_path);
%>



<%@page import="org.apache.commons.lang.StringEscapeUtils"%><script>
jQuery(document).ready(function() {
	makeAjaxSubmit('alepo-systemconfiguration-form', false, false);
});
function makeAjaxSubmit(formId, doFormReset, extendSuccessAction) {
	var actionHTML;
	$('#' + formId).addClass('crudform');
	$('#' + formId).ajaxForm({
		dataType: 'json',
		beforeSubmit: function(){
			$('.alert').remove();
			actionHTML = $('#' + formId).find('.actions').html();
			$('#' + formId).find('.actions').html('<span class="processing">&nbsp;</span>');
			return true;
		},
	    success: function(data) {
	    	console.log('success - data',data);
	    	if(data.statusCode == 0)
	    	{
	    		console.log('printing status formId',formId);
	    		$('#' + formId).before('<div class="alert alert-success"> '+ data.statusText +' </div>');
	    		console.log('actionHTML:',actionHTML);
	    		$('#' + formId).find('.actions').html(actionHTML);
	    	}
		},
		error: function(data)
		{
			  console.log("testing......",data);
		}
	});
}
</script>
<form id="alepo-systemconfiguration-form" action="<%= actionURL %>" method="POST">
	<fieldset>
		<legend><%=(!StringUtils.isEmpty(fieldset) )? fieldset : ""%></legend>
		<table class="taglib-search-iterator" width="90%">
<%
    for (String configGroup : groups)
    {
        DynamicQuery query = SystemConfigurationsLocalServiceUtil.dynamicQuery()
        		.add(PropertyFactoryUtil.forName("primaryKey.configGroup").eq(configGroup)).addOrder(
                				        OrderFactoryUtil.asc("primaryKey.subSystemIndex"));
        List<Object> configs = SystemConfigurationsLocalServiceUtil.dynamicQuery(query);
        if(addSeperator){
%>
        <tr><td colspan="2"><br/><hr><a class="seperator" style="top: -14px;" href="javascript: return false;"  ><label><liferay-ui:message key="<%=configGroup%>" /></label></a><br/></td></tr>
<%
        }
        addSeperator = true;
        if(configs.size() > 0){
			for(Object systemConfig : configs)
			{
			    SystemConfigurations systemConfiguration = (SystemConfigurations)systemConfig;
			    if(systemConfiguration.isDisabled())
			    {
			        continue;
			    }
			    if(!StringUtils.isEmpty(subsystemIndex) && 
			            systemConfiguration.getSubSystemIndex() != GetterUtil.getLong(subsystemIndex))
			    {
			        continue;
			    }
%>
				
				<tr>
					<td width="5%">
						<label><liferay-ui:message key="<%=systemConfiguration.getConfigKey()%>"/></label>
					</td>
					<td>
						<input type="hidden" name="subsystemIndex" value="<%=systemConfiguration.getSubSystemIndex() %>" >
						<input type="hidden" name="configKey" value="<%=systemConfiguration.getConfigKey() %>" >
						<input type="hidden" name="configGroup" value="<%=systemConfiguration.getConfigGroup() %>" >
						<%if(systemConfiguration.getValueType().equalsIgnoreCase("list")){%>
						<select name="configValue">
							<%
							String[] listValues=GetterUtil.getString(systemConfiguration.getListValue()).split("," , -1);
							for(String listValue: listValues){
								String[] keyValue=listValue.split("=", -1);
								if(keyValue.length == 2){
							%>
							<option value="<%=keyValue[0] %>" <%=(keyValue[0].equals(systemConfiguration.getConfigValue()))?"selected=selected" :"" %>><%=keyValue[1] %></option>
							<%}} %>
						</select>
						<%} else if (systemConfiguration.getValueType().equalsIgnoreCase("textarea")) {%>
						<textarea name="configValue" style="width:90%"><%=systemConfiguration.getConfigValue() %></textarea>
						<%} else{ %>
						<input type="text" name="configValue" value="<%=systemConfiguration.getConfigValue() %>" style="width:90%">
						<%} if(!StringUtils.isEmpty(systemConfiguration.getDescription())){%>
						<liferay-ui:icon-help message="<%=StringEscapeUtils.escapeJavaScript(systemConfiguration.getDescription() )%>" />
						<%} %>					
					</td>
				</tr>	
<%						    
			}
%>
				
<%
        }
    }
%>
		</table>
		<br/><hr/><br/>
		<div class="actions">
			<input type="submit" class="update-button" value="<liferay-ui:message key="UPDATE" />">
		</div>
	</fieldset>
</form>