<%@page import="com.alepo.product.ase.model.Sessions"%>

<%
String strutsPath = "/ase/sessions_action";
actionURL.setParameter("struts_action", strutsPath);
actionURL.setParameter("CMD", "delete");
actionURL.setParameter("ENTITY",Sessions.class.getName());

%>
<style type="text/css">
	#searchSubscriptions input[type="text"],input[type="password"] {
		width: 185px;
	}
	#searchSubscriptions textarea 
	{
	    height: 30px;
		width: 185px;
	    min-width: 80px;
	}
	#searchSubscriptions select {
	 min-width: 50px;
	 width: 50px;
	 max-width: 192px;
	}
</style>
	<form id="searchSubscriptions" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
		<table class="taglib-search-iterator" width="90%">
		<tr>
			<td>
		<table class="taglib-search-iterator" width="90%">
					<tr>		
						<td>
							<label><liferay-ui:message key="USERID" /></label>
							<br />
							<select id="userIdCheck" >
								<option value="eq">Is</option>
							</select>
							<input class="search" type="text" size="18" name="table.users.userId" maxlength="52" searchCondition="subscriberIdCheck">
						</td>	
						<td>
							<label><liferay-ui:message key="SESSIONID" /></label><br/>
							<select id="sessionId" >
								<option value="eq">Is</option>
								<option value="like">Contains</option>
							</select>
							<input class="search" type="text" size="18" maxlength="256" name="table.sessions.sessionId" searchCondition="sessionId">
						</td>
					</tr>
					<tr>
						<td>
							<label><liferay-ui:message key="ORIGINHOST" /></label><br/>
							<select id="originHost">
								<option value="eq">Is</option>
								<option value="like">Contains</option>
							</select>
							<input class="search" type="text" name="table.sessions.originHost" size="18" maxlength="52" searchCondition="originHost"/>
						</td>	
						<td>
							<label><liferay-ui:message key="DESTINATIONHOST" /></label><br/>
							<select id="destinationHost" >
								<option value="eq">Is</option>
								<option value="like">Contains</option>
							</select>
							<input class="search" type="text" size="18" name="table.sessions.destinationHost" maxlength="52" searchCondition="destinationHost">
						</td>
					</tr>	
					<tr>
						<td>
							<label><liferay-ui:message key="ORIGINREALM" /></label><br/>
							<select id="originRealm" >
								<option value="eq">Is</option>
								<option value="like">Contains</option>
							</select>
							<input class="search" type="text" size="18" name="table.sessions.originRealm" maxlength="52" searchCondition="originRealm">
						</td>
						<td>
							<label><liferay-ui:message key="DESTINATIONREALM" /></label><br/>
							<select id="destinationRealm">
								<option value="eq">Is</option>
								<option value="like">Contains</option>
							</select>
							<input class="search" type="text" name="table.sessions.destinationRealm" size="18" maxlength="52" searchCondition="destinationRealm"/>
						</td>				
					</tr>
					<tr>
						<td>
							<label><liferay-ui:message key="FRAMEDIPADDRESS" /></label><br/>
							<select id="framedIpAddress">
								<option value="eq">Is</option>
							</select>
							<input class="search ipAddress" type="text" name="table.sessions.framedIpAddress" size="18" maxlength="20" searchCondition="framedIpAddress"/>
						</td>
					</tr>
				</table>
			</td>	
			<td valign="top" >
				<table class="taglib-search-iterator">
					<tr align="left" >
						<td>
							<label ><liferay-ui:message key="STARTDATETIME" /></label>
							<br/>
							<input type="hidden" id="fromStartDateTime" value="ge"/>
							<input type="text" class="fromDate search sqlDate" name="table.sessions.startDateTime" searchCondition="fromStartDateTime" readonly="readonly"/>
							<label><liferay-ui:message key="to" /></label>
							<input type="hidden" id="toStartDateTime" value="le"/>
							<input  type="text" class="toDate search sqlDate" name="table.sessions.startDateTime" searchCondition="toStartDateTime" readonly="readonly"/>
						</td>
					</tr>
					<tr align="left" >
						<td>
							<label ><liferay-ui:message key="LASTUPDATETIME" /></label>
							<br/>
							<input type="hidden" id="fromLastUpdateTime" value="ge"/>
							<input type="text" class="fromDate search sqlDate" name="table.sessions.lastUpdateTime" searchCondition="fromLastUpdateTime" readonly="readonly"/>
							<label><liferay-ui:message key="to" /></label>
							<input type="hidden" id="toLastUpdateTime" value="le"/>
							<input  type="text" class="toDate search sqlDate" name="table.sessions.lastUpdateTime" searchCondition="toLastUpdateTime" readonly="readonly"/>
						</td>
					</tr>		
				</table>
			</td>		
		</tr>
		</table>
		<br />
		<hr/>
		<br/>
	<table>
		<tr>
		
		<td>		
		<input id="search-button" TYPE="submit"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="oTableParentSessions.fnDraw(true); return false;"/>
		</td>
	   
		<td >
		<input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchSubscriptions');setDefaultSearchDate('searchSubscriptions', 'fromStartDateTime', 'toStartDateTime');setDefaultSearchDate('searchSubscriptions', 'fromLastUpdateTime', 'toLastUpdateTime');oTableParentSessions.fnDraw(true);"/>
		</td>
	
		<td >
		<input class="hide-search" TYPE="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onClick="toggleSearch('#searchSubscriptions','#alepo-subscriptions-list');" />
	   </td>
	  
	  </tr>
</table>
	</form>
