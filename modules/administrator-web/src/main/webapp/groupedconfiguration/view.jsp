<%@ include	file="../init.jsp"%>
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



<script>
jQuery(document).ready(function() {
	makeAjaxSubmit('alepo-systemconfiguration-form', false, false);
});
</script>
<div class="card">
<form id="alepo-systemconfiguration-form" action="<%= actionURL %>" method="POST">
  <h4 class="alepo-card-header generic-text-color"><%=(!StringUtils.isEmpty(fieldset) )? fieldset : ""%></h4>
  	<div class="alepo-card-body">
	<%
    for (String configGroup : groups)
    {
        DynamicQuery query = SystemConfigurationsLocalServiceUtil.dynamicQuery()
        		.add(PropertyFactoryUtil.forName("primaryKey.configGroup").eq(configGroup)).addOrder(
                				        OrderFactoryUtil.asc("primaryKey.subSystemIndex"));
        List<Object> configs = SystemConfigurationsLocalServiceUtil.dynamicQuery(query);
        if(addSeperator){
	%>
	<br/><hr><a class="seperator" style="margin-left: -20px;" href="javascript: return false;"  ><label><liferay-ui:message key="<%=configGroup%>" /></label></a><br/>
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
    	<div class="row pl-4">
			<div class="col-md-12 pb-2" <%=getDisplay("aaaServerName")%>>
				<div class="row">
					<label><liferay-ui:message key="<%=systemConfiguration.getConfigKey()%>"/></label>
				</div>
				<div class="row">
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
						<input type="text" name="configValue" value="<%=systemConfiguration.getConfigValue() %>" class="">
						<%} if(!StringUtils.isEmpty(systemConfiguration.getDescription())){%>
						<liferay-ui:icon-help message="<%=StringEscapeUtils.escapeJavaScript(systemConfiguration.getDescription() )%>" />
						<%} %>
				</div>
			</div>
		</div>
		<%						    
			}
		%>
		<%
        	}
    	}
		%>
	</div>
	<div class="actions alepo-card-footer mx-2">
			<button type="submit" class="update-button"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="UPDATE" />
		</button>
	</div>
</form>
</div>
<style>
	#alepo-systemconfiguration-form input.form-control{
		width : 96% !important;
	}
</style>