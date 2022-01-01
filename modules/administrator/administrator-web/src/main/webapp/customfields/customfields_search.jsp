<%@ include file="../init.jsp" %>
<%
String query = "SELECT entityName from customFieldsEntity group by entityName order by entityName";

List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
%>

<fieldset><legend><liferay-ui:message key="SEARCH" /></legend>
<form id="searchCustomFields" class="searchForm">
			<table class="taglib-search-iterator" width="80%">
				<tr>
					<td width="30%"><label><liferay-ui:message key="CUSTOMFIELDS_ENTITY"/></label><br />
						<select id="entityName" style="display: none;">
							<option value="eq">Is</option>							
						</select>
						
						<select class="search"  style="width: 231px;" name="table.customFieldsEntity.entityName" searchCondition="entityName" >
							<option value="" selected="selected">All</option>
							<% for(Object obj :items){ %>
								<option value="<%=obj%>"><%=obj%></option>
							<% } %>								
						</select>
					</td>
					<td >
					</td>
				</tr>
				<tr>
					<td><label><liferay-ui:message key="CUSTOMFIELDS_FIELDNAME"/></label><br />
						<select id="fieldName">
							<option value="eq">Is</option>
							<option value="like">Contains</option>
							<option value="sw">Starts With</option>
							<option value="ew">Ends With</option>
						</select>
						<input class="search" name="table.customFieldsEntity.fieldName" searchCondition="fieldName" type="text" size="23">
					</td>
					<td><label><liferay-ui:message key="CUSTOMFIELDS_FIELDLABEL"/></label><br />
						<select id="fieldlabel">
							<option value="eq">Is</option>
							<option value="like">Contains</option>
							<option value="sw">Starts With</option>
							<option value="ew">Ends With</option>
						</select>
						<input class="search" name="table.customFieldsEntity.fieldlabel" searchCondition="fieldlabel" type="text" size="23">
					</td>
				</tr>	
			</table>	
	<br/>
	<hr/>
	<br/>
	<input id="search-button"  TYPE="submit" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="oTableCustomFields.fnDraw(true); return false;"/>
	<input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchCustomFields'); oTableCustomFields.fnDraw(true);"/>
	<input class="hide-search" TYPE="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onClick="toggleSearch('#searchCustomFields','#alepo-customfield-fm');" />
</form>
</fieldset>

