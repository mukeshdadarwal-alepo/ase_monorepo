<%@ include	file="../init.jsp"%>
<%
    String configGroup = GetterUtil.getString(request.getParameter("configGroup"));
	String fieldset = null;
	String subsystemIndex = null;	
    actionURL.setParameter("CMD","updateGroup");
	actionURL.setParameter("generatePrimaryKey","false");
	String struts_path = "/ase/systemconfiguration_action";
	actionURL.setParameter("mvcPath", "/groupedconfiguration/view.jsp");
%>


<script>
jQuery(document).ready(function() {
	makeAjaxSubmit('alepo-systemconfiguration-form', false, true);
});
function onSuccessExecute(data){
	parent.oTableSystemConfiguration.draw(false);
}
</script>
<fieldset>
	<legend><%=configGroup%></legend>
<form id="alepo-systemconfiguration-form" action="<%= actionURL %>" method="POST">

	
		<table class="taglib-search-iterator" width="90%">
<%
        DynamicQuery query = SystemConfigurationsLocalServiceUtil.dynamicQuery().add(
                				PropertyFactoryUtil.forName("primaryKey.configGroup").eq(configGroup)).addOrder(
                				        OrderFactoryUtil.asc("primaryKey.subSystemIndex"));
        List<Object> configs = SystemConfigurationsLocalServiceUtil.dynamicQuery(query);
        if(configs.size() > 0){
			for(Object systemConfig : configs)
			{
			    SystemConfigurations systemConfiguration = (SystemConfigurations)systemConfig;
			    if(systemConfiguration.isDisabled())
			    {
			        continue;
			    }
			    
%>
				<tr>
					<td width="5%">
						<label><liferay-ui:message key="<%=systemConfiguration.getConfigKey().replace(' ', '.')%>"/></label>
					</td>
					<td class="flex">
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
						<input type="text" name="configValue" value="<%=systemConfiguration.getConfigValue() %>" style="width:90%;float: left">
						<%} if(!StringUtils.isEmpty(systemConfiguration.getDescription())){%>
						<liferay-ui:icon-help message="<%=StringEscapeUtils.escapeJavaScript(systemConfiguration.getDescription()) %>" />
						<%} %>					
					</td>
				</tr>	
<%						    
			}
%>
			
<%
        }
%>
		</table>
		
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<input type="submit" class="update-button" value="<liferay-ui:message key="UPDATE" />">
			<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick="closePopup()"/>
		</div>
	
</form>
</fieldset>