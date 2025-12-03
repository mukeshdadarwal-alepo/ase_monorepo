<%@ include	file="../init.jsp"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Collections"%>
<%@page import="java.util.Comparator"%>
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
	$('.lexicon-icon-question-circle-full').addClass('mt-0 ml-2');
});
function onSuccessExecute(data){
	parent.oTableSystemConfiguration.draw(false);
}
</script>

<div class="container-fluid">
<form id="alepo-systemconfiguration-form" action="<%= actionURL %>" method="POST">
	<div class="row px-4 taglib-search-iterator">
	<legend><%=configGroup%></legend>
		<%
				// Get the current company ID
				long companyId = themeDisplay.getCompanyId();

				// Get SQL query from SqlQueriesUtil
				String sql = SqlQueriesUtil.getInstance().getQuery("ADMINISTRATOR.SYSTEM_CONFIGURATIONS.SELECT_BY_CONFIG_GROUP");
				// Replace placeholders
				sql = sql.replace("${CompanyId}", String.valueOf(companyId));
				sql = sql.replace("${ConfigGroup}", "'" + configGroup.replace("'", "''") + "'");

				List<Object> results = CustomQueryLocalServiceUtil.queryResultSet(sql, 1000);

				if(results.size() > 0){
					for(Object result : results)
					{
						if(result instanceof Object[]) {
							Object[] row = (Object[]) result;
							// Extract values from the result row
							long subSystemIndex = GetterUtil.getLong(row[0]);
							String configKey = GetterUtil.getString(row[2]);
							String configValue = GetterUtil.getString(row[3]);
							String valueType = GetterUtil.getString(row[4]);
							String description = GetterUtil.getString(row[5]);
							String listValue = GetterUtil.getString(row[6]);
							boolean disabled = GetterUtil.getBoolean(row[7]);

							// Skip if disabled (though we already filter in SQL)
							if(disabled) {
								continue;
							}
		%>
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label><liferay-ui:message key="<%=configKey.replace(' ', '.')%>"/></label>
				<% if(!StringUtils.isEmpty(description)){ %>
					<liferay-ui:icon-help message="<%=StringEscapeUtils.escapeJavaScript(description) %>"/>
				<% } %>
			</div>
			<div class="row">
				<input type="hidden" name="subsystemIndex" value="<%=subSystemIndex %>" >
						<input type="hidden" name="configKey" value="<%=configKey %>" >
						<input type="hidden" name="configGroup" value="<%=configGroup %>" >
						<%if(valueType.equalsIgnoreCase("list")){%>
						<select name="configValue">
							<%
							String[] listValues=GetterUtil.getString(listValue).split("," , -1);
							for(String listVal: listValues){
								String[] keyValue=listVal.split("=", -1);
								if(keyValue.length == 2){
							%>
							<option value="<%=keyValue[0] %>" <%=(keyValue[0].equals(configValue))?"selected=selected" :"" %>><%=keyValue[1] %></option>
							<%}} %>
						</select>
						<%} else if (valueType.equalsIgnoreCase("textarea")) {%>
						<textarea name="configValue" style="width:90%"><%=configValue %></textarea>
						<%} else{ %>
						<input type="text" name="configValue" value="<%=configValue %>" style="width:90%;float: left">
						<%}%>
			</div>
		</div>
		<%
					}
				}
		%>
			
		<%
       		}
		%>
	</div>
	<div class="actions alepo-card-footer mr-0 pr-0">
		<button type="submit" class="update-button"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="UPDATE" />
		</button>
		<button type="button" class="cancel-button" onclick="closePopup()"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
		</button>
	</div>
</form>
</div>