<%@ include file="../init.jsp" %>
<style type="text/css">
	#searchSystemConfiguration input[type="text"],input[type="password"] {
		width: 185px;
	}
	#searchSystemConfiguration textarea 
	{
	    height: 30px;
		width: 185px;
	    min-width: 80px;
	}
	#searchSystemConfiguration select {
	 min-width: 50px;
	 width: 50px;
	 max-width: 192px;
	}
</style>
<fieldset><legend><liferay-ui:message key="SEARCH" /></legend>
<form id="searchSystemConfiguration" class="searchForm">
	<table class="taglib-search-iterator">
		<tr>
			<td>
			<table class="taglib-search-iterator">
				<tr>
					<td><label><liferay-ui:message key="SUBSYSTEM_ID"/></label><br/>
						<select id="subSystemId">
							<option value="eq">Is</option>
							
						</select>
						
						<select class="search"  style="width: 193px;" name="table.b.subSystemIndex" searchCondition="subSystemId" >
								<option value="" selected="selected">All</option>
								<option value="1">Admin</option>
                				<option value="2">WSRC</option>
                				<option value="3">Dunning</option>
				                <option value="4">Billing</option>
						</select>
					</td>
					
				</tr>
				<tr>
					<td><label><liferay-ui:message key="CONGURATION_GROUP"/></label><br/>
						<select class="search" name="table.b.configGroup" style="width:246px; max-width: 300px;">
							<option value="" >All</option>
						<%
						List<Object> configGroupList=CustomQueryLocalServiceUtil.queryResultSet("Select distinct(configGroup), 1 from systemconfigurations order by configGroup asc", 1000); 
						for(Object obj:configGroupList)
						{
						%>
							<option value="<%=((Object[])obj)[0] %>"><%=((Object[])obj)[0] %></option>
						<%}%>
						</select>
					</td>
					<td><label><liferay-ui:message key="CONGURATION_KEY"/></label><br/>
						<select id="configKey">
							<option value="eq">Is</option>
							<option value="like">Contains</option>
							<option value="sw">Starts With</option>
							<option value="ew">Ends With</option>
						</select>
						<input class="search" name="table.b.configKey" searchCondition="configKey" type="text" size="15">
					</td>
				</tr>
				<tr>
					<td><label><liferay-ui:message key="CONGURATION_VALUE"/></label><br/>
						<select id="configValue">
							<option value="eq">Is</option>
							<option value="like">Contains</option>
							<option value="sw">Starts With</option>
							<option value="ew">Ends With</option>
						</select>
						<input class="search" name="table.b.configValue" searchCondition="configValue" type="text" size="15">
					</td>
					<td><label><liferay-ui:message key="CONGURATION_VALUE_TYPE"/></label><br/>
						<select id="valueType">
							<option value="eq">Is</option>
							<option value="like">Contains</option>
							<option value="sw">Starts With</option>
							<option value="ew">Ends With</option>
						</select>
						<input class="search" name="table.b.valueType" searchCondition="valueType" type="text" size="15">
					</td>
				</tr>					
			</table>	
			</td>
		</tr>
	</table>
	<br/>
	<hr/>
	<br/>
	<input id="search-button"  TYPE="submit" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="reDrawTable(); return false;"/>
	<input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchSystemConfiguration');reDrawTable();"/>
	<input class="hide-search" TYPE="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onClick="toggleSearch('#searchSystemConfiguration','#alepo-systemconfiguration-list');" />
</form>
</fieldset>

<script type="text/javascript">

function reDrawTable(){
	try{
		console.log('oTableSystemConfiguration:',oTableSystemConfiguration);
		oTableSystemConfiguration.draw();
	}catch(err){}
	
}
			
</script>
