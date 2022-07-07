<%@page import="com.alepo.product.ase.common.utils.RoleBasedAccessUtility"%>
<form id="oTableUserGroupAssign">
	<table class="taglib-search-iterator">
		<tr>
			<td>
				<table class="taglib-search-iterator">					
					<tr align="left">
						<td>
							<label><liferay-ui:message key="OPERATOR_ID" /></label><br/>
							<select id="screenNameCheckAssignMembers" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input class="search screenName" type="text" size="18" name="table.user_.screenName" searchCondition="screenNameCheckAssignMembers">
						</td>
						<td>
							<label><liferay-ui:message key="FIRST_NAME" /></label><br/>
							<select id="firstNameCheckAssignMembers" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input class="search firstName" type="text" size="18" name="table.user_.firstName" searchCondition="firstNameCheckAssignMembers">
						</td>
						<td>
							<label><liferay-ui:message key="LAST_NAME" /></label><br/>
							<select id="lastNameCheckAssignMembers" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input class="search lastName" type="text" size="18" name="table.user_.lastName" searchCondition="lastNameCheckAssignMembers">
						</td>
						
					</tr>					
				</table>
			</td>
			
		</tr>
	</table>
	<br/>
	<hr>
	<br/>
	<input  id="search-button" TYPE="button" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="oTableUserGroupAssign.fnDraw(true); return false;"/>
	<input  id="reset-button" TYPE="button" value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableUserGroupAssign, 'oTableUserGroupAssign');"/>
	<input class="add-button" type="Button" value="<liferay-ui:message key="USERGROUP_ASSING_MEMBERS"/>" onclick="javascript: confirmDelRecords(this,'delmultiple', '<%=actionURL.toString()%>',oTableUserGroupAssign,'#alepo-usergroupassign-list','Are you sure you want to add selected user(s) to department as department member(s)?','json');"/>
	<%						
	Map<Long,String> applicationRoleMap=RoleBasedAccessUtility.getInstance().getSystemAdminRoleMap();	
	%>
	<input type="hidden" id="liferayRoleIdCheck" value="in" class="fixed">
	<select style="display:none" class="search liferayRoleId fixed" name="table.role_.roleId" searchCondition="liferayRoleIdCheck" multiple="multiple">
	<option value="-1" selected>None</option>
	<%for (long roleId : applicationRoleMap.keySet()) {%>
	 <option value="<%=roleId %>" selected><%=applicationRoleMap.get(roleId) %></option>
	 <%} %>
	</select>
</form>
<br />
