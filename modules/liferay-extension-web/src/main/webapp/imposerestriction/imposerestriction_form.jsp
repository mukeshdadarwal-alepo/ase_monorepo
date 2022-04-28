<%@page import="com.alepo.se.administrator.service.OperationsEventLocalServiceUtil"%>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp"/>

<%
	actionURL.setParameter("struts_action", "/ase/imposerestriction_view");
	
	String roleRequestName = GetterUtil.getString(request.getParameter("roleName"));
	Map<Long, String> applicationRoleMap = RoleBasedAccessUtility.getInstance().getRoleMap();
	long recId = ParamUtil.getLong(request, "recId");
	OperationsEvent event = null;
	if(recId == 0)
	{
	    event = OperationsEventLocalServiceUtil.createOperationsEvent(recId);
	    actionURL.setParameter("CMD", "addOperationEvent");	
	}
	else
	{
	    event = OperationsEventLocalServiceUtil.getOperationsEvent(recId);
	    actionURL.setParameter("CMD", "updateOperationEvent");
	}
	
	request.setAttribute("event", event);
	
	PortletURL renderManageRBA2 = PortalUtil.getControlPanelPortletURL(request, "rolelimits_WAR_liferayextension", PortletRequest.RENDER_PHASE);
	renderManageRBA2.setWindowState(LiferayWindowState.POP_UP);
	renderManageRBA2.setParameter("recId",String.valueOf(recId));
%>
 
<script type="text/javascript">
	jQuery(document).ready(function() {	
		makeAjaxSubmit('roleconfig', <%= (recId == 0) %>, true);	
		displayPage('<%=renderManageRBA2%>','role-limits-panel');
	});
</script>

<fieldset><legend><alepo-core:message key="ROLE_CONFIGURATION"/></legend>
<form  id="roleconfig" action="<%=actionURL%>" method="POST">					
	<input type="hidden" id="operationsEventIndex"  name="operationsEventIndex" value="${event.operationsEventIndex}" />				
	<table  class="taglib-search-iterator">
		<alepo-core:tr>
			<alepo-core:td width="20px">
				<label><alepo-core:message key="OPERATION"/><font style="color:red">*</font></label> 
			</alepo-core:td>
			<alepo-core:td>
				<alepo-core:input type="text" id="commandName"  name="commandName" readonly="readonly" value="${event.commandName}" /><br/>
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td>
				<label><alepo-core:message key="DISPLAY_NAME"/></label>
			</alepo-core:td>
			<alepo-core:td>
				<alepo-core:input type="text" id="disEventName" name="displayEventName" value="${event.displayEventName}" /><br/>
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td>
				<label><alepo-core:message key="FIELDPERMISSIONKEY"/></label>
			</alepo-core:td>
			<alepo-core:td>
				<alepo-core:input type="text"   name="fieldPermissionKey" value="${event.fieldPermissionKey}" /><br/>
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td>
				<label><alepo-core:message key="ROLLBACKSUPPORTED"/></label>
			</alepo-core:td>
			<alepo-core:td>
				<alepo-core:check  id="rollBackSupported" dependson="rollBackSupported"   checked="${event.rollBackSupported eq true}" name="rollBackSupported" />
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td>
				<label><alepo-core:message key="OPERATIONHISTORYSUPPORTED"/></label>
			</alepo-core:td>
			<alepo-core:td>
				<alepo-core:check  id="operationHistorySupported" dependson="operationHistorySupported"   checked="${event.operationHistorySupported eq true}"  name="operationHistorySupported" />
			</alepo-core:td>
		</alepo-core:tr>	
		<alepo-core:tr>
			<alepo-core:td>
				<label><alepo-core:message key="FIELDSALLOWEDTOUPDATE"/></label>
			</alepo-core:td>
			<alepo-core:td>
				<alepo-core:textarea  id="fieldsUpdated" dependson="fieldsUpdated"  name="fieldsUpdated">${event.fieldsUpdated}</alepo-core:textarea>
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td>
				<label><alepo-core:message key="IS_RELATIVE"/></label>
			</alepo-core:td>
			<alepo-core:td>
				<select  name="relative">
					<option value="true" <%=event.isRelative()?"selected='selected'":"" %>>The time of event</option>
					<option value="false" <%=!event.isRelative()?"selected='selected'":"" %>>Start of the Day/Week/Month</option>
				</select>
				<br/>
			</alepo-core:td>
		</alepo-core:tr>
	</table>
	<br/>
	<hr/>
	<br/>
	<div class="actions">
		<input type="submit" class="save-button" value="<alepo-core:message key="UPDATE" />" /> 		
		<input type="button" class="cancel-button"  value="<alepo-core:message key="CANCEL" />" onclick="oTableOperationEvents_cancelPage()">
	</div>
</form>
</fieldset>
<div id="role-limits-panel"></div>
