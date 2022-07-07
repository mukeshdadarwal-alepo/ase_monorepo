<%@page import="java.util.Map"%>
<%@page import="com.alepo.product.ase.common.utils.RoleBasedAccessUtility"%>
<form id="oTableUserGroupAssigned">
	<table class="taglib-search-iterator">
		<tr>
			<td>
				<table class="taglib-search-iterator">					
					<tr align="left">
						<td>
							<label><liferay-ui:message key="OPERATOR_ID" /></label><br/>
							<select id="screenNameCheckUser" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input class="search screenName" type="text" size="18" name="table.user_.screenName" searchCondition="screenNameCheckUser">
						</td>
						<td>
							<label><liferay-ui:message key="FIRST_NAME" /></label><br/>
							<select id="firstNameCheck" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input class="search firstName" type="text" size="18" name="table.user_.firstName" searchCondition="firstNameCheckUser">
						</td>
						<td>
							<label><liferay-ui:message key="LAST_NAME" /></label><br/>
							<select id="lastNameCheckUser" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input class="search lastName" type="text" size="18" name="table.user_.lastName" searchCondition="lastNameCheckUser">
						</td>												
					</tr>					
				</table>
			</td>			
		</tr>
	</table>
	<br/>
	<hr>
	<br/>	
	<table width="100%"><tr><td>
	<input  id="search-button" TYPE="button" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="oTableUserGroupAssigned.fnDraw(true); return false;"/>
	<input  id="reset-button" TYPE="button" value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableUserGroupAssigned, 'oTableUserGroupAssigned');"/>
	<input type="button" class="delete-button delete-members-button"  value="<liferay-ui:message key="DELETE_USERGROUPMEMBERS"/>" onclick="javascript: confirmDelRecords(this,'delmultiple', '<%=actionURL.toString()%>',oTableUserGroupAssigned,'#alepo-usergroupassigned-list','Are you sure you want to remove selected member(s) from department','json');"/>	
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
	</td>
	<td style="text-align:right;display:none">
	 <liferay-ui:message key="SHOW"/> <select id="searchGroupConditionCheck" onchange="oTableUserGroupAssigned.fnDraw(true); return false;" style="width:250px">
			<option value="0" selected=selected><liferay-ui:message key="USERGROUPMEMBERS_SEARCH"/></option>
			<option value="1"><liferay-ui:message key="USERGROUPOWNERS_SEARCH"/></option>
		</select>
	</td></tr></table>
</form>
<br />